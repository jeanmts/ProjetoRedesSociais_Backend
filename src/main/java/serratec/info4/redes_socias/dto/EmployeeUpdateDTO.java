package serratec.info4.redes_socias.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import serratec.info4.redes_socias.entity.Brands;
import serratec.info4.redes_socias.entity.Employee;

import java.util.Set;

public class EmployeeUpdateDTO {

    @NotBlank(message = "O nome deve ser informado!")
    @Size(min = 3, message = "O nome deve conter pelo menos 3 caracteres")
    private String nome;

    @NotBlank(message = "O sobrenome deve ser informado!")
    @Size(min = 3, message = "O sobrenome deve conter pelo menos 3 caracteres")
    private String sobrenome;

    private UsersUpdateDTO users;

    @JsonIgnore
    @OneToMany(mappedBy = "customer", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private Set<Brands> marcas;

    public EmployeeUpdateDTO(Employee employee) {
        super();
    }

    public EmployeeUpdateDTO() {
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

    public UsersUpdateDTO getUsers() {
        return users;
    }

    public void setUsers(UsersUpdateDTO users) {
        this.users = users;
    }

    public Set<Brands> getMarcas() {
        return marcas;
    }

    public void setMarcas(Set<Brands> marcas) {
        this.marcas = marcas;
    }
}
