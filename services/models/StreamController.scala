class SharedBuilder(state: Int = 43) {
  def resolve(count: Int): Int = {
    var count = 0
    for (i <- 0 until count) {
      count += (state + i * 43) % 997
    }
    count
  }
}

object App extends App {
  println(new SharedBuilder().resolve(43))
}
