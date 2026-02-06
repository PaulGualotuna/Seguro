package ec.edu.espe.gualotuna_examen3p_poliza.model;



import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Poliza {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String numeroPoliza;

    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Double primaMensual;
    private String estado; // ACTIVA/CANCELADA

    private Long clienteId; // Referencia a microservicio Cliente
    private Long planId;    // Referencia a microservicio PlanSeguro

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNumeroPoliza() { return numeroPoliza; }
    public void setNumeroPoliza(String numeroPoliza) { this.numeroPoliza = numeroPoliza; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
    public Double getPrimaMensual() { return primaMensual; }
    public void setPrimaMensual(Double primaMensual) { this.primaMensual = primaMensual; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    public Long getPlanId() { return planId; }
    public void setPlanId(Long planId) { this.planId = planId; }
}

