package com.example.itsm_final.validation;

import com.example.itsm_final.util.ValidationUtils;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * StrongPassword anotasyonunun validator implementasyonu.
 *
 * Kurallar (desktop ValidationUtils ile birebir uyumlu):
 *   - bos olamaz
 *   - en az 8 karakter
 *   - en az bir buyuk harf
 *   - en az bir kucuk harf
 *   - en az bir rakam
 *   - en az bir ozel karakter
 *
 * Ihlal edilen ilk kurala gore mesaj uretilir; default mesaj override edilir.
 */
public class StrongPasswordValidator implements ConstraintValidator<StrongPassword, String> {

    @Override
    public boolean isValid(String password, ConstraintValidatorContext ctx) {
        String error = ValidationUtils.validatePassword(password);
        if (error == null) {
            return true;
        }
        ctx.disableDefaultConstraintViolation();
        ctx.buildConstraintViolationWithTemplate(error).addConstraintViolation();
        return false;
    }
}
