fun main(){
    var numeros = arrayOf(1,2,4,3)
    println(numeros.max())

    var maiorValor = numeros[0]
    for (numero in numeros){
        if (numero > maiorValor){
            maiorValor = numero
        }
    }
    println(maiorValor)
}

