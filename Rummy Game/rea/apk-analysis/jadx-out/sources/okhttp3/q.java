package okhttp3;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: Credentials.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class q {
    public static final String a(String str, String str2, Charset charset) {
        kotlin.u.d.l.e(str, "username");
        kotlin.u.d.l.e(str2, "password");
        kotlin.u.d.l.e(charset, "charset");
        return "Basic " + f2.i.f5612e.c(str + ':' + str2, charset).a();
    }
}
