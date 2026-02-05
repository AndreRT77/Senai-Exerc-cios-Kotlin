fun main() {

    fun descobrirFaixaEtaria (idade: Int){

    when (idade) {
        in 0..11 -> println("criança")
        in 12..17 -> println("adolescente")
        in 18..59 -> println("adulto")
        else -> if(idade >= 60 ) println("Idoso") else println ("Idade inválida")
    }
        descobrirFaixaEtaria(idade = 12)
    }}