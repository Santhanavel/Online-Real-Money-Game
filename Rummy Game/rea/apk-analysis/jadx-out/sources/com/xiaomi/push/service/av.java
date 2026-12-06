package com.xiaomi.push.service;

import com.xiaomi.push.Cdo;
import com.xiaomi.push.dn;

/* JADX INFO: loaded from: classes3.dex */
/* synthetic */ class av {
    static final /* synthetic */ int[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ int[] f5509b;

    static {
        int[] iArr = new int[Cdo.values().length];
        f5509b = iArr;
        try {
            iArr[Cdo.INT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f5509b[Cdo.LONG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f5509b[Cdo.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f5509b[Cdo.BOOLEAN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[dn.values().length];
        a = iArr2;
        try {
            iArr2[dn.MISC_CONFIG.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[dn.PLUGIN_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
