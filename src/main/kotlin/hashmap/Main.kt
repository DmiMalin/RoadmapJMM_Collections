package hashmap

fun main() {
    val firstPerson = Person("Vitaly", 20)
    val secondPerson = Person("Vitaly", 20)
    val thirdPerson = Person("Polina", 23)
    val map = hashMapOf<Person, String>()
    map.put(firstPerson, "Cook")
    map.put(secondPerson, "Tester")
    map.put(thirdPerson, "Accountant")
    println(map[firstPerson])
    println(map[secondPerson])
    println(map.keys)
    println(map.values)
}