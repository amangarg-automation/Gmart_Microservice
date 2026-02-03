package com.Gmart.User.Gmart;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ValidPasswordimpl.class)
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface ValidPassword {
    String message() default "Invalid Password";
    Class<?>[] groups() default{};
    Class<? extends Payload>[] payload() default {};
}
