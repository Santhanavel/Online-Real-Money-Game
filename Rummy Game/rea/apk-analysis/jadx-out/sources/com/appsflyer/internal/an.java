package com.appsflyer.internal;

import com.appsflyer.AFLogger;

/* JADX INFO: loaded from: classes.dex */
public final class an {
    private final a AFKeystoreWrapper = new a() { // from class: com.appsflyer.internal.an.4
        @Override // com.appsflyer.internal.an.a
        public final Class<?> AFKeystoreWrapper(String str) throws ClassNotFoundException {
            return Class.forName(str);
        }
    };

    interface a {
        Class<?> AFKeystoreWrapper(String str) throws ClassNotFoundException;
    }

    enum b {
        ADOBE_AIR("android_adobe_air", "com.appsflyer.adobeair.AppsFlyerExtension"),
        ADOBE_MOBILE_SDK("android_adobe_mobile", "com.appsflyer.adobeextension.AppsFlyerAdobeExtension"),
        COCOS2DX("android_cocos2dx", "org.cocos2dx.lib.Cocos2dxActivity"),
        CORDOVA("android_cordova", "com.appsflyer.cordova.plugin.AppsFlyerPlugin"),
        DEFAULT("android_native", "android_native"),
        FLUTTER("android_flutter", "com.appsflyer.appsflyersdk.AppsflyerSdkPlugin"),
        M_PARTICLE("android_mparticle", "com.mparticle.kits.AppsFlyerKit"),
        NATIVE_SCRIPT("android_native_script", "com.tns.NativeScriptActivity"),
        EXPO("android_expo", "expo.modules.devmenu.react.DevMenuAwareReactActivity"),
        REACT_NATIVE("android_reactNative", "com.appsflyer.reactnative.RNAppsFlyerModule"),
        SEGMENT("android_segment", "com.segment.analytics.android.integrations.appsflyer.AppsflyerIntegration"),
        UNITY("android_unity", "com.appsflyer.unity.AppsFlyerAndroidWrapper"),
        UNREAL_ENGINE("android_unreal", "com.epicgames.ue4.GameActivity"),
        XAMARIN("android_xamarin", "mono.android.Runtime"),
        CAPACITOR("android_capacitor", "capacitor.plugin.appsflyer.sdk.AppsFlyerPlugin");

        private final String onInstallConversionDataLoadedNative;
        private final String onInstallConversionFailureNative;

        b(String str, String str2) {
            this.onInstallConversionDataLoadedNative = str;
            this.onInstallConversionFailureNative = str2;
        }
    }

    private boolean AFKeystoreWrapper(String str) {
        try {
            this.AFKeystoreWrapper.AFKeystoreWrapper(str);
            StringBuilder sb = new StringBuilder("Class: ");
            sb.append(str);
            sb.append(" is found.");
            AFLogger.afRDLog(sb.toString());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getMessage(), th);
            return false;
        }
    }

    public final String valueOf() {
        for (b bVar : b.values()) {
            if (AFKeystoreWrapper(bVar.onInstallConversionFailureNative)) {
                return bVar.onInstallConversionDataLoadedNative;
            }
        }
        return b.DEFAULT.onInstallConversionDataLoadedNative;
    }
}
