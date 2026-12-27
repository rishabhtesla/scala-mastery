package com.rishabh.scalamastery

import scala.util.Try

final case class ServiceConfiguration(host: String, port: Int)

/** Separates expected validation failure from exception-throwing boundaries. */
object ConfigurationParser:
  def parse(host: String, portText: String): Either[String, ServiceConfiguration] =
    for
      validHost <- if host == null || host.isBlank then Left("host must not be blank") else Right(host)
      port <- portText.toIntOption.toRight("port must be a whole number")
      _ <- if port >= 1 && port <= 65535 then Right(()) else Left("port must be between 1 and 65535")
    yield ServiceConfiguration(validHost, port)

  def parseThrownInt(value: String): Try[Int] = Try(value.toInt)
