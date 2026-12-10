package functional.modular

/** Checks the functional line counter on empty and nonempty input. */
class TestLineCountFunctional extends munit.FunSuite:

  /** Refers to the existing immutable SUT instance. */
  val sut = LineCountFunctionalModular

  test("functional line counter produces no output for an empty iterator"):
    // exercise SUT
    val result: Iterator[(Int, String)] = sut.run(Iterator.empty)
    // check effect on output observer
    assert(result.isEmpty)

  test("functional line counter produces the expected output for a nonempty iterator"):
    // input data for this test case
    val data = Seq("hello", "world", "what", "up")
    // exercise SUT
    val result: Iterator[(Int, String)] = sut.run(data.iterator)
    // check effect on output observer
    assert(result.toSeq == (1 to data.length).zip(data))

  test("functional line counter consumes input and emits output incrementally"):
    // input data for this test case
    val input = Iterator("hello", "world", "what", "up")
    // exercise SUT
    val trace = Tracing.runWithTracing(sut.run)(input)
    // check correctness of resulting interactions
    import Tracing.TraceEvent.{InputEvent as i, OutputEvent as o}
    assert(
      trace == Seq(
        i("hello"),
        o((1, "hello")),
        i("world"),
        o((2, "world")),
        i("what"),
        o((3, "what")),
        i("up"),
        o((4, "up"))
      )
    )

end TestLineCountFunctional
