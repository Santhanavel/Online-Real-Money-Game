package com.xiaomi.push;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class aj {
    public int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f97a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f98a = new HashMap();

    public String a() {
        return this.f97a;
    }

    public String toString() {
        return String.format("resCode = %1$d, headers = %2$s, response = %3$s", Integer.valueOf(this.a), this.f98a.toString(), this.f97a);
    }
}
