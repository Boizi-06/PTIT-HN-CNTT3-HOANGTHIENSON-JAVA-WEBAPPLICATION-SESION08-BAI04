package ss08.javaweb.it210_ss08_04.model.dto;
import jakarta.validation.constraints.NotBlank;
import ss08.javaweb.it210_ss08_04.customerValidator.PasswordMatches;

@PasswordMatches
public class RegisterDto {


    @NotBlank(message = "Password không được để trống")
    private String password;

    @NotBlank(message = "Confirm Password không được để trống")
    private String confirmPassword;

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}