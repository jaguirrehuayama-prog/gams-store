package com.example.gamsproyecto.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "pedidos")
@Data
@NoArgsConstructor
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @Column(name = "fecha_pedido")
    private LocalDateTime fechaPedido;

    @Column(name = "total")
    private Double total;

    @Column(name = "estado")
    private String estado;

    @Column(name = "direccion_envio")
    private String direccionEnvio;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetallePedido> detallesPedido;

public enum EstadoPedido {
    PENDIENTE,
    PROCESANDO, // O EN_PROCESO, si así lo tienes definido
    ENVIADO,
    ENTREGADO, // ¡Asegúrate de que esta constante exista exactamente así!
    CANCELADO
    // ... cualquier otro estado individual que manejes
}
}