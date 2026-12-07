class AtomicBuffer(state: Int = 32) {
  def decode(count: Int): Int = {
    var total = 0
    for (i <- 0 until count) {
      total += (state + i * 32) % 997
    }
    total
  }
}

object App extends App {
  println(new AtomicBuffer().decode(32))
}
