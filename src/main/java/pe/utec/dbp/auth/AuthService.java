
package pe.utec.dbp.auth;

import pe.utec.dbp.auth.dto.LoginRequest;
import pe.utec.dbp.auth.dto.LoginResponse;
import pe.utec.dbp.auth.dto.RegisterRequest;
import pe.utec.dbp.security.JwtService;
import pe.utec.dbp.user.Usuario;
import pe.utec.dbp.user.UsuarioRepo;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.Map;

@Service
public class AuthService {
    private final UsuarioRepo repo;
    private final JwtService jwt;

    public AuthService(UsuarioRepo repo, JwtService jwt) {
        this.repo = repo; this.jwt = jwt;
    }

    public void register(RegisterRequest req) {
        if (repo.existsByEmail(req.getEmail()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email ya registrado");
        var u = new Usuario();
        u.setFirstName(req.getFirstName().trim());
        u.setLastName(req.getLastName().trim());
        u.setEmail(req.getEmail().toLowerCase());
        u.setPasswordHash(BCrypt.hashpw(req.getPassword(), BCrypt.gensalt()));
        repo.save(u);
    }

    public LoginResponse login(LoginRequest req) {
        var u = repo.findByEmail(req.getEmail().toLowerCase())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas"));
        if (!BCrypt.checkpw(req.getPassword(), u.getPasswordHash()))
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas");
        String token = jwt.generate(u.getEmail(), Map.of("uid", u.getId(), "firstName", u.getFirstName(), "lastName", u.getLastName()));
        return new LoginResponse(token);
    }
}
