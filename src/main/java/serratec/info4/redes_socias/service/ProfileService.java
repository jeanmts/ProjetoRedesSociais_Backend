package serratec.info4.redes_socias.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import serratec.info4.redes_socias.entity.Profile;
import serratec.info4.redes_socias.exception.ProfileNotFoundExcpetion;
import serratec.info4.redes_socias.repository.ProfileRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProfileService {

    @Autowired
    private ProfileRepository profileRepository;

    public ResponseEntity<List<Profile>> getAllProfiles() {
        List<Profile> profileList = profileRepository.findAll();
        return ResponseEntity.ok().body(profileList);
    }

    public ResponseEntity<Profile> getProfile(Long id){

        Optional<Profile> profileOptional = profileRepository.findById(id);

        if (!profileOptional.isPresent()) {
            throw new ProfileNotFoundExcpetion("Perfil não encontrado!");
        }
        return ResponseEntity.ok().body(profileOptional.get());
    }

    public ResponseEntity<Profile> registerProfile(Profile profile) {

        if(profile.getNome() == null) {
            throw new RuntimeException("O nome deve ser informado");
        }
         profileRepository.save(profile);
        return ResponseEntity.ok().body(profile);

    }

    public ResponseEntity<Profile> updateProfile(Profile profile, Long id){
        Optional<Profile> optionalProfile = profileRepository.findById(id);

        if (!optionalProfile.isPresent()){
            throw new ProfileNotFoundExcpetion("O perfil informado não existe!");
        }

        Profile profile1 = optionalProfile.get();

        profile1.setNome(profile.getNome());

        return ResponseEntity.ok().body(profile1);
    }

    public ResponseEntity<Void> deleteProfile(Long id) {
        Optional<Profile> optionalProfile = profileRepository.findById(id);

        if (!optionalProfile.isPresent()){
            throw new ProfileNotFoundExcpetion("O perfil informado não existe!");
        }

        profileRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
