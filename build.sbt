ThisBuild / scalaVersion := "3.7.4"

lazy val root = (project in file("."))
  .settings(
    name := "advent-of-code-2026",
    version := "0.1.0-SNAPSHOT",
    Compile / run / mainClass := Some("aoc.Main"),
    libraryDependencies ++= Seq(
      "org.scalameta" %% "munit" % "1.1.1" % Test
    ),
    scalacOptions ++= Seq(
      "-deprecation",
      "-feature",
      "-unchecked"
    )
  )
