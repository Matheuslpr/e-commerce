package dev.matheus.doc;

import dev.matheus.dto.UserResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import dev.matheus.exceptions.GlobalExceptionHandler;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(
        name = "Usuários",
        description = "Consulta administrativa de usuários. Todos os endpoints requerem role ADMIN."
)
public interface UserControllerDoc {

    @Operation(
            summary = "Listar todos os usuários",
            description = "Retorna a lista de todos os usuários cadastrados no sistema. Requer role ADMIN.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de usuários retornada com sucesso"),
                    @ApiResponse(responseCode = "403", description = "Acesso negado, requer role ADMIN")
            }
    )
    ResponseEntity<List<UserResponse>> findAll();

    @Operation(
            summary = "Buscar usuário por ID",
            description = "Retorna os dados de um usuário específico pelo seu ID. Requer role ADMIN.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Usuário encontrado"),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Usuário não encontrado",
                            content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.class))
                    ),
                    @ApiResponse(responseCode = "403", description = "Acesso negado, requer role ADMIN")
            }
    )
    ResponseEntity<UserResponse> findById(
            @Parameter(description = "ID do usuário", example = "1", required = true)
            Long id
    );
}