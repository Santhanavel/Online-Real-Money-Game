package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes3.dex */
public final class av {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f110a;

    public av(String str, int i) {
        this.f110a = str;
        this.a = i;
    }

    public static av a(String str, int i) {
        int iLastIndexOf = str.lastIndexOf(Constants.COLON_SEPARATOR);
        if (iLastIndexOf != -1) {
            String strSubstring = str.substring(0, iLastIndexOf);
            try {
                int i2 = Integer.parseInt(str.substring(iLastIndexOf + 1));
                if (i2 > 0) {
                    i = i2;
                }
            } catch (NumberFormatException unused) {
            }
            str = strSubstring;
        }
        return new av(str, i);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static InetSocketAddress m106a(String str, int i) {
        av avVarA = a(str, i);
        return new InetSocketAddress(avVarA.m107a(), avVarA.a());
    }

    public int a() {
        return this.a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m107a() {
        return this.f110a;
    }

    public String toString() {
        if (this.a <= 0) {
            return this.f110a;
        }
        return this.f110a + Constants.COLON_SEPARATOR + this.a;
    }
}
