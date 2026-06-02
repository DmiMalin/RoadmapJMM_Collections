package myCollection

class LinkedList {

    private var head: Node? = null

    fun add(value: Int) {
        if (head == null) {
            head = Node(value, null)
        } else {
            var node = head
            while (node?.next != null) {
                node = node.next
            }
            node?.next = Node(value, null)
        }
    }

    fun remove(value: Int) {
        var previousNode = head
        var currentNode = head
        while (currentNode != null) {
            if (currentNode.value == value) {
                if (currentNode == head) {
                    head = currentNode.next
                    currentNode = null
                } else {
                    previousNode?.next = currentNode.next
                    currentNode = null
                }
            } else {
                previousNode = currentNode
                currentNode = currentNode.next
            }
        }
    }

    fun contains(value: Int): Boolean {
        var node = head
        while (node != null) {
            if (node.value == value) {
                return true
            } else {
                node = node.next
            }
        }
        return false
    }

    fun printList() {
        var node = head
        while (node != null) {
            println(node)
            node = node.next
        }
    }
}