package SE.DescuentosSE.entity

import jakarta.persistence.*

@Entity
@Table(name = "descuentos")
data class Descuento(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_descuento")
    val id: Long? = null,

    @Column(name = "nombre_descuento", nullable = false, length = 100)
    var nombre: String,

    @Column(name = "condicion", length = 255)
    var condicion: String? = null,

    @Column(name = "codigo", nullable = false, length = 100, unique = true)
    var codigo: String,

    @Column(name = "porcentaje", nullable = false)
    var descuento: Double
)
