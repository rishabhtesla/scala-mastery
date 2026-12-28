package com.rishabh.scalamastery.chapters

import java.util.concurrent.ArrayBlockingQueue
import java.util.concurrent.atomic.AtomicInteger
import scala.concurrent.{Await, ExecutionContext, Future, Promise}
import scala.concurrent.duration.DurationInt

object JvmConcurrencyExample:
  def atomicIncrements(workers: Int, incrementsPerWorker: Int): Int =
    val counter = new AtomicInteger(0)
    val threads = (1 to workers).map: _ =>
      new Thread(() => (1 to incrementsPerWorker).foreach(_ => counter.incrementAndGet()))
    threads.foreach(_.start())
    threads.foreach(_.join())
    counter.get()

  def producerConsumerHandoff(): Int =
    val queue = new ArrayBlockingQueue[Int](1)
    val producer = new Thread(() => queue.put(42))
    producer.start()
    val value = queue.take()
    producer.join()
    value

  def completePromise(): Int =
    given ExecutionContext = ExecutionContext.global
    val promise = Promise[Int]()
    val result = promise.future.map(_ + 1)
    promise.success(41)
    Await.result(result, 1.second) // Demo boundary only; do not block a production request.

  def main(args: Array[String]): Unit =
    println(s"atomic=${atomicIncrements(4, 1000)} queue=${producerConsumerHandoff()} promise=${completePromise()}")
