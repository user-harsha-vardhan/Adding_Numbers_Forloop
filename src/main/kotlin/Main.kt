//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("How many numbers do you want to add:")
    val input = readln().toIntOrNull() ?: 0

    val listOfNumbers = mutableListOf<Int>()
    var sum = 0
    for (i in 1..input) {
        println("enter the number: $i")
        val numbersToAdd = readln().toIntOrNull() ?: 0
        sum += numbersToAdd
        listOfNumbers.add(numbersToAdd)
    }
    println("The numbers added are: $listOfNumbers")
    println("the sum of all the numbers are: $sum")

}