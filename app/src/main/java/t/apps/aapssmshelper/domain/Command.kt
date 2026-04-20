package t.apps.aapssmshelper.domain

import java.util.UUID

data class Command(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val description: String,
)