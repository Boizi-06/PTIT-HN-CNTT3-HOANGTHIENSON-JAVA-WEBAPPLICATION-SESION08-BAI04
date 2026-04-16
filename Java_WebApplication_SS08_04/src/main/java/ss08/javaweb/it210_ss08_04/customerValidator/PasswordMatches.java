package ss08.javaweb.it210_ss08_04.customerValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PasswordMarchesValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface PasswordMatches {

    String message() default "Password và Confirm Password không khớp";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}