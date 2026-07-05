package com.example.itsm_final.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Bean Validation API ozel anotasyonu.
 *
 * Desktop ValidationUtils.validatePassword(...) kurallarini Hibernate Validator
 * uzerinden uygulayan custom constraint. Hata mesaji, ihlal edilen ilk kurala
 * gore validator tarafindan dinamik olarak uretilir.
 *
 * Kullanim:
 *   @StrongPassword
 *   private String password;
 */
@Documented
@Constraint(validatedBy = StrongPasswordValidator.class)
@Target({ ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface StrongPassword {

    String message() default "Şifre güvenlik kurallarını karşılamıyor.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
