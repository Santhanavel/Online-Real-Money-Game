package com.xiaomi.clientreport.data;

import com.xiaomi.push.ar;
import com.xiaomi.push.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    public String clientInterfaceId;
    private String pkgName;
    public int production;
    public int reportType;
    private String sdkVersion;
    private String os = ar.a();
    private String miuiVersion = l.m435a();

    public String getPackageName() {
        return this.pkgName;
    }

    public void setAppPackageName(String str) {
        this.pkgName = str;
    }

    public void setSdkVersion(String str) {
        this.sdkVersion = str;
    }

    public JSONObject toJson() {
        return new JSONObject();
    }

    public String toJsonString() {
        return null;
    }
}
