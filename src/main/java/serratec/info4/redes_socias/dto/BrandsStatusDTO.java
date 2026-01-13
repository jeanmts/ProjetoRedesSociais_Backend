package serratec.info4.redes_socias.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import serratec.info4.redes_socias.entity.Brands;
import serratec.info4.redes_socias.enums.StatusMark;

public class BrandsStatusDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "status_marca")
    @NotNull(message = "O status da marca deve ser informado| (ATIVO, ARQUIVADA)")
    @Enumerated(EnumType.STRING)
    private StatusMark status;

    public BrandsStatusDTO() {
    }

    public BrandsStatusDTO(Brands brands) {
        this.id = brands.getId();
        this.status = brands.getStatus();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public StatusMark getStatus() {
        return status;
    }

    public void setStatus(StatusMark status) {
        this.status = status;
    }
}
