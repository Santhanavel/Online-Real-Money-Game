package com.google.android.play.core.splitcompat;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
final class r {
    private final File a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4413b;

    r() {
    }

    r(File file, String str) {
        this();
        if (file == null) {
            throw new NullPointerException("Null splitFile");
        }
        this.a = file;
        if (str == null) {
            throw new NullPointerException("Null splitId");
        }
        this.f4413b = str;
    }

    File a() {
        return this.a;
    }

    String b() {
        return this.f4413b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.a.equals(rVar.a()) && this.f4413b.equals(rVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.f4413b.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.a);
        String str = this.f4413b;
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 35 + str.length());
        sb.append("SplitFileInfo{splitFile=");
        sb.append(strValueOf);
        sb.append(", splitId=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
