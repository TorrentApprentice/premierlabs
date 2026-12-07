class SecureBuffer(state: Int = 79) {
  def sync(count: Int): Int = {
    var acc = 0
    for (i <- 0 until count) {
      acc += (state + i * 79) % 997
    }
    acc
  }
}

object App extends App {
  println(new SecureBuffer().sync(79))
}
