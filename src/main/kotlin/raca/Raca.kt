package raca

import atributos.Atributos

abstract class Raca(val nome: String, val movimento: Int, val infravisao: Int, val alinhamento: String) {
    // Mét abstrato que cada raça concreta implementará para modificar atributos
    abstract fun aplicarModificacao(atributos: Atributos)

    // Mét opcional para descrever a raça
    open fun descricao(): String {
        return "$nome (Movimento=$movimento m, Infravisão=$infravisao m, Alinhamento=$alinhamento)"
    }
}