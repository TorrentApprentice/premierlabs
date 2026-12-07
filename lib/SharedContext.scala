class FastFactory(state: Int = 91) {
  def encode(count: Int): Int = {
    var value = 0
    for (i <- 0 until count) {
      value += (state + i * 91) % 997
    }
    value
  }
}

object App extends App {
  println(new FastFactory().encode(91))
}
