package androidx.loader.a;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.a0;
import androidx.lifecycle.l;
import androidx.lifecycle.q;
import androidx.lifecycle.r;
import androidx.lifecycle.y;
import androidx.lifecycle.z;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import u.b.h;

/* JADX INFO: compiled from: LoaderManagerImpl.java */
/* JADX INFO: loaded from: classes.dex */
class b extends androidx.loader.a.a {
    static boolean c = false;
    private final l a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f1432b;

    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    public static class a<D> extends q<D> implements androidx.loader.content.c.InterfaceC0064c<D> {
        private final int l;
        private final Bundle m;
        private final androidx.loader.content.c<D> n;
        private l o;
        private C0062b<D> p;
        private androidx.loader.content.c<D> q;

        a(int i, Bundle bundle, androidx.loader.content.c<D> cVar, androidx.loader.content.c<D> cVar2) {
            this.l = i;
            this.m = bundle;
            this.n = cVar;
            this.q = cVar2;
            cVar.u(i, this);
        }

        @Override // androidx.loader.content.c.InterfaceC0064c
        public void a(androidx.loader.content.c<D> cVar, D d) {
            if (b.c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                n(d);
                return;
            }
            if (b.c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            l(d);
        }

        @Override // androidx.lifecycle.LiveData
        protected void j() {
            if (b.c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.n.x();
        }

        @Override // androidx.lifecycle.LiveData
        protected void k() {
            if (b.c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.n.y();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void m(r<? super D> rVar) {
            super.m(rVar);
            this.o = null;
            this.p = null;
        }

        @Override // androidx.lifecycle.q, androidx.lifecycle.LiveData
        public void n(D d) {
            super.n(d);
            androidx.loader.content.c<D> cVar = this.q;
            if (cVar != null) {
                cVar.v();
                this.q = null;
            }
        }

        androidx.loader.content.c<D> o(boolean z) {
            if (b.c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.n.c();
            this.n.b();
            C0062b<D> c0062b = this.p;
            if (c0062b != null) {
                m(c0062b);
                if (z) {
                    c0062b.d();
                }
            }
            this.n.A(this);
            if ((c0062b == null || c0062b.c()) && !z) {
                return this.n;
            }
            this.n.v();
            return this.q;
        }

        public void p(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.l);
            printWriter.print(" mArgs=");
            printWriter.println(this.m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.n);
            this.n.h(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.p);
                this.p.b(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(q().e(f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(g());
        }

        androidx.loader.content.c<D> q() {
            return this.n;
        }

        void r() {
            l lVar = this.o;
            C0062b<D> c0062b = this.p;
            if (lVar == null || c0062b == null) {
                return;
            }
            super.m(c0062b);
            h(lVar, c0062b);
        }

        androidx.loader.content.c<D> s(l lVar, androidx.loader.a.a.InterfaceC0061a<D> interfaceC0061a) {
            C0062b<D> c0062b = new C0062b<>(this.n, interfaceC0061a);
            h(lVar, c0062b);
            C0062b<D> c0062b2 = this.p;
            if (c0062b2 != null) {
                m(c0062b2);
            }
            this.o = lVar;
            this.p = c0062b;
            return this.n;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.l);
            sb.append(" : ");
            androidx.core.util.b.a(this.n, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.loader.a.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    static class C0062b<D> implements r<D> {
        private final androidx.loader.content.c<D> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.loader.a.a.InterfaceC0061a<D> f1433b;
        private boolean c = false;

        C0062b(androidx.loader.content.c<D> cVar, androidx.loader.a.a.InterfaceC0061a<D> interfaceC0061a) {
            this.a = cVar;
            this.f1433b = interfaceC0061a;
        }

        @Override // androidx.lifecycle.r
        public void a(D d) {
            if (b.c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.a + ": " + this.a.e(d));
            }
            this.f1433b.a(this.a, d);
            this.c = true;
        }

        public void b(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.c);
        }

        boolean c() {
            return this.c;
        }

        void d() {
            if (this.c) {
                if (b.c) {
                    Log.v("LoaderManager", "  Resetting: " + this.a);
                }
                this.f1433b.c(this.a);
            }
        }

        public String toString() {
            return this.f1433b.toString();
        }
    }

    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    static class c extends y {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final z.b f1434e = new a();
        private h<a> c = new h<>();
        private boolean d = false;

        /* JADX INFO: compiled from: LoaderManagerImpl.java */
        static class a implements z.b {
            a() {
            }

            @Override // androidx.lifecycle.z.b
            public <T extends y> T a(Class<T> cls) {
                return new c();
            }
        }

        c() {
        }

        static c h(a0 a0Var) {
            return (c) new z(a0Var, f1434e).a(c.class);
        }

        @Override // androidx.lifecycle.y
        protected void d() {
            super.d();
            int iJ = this.c.j();
            for (int i = 0; i < iJ; i++) {
                this.c.k(i).o(true);
            }
            this.c.b();
        }

        public void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.c.j() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.c.j(); i++) {
                    a aVarK = this.c.k(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.c.h(i));
                    printWriter.print(": ");
                    printWriter.println(aVarK.toString());
                    aVarK.p(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void g() {
            this.d = false;
        }

        <D> a<D> i(int i) {
            return this.c.e(i);
        }

        boolean j() {
            return this.d;
        }

        void k() {
            int iJ = this.c.j();
            for (int i = 0; i < iJ; i++) {
                this.c.k(i).r();
            }
        }

        void l(int i, a aVar) {
            this.c.i(i, aVar);
        }

        void m() {
            this.d = true;
        }
    }

    b(l lVar, a0 a0Var) {
        this.a = lVar;
        this.f1432b = c.h(a0Var);
    }

    private <D> androidx.loader.content.c<D> e(int i, Bundle bundle, androidx.loader.a.a.InterfaceC0061a<D> interfaceC0061a, androidx.loader.content.c<D> cVar) {
        try {
            this.f1432b.m();
            androidx.loader.content.c<D> cVarB = interfaceC0061a.b(i, bundle);
            if (cVarB == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (cVarB.getClass().isMemberClass() && !Modifier.isStatic(cVarB.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + cVarB);
            }
            a aVar = new a(i, bundle, cVarB, cVar);
            if (c) {
                Log.v("LoaderManager", "  Created new loader " + aVar);
            }
            this.f1432b.l(i, aVar);
            this.f1432b.g();
            return aVar.s(this.a, interfaceC0061a);
        } catch (Throwable th) {
            this.f1432b.g();
            throw th;
        }
    }

    @Override // androidx.loader.a.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f1432b.f(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.a.a
    public <D> androidx.loader.content.c<D> c(int i, Bundle bundle, androidx.loader.a.a.InterfaceC0061a<D> interfaceC0061a) {
        if (this.f1432b.j()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a<D> aVarI = this.f1432b.i(i);
        if (c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (aVarI == null) {
            return e(i, bundle, interfaceC0061a, null);
        }
        if (c) {
            Log.v("LoaderManager", "  Re-using existing loader " + aVarI);
        }
        return aVarI.s(this.a, interfaceC0061a);
    }

    @Override // androidx.loader.a.a
    public void d() {
        this.f1432b.k();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        androidx.core.util.b.a(this.a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
