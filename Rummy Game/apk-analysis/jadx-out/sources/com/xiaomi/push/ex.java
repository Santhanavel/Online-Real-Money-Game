package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public class ex {
    public final byte a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public final String f617a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public final short f618a;

    public ex() {
        this("", (byte) 0, (short) 0);
    }

    public ex(String str, byte b2, short s) {
        this.f617a = str;
        this.a = b2;
        this.f618a = s;
    }

    public String toString() {
        return "<TField name:'" + this.f617a + "' type:" + ((int) this.a) + " field-id:" + ((int) this.f618a) + ">";
    }
}
