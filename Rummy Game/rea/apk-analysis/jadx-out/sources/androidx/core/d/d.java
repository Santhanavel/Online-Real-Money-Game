package androidx.core.d;

import android.util.Base64;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* JADX INFO: compiled from: FontRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1212b;
    private final String c;
    private final List<List<byte[]>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1213e;
    private final String f;

    public d(String str, String str2, String str3, List<List<byte[]>> list) {
        androidx.core.util.g.e(str);
        this.a = str;
        androidx.core.util.g.e(str2);
        this.f1212b = str2;
        androidx.core.util.g.e(str3);
        this.c = str3;
        androidx.core.util.g.e(list);
        this.d = list;
        this.f1213e = 0;
        this.f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str3;
    }

    public List<List<byte[]>> b() {
        return this.d;
    }

    public int c() {
        return this.f1213e;
    }

    String d() {
        return this.f;
    }

    public String e() {
        return this.a;
    }

    public String f() {
        return this.f1212b;
    }

    public String g() {
        return this.c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.a + ", mProviderPackage: " + this.f1212b + ", mQuery: " + this.c + ", mCertificates:");
        for (int i = 0; i < this.d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f1213e);
        return sb.toString();
    }
}
