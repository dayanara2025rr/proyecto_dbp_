
package pe.utec.dbp.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterRequest {
    @NotBlank @Size(min=2, max=60) private String firstName;
    @NotBlank @Size(min=2, max=60) private String lastName;
    @NotBlank @Email private String email;
    @NotBlank @Pattern(regexp="^(?=.*[A-Z])(?=.*\\d).{8,}$",
             message="La contraseña debe tener mínimo 8 caracteres, al menos 1 mayúscula y 1 dígito")
    private String password;
    public String getFirstName(){return firstName;} public void setFirstName(String v){firstName=v;}
    public String getLastName(){return lastName;} public void setLastName(String v){lastName=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;}
}
