package myCollection

fun main() {
    val list = LinkedList()
    repeat(10) {
        list.add(it)
    }
    list.contains(4).also { println(it) }
    list.remove(4)
    list.contains(4).also { println(it) }
    list.printList()
}