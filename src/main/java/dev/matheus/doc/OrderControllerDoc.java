package dev.matheus.doc;

import dev.matheus.dto.OrderCreate;
import dev.matheus.dto.OrderResponse;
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
        name = "Orders",
        description = "Criação e consulta de pedidos. Ao criar um pedido, o estoque é validado e decrementado automaticamente."
)
public interface OrderControllerDoc {

    @Operation(
            summary = "Criar pedido",
            description = "Cria um novo pedido com um ou mais itens. ",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Pedido criado com sucesso"),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Estoque insuficiente ou erro de validação",
                            content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.class))
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Produto não encontrado",
                            content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.class))
                    )
            }
    )
    ResponseEntity<OrderResponse> create(
            @RequestBody
            @Valid
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Lista de itens do pedido",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = OrderCreate.class),
                            examples = @ExampleObject(
                                    name = "Pedido com dois itens",
                                    value = """
                                            {
                                              "items": [
                                                { "productId": 1, "quantity": 2 },
                                                { "productId": 3, "quantity": 1 }
                                              ]
                                            }
                                            """
                            )
                    )
            )
            OrderCreate dto
    );

    @Operation(
            summary = "Listar todos os pedidos",
            description = "Retorna todos os pedidos cadastrados no sistema.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de pedidos retornada com sucesso")
            }
    )
    ResponseEntity<List<OrderResponse>> findAll();

    @Operation(
            summary = "Buscar pedido por ID",
            description = "Retorna os dados de um pedido específico, incluindo seus itens.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Pedido encontrado"),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Pedido não encontrado",
                            content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.class))
                    )
            }
    )
    ResponseEntity<OrderResponse> findById(
            @Parameter(description = "ID do pedido", example = "1", required = true)
            Long id
    );
}
