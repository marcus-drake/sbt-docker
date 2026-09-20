package sbtdocker

import org.scalatest.freespec.AnyFreeSpec
import org.scalatest.matchers.should.Matchers

class DockerTagSpec extends AnyFreeSpec with Matchers {

  "DockerTag" - {
    "accepts a successful docker tag" in {
      DockerTag.validateExitCode(ImageName("example:latest"), 0)
    }

    "fails when docker tag exits non-zero" in {
      val error = the[DockerTagException] thrownBy {
        DockerTag.validateExitCode(ImageName("example:latest"), 17)
      }

      error.getMessage shouldEqual "Failed to tag Docker image example:latest. Exit code 17"
    }
  }
}
