package serratec.info4.redes_socias.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "cliente_marca")
public class CustomerBrands {

    @EmbeddedId
    private CustomerBrandsPK id = new CustomerBrandsPK();

    @Column(name = "data_criacao")
    private LocalDate dataCriacao;

    public CustomerBrands() {
    }

    public CustomerBrands(Customer customer,Brands brands, LocalDate dataCriacao) {
        this.id.setCustomer(customer);
        this.id.setBrands(brands);
        this.dataCriacao = dataCriacao;
    }

    public CustomerBrandsPK getId() {
        return id;
    }

    public void setId(CustomerBrandsPK id) {
        this.id = id;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
