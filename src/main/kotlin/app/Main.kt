package app

import atributos.*
import raca.*
import classe.*

fun main() {
    // Exemplo: Criando um personagem Guerreiro Humano com atributos no estilo Heróico
    val distribuicao = DistribuicaoHeroica()      // estratégia de distribuição (heróica)
    val racaEscolhida = Humano()                  // raça Humano
    val classeEscolhida = Guerreiro(nivel = 1)    // classe Guerreiro no nível 1

    val personagem = Personagem(
        nome = "Aragorn",
        raca = racaEscolhida,
        classe = classeEscolhida,
        distribuicao = distribuicao
    )

    // Exibe os status finais do personagem
    personagem.exibirStatus()
}