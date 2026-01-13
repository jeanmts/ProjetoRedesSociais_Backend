package serratec.info4.redes_socias.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import serratec.info4.redes_socias.entity.Brands;
import serratec.info4.redes_socias.entity.Customer;
import serratec.info4.redes_socias.entity.Users;

import java.util.Set;

public class CustomerResponseLoginDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome deve ser informado!")
    @Size(min = 3, message = "O nome deve conter pelo menos 3 caracteres")
    private String nome;

    @NotBlank(message = "O sobrenome deve ser informado!")
    @Size(min = 3, message = "O sobrenome deve conter pelo menos 3 caracteres")
    private String sobrenome;

    @OneToOne(mappedBy = "profiles")
    private UsersResponseDTO users;

    @JsonIgnore
    @OneToMany(mappedBy = "customer", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private Set<Brands> marcas;

    public CustomerResponseLoginDTO() {
    }

    public CustomerResponseLoginDTO(Customer customer , UsersResponseDTO usersResponseDTO) {
        this.id = customer.getId();
        this.nome = customer.getNome();
        this.sobrenome = customer.getSobrenome();
        this.users = usersResponseDTO;
        this.marcas = customer.getMarcas();
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public UsersResponseDTO getUsers() {
        return users;
    }

    public void setUsers(UsersResponseDTO users) {
        this.users = users;
    }

    public Set<Brands> getMarcas() {
        return marcas;
    }

    public void setMarcas(Set<Brands> marcas) {
        this.marcas = marcas;
    }
}
