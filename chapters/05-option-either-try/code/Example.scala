package com.rishabh.scalamastery.chapters

import com.rishabh.scalamastery.ConfigurationParser

/** Chapter 05: absence, typed failure, and captured exceptions. */
object OptionEitherTryExample:
  def main(args: Array[String]): Unit =
    // Option means absence is normal and carries no detailed error.
    val selectedTemplate: Option[String] = None
    println(s"template=${selectedTemplate.getOrElse("default")}")

    // Either keeps an explicit domain error on Left or a valid value on Right.
    println(ConfigurationParser.parse("localhost", "8080"))
    println(ConfigurationParser.parse("", "8080"))

    // Try is useful at exception-throwing APIs. Translate it to a stable domain
    // error before exposing the result beyond the infrastructure boundary.
    println(ConfigurationParser.parseThrownInt("not-a-number"))
