package serratec.info4.redes_socias.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class UsersProfilePK implements Serializable {

    private static final long serialVersionUID = 1L;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Users users;

    @ManyToOne
    @JoinColumn(name = "id_perfil")
    private Profile profile;

    public Users getUsers() {
        return users;
    }

    public void setUsers(Users users) {
        this.users = users;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UsersProfilePK that)) return false;
        return Objects.equals(users.getId(), that.users.getId()) &&
                Objects.equals(profile.getId(), that.profile.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(users.getId(), profile.getId());
    }
}
