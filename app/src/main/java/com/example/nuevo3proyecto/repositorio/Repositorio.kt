package com.example.nuevo3proyecto.repositorio

import com.example.nuevo3proyecto.model.DeltaruneCharacter

object Repositorio {
    var listaPersonajes : List<DeltaruneCharacter> = listOf(
        DeltaruneCharacter(
            "Kris",
            "Es el protagonista principal del juego Deltarune, es nuestra marioneta y podremos controlarlo a lo largo del juego para tomar decisiones por él (aunque en algunas ocasiones, decidirá por su cuenta), la profecia dice que es una jaula con un alma humana ",
            "Alto (Por alguna razón se contiene)",
            16,
            "No binario, mayormente visto como varón",
            "https://static.wikia.nocookie.net/ficcion-sin-limites/images/a/ad/KrisLuz.png/revision/latest?cb=20250601202911&path-prefix=es",
            "Toby fox",
            "Lightner"
        ),
        DeltaruneCharacter(
            "Susie",
            "Una de las mejores amigas de Kris que la acompaña en sus aventuras, empezó como una bully pero a lo largo de la historia acabó hablandandose y madurando, en la profecia ella es \"la chica\", sus decisiones importan",
            "Medio",
            17,
            "Femenino",
            "https://static.wikia.nocookie.net/ficcion-sin-limites/images/5/5c/Susie.png/revision/latest/scale-to-width-down/284?cb=20211001014347&path-prefix=es",
            "Toby fox",
            "lightner"
        ),
        DeltaruneCharacter(
            "Ralsei",
            "Un ser de la \"oscuridad\" con una forma muy familiar, es el tercer integrante de la profecia, el principe de las sombras, es muy cercano al duo y usa muy poco su libre albedrio, está muy preocupado por lo que le va a pasar a susie o kris al final de la profecia (Él lo sabe todo, pero nos lo oculta para no preocuparnos)",
            "Mas de lo que nos podamos imaginar (Por alguna razón, se contiene)",
            Double.NaN.toInt(),
            "Masculino",
            "https://static.wikia.nocookie.net/pm-universe/images/4/40/HatlessBaby.png/revision/latest?cb=20211006221101",
            "Toby fox",
            "¿Darkner?"
        )
    )

}