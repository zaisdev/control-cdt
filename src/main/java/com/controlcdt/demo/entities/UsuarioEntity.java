package com.controlcdt.demo.entities;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "usuarios")
public class UsuarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(nullable = false)
    private String nombre;
    @Setter
    @Column(unique = true, nullable = false)
    private String identificacion;
    @Setter
    @Column(nullable = false)
    private String email;

    @Column(name = "clave_hash", nullable = false)
    private String claveHash;

    @OneToMany(mappedBy = "usuario", fetch = FetchType.LAZY, orphanRemoval = true)
    private List<CdtEntity> cdts = new ArrayList<>();

    public UsuarioEntity(String nombre, String identificacion, String email) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.email = email;
    }

    public void agregarCdt (CdtEntity cdtEntity) {
        cdtEntity.asignarUsuario(this);
        cdts.add(cdtEntity);
    }

    public void guardarClaveHash (String claveHash) {
        this.claveHash = claveHash;
    }
}
