package serratec.info4.redes_socias.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import serratec.info4.redes_socias.exception.EnumValidationException;

public enum StatusCampaing {

    EM_ANDAMENTO,
    FINALIZADA,
    CANCELADA;


    @JsonCreator
    public static StatusCampaing verifica(String value) throws EnumValidationException {

        for (StatusCampaing statusCampaing : values()) {
            if(value.equals(statusCampaing.name())) {
                return statusCampaing;
            }
        }

        throw new EnumValidationException("Status inválido. Status válidos: EM_ANDAMENTO, FINALIZADA, CANCELADA");
    }
}
