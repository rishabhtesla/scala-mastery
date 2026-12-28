package com.rishabh.scalamastery

trait JsonEncoder[A]:
  def encode(value: A): String

object JsonEncoder:
  given JsonEncoder[String] with
    def encode(value: String): String =
      val escaped = value.flatMap:
        case '"' => "\\\""
        case '\\' => "\\\\"
        case '\n' => "\\n"
        case c => c.toString
      s"\"$escaped\""

  given JsonEncoder[Int] with
    def encode(value: Int): String = value.toString

  def encode[A](value: A)(using encoder: JsonEncoder[A]): String = encoder.encode(value)

object JsonTypeClassExample:
  final case class User(name: String, age: Int)

  given JsonEncoder[User] with
    def encode(user: User): String =
      s"{\"name\":${JsonEncoder.encode(user.name)},\"age\":${JsonEncoder.encode(user.age)}}"

  def sample: String = JsonEncoder.encode(User("Ada", 37))
