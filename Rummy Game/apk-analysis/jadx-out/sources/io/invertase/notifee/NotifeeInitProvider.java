package io.invertase.notifee;

import android.content.Context;
import app.notifee.core.InitProvider;
import app.notifee.core.Notifee;
import app.notifee.core.NotifeeConfig;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class NotifeeInitProvider extends InitProvider {
    private String a() {
        Context context = getContext();
        if (context != null) {
            try {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception unused) {
            }
        }
        return "unknown";
    }

    private String b() {
        Map<String, Object> map = com.facebook.react.modules.systeminfo.b.a;
        int iIntValue = ((Integer) map.get("major")).intValue();
        int iIntValue2 = ((Integer) map.get("minor")).intValue();
        int iIntValue3 = ((Integer) map.get("patch")).intValue();
        String str = (String) map.get("prerelease");
        String str2 = iIntValue + "." + iIntValue2 + "." + iIntValue3;
        if (str == null) {
            return str2;
        }
        return str2 + "." + str;
    }

    @Override // app.notifee.core.InitProvider, android.content.ContentProvider
    public boolean onCreate() {
        boolean zOnCreate = super.onCreate();
        NotifeeConfig.Builder builder = new NotifeeConfig.Builder();
        builder.setProductVersion(a());
        builder.setFrameworkVersion(b());
        builder.setEventSubscriber(new NotifeeEventSubscriber());
        Notifee.configure(builder.build());
        return zOnCreate;
    }
}
