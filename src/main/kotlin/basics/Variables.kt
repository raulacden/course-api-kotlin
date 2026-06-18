package com.rsp.basics

import com.rsp.functions.courseName
import com.rsp.functions.topLevelFunction

fun main() {
    val name = "Dilip"
    println(name)

    //name = "Dilip1"

    var age = 34
    println(age)
    age = 35
    println(age)

    val salary = 3000L
    println(salary)
    // Type inference es la accion en la que el lenguaje entiende en función del valor de la variable el tipo que es.

    val course = "Kotlin Spring"
    // String interpolation
    println("course: $course and the course length is ${course.length}")

    val multiLine = "ABC \n DEF"
    println(multiLine)

    val multiLine1 = """
        ABC
        DEF
    """.trimIndent()
    println(multiLine1)
    val num = topLevelFunction()
    println("Random Number is : $num")
    println("courseName is : $courseName")

}