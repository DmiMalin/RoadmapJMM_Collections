package errors

fun main() {
//    val list = mutableListOf<Int>()
//    repeat(1_000_000_000) {
//        list.add(it)
//    }
    functionA()
}

fun functionA() {
    functionB()
}

fun functionB() {
    functionA()
}