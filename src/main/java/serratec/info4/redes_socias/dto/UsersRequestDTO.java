package serratec.info4.redes_socias.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import serratec.info4.redes_socias.entity.Users;
import serratec.info4.redes_socias.entity.UsersProfile;

import java.util.Set;

public class UsersRequestDTO {

    @Email
    @NotBlank(message = "Um email deve ser informado!")
    private String email;

    @NotBlank(message = "O campo contato é obrigatório!")
    private String contato;

    @OneToMany(mappedBy = "id.users", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UsersProfile> profiles;

    public UsersRequestDTO() {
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

    public Set<UsersProfile> getProfiles() {
        return profiles;
    }

    public void setProfiles(Set<UsersProfile> profiles) {
        this.profiles = profiles;
    }
}
