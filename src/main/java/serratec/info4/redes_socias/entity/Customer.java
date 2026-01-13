package serratec.info4.redes_socias.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.*;

@Entity
@Table(name = "cliente")
public class Customer   {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome deve ser informado!")
    @Size(min = 3, message = "O nome deve conter pelo menos 3 caracteres")
    private String nome;

    @NotBlank(message = "O sobrenome deve ser informado!")
    @Size(min = 3, message = "O sobrenome deve conter pelo menos 3 caracteres")
    private String sobrenome;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_usuario")
    private Users users;

    @JsonIgnore
    @OneToMany(mappedBy = "customer", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private Set<Brands> marcas;

    public Customer() {
    }

    public Customer(Long id, String nome, String sobrenome, Users users, Set<Brands> marcas) {
        this.id = id;
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.users = users;
        this.marcas = marcas;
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

    public Users getUsers() {
        return users;
    }

    public void setUsers(Users users) {
        this.users = users;
    }

    public Set<Brands> getMarcas() {
        return marcas;
    }

    public void setMarcas(Set<Brands> marcas) {
        this.marcas = marcas;
    }
}
