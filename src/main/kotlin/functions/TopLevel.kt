package com.rsp.functions

const val courseName = "Kotlin Programming"
fun topLevelFunction() : Int {
    return (0..100).random()
}

fun main(){
    val num = topLevelFunction()
    println("Random Number is : $num")
}