package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.q;
import kotlin.t.g;
import kotlin.u.c.l;
import kotlin.u.d.m;
import kotlin.x.i;
import kotlinx.coroutines.c2;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.f1;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.n;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends c implements x0 {
    private volatile b _immediate;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f5871b;
    private final String c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f5872e;

    /* JADX INFO: compiled from: Runnable.kt */
    public static final class a implements Runnable {
        final /* synthetic */ n a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f5873b;

        public a(n nVar, b bVar) {
            this.a = nVar;
            this.f5873b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.n(this.f5873b, q.a);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.android.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HandlerDispatcher.kt */
    static final class C0330b extends m implements l<Throwable, q> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f5874b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0330b(Runnable runnable) {
            super(1);
            this.f5874b = runnable;
        }

        public final void a(Throwable th) {
            b.this.f5871b.removeCallbacks(this.f5874b);
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ q invoke(Throwable th) {
            a(th);
            return q.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private b(Handler handler, String str, boolean z) {
        super(0 == true ? 1 : 0);
        this.f5871b = handler;
        this.c = str;
        this.d = z;
        this._immediate = z ? this : null;
        b bVar = this._immediate;
        if (bVar == null) {
            bVar = new b(this.f5871b, this.c, true);
            this._immediate = bVar;
        }
        this.f5872e = bVar;
    }

    private final void m0(g gVar, Runnable runnable) {
        c2.c(gVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        d1.b().N(gVar, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x0(b bVar, Runnable runnable) {
        bVar.f5871b.removeCallbacks(runnable);
    }

    @Override // kotlinx.coroutines.i0
    public void N(g gVar, Runnable runnable) {
        if (this.f5871b.post(runnable)) {
            return;
        }
        m0(gVar, runnable);
    }

    @Override // kotlinx.coroutines.i0
    public boolean W(g gVar) {
        return (this.d && kotlin.u.d.l.a(Looper.myLooper(), this.f5871b.getLooper())) ? false : true;
    }

    public boolean equals(Object obj) {
        return (obj instanceof b) && ((b) obj).f5871b == this.f5871b;
    }

    @Override // kotlinx.coroutines.x0
    public void g(long j, n<? super q> nVar) {
        a aVar = new a(nVar, this);
        if (this.f5871b.postDelayed(aVar, i.e(j, 4611686018427387903L))) {
            nVar.i(new C0330b(aVar));
        } else {
            m0(nVar.getContext(), aVar);
        }
    }

    public int hashCode() {
        return System.identityHashCode(this.f5871b);
    }

    @Override // kotlinx.coroutines.k2
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public b a0() {
        return this.f5872e;
    }

    @Override // kotlinx.coroutines.k2, kotlinx.coroutines.i0
    public String toString() {
        String strI0 = i0();
        if (strI0 != null) {
            return strI0;
        }
        String string = this.c;
        if (string == null) {
            string = this.f5871b.toString();
        }
        return this.d ? kotlin.u.d.l.l(string, ".immediate") : string;
    }

    @Override // kotlinx.coroutines.android.c, kotlinx.coroutines.x0
    public f1 y(long j, final Runnable runnable, g gVar) {
        if (this.f5871b.postDelayed(runnable, i.e(j, 4611686018427387903L))) {
            return new f1() { // from class: kotlinx.coroutines.android.a
                @Override // kotlinx.coroutines.f1
                public final void dispose() {
                    b.x0(this.a, runnable);
                }
            };
        }
        m0(gVar, runnable);
        return m2.a;
    }

    public /* synthetic */ b(Handler handler, String str, int i, kotlin.u.d.g gVar) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public b(Handler handler, String str) {
        this(handler, str, false);
    }
}
