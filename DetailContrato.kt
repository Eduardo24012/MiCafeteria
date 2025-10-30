package com.example.micafeteria.Presentador.Contrato

interface DetailContrato {
    interface View {
        fun mostrarDetalles(cafe: VariedadCafe)
        fun mostrarTotal(total: String)
        fun mostrarError(mensaje: String)
        fun ocultarError()
    }

    interface Presenter {
        fun cargarCafe(id: Int)
        fun calcularTotal(cantidad: Int)
    }

}