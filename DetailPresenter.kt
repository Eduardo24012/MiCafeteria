package com.example.micafeteria.Presentador

class DetailPresenter(private val view: DetalContrato.View): DetailContrato.presenter {
    private val repo = CafeRepository()
    private var cafeActual: com.example.cafeteria.model.VariedadCafe? = null

    override fun cargarCafe(id: Int) {
        cafeActual = repo.obtenerCafePorId(id)
        cafeActual?.let { view.mostrarDetalles(it) }
    }

    override fun calcularTotal(cantidad: Int) {
        cafeActual?.let {
            if (cantidad > it.stock) {
                view.mostrarError("Stock insuficiente. Máximo: ${it.stock}")
                view.mostrarTotal("$0.00")
            } else {
                view.ocultarError()
                val total = cantidad * it.precio
                view.mostrarTotal(String.format("$%.2f", total))
            }
        }
    }

}