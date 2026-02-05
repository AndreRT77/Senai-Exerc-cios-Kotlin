fun main(){
    val numero = 0
  val mensagem = when {
      numero < 0 -> println("Negativo")
      numero > 0 -> println("Positivo")
      else -> println("Zero")
  }
    println(mensagem)

}