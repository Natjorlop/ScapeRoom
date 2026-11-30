package com.example.scaperoom

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = var lateinit
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


    val scapes = listOf(
        ScapeRoom(
            id = 1,
            nom = "La caixa forta",
            enunciat = "Escriu els quatre primers nombres parells positius en ordre creixent.",
            pista = "Comença pel 2 i suma 2.",
            codiSecret = "2468",
            dificultat = "Fàcil",
            puntuacioMaxima = 100,
            estat = "Pendent",
            pistaUsada = false,
            puntsObtinguts = 0
        ),
        ScapeRoom(
            id = 2,
            nom = "El rellotge aturat",
            enunciat = "Un rellotge marca les 10.45 h. Retrocedeix dues hores i trenta minuts. Format HHMM.",
            pista = "Resta primer les hores i després els minuts.",
            codiSecret = "0815",
            dificultat = "Fàcil",
            puntuacioMaxima = 100,
            estat = "Pendent",
            pistaUsada = false,
            puntsObtinguts = 0
        ),
        ScapeRoom(
            id = 3,
            nom = "El missatge ocult",
            enunciat = "Substitueix cada lletra de CAFÈ per la seva posició a l'alfabet, ignorant els accents.",
            pista = "A = 1, B = 2, C = 3...",
            codiSecret = "3165",
            dificultat = "Mitjà",
            puntuacioMaxima = 200,
            estat = "Pendent",
            pistaUsada = false,
            puntsObtinguts = 0
        ),
        ScapeRoom(
            id = 4,
            nom = "El laboratori secret",
            enunciat = "Completa 1, 1, 2, 3, 5 amb quatre nombres més. Escriu l'últim dígit de cadascun.",
            pista = "Cada nombre és la suma dels dos anteriors.",
            codiSecret = "8314",
            dificultat = "Difícil",
            puntuacioMaxima = 300,
            estat = "Pendent",
            pistaUsada = false,
            puntsObtinguts = 0
        ),
        ScapeRoom(
            id = 5,
            nom = "La porta blindada",
            enunciat = "El primer dígit és 3; el segon, el doble; el tercer, la suma dels dos primers; el quart, el tercer menys el primer.",
            pista = "Calcula els dígits d'esquerra a dreta.",
            codiSecret = "3696",
            dificultat = "Mitjà",
            puntuacioMaxima = 200,
            estat = "Pendent",
            pistaUsada = false,
            puntsObtinguts = 0
        ),
        ScapeRoom(
            id = 6,
            nom = "El mirall misteriós",
            enunciat = "Escriu els dígits de 7294 en ordre invers.",
            pista = "Comença per l'últim dígit.",
            codiSecret = "4927",
            dificultat = "Fàcil",
            puntuacioMaxima = 100,
            estat = "Pendent",
            pistaUsada = false,
            puntsObtinguts = 0
        ),
        ScapeRoom(
            id = 7,
            nom = "La cambra subterrània",
            enunciat = "Calcula el quadrat de 37.",
            pista = "Multiplica 37 per si mateix.",
            codiSecret = "1369",
            dificultat = "Mitjà",
            puntuacioMaxima = 200,
            estat = "Pendent",
            pistaUsada = false,
            puntsObtinguts = 0
        ),
        ScapeRoom(
            id = 8,
            nom = "El codi binari",
            enunciat = "Converteix 10110100101 del sistema binari al decimal.",
            pista = "Cada posició representa una potència de 2.",
            codiSecret = "1445",
            dificultat = "Difícil",
            puntuacioMaxima = 300,
            estat = "Pendent",
            pistaUsada = false,
            puntsObtinguts = 0
        ),
        ScapeRoom(
            id = 9,
            nom = "El calendari perdut",
            enunciat = "Escriu consecutivament els dies d'una setmana, els mesos d'un any i les estacions.",
            pista = "Un dígit, dos dígits i un dígit.",
            codiSecret = "7124",
            dificultat = "Mitjà",
            puntuacioMaxima = 200,
            estat = "Pendent",
            pistaUsada = false,
            puntsObtinguts = 0
        ),
        ScapeRoom(
            id = 10,
            nom = "L'última sortida",
            enunciat = "Calcula la suma dels nombres enters de l'1 al 50.",
            pista = "Multiplica 50 per 51 i divideix entre 2.",
            codiSecret = "1275",
            dificultat = "Difícil",
            puntuacioMaxima = 300,
            estat = "Pendent",
            pistaUsada = false,
            puntsObtinguts = 0
        )
    )

}
}