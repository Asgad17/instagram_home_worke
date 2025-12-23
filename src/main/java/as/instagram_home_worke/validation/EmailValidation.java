package as.instagram_home_worke.validation;

import as.instagram_home_worke.validation.validator.EmailAnnValid;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EmailValidation implements ConstraintValidator<EmailAnnValid, String> {
    @Override
    public void initialize(EmailAnnValid constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(String email, ConstraintValidatorContext constraintValidatorContext) {
        if (email == null) { return true; }
        return email.toLowerCase().endsWith("@gmail.com");
    }
}
