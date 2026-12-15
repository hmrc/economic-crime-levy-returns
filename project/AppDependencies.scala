import sbt._

object AppDependencies {

  private val hmrcBootstrapVersion = "10.10.0"
  private val hmrcMongoVersion     = "2.15.0"
  private val openHtmlToPdfVersion = "1.0.10"


  val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% "bootstrap-backend-play-30"    % hmrcBootstrapVersion,
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-play-30"           % hmrcMongoVersion,
    "com.openhtmltopdf"  % "openhtmltopdf-pdfbox"         % openHtmlToPdfVersion,
    "org.apache.pdfbox"  % "pdfbox"                       % "2.0.33",
    "org.typelevel"     %% "cats-core"                    % "2.13.0",
    "io.github.arturopala"   %% "play-json-schema-validator" % "1.1.0",
    "org.json"          %  "json"                         % "20250517",
    "uk.gov.hmrc"       %% "internal-auth-client-play-30" % "4.4.0",
    "io.circe"          %% "circe-parser"                 % "0.14.14",
    "com.beachape"      %% "enumeratum-play-json"         % "1.9.0",
    "uk.gov.hmrc"       %% "play-conditional-form-mapping-play-30" % "3.5.0",
    "ch.qos.logback"     % "logback-classic"                       % "1.5.27",
    "org.apache.commons" % "commons-lang3"                         % "3.18.0"
  )

  val test: Seq[ModuleID]    = Seq(
    "uk.gov.hmrc"          %% "bootstrap-test-play-30"     % hmrcBootstrapVersion,
    "uk.gov.hmrc.mongo"    %% "hmrc-mongo-test-play-30"    % hmrcMongoVersion,
    "org.mockito"          %% "mockito-scala"              % "2.2.1",
    "org.scalatestplus"    %% "scalacheck-1-17"            % "3.2.18.0",
    "io.github.arturopala" %% "play-json-schema-validator" % "1.1.0",
    "io.github.wolfendale" %% "scalacheck-gen-regexp"      % "1.1.0"
  ).map(_ % "test, it")

  def apply(): Seq[ModuleID] = compile ++ test

}