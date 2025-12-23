package as.instagram_home_worke.validation;

import as.instagram_home_worke.validation.validator.NicknameAnnValid;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class NicknameValidation implements ConstraintValidator<NicknameAnnValid, String> {
    @Override
    public void initialize(NicknameAnnValid constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(String nickname, ConstraintValidatorContext constraintValidatorContext) {
        if(nickname == null) return true; //null не проверяем - это задача @NotNull
        return !nickname.trim().isEmpty();
    }
}