package serratec.info4.redes_socias.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import serratec.info4.redes_socias.entity.Brands;
import serratec.info4.redes_socias.entity.Customer;
import serratec.info4.redes_socias.entity.Users;

import java.util.Set;

public class CustomerRequestDTO {


    @NotBlank(message = "O nome deve ser informado!")
    @Size(min = 3, message = "O nome deve conter pelo menos 3 caracteres")
    private String nome;

    @NotBlank(message = "O sobrenome deve ser informado!")
    @Size(min = 3, message = "O sobrenome deve conter pelo menos 3 caracteres")
    private String sobrenome;

    private UserRegisterDTO users;

    @JsonIgnore
    @OneToMany(mappedBy = "customer", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private Set<Brands> marcas;

    public CustomerRequestDTO() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public UserRegisterDTO getUsers() {
        return users;
    }

    public void setUsers(UserRegisterDTO users) {
        this.users = users;
    }

    public Set<Brands> getMarcas() {
        return marcas;
    }

    public void setMarcas(Set<Brands> marcas) {
        this.marcas = marcas;
    }
}
