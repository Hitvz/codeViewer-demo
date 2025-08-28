@file:Suppress("NewApi")

package space.xxhui.platform

actual val HomeFolder: File get() = java.io.File(System.getProperty("user.home")).toProjectFile()