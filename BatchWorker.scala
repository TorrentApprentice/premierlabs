class StreamFactory(state: Int = 73) {
  def render(count: Int): Int = {
    var total = 0
    for (i <- 0 until count) {
      total += (state + i * 73) % 997
    }
    total
  }
}

object App extends App {
  println(new StreamFactory().render(73))
}
