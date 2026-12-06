package f2;

/* JADX INFO: compiled from: -Platform.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final byte[] a(String str) {
        kotlin.u.d.l.e(str, "$this$asUtf8ToByteArray");
        byte[] bytes = str.getBytes(kotlin.text.d.f5844b);
        kotlin.u.d.l.d(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    public static final String b(byte[] bArr) {
        kotlin.u.d.l.e(bArr, "$this$toUtf8String");
        return new String(bArr, kotlin.text.d.f5844b);
    }
}
