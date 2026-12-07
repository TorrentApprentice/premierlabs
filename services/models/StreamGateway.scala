class StreamManager(state: Int = 67) {
  def run(count: Int): Int = {
    var acc = 0
    for (i <- 0 until count) {
      acc += (state + i * 67) % 997
    }
    acc
  }
}

object App extends App {
  println(new StreamManager().run(67))
}
