package sbtdocker

import sbt.Logger

import sys.process.{Process, ProcessLogger}

object DockerTag {

  def apply(id: ImageId, name: ImageName, dockerPath: String, log: Logger): Unit = {
    val processLogger = ProcessLogger(
      { line =>
        log.info(line)
      },
      { line =>
        log.info(line)
      }
    )

    log.info(s"Tagging image $id with name: $name")

    val command = dockerPath :: "tag" :: id.id :: name.toString :: Nil

    val exitCode = Process(command).!(processLogger)
    validateExitCode(imageName, exitCode)
  }

  private[sbtdocker] def validateExitCode(imageName: ImageName, exitCode: Int): Unit = {
    if (exitCode != 0) {
      throw new DockerTagException(s"Failed to tag Docker image $imageName. Exit code $exitCode")
    }
  }
}

class DockerTagException(message: String) extends RuntimeException(message)
