ThisBuild / scalaVersion := "3.3.6"
ThisBuild / organization := "com.rishabh.scalamastery"
ThisBuild / version := "1.0.0-SNAPSHOT"

lazy val root = (project in file("."))
  .settings(
    name := "scala-mastery",
    libraryDependencies += "org.scalameta" %% "munit" % "1.0.2" % Test,
    // Chapter examples live beside their textbook pages. Adding those code
    // directories to the build makes every visible example compiler-checked.
    Compile / unmanagedSourceDirectories ++= {
      val chapterRoot = baseDirectory.value / "chapters"
      Option(chapterRoot.listFiles()).toSeq.flatten
        .filter(_.isDirectory)
        .map(_ / "code")
        .filter(_.isDirectory)
    },
    Test / fork := true
  )
