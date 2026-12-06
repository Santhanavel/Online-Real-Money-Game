package androidx.loader.content;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: Loader.java */
/* JADX INFO: loaded from: classes.dex */
public class c<D> {
    int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    InterfaceC0064c<D> f1441b;
    b<D> c;
    Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f1442e = false;
    boolean f = false;
    boolean g = true;
    boolean h = false;
    boolean i = false;

    /* JADX INFO: compiled from: Loader.java */
    public final class a extends ContentObserver {
        public a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            c.this.p();
        }
    }

    /* JADX INFO: compiled from: Loader.java */
    public interface b<D> {
        void a(c<D> cVar);
    }

    /* JADX INFO: renamed from: androidx.loader.content.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Loader.java */
    public interface InterfaceC0064c<D> {
        void a(c<D> cVar, D d);
    }

    public c(Context context) {
        this.d = context.getApplicationContext();
    }

    public void A(InterfaceC0064c<D> interfaceC0064c) {
        InterfaceC0064c<D> interfaceC0064c2 = this.f1441b;
        if (interfaceC0064c2 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (interfaceC0064c2 != interfaceC0064c) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.f1441b = null;
    }

    public void b() {
        this.f = true;
        n();
    }

    public boolean c() {
        return o();
    }

    public void d() {
        this.i = false;
    }

    public String e(D d) {
        StringBuilder sb = new StringBuilder(64);
        androidx.core.util.b.a(d, sb);
        sb.append("}");
        return sb.toString();
    }

    public void f() {
        b<D> bVar = this.c;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    public void g(D d) {
        InterfaceC0064c<D> interfaceC0064c = this.f1441b;
        if (interfaceC0064c != null) {
            interfaceC0064c.a(this, d);
        }
    }

    @Deprecated
    public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.a);
        printWriter.print(" mListener=");
        printWriter.println(this.f1441b);
        if (this.f1442e || this.h || this.i) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f1442e);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.h);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.i);
        }
        if (this.f || this.g) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f);
            printWriter.print(" mReset=");
            printWriter.println(this.g);
        }
    }

    public void i() {
        q();
    }

    public Context j() {
        return this.d;
    }

    public boolean k() {
        return this.f;
    }

    public boolean l() {
        return this.g;
    }

    public boolean m() {
        return this.f1442e;
    }

    protected void n() {
    }

    protected abstract boolean o();

    public void p() {
        if (this.f1442e) {
            i();
        } else {
            this.h = true;
        }
    }

    protected void q() {
    }

    protected void r() {
    }

    protected abstract void s();

    protected void t() {
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        androidx.core.util.b.a(this, sb);
        sb.append(" id=");
        sb.append(this.a);
        sb.append("}");
        return sb.toString();
    }

    public void u(int i, InterfaceC0064c<D> interfaceC0064c) {
        if (this.f1441b != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        this.f1441b = interfaceC0064c;
        this.a = i;
    }

    public void v() {
        r();
        this.g = true;
        this.f1442e = false;
        this.f = false;
        this.h = false;
        this.i = false;
    }

    public void w() {
        if (this.i) {
            p();
        }
    }

    public final void x() {
        this.f1442e = true;
        this.g = false;
        this.f = false;
        s();
    }

    public void y() {
        this.f1442e = false;
        t();
    }

    public boolean z() {
        boolean z = this.h;
        this.h = false;
        this.i |= z;
        return z;
    }
}
