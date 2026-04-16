package ss08.javaweb.it210_ss08_04.customerValidator;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import ss08.javaweb.it210_ss08_04.model.dto.RegisterDto;

public class PasswordMarchesValidator
        implements ConstraintValidator<PasswordMatches, RegisterDto> {

    @Override
    public boolean isValid(RegisterDto dto, ConstraintValidatorContext context) {
        if (dto == null) {
            return true;
        }
        String password = dto.getPassword();
        String confirm = dto.getConfirmPassword();

        if (password == null || confirm == null) {
            return false;
        }
        boolean matches = password.equals(confirm);

        if (!matches) {
            context.disableDefaultConstraintViolation();

            context.buildConstraintViolationWithTemplate(
                            "Password và Confirm Password không khớp")
                    .addPropertyNode("confirmPassword") // gắn lỗi vào field
                    .addConstraintViolation();
        }

        return matches;
    }
}