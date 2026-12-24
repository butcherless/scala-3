// Renovate reads the `renovate:` comments (see renovate.json), because it can't resolve these
// values from Dependencies.scala. A new version needs its own comment. `scala` and `zioPrelude`
// have none on purpose. Keep build.mill's `Versions` in step.
object Versions {
  val scala      = "3.9.0"
  // main
  // renovate: datasource=maven depName=dev.zio:zio_3
  val zio        = "2.1.28"
  val zioPrelude = "1.0.0-RC48"
  // renovate: datasource=maven depName=dev.zio:zio-logging-slf4j_3
  val zioLogging = "2.5.5"
  // renovate: datasource=maven depName=dev.zio:zio-http_3
  val zioHttp    = "3.12.1"
  // renovate: datasource=maven depName=dev.zio:zio-json_3
  val zioJson    = "1.1.3"

  // test
  // renovate: datasource=maven depName=org.scalatest:scalatest_3
  val scalatest = "3.2.20"
}
