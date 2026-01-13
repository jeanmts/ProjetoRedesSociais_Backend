package serratec.info4.redes_socias.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CNPJ;
import serratec.info4.redes_socias.entity.Brands;
import serratec.info4.redes_socias.entity.Customer;
import serratec.info4.redes_socias.enums.StatusMark;

import java.time.LocalDate;

public class BrandsRequestDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 5, message = "O nome fantansia deve conter pelo menos 5 caracteres")
    @NotBlank(message = "O nome fantasia deve ser informado!")
    @Column(name = "nome_fantasia")
    private String nomeFantasia;

    @Size(min = 5, message = "A razão social deve conter pelo menos 5 caracteres")
    @NotBlank(message = "A razão social deve ser informada!")
    @Column(name = "razao_social")
    private String razaoSocial;

    @Size(min = 10,message = "O numero de contato deve conter pelo menos 10 caracteres e no maximo 11")
    @NotBlank(message = "Um numero de contato deve ser informada!")
    @Column(name = "telefone_contato")
    private String contato;

    @CNPJ(message = "CNPJ invalido")
    @NotBlank(message = "O CNPJ deve ser informado!")
    @Column(name = "cnpj", unique = true)
    private String cnpj;

    @Size(min = 5, message = "O segmento deve conter pelo menos 5 caracteres")
    @NotBlank(message = "O segmento deve ser informado!")
    private String segmento;

    @Column(name = "status_marca")
    @NotNull(message = "O status da marca deve ser informado| (ATIVO, ARQUIVADA)")
    @Enumerated(EnumType.STRING)
    private StatusMark status;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Customer customer;

    public BrandsRequestDTO() {
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeFantasia() {
        return nomeFantasia;
    }

    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getSegmento() {
        return segmento;
    }

    public void setSegmento(String segmento) {
        this.segmento = segmento;
    }

    public StatusMark getStatus() {
        return status;
    }

    public void setStatus(StatusMark status) {
        this.status = status;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}
