package com.example.micafeteria.View

class DetailActivity : AppCompatActivity(), DetailContrato.View {
    private lateinit var presenter: DetailPresenter
    private lateinit var etCantidad: EditText
    private lateinit var tvTotal: TextView
    private lateinit var tvError: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val id = intent.getIntExtra("CAFE_ID", 0)
        presenter = DetailPresenter(this)
        presenter.cargarCafe(id)

        etCantidad = findViewById(R.id.etCantidad)
        tvTotal = findViewById(R.id.tvTotal)
        tvError = findViewById(R.id.tvError)

        etCantidad.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                presenter.calcularTotal(cantidad)
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    override fun mostrarDetalles(cafe: VariedadCafe) {
        findViewById<TextView>(R.id.tvNombre).text = cafe.nombre
        findViewById<TextView>(R.id.tvDescripcion).text = cafe.descripcion
        findViewById<TextView>(R.id.tvPrecio).text = "Precio: $${cafe.precio}"
        findViewById<TextView>(R.id.tvStock).text = "Stock: ${cafe.stock}"
    }

    override fun mostrarTotal(total: String) {
        tvTotal.text = "Total: $total"
    }

    override fun mostrarError(mensaje: String) {
        tvError.text = mensaje
        tvError.visibility = android.view.View.VISIBLE
    }

    override fun ocultarError() {
        tvError.visibility = android.view.View.GONE
    }
}