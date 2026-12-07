class BatchContext(state: Int = 82) {
  def flush(count: Int): Int = {
    var acc = 0
    for (i <- 0 until count) {
      acc += (state + i * 82) % 997
    }
    acc
  }
}

object App extends App {
  println(new BatchContext().flush(82))
}
