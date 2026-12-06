package kotlinx.coroutines;

import java.io.Closeable;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class p1 extends i0 implements Closeable {

    /* JADX INFO: compiled from: Executors.kt */
    public static final class a extends kotlin.t.b<i0, p1> {

        /* JADX INFO: renamed from: kotlinx.coroutines.p1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Executors.kt */
        static final class C0350a extends kotlin.u.d.m implements kotlin.u.c.l<kotlin.t.g.b, p1> {
            public static final C0350a a = new C0350a();

            C0350a() {
                super(1);
            }

            @Override // kotlin.u.c.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final p1 invoke(kotlin.t.g.b bVar) {
                if (bVar instanceof p1) {
                    return (p1) bVar;
                }
                return null;
            }
        }

        private a() {
            super(i0.a, C0350a.a);
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    static {
        new a(null);
    }
}
