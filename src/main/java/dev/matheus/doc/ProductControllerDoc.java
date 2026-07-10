package dev.matheus.doc;

import dev.matheus.dto.ProductCreate;
import dev.matheus.dto.ProductResponse;
import dev.matheus.dto.ProductUpdate;
import dev.matheus.exceptions.GlobalExceptionHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Tag(
        name = "Products",
        description = "Operações para criação, consulta, atualização, exclusão e filtragem de produtos"
)
public interface ProductControllerDoc {

    @Operation(
            summary = "Listar todos os produtos",
            description = "Retorna a lista completa de produtos cadastrados.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de produtos retornada com sucesso")
            }
    )
    ResponseEntity<List<ProductResponse>> findAll();

    @Operation(
            summary = "Buscar produto por ID",
            description = "Retorna os dados de um produto específico pelo seu ID.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Produto encontrado"),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Produto não encontrado",
                            content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.class))
                    )
            }
    )

    ResponseEntity<ProductResponse> findById(
            @Parameter(description = "ID do produto", example = "1", required = true)
            Long id
    );

    @Operation(
            summary = "Criar um novo produto",
            description = "Cria um novo produto no sistema. Requer role ADMIN.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Produto criado com sucesso"),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Erro de validação ou regra de negócio",
                            content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.class))
                    ),
                    @ApiResponse(responseCode = "403", description = "Acesso negado — requer role ADMIN")
            }
    )
    ResponseEntity<ProductResponse> create(
            @RequestBody
            @Valid
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Dados necessários para criar um produto",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = ProductCreate.class),
                            examples = @ExampleObject(
                                    name = "Produto Válido",
                                    value = """
                                            {
                                              "nameProduct": "Teclado Mecânico",
                                              "description": "Teclado mecânico ABNT2, switch red",
                                              "price": 249.90,
                                              "quantity": 50
                                            }
                                            """
                            )
                    )
            )
            ProductCreate dto
    );

    @Operation(
            summary = "Atualizar produto",
            description = "Atualiza parcialmente os dados de um produto. Apenas os campos enviados são alterados. Requer role ADMIN.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Produto atualizado com sucesso"),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Erro de validação",
                            content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.class))
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Produto não encontrado",
                            content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.class))
                    ),
                    @ApiResponse(responseCode = "403", description = "Acesso negado — requer role ADMIN")
            }
    )
    ResponseEntity<ProductResponse> update(
            @Parameter(description = "ID do produto", example = "1", required = true)
            Long id,

            @RequestBody
            @Valid
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Campos a atualizar",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = ProductUpdate.class),
                            examples = @ExampleObject(
                                    name = "Atualização parcial",
                                    value = """
                                            {
                                              "price": 219.90,
                                              "quantity": 30
                                            }
                                            """
                            )
                    )
            )
            ProductUpdate dto
    );

    @Operation(
            summary = "Deleta produto por ID",
            description = "Deleta um produto específico pelo seu ID. Requer role ADMIN.",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Produto deletado com sucesso"), // era 200
                    @ApiResponse(
                            responseCode = "404",
                            description = "Produto não encontrado",
                            content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.class))
                    )
            }
    )

    ResponseEntity<Void> delete(
            @Parameter(description = "ID do produto a ser deletado", example = "1", required = true)
            Long id
    );

}