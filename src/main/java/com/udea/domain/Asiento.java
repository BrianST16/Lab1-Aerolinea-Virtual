package com.udea.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;

/**
 * A Asiento.
 */
@Entity
@Table(name = "asiento")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Asiento implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "clase", nullable = false)
    private String clase;

    @NotNull
    @Column(name = "disponibilidad", nullable = false)
    private Boolean disponibilidad;

    @NotNull
    @Column(name = "numero", nullable = false)
    private String numero;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Asiento id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClase() {
        return this.clase;
    }

    public Asiento clase(String clase) {
        this.setClase(clase);
        return this;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public Boolean getDisponibilidad() {
        return this.disponibilidad;
    }

    public Asiento disponibilidad(Boolean disponibilidad) {
        this.setDisponibilidad(disponibilidad);
        return this;
    }

    public void setDisponibilidad(Boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public String getNumero() {
        return this.numero;
    }

    public Asiento numero(String numero) {
        this.setNumero(numero);
        return this;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Asiento)) {
            return false;
        }
        return getId() != null && getId().equals(((Asiento) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Asiento{" +
            "id=" + getId() +
            ", clase='" + getClase() + "'" +
            ", disponibilidad='" + getDisponibilidad() + "'" +
            ", numero='" + getNumero() + "'" +
            "}";
    }
}
