package me.exz.juicessh_reasonable

import android.util.Log
import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XC_MethodReplacement
import de.robv.android.xposed.XposedHelpers
import de.robv.android.xposed.callbacks.XC_LoadPackage


class MainHook : IXposedHookLoadPackage {
    private val TAG = "juicessh_reasonable"
    private val packageName = "com.sonelli.juicessh"

    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam) {
        if (packageName == lpparam.packageName) {
            hookPro(lpparam)
        }
    }

    private fun hookPro(lpparam: XC_LoadPackage.LoadPackageParam) {
        Log.i(TAG, "hookPro: com.sonelli.juicessh.models.User")
        XposedHelpers.findAndHookMethod(
            "com.sonelli.juicessh.models.User",
            lpparam.classLoader,
            "H",
            object : XC_MethodReplacement() {
                override fun replaceHookedMethod(param: MethodHookParam?): Any {
                    Log.i(TAG, "hookPro: replace H()")
                    return true
                }
            }
        )
        Log.i(TAG, "hookPro: com.sonelli.oi0")
        XposedHelpers.findAndHookMethod(
            "com.sonelli.oi0",
            lpparam.classLoader,
            "d",
            Object::class.java,
            object : XC_MethodReplacement() {
                override fun replaceHookedMethod(param: MethodHookParam?): Any {
                    Log.i(TAG, "hookPro: replace oi0.a()")
                    return true
                }
            }
        )
        Log.i(TAG, "hookPro: com.sonelli.pi0")
        XposedHelpers.findAndHookMethod(
            "com.sonelli.pi0",
            lpparam.classLoader,
            "j",
            "android.content.Context",
            "com.sonelli.pi0\$p",
            object : XC_MethodReplacement() {
                override fun replaceHookedMethod(param: MethodHookParam): Any? {
                    Log.i(TAG, "hookPro:replace pi0.j")
                    val pVar = param.args[1]
                    val userClass = XposedHelpers.findClass("com.sonelli.juicessh.models.User", lpparam.classLoader)
                    val user = XposedHelpers.newInstance(userClass)
                    XposedHelpers.setObjectField(user, "email", "myemail@google.com")
                    XposedHelpers.setObjectField(user, "name", "hello")
                    XposedHelpers.setObjectField(user, "given_name", "hello")
                    val expiry = System.currentTimeMillis() + (86400000L * 365)
                    XposedHelpers.setLongField(user, "sessionExpires", expiry)
                    XposedHelpers.setObjectField(user, "sessionIdentifier", "")
                    XposedHelpers.setStaticObjectField(param.method.declaringClass, "b", user)
                    XposedHelpers.callMethod(pVar, "b", user)
                    return null
                }
            }
        )
    }
}