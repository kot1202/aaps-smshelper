package diy.apps.smshelper.compose.commands

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import diy.apps.smshelper.R
import diy.apps.smshelper.domain.Command
import diy.apps.smshelper.domain.Heading
import diy.apps.smshelper.domain.commands
import diy.apps.smshelper.ui.theme.AppTheme

@Composable
fun CommandsScreen(
    onCommand: (Command) -> Unit,
    onBack: () -> Unit,
    onClickAuthIcon: (String) -> Unit,
) {

    CommandsContent(
        items = commands,
        onItemClick = onCommand,
        onBack = onBack,
        onClickAuthIcon = onClickAuthIcon
    )
}

// ======================================= 命令列表 =======================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CommandsContent(
    items: List<*>,
    onItemClick: (Command) -> Unit,
    onBack: () -> Unit,
    onClickAuthIcon: (String) -> Unit,
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = "命令列表") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "退出命令列表"
                        )
                    }
                },
            )
        }
    ) { innerPadding ->
        CommandList(
            modifier = Modifier.padding(innerPadding),
            items = items,
            onItemClick = onItemClick,
            onClickAuthIcon = onClickAuthIcon
        )
    }
}

@Composable
@Preview
private fun PreviewCommandsContent() {
    AppTheme() {
        CommandsContent(
            items = mockItems(),
            onItemClick = {},
            onBack = {},
            onClickAuthIcon = {}
        )
    }
}


// ======================================= 命令列表 =======================================
@Composable
private fun CommandList(
    modifier: Modifier = Modifier,
    items: List<*>,
    onItemClick: (Command) -> Unit,
    onClickAuthIcon: (String) -> Unit,
) {
    LazyColumn(modifier = modifier) {
        items(items) { item ->
            when (item) {
                is Heading -> {
                    CommandHeading(
                        heading = item
                    )
                }

                is Command -> {
                    CommandItem(
                        command = item,
                        onClick = onItemClick,
                        onClickAuthIcon = onClickAuthIcon
                    )
                    HorizontalDivider(
                        thickness = 1.dp,
                    )
                }
            }
        }
    }
}

@Composable
@Preview(
    showBackground = true
)
private fun PreviewCommandList() {
    AppTheme() {
        CommandList(
            items = mockItems(),
            onItemClick = {},
            onClickAuthIcon = {}
        )
    }
}


// ======================================= 命令条目 =======================================

@Composable
private fun CommandItem(
    modifier: Modifier = Modifier,
    command: Command,
    onClick: (Command) -> Unit,
    onClickAuthIcon: (String) -> Unit,
) {
    Box {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .clickable(enabled = true, onClick = {
                    onClick(command)
                })
                .padding(16.dp)
        ) {
            Text(
                text = command.name,
                fontSize = 16.sp,
            )
            Spacer(modifier = Modifier.padding(top = 8.dp))
            Text(
                text = command.description,
                fontSize = 14.sp,
                maxLines = 4,
                overflow = TextOverflow.Ellipsis
            )
        }
        IconButton(
            modifier = Modifier
                .padding(12.dp)
                .size(32.dp)
                .align(Alignment.TopEnd),
            onClick = {
                if (command.isAuth) {
                    onClickAuthIcon("这条命令需要两次认证。")
                } else {
                    onClickAuthIcon("这条命令不需要认证。")
                }
            }
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_auth),
                contentDescription = "需要认证的命令",
                tint = if (command.isAuth) {
                    Color.Green
                } else {
                    Color.LightGray
                }
            )
        }
    }
}

@Composable
@Preview(
    showBackground = true
)
private fun PreviewCommandItem() {
    AppTheme() {
        CommandItem(
            command = mockCommand(),
            onClick = {},
            onClickAuthIcon = {}
        )
    }
}

// ============================== 标题 =================================
@Composable
private fun CommandHeading(
    modifier: Modifier = Modifier,
    heading: Heading,
) {
    Text(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(heading.backgroundColor))
            .padding(16.dp),
        text = heading.name,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
@Preview
private fun PreviewCommandHeading() {
    AppTheme() {
        CommandHeading(heading = mockHeading())
    }
}

private fun mockHeading(): Heading {
    return Heading(name = "标题")
}

private fun mockCommand(): Command {
    return Command(
        name = "徙宅忘妻",
        description = "徙宅忘妻”就是搬家(徙宅)时而跋遗忘了妻子，没有让她一块儿迁居，这个人真是糊涂透顶了。鲁国君鲁衰公不相信世界上真有这么糊涂的人。有一次他问孔子：“徙宅忘妻，您说真有这样的人吗?”孔子说：“怎么没有，不算稀奇，还有连自身都遗忘的人呢!”鲁哀公更加惊奇了，怎么会有这种事儿呢?孔子说：“这种事儿也不算稀奇。譬如夏梁、商纣等暴君，荒淫无度，穷奢极欲，不理国事，不顾民生。结果，国家亡了，暴君们的命也完了。他们不但忘记了国家，遗忘了人民，连自身都完全忘记了!”有一次，唐太宗时的谏议大夫魏征(邯郸馆陶县人)，与唐太宗议论前朝兴衰时，也曾说：“昔鲁哀公谓孔子曰：“人有好忘者，徙宅而忘其妻。”孔子曰：“又有甚者，桀、纣乃忘其身。”唐太宗听后颇有感触地说：“是啊，我和诸位应当合力互助，别忘了国家和自身，免得也被人讥笑啊!”",
        isAuth = true
    )
}

private fun mockItems(): List<*> {
    return listOf(
        mockHeading(),
        mockCommand(),
        mockCommand(),
        mockCommand(),
        mockHeading(),
        mockCommand(),
        mockCommand(),
        mockCommand(),
    )
}
