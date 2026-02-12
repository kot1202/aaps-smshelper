package t.apps.aapssmshelper.domain

data class RemoteDevice(
    val name: String = "testName",
    val code: String = "testCode",
) {

    companion object {

        fun create(name: String, code: String): RemoteDevice {
            return RemoteDevice(name, code)
        }
    }
}