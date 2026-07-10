package dev.matheus.doc;

import dev.matheus.dto.LoginRequest;
import dev.matheus.dto.LoginResponse;
import dev.matheus.dto.Register;
import dev.matheus.dto.UserResponse;
import dev.matheus.exceptions.GlobalExceptionHandler;
import dev.matheus.model.Users;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(
        name = "Autenticação",
        description = "Registro de usuários, login e consulta do usuário autenticado"
)
public interface AuthControllerDoc {

    @Operation(
            summary = "Realizar login",
            description = "Autentica o usuário com e-mail e senha. ",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Login realizado com sucesso, token JWT retornado"),
                    @ApiResponse(
                            responseCode = "401",
                            description = "E-mail ou senha inválidos",
                            content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.class))
                    )
            }
    )
    ResponseEntity<LoginResponse> login(
            @RequestBody
            @Valid
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Credenciais do usuário",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = LoginRequest.class),
                            examples = @ExampleObject(
                                    name = "Login válido",
                                    value = """
                                            {
                                              "email": "matheus@email.com",
                                              "password": "senha123"
                                            }
                                            """
                            )
                    )
            )
            LoginRequest request
    );

    @Operation(
            summary = "Registrar novo usuário",
            description = "Cria uma nova conta no sistema. Todo usuário nasce com role USER por padrão. " +
                    "Para obter role ADMIN, um administrador deve alterar diretamente no banco de dados.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Usuário registrado com sucesso"),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Erro de validação ou e-mail já cadastrado",
                            content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.class))
                    )
            }
    )
    ResponseEntity<String> register(
            @RequestBody
            @Valid
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Dados de cadastro do usuário",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = Register.class),
                            examples = @ExampleObject(
                                    name = "Registro válido",
                                    value = """
                                            {
                                              "username": "matheus",
                                              "email": "matheus@email.com",
                                              "password": "senha123"
                                            }
                                            """
                            )
                    )
            )
            Register dto
    );

    @Operation(
            summary = "Usuário autenticado",
            description = "Retorna os dados do usuário identificado pelo token JWT enviado no header.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Dados do usuário retornados com sucesso"),
                    @ApiResponse(
                            responseCode = "401",
                            description = "Token ausente ou inválido",
                            content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.class))
                    )
            }
    )
    ResponseEntity<UserResponse> me(@AuthenticationPrincipal Users user);
}