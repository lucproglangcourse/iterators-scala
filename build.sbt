name := "iterators-scala"

version := "0.4"

libraryDependencies += "org.scalameta" %% "munit" % "1.2.4" % Test

logBuffered := false

Test / parallelExecution := false

coverageExcludedPackages := """.*\.simple\..*;.*\.common.*;.*\.Main;benchmark\..*"""

enablePlugins(JavaAppPackaging)
enablePlugins(JmhPlugin)
