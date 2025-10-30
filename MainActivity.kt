package com.example.micafeteria.View

class MainActivity : AppCompatActivity(), MainContrato.View{
    private lateinit var presenter: MainPresenter
    private lateinit var spinner: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinner = findViewById(R.id.spinnerCafes)
        presenter = MainPresenter(this)
        presenter.cargarVariedades()

        findViewById<Button>(R.id.btnVerDetalles).setOnClickListener {
            presenter.onVerDetallesClicked(spinner.selectedItemPosition)
        }
    }

    override fun mostrarVariedades(variedades: List<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, variedades)
        spinner.adapter = adapter
    }

    override fun navegarADetalle(idCafe: Int) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("CAFE_ID", idCafe)
        startActivity(intent)
    }
}