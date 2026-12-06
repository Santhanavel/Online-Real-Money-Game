package androidx.work.impl.utils;

import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.n.q;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;

/* JADX INFO: compiled from: CancelWorkRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Runnable {
    private final androidx.work.impl.c a = new androidx.work.impl.c();

    /* JADX INFO: renamed from: androidx.work.impl.utils.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CancelWorkRunnable.java */
    class C0093a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.j f1840b;
        final /* synthetic */ UUID c;

        C0093a(androidx.work.impl.j jVar, UUID uuid) {
            this.f1840b = jVar;
            this.c = uuid;
        }

        @Override // androidx.work.impl.utils.a
        void h() {
            WorkDatabase workDatabaseW = this.f1840b.w();
            workDatabaseW.c();
            try {
                a(this.f1840b, this.c.toString());
                workDatabaseW.y();
                workDatabaseW.g();
                g(this.f1840b);
            } catch (Throwable th) {
                workDatabaseW.g();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: CancelWorkRunnable.java */
    class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.j f1841b;
        final /* synthetic */ String c;

        b(androidx.work.impl.j jVar, String str) {
            this.f1841b = jVar;
            this.c = str;
        }

        @Override // androidx.work.impl.utils.a
        void h() {
            WorkDatabase workDatabaseW = this.f1841b.w();
            workDatabaseW.c();
            try {
                Iterator<String> it = workDatabaseW.J().q(this.c).iterator();
                while (it.hasNext()) {
                    a(this.f1841b, it.next());
                }
                workDatabaseW.y();
                workDatabaseW.g();
                g(this.f1841b);
            } catch (Throwable th) {
                workDatabaseW.g();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: CancelWorkRunnable.java */
    class c extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.j f1842b;
        final /* synthetic */ String c;
        final /* synthetic */ boolean d;

        c(androidx.work.impl.j jVar, String str, boolean z) {
            this.f1842b = jVar;
            this.c = str;
            this.d = z;
        }

        @Override // androidx.work.impl.utils.a
        void h() {
            WorkDatabase workDatabaseW = this.f1842b.w();
            workDatabaseW.c();
            try {
                Iterator<String> it = workDatabaseW.J().m(this.c).iterator();
                while (it.hasNext()) {
                    a(this.f1842b, it.next());
                }
                workDatabaseW.y();
                workDatabaseW.g();
                if (this.d) {
                    g(this.f1842b);
                }
            } catch (Throwable th) {
                workDatabaseW.g();
                throw th;
            }
        }
    }

    public static a b(UUID uuid, androidx.work.impl.j jVar) {
        return new C0093a(jVar, uuid);
    }

    public static a c(String str, androidx.work.impl.j jVar, boolean z) {
        return new c(jVar, str, z);
    }

    public static a d(String str, androidx.work.impl.j jVar) {
        return new b(jVar, str);
    }

    private void f(WorkDatabase workDatabase, String str) {
        q qVarJ = workDatabase.J();
        androidx.work.impl.n.b bVarB = workDatabase.B();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            WorkInfo$State workInfo$StateN = qVarJ.n(str2);
            if (workInfo$StateN != WorkInfo$State.SUCCEEDED && workInfo$StateN != WorkInfo$State.FAILED) {
                qVarJ.b(WorkInfo$State.CANCELLED, str2);
            }
            linkedList.addAll(bVarB.b(str2));
        }
    }

    void a(androidx.work.impl.j jVar, String str) {
        f(jVar.w(), str);
        jVar.u().l(str);
        Iterator<androidx.work.impl.e> it = jVar.v().iterator();
        while (it.hasNext()) {
            it.next().e(str);
        }
    }

    public androidx.work.o e() {
        return this.a;
    }

    void g(androidx.work.impl.j jVar) {
        androidx.work.impl.f.b(jVar.q(), jVar.w(), jVar.v());
    }

    abstract void h();

    @Override // java.lang.Runnable
    public void run() {
        try {
            h();
            this.a.a(androidx.work.o.a);
        } catch (Throwable th) {
            this.a.a(new androidx.work.o.b.a(th));
        }
    }
}
