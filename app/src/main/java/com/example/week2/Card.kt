package com.example.week2

class Card(
    val rank: String,
    val suit: String,
    var flip: Boolean = true // default true
) {

    fun flip() {
        flip = !flip
    }

    fun printDetails() {
        if (flip) {
            println("Card: $rank of $suit")
        } else {
            println("----")
        }
    }
}