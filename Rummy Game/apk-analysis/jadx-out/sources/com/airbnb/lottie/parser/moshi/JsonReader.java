package com.airbnb.lottie.parser.moshi;

import f2.f;
import f2.g;
import f2.h;
import f2.i;
import f2.t;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class JsonReader implements Closeable {
    private static final String[] g = new String[128];
    int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f2084b = new int[32];
    String[] c = new String[32];
    int[] d = new int[32];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f2085e;
    boolean f;

    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    public static final class a {
        final String[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final t f2086b;

        private a(String[] strArr, t tVar) {
            this.a = strArr;
            this.f2086b = tVar;
        }

        public static a a(String... strArr) {
            try {
                i[] iVarArr = new i[strArr.length];
                f fVar = new f();
                for (int i = 0; i < strArr.length; i++) {
                    JsonReader.H(fVar, strArr[i]);
                    fVar.readByte();
                    iVarArr[i] = fVar.W();
                }
                return new a((String[]) strArr.clone(), t.k(iVarArr));
            } catch (IOException e2) {
                throw new AssertionError(e2);
            }
        }
    }

    static {
        for (int i = 0; i <= 31; i++) {
            g[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = g;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    JsonReader() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    public static void H(g gVar, String str) throws IOException {
        String str2;
        String[] strArr = g;
        gVar.K(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        gVar.f0(str, i, i2);
                    }
                    gVar.X(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    gVar.f0(str, i, i2);
                }
                gVar.X(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            gVar.f0(str, i, length);
        }
        gVar.K(34);
    }

    public static JsonReader y(h hVar) {
        return new d(hVar);
    }

    final void D(int i) {
        int i2 = this.a;
        int[] iArr = this.f2084b;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new com.airbnb.lottie.parser.moshi.a("Nesting too deep at " + getPath());
            }
            this.f2084b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.c;
            this.c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.d;
            this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f2084b;
        int i3 = this.a;
        this.a = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract int E(a aVar) throws IOException;

    public abstract void F() throws IOException;

    public abstract void G() throws IOException;

    final b J(String str) throws b {
        throw new b(str + " at path " + getPath());
    }

    public abstract void b() throws IOException;

    public abstract void c() throws IOException;

    public abstract void f() throws IOException;

    public abstract void g() throws IOException;

    public final String getPath() {
        return c.a(this.a, this.f2084b, this.c, this.d);
    }

    public abstract boolean l() throws IOException;

    public abstract boolean m() throws IOException;

    public abstract double p() throws IOException;

    public abstract int s() throws IOException;

    public abstract String w() throws IOException;

    public abstract String x() throws IOException;

    public abstract Token z() throws IOException;
}
