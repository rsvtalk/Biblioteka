package Biblioteka.Util;

import Biblioteka.Models.Chelovek;
import Biblioteka.Services.ChelovekService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

@Component
public class ChelovekValidator implements Validator {

    private final ChelovekService chelovekService;

    @Autowired
    public ChelovekValidator(ChelovekService chelovekService) {
        this.chelovekService = chelovekService;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return Chelovek.class.equals(clazz);
    }

    @Override
    public void validate(Object obj, Errors errors) {
        Chelovek chelovek = (Chelovek) obj;

        if(chelovekService.uzheExiste(chelovek).isPresent()){
        errors.rejectValue("year","","Этот человек уже зарегистрирован!");
        }
    }
}
