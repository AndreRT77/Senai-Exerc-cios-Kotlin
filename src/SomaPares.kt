fun main(){
    val numeros = arrayOf(1,2,4,3, 8)
    val pares = numeros.filter{it % 2 == 0}
    println(pares.sum())
}