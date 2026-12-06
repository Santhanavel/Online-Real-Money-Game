package com.appsflyer.internal;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    Map<String, Object> AFInAppEventParameterName;
    String AFInAppEventType;
    public final Map<String, Object> AFKeystoreWrapper;
    String AFLogger;
    private final boolean AFVersionDeclaration;
    public String afDebugLog;
    byte[] afErrorLog;
    String afInfoLog;
    String afRDLog;
    public int afWarnLog;
    public String init;
    AppsFlyerRequestListener valueOf;
    public Application values;

    public h() {
        this(null, null, null, null);
    }

    public final Map<String, Object> AFInAppEventParameterName() {
        return this.AFKeystoreWrapper;
    }

    public final h AFInAppEventType(Map<String, ?> map) {
        synchronized (map) {
            this.AFKeystoreWrapper.putAll(map);
        }
        return this;
    }

    public h AFKeystoreWrapper(String str) {
        this.init = str;
        return this;
    }

    public final h valueOf(int i) {
        this.afWarnLog = i;
        synchronized (this.AFKeystoreWrapper) {
            if (this.AFKeystoreWrapper.containsKey("counter")) {
                this.AFKeystoreWrapper.put("counter", Integer.toString(i));
            }
            if (this.AFKeystoreWrapper.containsKey("launch_counter")) {
                this.AFKeystoreWrapper.put("launch_counter", Integer.toString(i));
            }
        }
        return this;
    }

    public boolean values() {
        return true;
    }

    public h(String str, String str2, Boolean bool, Context context) {
        this.AFKeystoreWrapper = new HashMap();
        this.afInfoLog = str;
        this.init = str2;
        this.AFVersionDeclaration = bool != null ? bool.booleanValue() : true;
        if (context != null) {
            this.values = (Application) context.getApplicationContext();
        }
    }

    protected final String AFInAppEventParameterName(String str) {
        String strValueOf = ab.AFKeystoreWrapper().valueOf(this.values);
        return strValueOf != null ? Uri.parse(str).buildUpon().appendQueryParameter(AppsFlyerProperties.CHANNEL, strValueOf).build().toString() : str;
    }

    public final boolean AFKeystoreWrapper() {
        return this.afInfoLog == null && this.afRDLog == null;
    }

    public final boolean AFInAppEventType() {
        return this.AFVersionDeclaration;
    }

    public final byte[] valueOf() {
        return this.afErrorLog;
    }
}
