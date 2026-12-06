package okhttp3;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: Challenge.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    private final Map<String, String> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6603b;

    public i(String str, Map<String, String> map) {
        String lowerCase;
        kotlin.u.d.l.e(str, "scheme");
        kotlin.u.d.l.e(map, "authParams");
        this.f6603b = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null) {
                Locale locale = Locale.US;
                kotlin.u.d.l.d(locale, "US");
                if (key == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                lowerCase = key.toLowerCase(locale);
                kotlin.u.d.l.d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            linkedHashMap.put(lowerCase, value);
        }
        Map<String, String> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        kotlin.u.d.l.d(mapUnmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.a = mapUnmodifiableMap;
    }

    public final Charset a() {
        String str = this.a.get("charset");
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                kotlin.u.d.l.d(charsetForName, "Charset.forName(charset)");
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        Charset charset = StandardCharsets.ISO_8859_1;
        kotlin.u.d.l.d(charset, "ISO_8859_1");
        return charset;
    }

    public final String b() {
        return this.a.get("realm");
    }

    public final String c() {
        return this.f6603b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (kotlin.u.d.l.a(iVar.f6603b, this.f6603b) && kotlin.u.d.l.a(iVar.a, this.a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f6603b.hashCode()) * 31) + this.a.hashCode();
    }

    public String toString() {
        return this.f6603b + " authParams=" + this.a;
    }
}
