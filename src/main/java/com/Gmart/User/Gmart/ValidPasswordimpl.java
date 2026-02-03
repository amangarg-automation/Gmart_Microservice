package com.Gmart.User.Gmart;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.passay.*;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ValidPasswordimpl implements ConstraintValidator<ValidPassword,String > {
    @Override
    public boolean isValid(String Password, ConstraintValidatorContext context)
    {
        PasswordValidator passwordValidator=new PasswordValidator(Arrays.asList(
                new LengthRule(8,10),
                new CharacterRule(EnglishCharacterData.Special,1),
                new CharacterRule(EnglishCharacterData.UpperCase,1),
                new CharacterRule(EnglishCharacterData.LowerCase,1),
                new CharacterRule(EnglishCharacterData.Digit,1),
                new WhitespaceRule()
        ));
        RuleResult result=passwordValidator.validate(new PasswordData(Password));
        if(!result.isValid())
        {
context.disableDefaultConstraintViolation();
context.buildConstraintViolationWithTemplate(", "+ passwordValidator.getMessages(result)).addConstraintViolation();
return false;
        }
        return true;
    }
}
