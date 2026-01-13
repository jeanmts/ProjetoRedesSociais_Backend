package serratec.info4.redes_socias.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class CustomerBrandsPK implements Serializable {

    private static final long serialVersionUID = 1L;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "id_marca")
    private Brands brands;

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Brands getBrands() {
        return brands;
    }

    public void setBrands(Brands brands) {
        this.brands = brands;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CustomerBrandsPK that)) return false;
        return Objects.equals(customer, that.customer) && Objects.equals(brands, that.brands);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customer, brands);
    }
}
