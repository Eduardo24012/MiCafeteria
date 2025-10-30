package com.example.micafeteria.Presentador

class MainPresenter(private val view:MainContrato.View):MainContrato.Presneter {
    private val repo = CafeRepository()
    private var cafes = listOf<com.example.cafeteria.model.VariedadCafe>()

    override fun cargarVariedades() {
        cafes = repo.obtenerVariedadesDeCafe()
        view.mostrarVariedades(cafes.map { it.nombre })
    }

    override fun onVerDetallesClicked(indiceSeleccionado: Int) {
        val id = cafes[indiceSeleccionado].id
        view.navegarADetalle(id)
    }
}