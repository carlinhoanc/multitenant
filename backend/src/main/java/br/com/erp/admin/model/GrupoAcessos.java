package br.com.erp.admin.model;

import jakarta.persistence.*;

@Entity
@Table(name = "grupo_acessos", schema = "admin")
public class GrupoAcessos {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "grupo_acessos_seq")
	@SequenceGenerator(name = "grupo_acessos_seq", sequenceName = "grupo_acessos_id_seq", allocationSize = 1)
	@Column(name = "id", updatable = false, nullable = false)
	private Long id;
	
	private String tipo;
	
	private Boolean status;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}
	
	public enum Values {

		ADMIN(1L),
		INTEGRADOR(2L),
		COLABORADOR(3L),
		USUARIOS(4L);

		Long grupoId;

        Values(Long grupoId) {
            this.grupoId = grupoId;
        }

        public long getGrupoId() {
            return grupoId;
        }
    }
	
}
