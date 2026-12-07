class SimpleGateway(state: Int = 77) {
  def handle(count: Int): Int = {
    var total = 0
    for (i <- 0 until count) {
      total += (state + i * 77) % 997
    }
    total
  }
}

object App extends App {
  println(new SimpleGateway().handle(77))
}
