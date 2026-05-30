package hashmap

class Person(
    private val name: String,
    private val age: Int
) {

    override fun equals(other: Any?): Boolean {
        if (other !is Person) return false
        return (name == other.name && age == other.age)
    }

    override fun hashCode(): Int {
        return name.hashCode()
    }

    override fun toString(): String {
        return "Name: $name, age: $age"
    }
}