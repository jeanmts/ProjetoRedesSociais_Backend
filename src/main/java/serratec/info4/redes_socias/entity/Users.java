package serratec.info4.redes_socias.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serializable;
import java.util.*;
import java.util.stream.Collectors;


@Entity
@Table(name = "usuarios")
@JsonIgnoreProperties({"senha", "confirmaSenha", "password"})
public class Users implements UserDetails, Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Email
    @NotBlank(message = "Um email deve ser informado!")
    private String email;

    @NotBlank(message = "O campo contato é obrigatório!")
    private String contato;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @NotBlank(message = "Uma senha deve ser informada!")
    private String senha;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Transient
    private String confirmaSenha;

    @JsonIgnore
    @OneToMany(mappedBy = "id.users", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UsersProfile> profiles;

    public Users() {
    }

    public Users(Long id, String email, String contato, String senha, String confirmaSenha, Set<UsersProfile> profiles) {
        this.id = id;
        this.email = email;
        this.contato = contato;
        this.senha = senha;
        this.confirmaSenha = confirmaSenha;
        this.profiles = profiles;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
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

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Users users)) return false;
        return Objects.equals(id, users.id) && Objects.equals(email, users.email) && Objects.equals(senha, users.senha) && Objects.equals(confirmaSenha, users.confirmaSenha) && Objects.equals(profiles, users.profiles);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email, senha, confirmaSenha, profiles);
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return profiles.stream()
                .map(x -> new SimpleGrantedAuthority("ROLE_" + x.getId().getProfile().getNome())) // <--- ADICIONE "ROLE_" AQUI
                .collect(Collectors.toList());
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public String getPassword() {
        return senha;
    }


}
