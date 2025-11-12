package com.example.mycitymane4a.uiPlaces

import androidx.lifecycle.ViewModel

data class Place(
    val name: String,
    val description: String
)

class MyCityViewModel : ViewModel() {

    val parks = listOf(
        Place("Parque Central", "Un lugar ideal para caminar y disfrutar de la naturaleza."),
        Place("Parque Los Álamos", "Perfecto para picnic y actividades al aire libre."),
        Place("EcoParque", "Área ecológica con senderos y miradores.")
    )

    val restaurants = listOf(
        Place("La Casa del Sabor", "Comida tradicional mexicana con un toque moderno."),
        Place("El Buen Paladar", "Restaurante gourmet con platillos internacionales."),
        Place("Tacos El Primo", "Los mejores tacos de la ciudad, abiertos hasta tarde.")
    )
    fun getPlaceByName(name: String): Place? {
        return (parks + restaurants).find { it.name == name }
    }

}
