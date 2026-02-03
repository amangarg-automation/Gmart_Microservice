package com.Gmart.User.Gmart;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidMobileimpl implements ConstraintValidator<ValidMobile,String> {
    @Override
    public boolean isValid(String mobile, ConstraintValidatorContext context)
    {
        boolean result=mobile.matches("^\\d{10}$");
        if(!result)
        {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(" , Mobile Number must contain 10 numberic digits");
            return false;
        }
        return true;
    }
}
