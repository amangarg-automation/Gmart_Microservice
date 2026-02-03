package com.Gmart.User.Gmart;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ValidMobileimpl.class)
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface ValidMobile {
    String message() default "Invalid Mobile Number";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
