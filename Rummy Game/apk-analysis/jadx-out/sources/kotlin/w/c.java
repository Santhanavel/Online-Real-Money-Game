package kotlin.w;

import java.io.Serializable;
import kotlin.u.d.g;

/* JADX INFO: compiled from: Random.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final a a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f5856b = kotlin.internal.b.a.b();

    /* JADX INFO: compiled from: Random.kt */
    public static final class a extends c implements Serializable {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        @Override // kotlin.w.c
        public int b() {
            return c.f5856b.b();
        }

        @Override // kotlin.w.c
        public int c(int i) {
            return c.f5856b.c(i);
        }
    }

    public abstract int b();

    public abstract int c(int i);
}
