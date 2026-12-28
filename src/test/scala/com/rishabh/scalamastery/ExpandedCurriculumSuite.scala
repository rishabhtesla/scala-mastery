package com.rishabh.scalamastery

import com.rishabh.scalamastery.chapters.*

class ExpandedCurriculumSuite extends munit.FunSuite:
  test("tail recursion and by-name evaluation have explicit behavior"):
    assertEquals(ControlFlowAndEvaluationExample.sumTo(100000), 5000050000L)
    var calls = 0
    def next(): Int =
      calls += 1
      calls
    assertEquals(ControlFlowAndEvaluationExample.byValue(next()), 2)
    assertEquals(calls, 1)
    calls = 0
    assertEquals(ControlFlowAndEvaluationExample.byName(next()), 3)
    assertEquals(calls, 2)

  test("functional collections and bounded lazy traversal stay predictable"):
    val finite = FiniteSet(Set(1, 2)) + 3
    assert(finite.contains(3))
    assertEquals(LazyList.from(1).map(_ * 2).take(4).toList, List(2, 4, 6, 8))
    assertEquals(FunctionalCollectionsExample.parsePort("8080"), Some(8080))
    assertEquals(FunctionalCollectionsExample.parsePort("70000"), None)

  test("path-dependent store lookup, variance, F-bounds and functor map compose"):
    val store = new StringStore
    assertEquals(AdvancedTypesExample.lookup(store)("A"), Some(1))
    assert(RankValue(1).isBefore(RankValue(2)))
    assertEquals(OptionFunctor.map(Some(1))(_ + 1), Some(2))

  test("atomic increments and bounded producer-consumer handoff preserve results"):
    assertEquals(JvmConcurrencyExample.atomicIncrements(4, 1000), 4000)
    assertEquals(JvmConcurrencyExample.producerConsumerHandoff(), 42)
    assertEquals(JvmConcurrencyExample.completePromise(), 42)

  test("JSON encoder type class composes for user values and escapes strings"):
    assertEquals(JsonEncoder.encode("a\n\"b"), "\"a\\n\\\"b\"")
    assertEquals(JsonTypeClassExample.sample, "{\"name\":\"Ada\",\"age\":37}")
