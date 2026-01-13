package serratec.info4.redes_socias.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "usuario_perfil")
public class UsersProfile {

    @EmbeddedId
    private UsersProfilePK id = new UsersProfilePK();

    @Column(name = "data_criacao")
    private LocalDate dataCriacao;

    public UsersProfile() {
    }

    public UsersProfile(Profile profile,Users users, LocalDate dataCriacao) {
        this.id.setProfile(profile);
        this.id.setUsers(users);
        this.dataCriacao = dataCriacao;
    }

    public UsersProfilePK getId() {
        return id;
    }

    public void setId(UsersProfilePK id) {
        this.id = id;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
