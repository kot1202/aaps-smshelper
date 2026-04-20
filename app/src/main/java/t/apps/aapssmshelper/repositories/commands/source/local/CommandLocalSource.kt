package t.apps.aapssmshelper.repositories.commands.source.local

import t.apps.aapssmshelper.domain.Command
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CommandLocalSource @Inject constructor() {
    val commands: List<Command> = List(30)
    {
        mockCommand(it)
    }

    private fun mockCommand(index: Int): Command {
        return Command(
            name = "命令 $index",
            description = "Description Description  Description Description Description Description Description Description Description Description Description Description Description Description Description Description Description Description Description Description Description Description Description Description Description Description Description Description Description Description"
        )
    }
}