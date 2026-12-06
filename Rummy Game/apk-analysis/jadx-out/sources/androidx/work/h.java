package androidx.work;

import java.util.List;

/* JADX INFO: compiled from: InputMerger.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    private static final String a = m.f("InputMerger");

    public static h a(String str) {
        try {
            return (h) Class.forName(str).newInstance();
        } catch (Exception e2) {
            m.c().b(a, "Trouble instantiating + " + str, e2);
            return null;
        }
    }

    public abstract d b(List<d> list);
}
