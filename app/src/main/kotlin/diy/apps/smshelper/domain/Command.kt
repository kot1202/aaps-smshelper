package diy.apps.smshelper.domain

/**
 * @param name 命令名称
 * @param description 命令描述
 * */
class Command(
    val name: String,
    val description: String,
    val isAuth: Boolean,
)

val commands = listOf(
    Heading("CGM数据"),
    Command("血糖状态", "发送给命令后，远程设备将通过短信将当前的血糖状态返回到该设备。", false),
    Command("校准血糖", "发送给命令后，远程设备将通过短信将当前的血压状态返回到该设备。", true),
    Heading("胰岛素泵"),
    Command(
        "胰岛素泵状态",
        "发送给命令后，远程设备将通过短信将当前的胰岛素泵状态返回到该设备。",
        false
    ),
    Command(
        "操作胰岛素泵",
        "发送给命令后，远程设备将通过短信将当前的胰岛素泵状态返回到该设备。",
        true
    ),
    // 基础率
    Heading("基础率"),
    Heading("闭环"),
    Heading("注射胰岛素"),
    Heading("配置文件"),
    Heading("临时目标"),
    Heading("其他"),
)