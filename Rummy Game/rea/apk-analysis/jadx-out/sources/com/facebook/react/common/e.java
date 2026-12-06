package com.facebook.react.common;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: StandardCharsets.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static final Charset a = Charset.forName("UTF-8");

    static {
        Charset.forName("UTF-16");
        Charset.forName("UTF-16BE");
        Charset.forName("UTF-16LE");
    }
}
