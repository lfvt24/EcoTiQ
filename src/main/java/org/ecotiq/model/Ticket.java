package org.ecotiq.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "ticket",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_ticket_codigo_qr", columnNames = "codigo_qr")
        }
)
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "codigo_qr", nullable = false, unique = true, length = 80)
    private String codigoQr;

    @Column(name = "nombre_pasajero", length = 120)
    private String nombrePasajero;

    @Column(name = "operador", nullable = false, length = 120)
    private String operador;

    @Column(name = "ruta", nullable = false, length = 80)
    private String ruta;

    @Column(name = "precio", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_venta", nullable = false, length = 20)
    private TipoVentaTicket tipoVenta = TipoVentaTicket.VENTANILLA;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 20)
    private EstadoTicket estado = EstadoTicket.DISPONIBLE;

    @Column(name = "fecha_venta", nullable = false)
    private LocalDateTime fechaVenta;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getCodigoQr() { return codigoQr; }
    public void setCodigoQr(String codigoQr) { this.codigoQr = codigoQr; }
    public String getNombrePasajero() { return nombrePasajero; }
    public void setNombrePasajero(String nombrePasajero) { this.nombrePasajero = nombrePasajero; }
    public String getOperador() { return operador; }
    public void setOperador(String operador) { this.operador = operador; }
    public String getRuta() { return ruta; }
    public void setRuta(String ruta) { this.ruta = ruta; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public TipoVentaTicket getTipoVenta() { return tipoVenta; }
    public void setTipoVenta(TipoVentaTicket tipoVenta) { this.tipoVenta = tipoVenta; }
    public EstadoTicket getEstado() { return estado; }
    public void setEstado(EstadoTicket estado) { this.estado = estado; }
    public LocalDateTime getFechaVenta() { return fechaVenta; }
    public void setFechaVenta(LocalDateTime fechaVenta) { this.fechaVenta = fechaVenta; }
}
