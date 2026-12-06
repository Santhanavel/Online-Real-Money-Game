package com.facebook.imagepipeline.common;

import java.util.regex.Pattern;
import p1.b.d.c.k;

/* JADX INFO: compiled from: BytesRange.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static Pattern c;
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2832b;

    public a(int i, int i2) {
        this.a = i;
        this.f2832b = i2;
    }

    public static a b(int i) {
        k.b(Boolean.valueOf(i >= 0));
        return new a(i, Integer.MAX_VALUE);
    }

    public static a c(String str) throws IllegalArgumentException {
        if (str == null) {
            return null;
        }
        if (c == null) {
            c = Pattern.compile("[-/ ]");
        }
        try {
            String[] strArrSplit = c.split(str);
            k.b(Boolean.valueOf(strArrSplit.length == 4));
            k.b(Boolean.valueOf(strArrSplit[0].equals("bytes")));
            int i = Integer.parseInt(strArrSplit[1]);
            int i2 = Integer.parseInt(strArrSplit[2]);
            int i3 = Integer.parseInt(strArrSplit[3]);
            k.b(Boolean.valueOf(i2 > i));
            k.b(Boolean.valueOf(i3 > i2));
            return i2 < i3 - 1 ? new a(i, i2) : new a(i, Integer.MAX_VALUE);
        } catch (IllegalArgumentException e2) {
            throw new IllegalArgumentException(String.format(null, "Invalid Content-Range header value: \"%s\"", str), e2);
        }
    }

    public static a e(int i) {
        k.b(Boolean.valueOf(i > 0));
        return new a(0, i);
    }

    private static String f(int i) {
        return i == Integer.MAX_VALUE ? "" : Integer.toString(i);
    }

    public boolean a(a aVar) {
        return aVar != null && this.a <= aVar.a && this.f2832b >= aVar.f2832b;
    }

    public String d() {
        return String.format(null, "bytes=%s-%s", f(this.a), f(this.f2832b));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.f2832b == aVar.f2832b;
    }

    public int hashCode() {
        return com.facebook.common.util.a.a(this.a, this.f2832b);
    }

    public String toString() {
        return String.format(null, "%s-%s", f(this.a), f(this.f2832b));
    }
}
