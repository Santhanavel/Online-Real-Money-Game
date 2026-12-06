package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.util.DynamiteApi;

/* JADX INFO: loaded from: classes2.dex */
@DynamiteApi
public class FlagProviderImpl extends p1.c.a.c.a.g {
    private boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferences f3632b;

    @Override // p1.c.a.c.a.f
    public boolean getBooleanFlagValue(String str, boolean z, int i) {
        return !this.a ? z : b.a(this.f3632b, str, Boolean.valueOf(z)).booleanValue();
    }

    @Override // p1.c.a.c.a.f
    public int getIntFlagValue(String str, int i, int i2) {
        return !this.a ? i : d.a(this.f3632b, str, Integer.valueOf(i)).intValue();
    }

    @Override // p1.c.a.c.a.f
    public long getLongFlagValue(String str, long j, int i) {
        return !this.a ? j : f.a(this.f3632b, str, Long.valueOf(j)).longValue();
    }

    @Override // p1.c.a.c.a.f
    public String getStringFlagValue(String str, String str2, int i) {
        return !this.a ? str2 : h.a(this.f3632b, str, str2);
    }

    @Override // p1.c.a.c.a.f
    public void init(com.google.android.gms.dynamic.a aVar) {
        Context context = (Context) com.google.android.gms.dynamic.b.m(aVar);
        if (this.a) {
            return;
        }
        try {
            this.f3632b = j.a(context.createPackageContext("com.google.android.gms", 0));
            this.a = true;
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Exception e2) {
            String strValueOf = String.valueOf(e2.getMessage());
            Log.w("FlagProviderImpl", strValueOf.length() != 0 ? "Could not retrieve sdk flags, continuing with defaults: ".concat(strValueOf) : new String("Could not retrieve sdk flags, continuing with defaults: "));
        }
    }
}
