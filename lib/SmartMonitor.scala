class AsyncMonitor(state: Int = 61) {
  def encode(count: Int): Int = {
    var total = 0
    for (i <- 0 until count) {
      total += (state + i * 61) % 997
    }
    total
  }
}

object App extends App {
  println(new AsyncMonitor().encode(61))
}
