package com.google.firebase.crashlytics.h.j;

import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: KeysMap.java */
/* JADX INFO: loaded from: classes2.dex */
class d {
    private final Map<String, String> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4482b;
    private final int c;

    public d(int i, int i2) {
        this.f4482b = i;
        this.c = i2;
    }

    private String b(String str) {
        if (str != null) {
            return c(str, this.c);
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    public static String c(String str, int i) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i ? strTrim.substring(0, i) : strTrim;
    }

    public synchronized Map<String, String> a() {
        return Collections.unmodifiableMap(new HashMap(this.a));
    }

    public synchronized boolean d(String str, String str2) {
        String strB = b(str);
        if (this.a.size() >= this.f4482b && !this.a.containsKey(strB)) {
            com.google.firebase.crashlytics.h.f.f().k("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f4482b);
            return false;
        }
        String strC = c(str2, this.c);
        if (CommonUtils.A(this.a.get(strB), strC)) {
            return false;
        }
        Map<String, String> map = this.a;
        if (str2 == null) {
            strC = "";
        }
        map.put(strB, strC);
        return true;
    }

    public synchronized void e(Map<String, String> map) {
        int i = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String strB = b(entry.getKey());
            if (this.a.size() < this.f4482b || this.a.containsKey(strB)) {
                String value = entry.getValue();
                this.a.put(strB, value == null ? "" : c(value, this.c));
            } else {
                i++;
            }
        }
        if (i > 0) {
            com.google.firebase.crashlytics.h.f.f().k("Ignored " + i + " entries when adding custom keys. Maximum allowable: " + this.f4482b);
        }
    }
}
