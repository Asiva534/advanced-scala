package collections

object CollectionTest {

  //Scala Collections (List, Vector, Set, Map, LazyList)
  def main(args: Array[String]): Unit = {
    testList()
    testVector()
    testSet()
  }

  def testList(): Unit = {
    val list = List(1, 2, 3, 4, 5)
    // 1. How its Immutable
    val newList = list :+ 6
    // list is unchanged, newList is a new list with 6 added
    println(list) // List(1, 2, 3, 4, 5)
    println(newList) // List(1, 2, 3, 4, 5, 6)

    // 2. How its Very fast prepend (::)
    val prependedList = 0 :: list
    println(prependedList) // List(0, 1, 2, 3, 4, 5)

    // 3. How its Slow random access (list(100000))
    val largeList = (1 to 100000).toList
    val start = System.nanoTime()
    val lastElement = largeList(99999) // Accessing the last element took O(n) time
    val end = System.nanoTime()
    println(s"Accessed lastElement: $lastElement in ${end - start} nanoseconds") // Accessed lastElement: 100000 in 6752300 nanoseconds

    val start2 = System.nanoTime()
    val hundredElement = largeList(99) // Accessing the 100th element
    val end2 = System.nanoTime()
    println(s"Accessed hundredElement: $hundredElement in ${end2 - start2} nanoseconds")

    // 4. How it Preserves insertion order
    val orderedList = List(3, 1, 4, 2)
    println(orderedList) // List(3, 1, 4, 2)

    // 5. Best when Mostly sequential processing
    val sum = list.sum
    println(s"Sum of list: $sum") // Sum of list: 15

    // 6. Best when Small to medium collections
    val smallList = List(1, 2, 3)
    println(smallList) // List(1, 2, 3)

    // 7. Best when Functional transformations
    val squaredList = list.map(x => x * x)
    println(squaredList) // List(1, 4, 9, 16, 25)


  }

  def testVector():Unit = {
    case class Seat(id:Int)
    // 1. Prepending and Appending
    val seats = Vector(Seat(1), Seat(2), Seat(3))
    println(s"Original Vector: $seats")

    // Prepend with +: (the colon is on the side of the collection)
    val prependedSeats = Seat(0) +: seats
    println(s"Prepended Vector: $prependedSeats")
    println(s"Type of prepended collection is: ${prependedSeats.getClass}")


    // Append with :+
    val appendedSeats = seats :+ Seat(4)
    println(s"Appended Vector: $appendedSeats")

    // Update an element at a specific index
    val updatedSeats = seats.updated(1, Seat(5)) // Update seat at index 1
    println(s"Updated Vector: $updatedSeats")

    // 2. Need instant lookup.
    val largeSeatVector = Vector.tabulate(72)(Seat)
    val seat = largeSeatVector(50) // Fast random access
    println(s"Accessed seat 50: $seat")

    // Create a vector of 100000 coaches, each with 72 seats
    case class Coach(id:Int, seats:Vector[Seat])
    val coaches = Vector.tabulate(100000)(id => Coach(id, Vector.tabulate(72)(Seat)))

    // Lookup a specific seat in a specific coach
    val coachId = 99999
    val seatId = 52
    val start = System.nanoTime()
    val specificSeat = coaches(coachId).seats(seatId)
    val end = System.nanoTime()
    println(s"Coach $coachId and Specific seat: $specificSeat")
    println(s"Time taken for random access in Vector: ${end - start} nanoseconds")
  }

  def testSet(): Unit = {
    // Distinct elements, no duplicates, unordered collection
    val set = Set(1, 2, 3, 4, 5)
    println(set) // Set(5, 1, 2, 3, 4) - Note: Order is not guaranteed
    val newSet = set + 6
    println(newSet) // Set(5, 1, 2, 3, 4, 6)
    val removedSet = newSet - 3
    println(removedSet) // Set(5, 1, 2, 4, 6)
    val contains = removedSet.contains(2)
    println(s"Set contains 2: $contains") // Set contains 2: true
    // what is that Never use List here.  Contains becomes  O(n)
    // why to use Set.  Contains becomes O(1)
    val largeList = (1 to 100000).toList
    val largeSet = (1 to 100000).toSet

    val elementToFind = 99999

    val startList = System.nanoTime()
    val foundInList = largeList.contains(elementToFind)
    val endList = System.nanoTime()
    println(s"List.contains for 100,000 elements took: ${endList - startList} nanoseconds")

    val startSet = System.nanoTime()
    val foundInSet = largeSet.contains(elementToFind)
    val endSet = System.nanoTime()
    println(s"Set.contains for 100,000 elements took: ${endSet - startSet} nanoseconds")

  }

}
