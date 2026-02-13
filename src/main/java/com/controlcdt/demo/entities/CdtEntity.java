package com.controlcdt.demo.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "cdts")
public class CdtEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false, updatable = false, name = "num_operacion")
    private String numeroOperacion;
    @Setter
    @Column(nullable = false, name = "entidad_emisora")
    private String entidadEmisora;
    @Setter
    @Column(nullable = false)
    private String titular;
    @Setter
    @Column(nullable = false, name = "id_titular")
    private String identificacionTitular;
    @Setter
    @Column(nullable = false, name = "valor_nominal")
    private BigDecimal valorNominal;
    @Setter
    @Column(nullable = false, name = "tasa_interes")
    private BigDecimal tasaInteres;
    @Setter
    @Column(nullable = false, name = "plazo_dias")
    private Integer plazoDias;
    @Setter
    @Column(nullable = false, name = "fecha_emision")
    private LocalDate fechaEmision;
    @Setter
    @Column(nullable = false, name = "fecha_venc")
    private LocalDate fechaVencimiento;
    @Setter
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoCdt estado;
    @Column(nullable = false, updatable = false, name = "fecha_carga")
    private LocalDateTime fechaCarga;
    @Setter
    @Column(nullable = false, name = "nombre_archivo")
    private String nombreArchivo;
    @Column(unique = true, nullable = false, length = 64, updatable = false, name = "hash")
    private String hashDocumento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private UsuarioEntity usuario;

    private CdtEntity(
            String numeroOperacion,
            String entidadEmisora,
            String titular,
            String identificacionTitular,
            BigDecimal valorNominal,
            BigDecimal tasaInteres,
            Integer plazoDias,
            LocalDate fechaEmision,
            LocalDate fechaVencimiento,
            EstadoCdt estado,
            String nombreArchivo,
            String hashDocumento) {
        this.numeroOperacion = numeroOperacion;
        this.entidadEmisora = entidadEmisora;
        this.titular = titular;
        this.identificacionTitular = identificacionTitular;
        this.valorNominal = valorNominal;
        this.tasaInteres = tasaInteres;
        this.plazoDias = plazoDias;
        this.fechaEmision = fechaEmision;
        this.fechaVencimiento = fechaVencimiento;
        this.estado = estado;
        this.nombreArchivo = nombreArchivo;
        this.hashDocumento = hashDocumento;
    }

    public static CdtEntity crear (
            String numeroOperacion,
            String entidadEmisora,
            String titular,
            String identificacionTitular,
            BigDecimal valorNominal,
            BigDecimal tasaInteres,
            Integer plazoDias,
            LocalDate fechaEmision,
            LocalDate fechaVencimiento,
            String nombreArchivo,
            String hashDocumento
    ) {
       return new CdtEntity(
               numeroOperacion,
               entidadEmisora,
               titular,
               identificacionTitular,
               valorNominal,
               tasaInteres,
               plazoDias,
               fechaEmision,
               fechaVencimiento,
               EstadoCdt.ACTIVO,
               nombreArchivo,
               hashDocumento);
    }

    @PrePersist
    public void onCreated () {
        this.fechaCarga = LocalDateTime.now();
    }

    public void asignarUsuario ( UsuarioEntity usuarioEntity ) {

        if(usuarioEntity == null) {
            throw new IllegalArgumentException("Usuario no puede ser null!");
        }
        if ( this.usuario != null) {
            throw new IllegalArgumentException("El cdt ya tiene un usuario definido");
        }
        this.usuario = usuarioEntity;
    }
}
