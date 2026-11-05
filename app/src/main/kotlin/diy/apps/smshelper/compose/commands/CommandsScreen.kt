package diy.apps.smshelper.compose.commands

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import diy.apps.smshelper.domain.Command
import diy.apps.smshelper.ui.theme.AppTheme

@Composable
fun CommandsScreen(
    viewModel: CommandsViewModel = hiltViewModel(),
    onCommand: (Command) -> Unit,
    onBack: () -> Unit,
) {

    CommandsContent(
        commands = listOf(),
        onItemClick = onCommand,
        onBack = onBack
    )
}

// ======================================= 命令列表 =======================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CommandsContent(
    commands: List<Command>,
    onItemClick: (Command) -> Unit,
    onBack: () -> Unit,
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = "远程命令") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "退出编辑"
                        )
                    }
                },
            )
        }
    ) { innerPadding ->
        LazyColumn(modifier = Modifier.padding(innerPadding)) {
            items(commands) { command ->
                CommandItem(command = command, onClick = onItemClick)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview(
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=411dp,height=891dp,dpi=160"
)
private fun PreviewCommandsContent() {
    AppTheme() {
        CommandsContent(
            commands = List(4) { mockCommand(it.toString()) },
            onItemClick = {},
            onBack = {},
        )
    }
}

// ======================================= 命令条目 =======================================

@Composable
private fun CommandItem(
    modifier: Modifier = Modifier,
    command: Command,
    onClick: (Command) -> Unit = {},
) {
    Card(
        modifier = modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable(onClick = {
                onClick(command)
            })
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = Color.White)
                .padding(12.dp)
        ) {
            Text(
                text = command.name,
                fontSize = 18.sp
            )
            Spacer(modifier = Modifier.padding(top = 8.dp))
            Text(
                text = command.description,
                fontSize = 12.sp,
                maxLines = 4,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
@Preview
private fun PreviewCommandItem() {
    CommandItem(
        command = mockCommand()
    )
}

private fun mockCommand(number: String = ""): Command {
    return Command(
        name = "命令名称 $number",
        description = "命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述命令描述"
    )
}