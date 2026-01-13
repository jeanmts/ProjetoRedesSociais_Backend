package serratec.info4.redes_socias.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "perfil")
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_perfil")
    private Long id;

    @Size(max = 40, message = "O nome do perfil deve ter no máximo 40 caracteres.")
    @Column(name = "nome", length = 40)
    private String nome;

    public Profile() {
        super();
    }
    public Profile(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }
    public Profile(String nome) {
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
