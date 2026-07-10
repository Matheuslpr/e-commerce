package dev.matheus.doc;

import dev.matheus.dto.StockMovementRequest;
import dev.matheus.dto.StockMovementResponse;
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
        name = "Stock Movement",
        description = "Registro manual de entradas (PURCHASE) e saídas (SALE) de estoque, independente do fluxo de pedidos."
)
public interface StockMovementControllerDoc {

    @Operation(
            summary = "Registrar movimentação de estoque",
            description = """
                    Registra uma entrada ou saída manual de estoque.
                    
                    Tipos de movimentação:
                    - `PURCHASE`: entrada (ex.: compra de fornecedor) — aumenta o estoque.
                    - `SALE`: saída manual (ex.: ajuste de inventário) — diminui o estoque.
                    
                    Em saídas (`SALE`), se a quantidade solicitada for maior que o estoque disponível, a operação é rejeitada.
                    """,
            responses = {
                    @ApiResponse(responseCode = "201", description = "Movimentação registrada com sucesso"),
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
    ResponseEntity<StockMovementResponse> createStockMovement(
            @RequestBody
            @Valid
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Dados da movimentação de estoque",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = StockMovementRequest.class),
                            examples = {
                                    @ExampleObject(
                                            name = "Entrada (PURCHASE)",
                                            value = """
                                                    {
                                                      "movementType": "PURCHASE",
                                                      "productId": 1,
                                                      "quantity": 20
                                                    }
                                                    """
                                    ),
                                    @ExampleObject(
                                            name = "Saída (SALE)",
                                            value = """
                                                    {
                                                      "movementType": "SALE",
                                                      "productId": 1,
                                                      "quantity": 5
                                                    }
                                                    """
                                    )
                            }
                    )
            )
            StockMovementRequest dto
    );

    @Operation(
            summary = "Listar todas as movimentações",
            description = "Retorna o histórico completo de movimentações de estoque.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de movimentações retornada com sucesso")
            }
    )
    ResponseEntity<List<StockMovementResponse>> getAll();

    @Operation(
            summary = "Buscar movimentação por ID",
            description = "Retorna os dados de uma movimentação específica. ",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Movimentação encontrada"),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Movimentação não encontrada",
                            content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.class))
                    )
            }
    )
    ResponseEntity<StockMovementResponse> getById(
            @Parameter(description = "ID da movimentação", example = "1", required = true)
            Long id
    );
}