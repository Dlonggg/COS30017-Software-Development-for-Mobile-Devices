package com.example.week2

fun main() {
    val card = Card("ACE", "HEARTS")

    card.printDetails()   // should print: Card: ACE of HEARTS
    card.flip()
    card.printDetails()   // should print: ----
}