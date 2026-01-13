package serratec.info4.redes_socias.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import serratec.info4.redes_socias.entity.Profile;
import serratec.info4.redes_socias.service.ProfileService;

import java.util.List;

@Tag(name = "Perfil", description = "Endpoints para gerenciamento de perfis!")
@RestController
@RequestMapping("/profile")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @GetMapping
    public ResponseEntity<List<Profile>> getAllProfiles() {
        return profileService.getAllProfiles();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Profile> getProfile(@PathVariable Long id) {
        return profileService.getProfile(id);
    }

    @PostMapping
    public ResponseEntity<Profile> registerProfile(@Valid @RequestBody Profile profile) {
        return profileService.registerProfile(profile);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Profile> updateProfile(@Valid @RequestBody Profile profile, @PathVariable Long id) {
        return profileService.updateProfile(profile, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfile(@PathVariable Long id) {
        return profileService.deleteProfile(id);
    }
 }
