package com.rsp.basics

fun main() {
    //if-else
    //when

    var name = "Alex"
    name = "Chloe"
    val result = if(name.length == 4){
        println("name is 4")
        name.length
    }else {
        println("name is not 4")
        name.length
    }

    println("result : $result")

    // 1 -> GOLD, 2 -> SILVER, 3 -> BRONZE

    var position = 1
    position = 4
    /*val medal = if(position == 1) "GOLD"
    else if(position == 2) "SILVER"
    else if(position == 3) "BRONZE"
    else "NO MEDAL"*/

    val medal = when (position) {
        1 -> "GOLD"
        2 -> "SILVER"
        3 -> "BRONZE"
        else -> "NO MEDAL"
    }

    println(medal)
}