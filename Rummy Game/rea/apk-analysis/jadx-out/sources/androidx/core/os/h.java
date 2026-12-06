package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleListPlatformWrapper.java */
/* JADX INFO: loaded from: classes.dex */
final class h implements g {
    private final LocaleList a;

    h(LocaleList localeList) {
        this.a = localeList;
    }

    @Override // androidx.core.os.g
    public Object a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return this.a.equals(((g) obj).a());
    }

    @Override // androidx.core.os.g
    public Locale get(int i) {
        return this.a.get(i);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }
}
