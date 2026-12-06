package com.clevertap.android.sdk.m0;

import com.clevertap.android.sdk.n;

/* JADX INFO: compiled from: LegacyIdentityRepo.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements b {
    private d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f2581b;

    public e(n nVar) {
        this.f2581b = nVar;
        c();
    }

    private void c() {
        this.a = d.d();
        this.f2581b.y("ON_USER_LOGIN", "LegacyIdentityRepo Setting the default IdentitySet[" + this.a + "]");
    }

    @Override // com.clevertap.android.sdk.m0.b
    public boolean a(String str) {
        boolean zA = this.a.a(str);
        this.f2581b.y("ON_USER_LOGIN", "isIdentity [Key: " + str + " , Value: " + zA + "]");
        return zA;
    }

    @Override // com.clevertap.android.sdk.m0.b
    public d b() {
        return this.a;
    }
}
