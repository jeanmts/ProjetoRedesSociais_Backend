package serratec.info4.redes_socias.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import serratec.info4.redes_socias.exception.EnumValidationException;

public enum StatusMark {

    ATIVA,
    ARQUIVADA;

    @JsonCreator
    public static StatusMark verifica(String value) throws EnumValidationException {

        for (StatusMark statusMark : values()) {
            if(value.equals(statusMark.name())) {
                return statusMark;
            }
        }

        throw new EnumValidationException("Status inválido. Status válidos: ATIVA, ARQUiVADA");
    }
}
