package serratec.info4.redes_socias.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import serratec.info4.redes_socias.entity.Users;
import serratec.info4.redes_socias.entity.UsersProfile;

import java.time.LocalDate;

public class UsersResponseDTO {

    private Long id;
    private String email;
    private String contato;
    private String role;

    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate dataCriacao;

    public UsersResponseDTO() {
    }

    public UsersResponseDTO(Users users) {
        this.id = users.getId();
        this.email = users.getEmail();
        this.contato = users.getContato();

        if (users.getProfiles() != null && !users.getProfiles().isEmpty()) {

            UsersProfile vinculo = users.getProfiles().iterator().next();

            String nomePerfil = vinculo.getId().getProfile().getNome();
            this.role = nomePerfil.replace("ROLE_", "");

            this.dataCriacao = vinculo.getDataCriacao();

        } else {
            this.role = "SEM PERFIL";
            this.dataCriacao = null;
        }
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

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}