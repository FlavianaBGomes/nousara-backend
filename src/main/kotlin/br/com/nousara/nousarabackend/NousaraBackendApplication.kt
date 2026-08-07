package br.com.nousara.nousarabackend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class NousaraBackendApplication

fun main(args: Array<String>) {
    runApplication<NousaraBackendApplication>(*args)
}
