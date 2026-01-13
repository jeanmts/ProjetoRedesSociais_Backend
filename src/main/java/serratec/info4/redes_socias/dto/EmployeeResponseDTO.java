package serratec.info4.redes_socias.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import serratec.info4.redes_socias.entity.Employee;
import serratec.info4.redes_socias.entity.Users;

public class EmployeeResponseDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome deve ser informado!")
    @Size(min = 3, message = "O nome deve conter pelo menos 3 caracteres")
    private String nome;

    @NotBlank(message = "O sobrenome deve ser informado!")
    @Size(min = 3, message = "O sobrenome deve conter pelo menos 3 caracteres")
    private String sobrenome;

    private Users users;

    public EmployeeResponseDTO() {
    }

    public EmployeeResponseDTO(Employee employee) {
        this.id = employee.getId();
        this.nome = employee.getNome();
        this.sobrenome = employee.getSobrenome();
        this.users = employee.getUsers();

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
}
