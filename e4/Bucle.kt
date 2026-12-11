fun main() {
    val contador = Contador()
    var valor = 7
    var i = 0

    while (i < 6) {
        if (valor % 2 == 0) {
            valor = valor / 2
        } else {
            valor = valor * 3 + 1
        }
        contador.sumar(valor) // BREAKPOINT
        i++
    }

    println("Valor final: $valor")
    println("Total acumulado: ${contador.total}")
}
