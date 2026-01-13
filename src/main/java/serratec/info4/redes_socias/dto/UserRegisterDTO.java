package serratec.info4.redes_socias.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import serratec.info4.redes_socias.entity.UsersProfile;

import java.util.Set;

public class UserRegisterDTO {


    @Email
    @NotBlank(message = "Um email deve ser informado!")
    private String email;

    @NotBlank(message = "O campo contato é obrigatório!")
    private String contato;

    @NotBlank(message = "Uma senha deve ser informada!")
    private String senha;

    @Transient
    private String confirmaSenha;

    @JsonIgnore
    @OneToMany(mappedBy = "id.users", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UsersProfile> profiles;


    public UserRegisterDTO() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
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

    public Set<UsersProfile> getProfiles() {
        return profiles;
    }

    public void setProfiles(Set<UsersProfile> profiles) {
        this.profiles = profiles;
    }
}
