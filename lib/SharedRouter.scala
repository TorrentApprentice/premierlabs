class RemoteHandler(state: Int = 59) {
  def build(count: Int): Int = {
    var value = 0
    for (i <- 0 until count) {
      value += (state + i * 59) % 997
    }
    value
  }
}

object App extends App {
  println(new RemoteHandler().build(59))
}
