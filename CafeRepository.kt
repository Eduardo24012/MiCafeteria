package com.example.micafeteria.Modelo

class CafeRepository {
    fun obtenerVariedadesDeCafe(): List<VariedadCafe>{
        return listOf(
            VariedadCafe(1,"Espresso Americano","Clasico cafe americano, suave y aromatico.",2.50,100),
            VariedadCafe(2,"Latte Macchiato","Leche manchada con un toque de espresso",3.50,80),
            VariedadCafe(3,"Mocha","Deliciosa mezcla de espreso, chocolate y leche vaporizada.",4.00,60),
            VariedadCafe(4,"Cappuccino","Expresso, leche vaporizada y abundante espuma.",3.25,75),
            VariedadCafe(5,"Cold Brew","Infusion de cafe en frio durante 12 horas, inteso y bajo en acidez",4.50,50),
            VariedadCafe(6,"Caramel Frappe","Bebida helada de cafe, leche, hielo y sirope de caramelo.",5.00,40),
            VariedadCafe(7,"Geisha de Panama","Variedad exotica de alta puntuacion, notas florales y afrutadas.",8.80,15),
            VariedadCafe(8,"Bourbon Rojo","Cafe de origen unico, cuerpo medio y notas a frutos rojos.",5.50,30),
            VariedadCafe(9,"Kopi Luwak","El cafe mas exotico de indonesia, procesado por civetas.",15.00,10),
            VariedadCafe(10,"Restreto","Un espresso corto y mucho mas concentrado, sabor intenso.",2.25,90)
        )
    }
    fun obtenerCafePoId(id: Int): VariedadCafe?{
        return obtenerVariedadesDeCafe().find{it.id==id}
    }
}