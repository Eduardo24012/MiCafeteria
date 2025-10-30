package com.example.micafeteria.Presentador.Contrato

interface MainContrato {
    interface View {
        fun mostrarVariedades(variedades: List<String>)
        fun navegarADetalle(idCafe: Int)
    }

    interface Presenter {
        fun cargarVariedades()
        fun onVerDetallesClicked(indiceSeleccionado: Int)
    }
}