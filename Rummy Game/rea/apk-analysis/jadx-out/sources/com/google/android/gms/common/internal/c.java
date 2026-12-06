package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c<T extends IInterface> {
    private static final com.google.android.gms.common.d[] C = new com.google.android.gms.common.d[0];
    private volatile o1 A;
    protected AtomicInteger B;
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3563b;
    private long c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f3564e;
    private volatile String f;
    z1 g;
    private final Context h;
    private final i i;
    private final com.google.android.gms.common.f j;
    final Handler k;
    private final Object l;
    private final Object m;
    private n n;
    protected InterfaceC0224c o;
    private T p;
    private final ArrayList<j1<?>> q;
    private l1 r;
    private int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final a f3565t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final b f3566u;
    private final int v;
    private final String w;
    private volatile String x;
    private com.google.android.gms.common.b y;
    private boolean z;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    public interface a {
        void j(int i);

        void m(Bundle bundle);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    public interface b {
        void k(com.google.android.gms.common.b bVar);
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    public interface InterfaceC0224c {
        void a(com.google.android.gms.common.b bVar);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    protected class d implements InterfaceC0224c {
        public d() {
        }

        @Override // com.google.android.gms.common.internal.c.InterfaceC0224c
        public final void a(com.google.android.gms.common.b bVar) {
            if (bVar.a0()) {
                c cVar = c.this;
                cVar.d(null, cVar.G());
            } else if (c.this.f3566u != null) {
                c.this.f3566u.k(bVar);
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    public interface e {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected c(Context context, Looper looper, int i, a aVar, b bVar, String str) {
        i iVarB = i.b(context);
        com.google.android.gms.common.f fVarH = com.google.android.gms.common.f.h();
        r.k(aVar);
        r.k(bVar);
        this(context, looper, iVarB, fVarH, i, aVar, bVar, str);
    }

    static /* bridge */ /* synthetic */ void g0(c cVar, o1 o1Var) {
        cVar.A = o1Var;
        if (cVar.W()) {
            f fVar = o1Var.d;
            s.b().c(fVar == null ? null : fVar.i0());
        }
    }

    static /* bridge */ /* synthetic */ void h0(c cVar, int i) {
        int i2;
        int i3;
        synchronized (cVar.l) {
            i2 = cVar.s;
        }
        if (i2 == 3) {
            cVar.z = true;
            i3 = 5;
        } else {
            i3 = 4;
        }
        Handler handler = cVar.k;
        handler.sendMessage(handler.obtainMessage(i3, cVar.B.get(), 16));
    }

    static /* bridge */ /* synthetic */ boolean k0(c cVar, int i, int i2, IInterface iInterface) {
        synchronized (cVar.l) {
            if (cVar.s != i) {
                return false;
            }
            cVar.m0(i2, iInterface);
            return true;
        }
    }

    static /* bridge */ /* synthetic */ boolean l0(c cVar) {
        if (cVar.z || TextUtils.isEmpty(cVar.I()) || TextUtils.isEmpty(cVar.F())) {
            return false;
        }
        try {
            Class.forName(cVar.I());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(int i, T t2) {
        z1 z1Var;
        r.a((i == 4) == (t2 != null));
        synchronized (this.l) {
            this.s = i;
            this.p = t2;
            if (i == 1) {
                l1 l1Var = this.r;
                if (l1Var != null) {
                    i iVar = this.i;
                    String strC = this.g.c();
                    r.k(strC);
                    iVar.e(strC, this.g.b(), this.g.a(), l1Var, b0(), this.g.d());
                    this.r = null;
                }
            } else if (i == 2 || i == 3) {
                l1 l1Var2 = this.r;
                if (l1Var2 != null && (z1Var = this.g) != null) {
                    String strC2 = z1Var.c();
                    String strB = z1Var.b();
                    StringBuilder sb = new StringBuilder(String.valueOf(strC2).length() + 70 + String.valueOf(strB).length());
                    sb.append("Calling connect() while still connected, missing disconnect() for ");
                    sb.append(strC2);
                    sb.append(" on ");
                    sb.append(strB);
                    Log.e("GmsClient", sb.toString());
                    i iVar2 = this.i;
                    String strC3 = this.g.c();
                    r.k(strC3);
                    iVar2.e(strC3, this.g.b(), this.g.a(), l1Var2, b0(), this.g.d());
                    this.B.incrementAndGet();
                }
                l1 l1Var3 = new l1(this, this.B.get());
                this.r = l1Var3;
                z1 z1Var2 = (this.s != 3 || F() == null) ? new z1(K(), J(), false, i.a(), M()) : new z1(C().getPackageName(), F(), true, i.a(), false);
                this.g = z1Var2;
                if (z1Var2.d() && m() < 17895000) {
                    String strValueOf = String.valueOf(this.g.c());
                    throw new IllegalStateException(strValueOf.length() != 0 ? "Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(strValueOf) : new String("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: "));
                }
                i iVar3 = this.i;
                String strC4 = this.g.c();
                r.k(strC4);
                if (!iVar3.f(new s1(strC4, this.g.b(), this.g.a(), this.g.d()), l1Var3, b0(), A())) {
                    String strC5 = this.g.c();
                    String strB2 = this.g.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strC5).length() + 34 + String.valueOf(strB2).length());
                    sb2.append("unable to connect to service: ");
                    sb2.append(strC5);
                    sb2.append(" on ");
                    sb2.append(strB2);
                    Log.w("GmsClient", sb2.toString());
                    i0(16, null, this.B.get());
                }
            } else if (i == 4) {
                r.k(t2);
                O(t2);
            }
        }
    }

    protected Executor A() {
        return null;
    }

    public Bundle B() {
        return null;
    }

    public final Context C() {
        return this.h;
    }

    public int D() {
        return this.v;
    }

    protected Bundle E() {
        return new Bundle();
    }

    protected String F() {
        return null;
    }

    protected Set<Scope> G() {
        return Collections.emptySet();
    }

    public final T H() throws DeadObjectException {
        T t2;
        synchronized (this.l) {
            if (this.s == 5) {
                throw new DeadObjectException();
            }
            v();
            t2 = this.p;
            r.l(t2, "Client is connected but service is null");
        }
        return t2;
    }

    protected abstract String I();

    protected abstract String J();

    protected String K() {
        return "com.google.android.gms";
    }

    public f L() {
        o1 o1Var = this.A;
        if (o1Var == null) {
            return null;
        }
        return o1Var.d;
    }

    protected boolean M() {
        return m() >= 211700000;
    }

    public boolean N() {
        return this.A != null;
    }

    protected void O(T t2) {
        this.c = System.currentTimeMillis();
    }

    protected void P(com.google.android.gms.common.b bVar) {
        this.d = bVar.G();
        this.f3564e = System.currentTimeMillis();
    }

    protected void Q(int i) {
        this.a = i;
        this.f3563b = System.currentTimeMillis();
    }

    protected void R(int i, IBinder iBinder, Bundle bundle, int i2) {
        Handler handler = this.k;
        handler.sendMessage(handler.obtainMessage(1, i2, -1, new m1(this, i, iBinder, bundle)));
    }

    public boolean S() {
        return false;
    }

    public void T(String str) {
        this.x = str;
    }

    public void U(int i) {
        Handler handler = this.k;
        handler.sendMessage(handler.obtainMessage(6, this.B.get(), i));
    }

    protected void V(InterfaceC0224c interfaceC0224c, int i, PendingIntent pendingIntent) {
        r.l(interfaceC0224c, "Connection progress callbacks cannot be null.");
        this.o = interfaceC0224c;
        Handler handler = this.k;
        handler.sendMessage(handler.obtainMessage(3, this.B.get(), i, pendingIntent));
    }

    public boolean W() {
        return false;
    }

    public boolean a() {
        return false;
    }

    public void b() {
        this.B.incrementAndGet();
        synchronized (this.q) {
            int size = this.q.size();
            for (int i = 0; i < size; i++) {
                this.q.get(i).d();
            }
            this.q.clear();
        }
        synchronized (this.m) {
            this.n = null;
        }
        m0(1, null);
    }

    protected final String b0() {
        String str = this.w;
        return str == null ? this.h.getClass().getName() : str;
    }

    public void d(k kVar, Set<Scope> set) {
        Bundle bundleE = E();
        g gVar = new g(this.v, this.x);
        gVar.d = this.h.getPackageName();
        gVar.g = bundleE;
        if (set != null) {
            gVar.f = (Scope[]) set.toArray(new Scope[set.size()]);
        }
        if (s()) {
            Account accountY = y();
            if (accountY == null) {
                accountY = new Account("<<default account>>", "com.google");
            }
            gVar.h = accountY;
            if (kVar != null) {
                gVar.f3577e = kVar.asBinder();
            }
        } else if (S()) {
            gVar.h = y();
        }
        gVar.i = C;
        gVar.j = z();
        if (W()) {
            gVar.m = true;
        }
        try {
            synchronized (this.m) {
                n nVar = this.n;
                if (nVar != null) {
                    nVar.S(new k1(this, this.B.get()), gVar);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            U(3);
        } catch (RemoteException e3) {
            e = e3;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            R(8, null, null, this.B.get());
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            R(8, null, null, this.B.get());
        }
    }

    public void e(String str) {
        this.f = str;
        b();
    }

    public boolean f() {
        boolean z;
        synchronized (this.l) {
            int i = this.s;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    public String g() {
        z1 z1Var;
        if (!isConnected() || (z1Var = this.g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return z1Var.b();
    }

    public void h(InterfaceC0224c interfaceC0224c) {
        r.l(interfaceC0224c, "Connection progress callbacks cannot be null.");
        this.o = interfaceC0224c;
        m0(2, null);
    }

    public void i(e eVar) {
        eVar.a();
    }

    protected final void i0(int i, Bundle bundle, int i2) {
        Handler handler = this.k;
        handler.sendMessage(handler.obtainMessage(7, i2, -1, new n1(this, i, null)));
    }

    public boolean isConnected() {
        boolean z;
        synchronized (this.l) {
            z = this.s == 4;
        }
        return z;
    }

    public void j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i;
        T t2;
        n nVar;
        synchronized (this.l) {
            i = this.s;
            t2 = this.p;
        }
        synchronized (this.m) {
            nVar = this.n;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i == 1) {
            printWriter.print("DISCONNECTED");
        } else if (i == 2) {
            printWriter.print("REMOTE_CONNECTING");
        } else if (i == 3) {
            printWriter.print("LOCAL_CONNECTING");
        } else if (i == 4) {
            printWriter.print("CONNECTED");
        } else if (i != 5) {
            printWriter.print("UNKNOWN");
        } else {
            printWriter.print("DISCONNECTING");
        }
        printWriter.append(" mService=");
        if (t2 == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) I()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(t2.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (nVar == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(nVar.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.c > 0) {
            PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j = this.c;
            String str2 = simpleDateFormat.format(new Date(j));
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 21);
            sb.append(j);
            sb.append(" ");
            sb.append(str2);
            printWriterAppend.println(sb.toString());
        }
        if (this.f3563b > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i2 = this.a;
            if (i2 == 1) {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            } else if (i2 == 2) {
                printWriter.append("CAUSE_NETWORK_LOST");
            } else if (i2 != 3) {
                printWriter.append((CharSequence) String.valueOf(i2));
            } else {
                printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
            }
            PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
            long j2 = this.f3563b;
            String str3 = simpleDateFormat.format(new Date(j2));
            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 21);
            sb2.append(j2);
            sb2.append(" ");
            sb2.append(str3);
            printWriterAppend2.println(sb2.toString());
        }
        if (this.f3564e > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) com.google.android.gms.common.api.b.a(this.d));
            PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
            long j3 = this.f3564e;
            String str4 = simpleDateFormat.format(new Date(j3));
            StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 21);
            sb3.append(j3);
            sb3.append(" ");
            sb3.append(str4);
            printWriterAppend3.println(sb3.toString());
        }
    }

    public boolean k() {
        return true;
    }

    public int m() {
        return com.google.android.gms.common.f.a;
    }

    public final com.google.android.gms.common.d[] n() {
        o1 o1Var = this.A;
        if (o1Var == null) {
            return null;
        }
        return o1Var.f3591b;
    }

    public String q() {
        return this.f;
    }

    public Intent r() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public boolean s() {
        return false;
    }

    public void u() {
        int iJ = this.j.j(this.h, m());
        if (iJ == 0) {
            h(new d());
        } else {
            m0(1, null);
            V(new d(), iJ, null);
        }
    }

    protected final void v() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    protected abstract T w(IBinder iBinder);

    protected boolean x() {
        return false;
    }

    public Account y() {
        return null;
    }

    public com.google.android.gms.common.d[] z() {
        return C;
    }

    protected c(Context context, Looper looper, i iVar, com.google.android.gms.common.f fVar, int i, a aVar, b bVar, String str) {
        this.f = null;
        this.l = new Object();
        this.m = new Object();
        this.q = new ArrayList<>();
        this.s = 1;
        this.y = null;
        this.z = false;
        this.A = null;
        this.B = new AtomicInteger(0);
        r.l(context, "Context must not be null");
        this.h = context;
        r.l(looper, "Looper must not be null");
        r.l(iVar, "Supervisor must not be null");
        this.i = iVar;
        r.l(fVar, "API availability must not be null");
        this.j = fVar;
        this.k = new i1(this, looper);
        this.v = i;
        this.f3565t = aVar;
        this.f3566u = bVar;
        this.w = str;
    }
}
