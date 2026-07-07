package com.isaaclabs.notee2estudylist.base

import android.content.Context
import android.content.Intent
import androidx.test.core.app.ApplicationProvider
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import com.isaaclabs.notee2estudylist.TestConstants
import com.isaaclabs.notee2estudylist.pages.MainPage
import org.junit.Before

abstract class BaseUiTest {

    protected lateinit var device: UiDevice
    protected lateinit var mainPage: MainPage

    @Before
    fun setup() {
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        device.pressHome()

        val launcherPackage = device.launcherPackageName
        device.wait(Until.hasObject(By.pkg(launcherPackage).depth(0)), TestConstants.TIMEOUT)

        launchApp()
        handleNotificationPermission()

        mainPage = MainPage(device).waitUntilReady()
    }

    private fun launchApp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val intent = context.packageManager
            .getLaunchIntentForPackage(TestConstants.PACKAGE_NAME)
            ?.apply { addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK) }
        context.startActivity(intent)
        device.wait(Until.hasObject(By.pkg(TestConstants.PACKAGE_NAME).depth(0)), TestConstants.TIMEOUT)
    }

    // Centralizado na base — qualquer teste herda o tratamento de permissão
    private fun handleNotificationPermission() {
        val allowButton = device.wait(
            Until.findObject(By.text(TestConstants.Text.PERMISSION_ALLOW)),
            TestConstants.SHORT_TIMEOUT
        ) ?: device.findObject(By.res(TestConstants.ResourceIds.ANDROID_POSITIVE_BUTTON))
        ?: device.findObject(By.text("Permitir"))

        allowButton?.click()
    }
}