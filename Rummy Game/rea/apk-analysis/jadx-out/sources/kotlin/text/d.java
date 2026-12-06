package kotlin.text;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: Charsets.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final d a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f5844b;
    public static final Charset c;
    private static Charset d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Charset f5845e;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.u.d.l.d(charsetForName, "forName(\"UTF-8\")");
        f5844b = charsetForName;
        kotlin.u.d.l.d(Charset.forName("UTF-16"), "forName(\"UTF-16\")");
        kotlin.u.d.l.d(Charset.forName("UTF-16BE"), "forName(\"UTF-16BE\")");
        kotlin.u.d.l.d(Charset.forName("UTF-16LE"), "forName(\"UTF-16LE\")");
        Charset charsetForName2 = Charset.forName("US-ASCII");
        kotlin.u.d.l.d(charsetForName2, "forName(\"US-ASCII\")");
        c = charsetForName2;
        kotlin.u.d.l.d(Charset.forName("ISO-8859-1"), "forName(\"ISO-8859-1\")");
    }

    private d() {
    }

    public final Charset a() {
        Charset charset = f5845e;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        kotlin.u.d.l.d(charsetForName, "forName(\"UTF-32BE\")");
        f5845e = charsetForName;
        return charsetForName;
    }

    public final Charset b() {
        Charset charset = d;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        kotlin.u.d.l.d(charsetForName, "forName(\"UTF-32LE\")");
        d = charsetForName;
        return charsetForName;
    }
}
