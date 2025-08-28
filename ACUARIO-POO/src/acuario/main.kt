package acuario

fun construirAcuario() {
    // Acuario rectangular
    val miAcuario = Acuario(ancho = 25, largo = 25, alto = 40)
    miAcuario.imprimirTamano()

    println("-----")

    // Acuario cilíndrico (TanqueTorre)
    val miTorre = TanqueTorre(diametro = 25, alto = 45)
    miTorre.imprimirTamano()
}

fun main() {
    construirAcuario()
}
