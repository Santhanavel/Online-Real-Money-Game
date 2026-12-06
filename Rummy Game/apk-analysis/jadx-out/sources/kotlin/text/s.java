package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Strings.kt */
/* JADX INFO: loaded from: classes3.dex */
public class s extends r {
    public static final String G0(String str, int i) {
        kotlin.u.d.l.e(str, "<this>");
        if (i >= 0) {
            String strSubstring = str.substring(kotlin.x.i.d(i, str.length()));
            kotlin.u.d.l.d(strSubstring, "this as java.lang.String).substring(startIndex)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    public static String H0(String str, int i) {
        kotlin.u.d.l.e(str, "<this>");
        if (i >= 0) {
            String strSubstring = str.substring(0, kotlin.x.i.d(i, str.length()));
            kotlin.u.d.l.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }
}
