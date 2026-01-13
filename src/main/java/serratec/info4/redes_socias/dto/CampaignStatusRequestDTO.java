package serratec.info4.redes_socias.dto;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import serratec.info4.redes_socias.enums.StatusCampaing;

public class CampaignStatusRequestDTO {

    @Column(name = "status_campanha")
    @NotNull(message = "O status da campanha deve ser informado| (EM_ANDAMENTO, FINALIZADA, CANCELADA)")
    @Enumerated(EnumType.STRING)
    private StatusCampaing status;

    public StatusCampaing getStatus() {
        return status;
    }

    public void setStatus(StatusCampaing status) {
        this.status = status;
    }
}
