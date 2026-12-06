package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public class ai implements ak {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5353b;

    public ai(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Name may not be null");
        }
        this.a = str;
        this.f5353b = str2;
    }

    @Override // com.xiaomi.push.ak
    public String a() {
        return this.a;
    }

    @Override // com.xiaomi.push.ak
    public String b() {
        return this.f5353b;
    }
}
