package collections

import scala.collection.immutable.ArraySeq

object CollectionTest {

  //Scala Collections (List, Vector, Set, Map, LazyList)
  def main(args: Array[String]): Unit = {
    testList()
    testVector()
    testSet()
    testSeq()
    testSumSeq()
    mutableMap()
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

  def testVector(): Unit = {
    case class Seat(id: Int)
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
    case class Coach(id: Int, seats: Vector[Seat])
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

    //1. HashSet is best when you need fast lookups, insertions, and deletions.
    // It provides average O(1) time complexity for these operations.
    val hashSet = scala.collection.immutable.HashSet(1, 2, 3, 4, 5)
    println(s"HashSet: $hashSet") // HashSet: HashSet(5, 1, 2, 3, 4)
    //2. TreeSet is best when you need to maintain a sorted order of elements.
    val treeSet = scala.collection.immutable.TreeSet(5, 3, 1, 4, 2)
    println(s"TreeSet: $treeSet") // TreeSet: TreeSet(1, 2, 3, 4, 5)
    //3. LinkedHashSet is best when you need to maintain the insertion order of elements.
    val linkedHashSet = scala.collection.mutable.LinkedHashSet(5, 3, 1, 4, 2)
    println(s"LinkedHashSet: $linkedHashSet") // LinkedHashSet: LinkedHashSet(5, 3, 1, 4, 2)
    //4. BitSet is best when you need to represent a set of non-negative integers efficiently.
    val bitSet = scala.collection.immutable.BitSet(1, 2, 3, 4, 5)
    println(s"BitSet: $bitSet") // BitSet: BitSet(1, 2, 3, 4, 5)

  }

  def testSeq(): Unit = {
    // Seq is a trait that represents an ordered collection of elements.
    // It can be implemented by various concrete classes like List, Vector, etc.
    val seq: Seq[Int] = Seq(1, 2, 3, 4, 5)
    println(seq) // Seq(1, 2, 3, 4, 5)
    val newSeq = seq :+ 6
    println(newSeq) // Seq(1, 2, 3, 4, 5, 6)
    val removedSeq = newSeq.filter(_ != 3)
    println(removedSeq) // Seq(1, 2, 4, 5, 6)
    val contains = removedSeq.contains(2)
    println(s"Seq contains 2: $contains") // Seq contains 2: true

    // Seq is best when you need an ordered collection and don't care about the underlying implementation.
    // For example, if you want to maintain order but don't need fast random access, Seq is a good choice.

    //Create example of Seq with different implementations
    val listSeq: Seq[Int] = List(1, 2, 3)
    val vectorSeq: Seq[Int] = Vector(1, 2, 3)
    println(s"List Seq: $listSeq") // List Seq: List(1, 2, 3)
    println(s"Vector Seq: $vectorSeq") // Vector Seq: Vector(1, 2, 3)

    // Create a method that takes a Seq[Int] , Pass both List and Vector to it and print the sum of elements
    def sumSeq(seq: Seq[Int]): Int = seq.sum

    println(s"Sum of List Seq: ${sumSeq(listSeq)}") // Sum of List Seq: 6
    println(s"Sum of Vector Seq: ${sumSeq(vectorSeq)}") // Sum of Vector Seq: 6
  }

  // Create example of LazyList
  def testLazyList(): Unit = {
    // LazyList is a lazy collection that computes its elements on demand.
    val lazyList: LazyList[Int] = LazyList.from(1) // Infinite LazyList starting from 1
    println(lazyList.take(5).toList) // List(1, 2, 3, 4, 5)

    // LazyList is best when you want to work with potentially infinite sequences or when you want to delay computation until needed.
    val squares: LazyList[Int] = LazyList.from(1).map(x => x * x)
    println(squares.take(5).toList) // List(1, 4, 9, 16, 25)
  }

  // tailrecursion example with List
  // Tail recursion is a technique where the recursive call is the last operation in the function.
  // This allows the compiler to optimize the recursion and avoid stack overflow errors for large inputs.
  // Create one stack safe tail recursive function that takes a List[Int] and returns the sum of all elements in the list
  // instead of using list.sum which is not stack safe for large lists because it uses foldLeft which is not tail recursive,
  // we will implement our own tail recursive function

  import scala.annotation.tailrec

  def sumList(list: List[Int]): Int = {
    @tailrec
    def sumHelper(list: List[Int], acc: Int): Int = list match {
      case Nil => acc
      case head :: tail => sumHelper(tail, acc + head)
    }

    sumHelper(list, 0)
  }


  // Seq is a trait that represents an ordered collection of elements. It can be implemented by various concrete classes like List, Vector, etc.
  def sumSeq(seq: Seq[Int]): Int = {
    @tailrec
    def sumHelper(seq:Seq[Int], acc: Int) : Int = {
      seq match {
        case Nil => acc
        case head +: tail => sumHelper(tail, acc + head)
      }
    }
    sumHelper(seq, 0)
  }

  def testSumSeq(): Unit = {
    val listSeq: Seq[Int] = List(1, 2, 3)
    val vectorSeq: Seq[Int] = Vector(1, 2, 3)
    println(s"Sum of List Seq: ${sumSeq(listSeq)}") // Sum of List Seq: 6
    println(s"Sum of Vector Seq: ${sumSeq(vectorSeq)}") // Sum of Vector Seq: 6
  }

  def sumSeqElements(seq: Seq[Int]): Int = {
    @tailrec
    def sumHelper(seq:Seq[Int], acc: Int): Int = {
      seq match {
        case Nil => acc
        case head :: tail => sumHelper(tail, acc + head)

      }

    }

    sumHelper(seq,0)

  }


  def mutableMap(): Unit = {
    import scala.collection.mutable.Map

    val counts =
      Map[String,Int]()

    counts("Scala") = 1
    println(counts) // Map(Scala -> 1)

    counts("Scala") += 1
    println(counts) // Map(Scala -> 2)

    /**
     * Map
     * │
     * ├── HashMap
     * ├── TreeMap
     * ├── LinkedHashMap
     * ├── ListMap
     * └── SortedMap
     * └── TrieMap
     */
    // 1. HashMap is best when you need fast lookups, insertions, and deletions.
    // It provides average O(1) time complexity for these operations.
    val hashMap = scala.collection.mutable.HashMap(1 -> "one", 2 -> "two", 3 -> "three")
    println(s"HashMap: $hashMap") // HashMap: HashMap(1 -> one, 2 -> two, 3 -> three)
    // 2. TreeMap is best when you need to maintain a sorted order of elements.
    val treeMap = scala.collection.mutable.TreeMap(3 -> "three", 1 -> "one", 2 -> "two")
    println(s"TreeMap: $treeMap") // TreeMap: TreeMap(1 -> one, 2 -> two, 3 -> three)
    // 3. LinkedHashMap is best when you need to maintain the insertion order of elements.
    val linkedHashMap = scala.collection.mutable.LinkedHashMap(3 -> "three", 1 -> "one", 2 -> "two")
    println(s"LinkedHashMap: $linkedHashMap") // LinkedHashMap: LinkedHashMap(3 -> three, 1 -> one, 2 -> two)
    // 4. ListMap is best when you have a small number of elements and want to maintain the insertion order.
    var listMap = scala.collection.immutable.ListMap(3 -> "three", 1 -> "one", 2 -> "two")
    println(s"ListMap: $listMap") // ListMap: ListMap(3 -> three, 1 -> one, 2 -> two)
    // 5. SortedMap is best when you need to maintain a sorted order of elements.
    val sortedMap = scala.collection.immutable.SortedMap(3 -> "three", 1 -> "one", 2 -> "two")
    println(s"SortedMap: $sortedMap") // SortedMap: SortedMap(1 -> one, 2 -> two, 3 -> three)
    // 6. TrieMap is best when you need a concurrent map that allows for efficient concurrent reads and writes.
    val trieMap = scala.collection.concurrent.TrieMap(3 -> "three", 1 -> "one", 2 -> "two")
    println(s"TrieMap: $trieMap") // TrieMap: TrieMap(3 -> three, 1 -> one, 2 -> two)
  }
}
