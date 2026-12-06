package kotlin.text;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements Serializable {
    private final Pattern a;

    public f(Pattern pattern) {
        kotlin.u.d.l.e(pattern, "nativePattern");
        this.a = pattern;
    }

    public final boolean a(CharSequence charSequence) {
        kotlin.u.d.l.e(charSequence, "input");
        return this.a.matcher(charSequence).matches();
    }

    public final String b(CharSequence charSequence, String str) {
        kotlin.u.d.l.e(charSequence, "input");
        kotlin.u.d.l.e(str, "replacement");
        String strReplaceAll = this.a.matcher(charSequence).replaceAll(str);
        kotlin.u.d.l.d(strReplaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        return strReplaceAll;
    }

    public String toString() {
        String string = this.a.toString();
        kotlin.u.d.l.d(string, "nativePattern.toString()");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(String str) {
        kotlin.u.d.l.e(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        kotlin.u.d.l.d(patternCompile, "compile(pattern)");
        this(patternCompile);
    }
}
