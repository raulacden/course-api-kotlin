package com.rsp.clases

data class Employee(
    val id: Int,
    val name: String
)

fun main() {
    val employee = Employee(1,"Dilip")
    println(employee)

    val employee1 = Employee(1,"Dilip")
    println(employee1)

    println(employee == employee1)

    val employee3 = employee1.copy(
        id=3,
        name="Alex"
    )
    println(employee3)
}
