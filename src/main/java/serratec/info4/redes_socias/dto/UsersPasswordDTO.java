package serratec.info4.redes_socias.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import serratec.info4.redes_socias.entity.Users;

public class UsersPasswordDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Uma senha deve ser informada!")
    private String senha;

    @NotBlank(message = "Uma senha deve ser informada!")
    private String confirmaSenha;

    public UsersPasswordDTO() {
    }

    public UsersPasswordDTO(Users users) {
        this.id = users.getId();
        this.senha = users.getSenha();
        this.confirmaSenha = confirmaSenha;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getConfirmaSenha() {
        return confirmaSenha;
    }

    public void setConfirmaSenha(String confirmaSenha) {
        this.confirmaSenha = confirmaSenha;
    }
}
