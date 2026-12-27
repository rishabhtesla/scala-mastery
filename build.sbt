ThisBuild / scalaVersion := "3.3.6"
ThisBuild / organization := "com.rishabh.scalamastery"
ThisBuild / version := "1.0.0-SNAPSHOT"

lazy val root = (project in file("."))
  .settings(
    name := "scala-mastery",
    libraryDependencies += "org.scalameta" %% "munit" % "1.0.2" % Test,
    Test / fork := true
  )
