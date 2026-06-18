package com.rsp.clases

data class Course(val id: Int,
                  val name: String,
                  val author: String
)

fun main(){

    val course = Course(1,"Reactive Programming in Moder Java using Project Reactor","Dilip")
    println(course)


    val course1 = Course(1,"Reactive Programming in Moder Java using Project Reactor","Dilip")


    println("Checking Object equality :  ${course1 === course}")

    val course3 = course1.copy(
        id=3,
        author="Alex"
    )

    println(course3)
}
