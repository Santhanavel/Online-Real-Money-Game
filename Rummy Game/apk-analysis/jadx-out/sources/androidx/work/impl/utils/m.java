package androidx.work.impl.utils;

import android.content.Context;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.n.q;
import java.util.UUID;

/* JADX INFO: compiled from: WorkForegroundUpdater.java */
/* JADX INFO: loaded from: classes.dex */
public class m implements androidx.work.f {
    private final androidx.work.impl.utils.p.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final androidx.work.impl.foreground.a f1863b;
    final q c;

    /* JADX INFO: compiled from: WorkForegroundUpdater.java */
    class a implements Runnable {
        final /* synthetic */ androidx.work.impl.utils.futures.b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UUID f1864b;
        final /* synthetic */ androidx.work.e c;
        final /* synthetic */ Context d;

        a(androidx.work.impl.utils.futures.b bVar, UUID uuid, androidx.work.e eVar, Context context) {
            this.a = bVar;
            this.f1864b = uuid;
            this.c = eVar;
            this.d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.a.isCancelled()) {
                    String string = this.f1864b.toString();
                    WorkInfo$State workInfo$StateN = m.this.c.n(string);
                    if (workInfo$StateN == null || workInfo$StateN.isFinished()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    m.this.f1863b.a(string, this.c);
                    this.d.startService(androidx.work.impl.foreground.b.a(this.d, string, this.c));
                }
                this.a.p(null);
            } catch (Throwable th) {
                this.a.q(th);
            }
        }
    }

    static {
        androidx.work.m.f("WMFgUpdater");
    }

    public m(WorkDatabase workDatabase, androidx.work.impl.foreground.a aVar, androidx.work.impl.utils.p.a aVar2) {
        this.f1863b = aVar;
        this.a = aVar2;
        this.c = workDatabase.J();
    }

    @Override // androidx.work.f
    public p1.c.b.a.a.a<Void> a(Context context, UUID uuid, androidx.work.e eVar) {
        androidx.work.impl.utils.futures.b bVarT = androidx.work.impl.utils.futures.b.t();
        this.a.b(new a(bVarT, uuid, eVar, context));
        return bVarT;
    }
}
