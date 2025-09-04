package Biblioteka.Util;

import Biblioteka.Models.Kniga;
import Biblioteka.Services.KnigaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

@Component
public class KnigaValidator implements Validator {

    private final KnigaService knigaService;

    @Autowired
    public KnigaValidator(KnigaService knigaService) {
        this.knigaService = knigaService;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return Kniga.class.equals(clazz);
    }

    @Override
    public void validate(Object obj, Errors errors) {
        Kniga kniga = (Kniga) obj;

        if(knigaService.uzheExiste(kniga).isPresent()){
            errors.rejectValue("year","1414","Эта книга уже есть в библиотеке!");
        }

    }
}
