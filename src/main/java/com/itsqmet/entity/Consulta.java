package com.itsqmet.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Consulta {

    //ENTIDAD PROPIETARIA
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //MASCOTA
    @ManyToOne
    @JoinColumn(name = "mascota_id")
    private Mascota mascota;

    //USUARIO
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    private LocalDate fecha;

    private String diagnostico;

    //getters y setters

    public Consulta() {
    }

    public Long getId() {
        return id;
    }

   public void setId(Long id) {
        this.id = id;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }
}
