package serratec.info4.redes_socias.dto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import serratec.info4.redes_socias.entity.UsersProfile;

import java.util.Set;

public class UserProfileRequestDTO {

    @OneToMany(mappedBy = "id.users", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UsersProfile> profiles;

    public UserProfileRequestDTO() {
    }
    public UserProfileRequestDTO(Set<UsersProfile> profiles) {
        this.profiles = profiles;
    }

    public Set<UsersProfile> getProfiles() {
        return profiles;
    }

    public void setProfiles(Set<UsersProfile> profiles) {
        this.profiles = profiles;
    }
}
