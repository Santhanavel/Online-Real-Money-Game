package com.google.android.datatransport.cct;

import com.google.android.datatransport.runtime.h;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: CCTDestination.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements h {
    static final String c = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
    static final String d = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f3274e = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
    private static final Set<com.google.android.datatransport.b> f = Collections.unmodifiableSet(new HashSet(Arrays.asList(com.google.android.datatransport.b.b("proto"), com.google.android.datatransport.b.b("json"))));
    public static final c g = new c(d, f3274e);
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3275b;

    public c(String str, String str2) {
        this.a = str;
        this.f3275b = str2;
    }

    public static c c(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new c(str2, str3);
    }

    @Override // com.google.android.datatransport.runtime.h
    public Set<com.google.android.datatransport.b> a() {
        return f;
    }

    public byte[] b() {
        if (this.f3275b == null && this.a == null) {
            return null;
        }
        Object[] objArr = new Object[4];
        objArr[0] = "1$";
        objArr[1] = this.a;
        objArr[2] = "\\";
        String str = this.f3275b;
        if (str == null) {
            str = "";
        }
        objArr[3] = str;
        return String.format("%s%s%s%s", objArr).getBytes(Charset.forName("UTF-8"));
    }

    public String d() {
        return this.f3275b;
    }

    public String e() {
        return this.a;
    }

    @Override // com.google.android.datatransport.runtime.g
    public byte[] getExtras() {
        return b();
    }

    @Override // com.google.android.datatransport.runtime.g
    public String getName() {
        return "cct";
    }
}
