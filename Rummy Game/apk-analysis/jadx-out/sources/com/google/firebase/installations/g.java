package com.google.firebase.installations;

import android.text.TextUtils;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.tasks.Task;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FirebaseInstallations.java */
/* JADX INFO: loaded from: classes2.dex */
public class g implements h {
    private static final Object m = new Object();
    private static final ThreadFactory n = new a();
    private final com.google.firebase.h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.installations.remote.c f4718b;
    private final PersistedInstallation c;
    private final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.installations.local.b f4719e;
    private final l f;
    private final Object g;
    private final ExecutorService h;
    private final ExecutorService i;
    private String j;
    private Set<com.google.firebase.installations.o.a> k;
    private final List<m> l;

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    class a implements ThreadFactory {
        private final AtomicInteger a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.a.getAndIncrement())));
        }
    }

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f4720b;

        static {
            int[] iArr = new int[TokenResult.ResponseCode.values().length];
            f4720b = iArr;
            try {
                iArr[TokenResult.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4720b[TokenResult.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4720b[TokenResult.ResponseCode.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[InstallationResponse.ResponseCode.values().length];
            a = iArr2;
            try {
                iArr2[InstallationResponse.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[InstallationResponse.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    g(com.google.firebase.h hVar, com.google.firebase.m.b<com.google.firebase.heartbeatinfo.j> bVar) {
        this(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), n), hVar, new com.google.firebase.installations.remote.c(hVar.j(), bVar), new PersistedInstallation(hVar), n.c(), new com.google.firebase.installations.local.b(hVar), new l());
    }

    private synchronized void A(com.google.firebase.installations.local.c cVar, com.google.firebase.installations.local.c cVar2) {
        if (this.k.size() != 0 && !cVar.d().equals(cVar2.d())) {
            Iterator<com.google.firebase.installations.o.a> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().a(cVar2.d());
            }
        }
    }

    private Task<k> c() {
        com.google.android.gms.tasks.f fVar = new com.google.android.gms.tasks.f();
        e(new i(this.d, fVar));
        return fVar.a();
    }

    private Task<String> d() {
        com.google.android.gms.tasks.f fVar = new com.google.android.gms.tasks.f();
        e(new j(fVar));
        return fVar.a();
    }

    private void e(m mVar) {
        synchronized (this.g) {
            this.l.add(mVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void r(boolean z) {
        com.google.firebase.installations.local.c cVarW;
        com.google.firebase.installations.local.c cVarN = n();
        try {
            if (cVarN.i() || cVarN.l()) {
                cVarW = w(cVarN);
            } else {
                if (!z && !this.d.f(cVarN)) {
                    return;
                }
                cVarW = h(cVarN);
            }
            q(cVarW);
            A(cVarN, cVarW);
            if (cVarW.k()) {
                z(cVarW.d());
            }
            if (cVarW.i()) {
                x(new FirebaseInstallationsException(FirebaseInstallationsException.Status.BAD_CONFIG));
            } else if (cVarW.j()) {
                x(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                y(cVarW);
            }
        } catch (FirebaseInstallationsException e2) {
            x(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void t(final boolean z) {
        com.google.firebase.installations.local.c cVarO = o();
        if (z) {
            cVarO = cVarO.p();
        }
        y(cVarO);
        this.i.execute(new Runnable() { // from class: com.google.firebase.installations.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.r(z);
            }
        });
    }

    private com.google.firebase.installations.local.c h(com.google.firebase.installations.local.c cVar) throws FirebaseInstallationsException {
        TokenResult tokenResultE = this.f4718b.e(i(), cVar.d(), p(), cVar.f());
        int i = b.f4720b[tokenResultE.b().ordinal()];
        if (i == 1) {
            return cVar.o(tokenResultE.c(), tokenResultE.d(), this.d.b());
        }
        if (i == 2) {
            return cVar.q("BAD CONFIG");
        }
        if (i != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        z(null);
        return cVar.r();
    }

    private synchronized String k() {
        return this.j;
    }

    public static g l() {
        return m(com.google.firebase.h.l());
    }

    public static g m(com.google.firebase.h hVar) {
        r.b(hVar != null, "Null is not a valid value of FirebaseApp.");
        return (g) hVar.h(h.class);
    }

    private com.google.firebase.installations.local.c n() {
        com.google.firebase.installations.local.c cVarD;
        synchronized (m) {
            f fVarA = f.a(this.a.j(), "generatefid.lock");
            try {
                cVarD = this.c.d();
                if (fVarA != null) {
                    fVarA.b();
                }
            } catch (Throwable th) {
                if (fVarA != null) {
                    fVarA.b();
                }
                throw th;
            }
        }
        return cVarD;
    }

    private com.google.firebase.installations.local.c o() {
        com.google.firebase.installations.local.c cVarD;
        synchronized (m) {
            f fVarA = f.a(this.a.j(), "generatefid.lock");
            try {
                cVarD = this.c.d();
                if (cVarD.j()) {
                    String strV = v(cVarD);
                    PersistedInstallation persistedInstallation = this.c;
                    cVarD = cVarD.t(strV);
                    persistedInstallation.b(cVarD);
                }
                if (fVarA != null) {
                    fVarA.b();
                }
            } catch (Throwable th) {
                if (fVarA != null) {
                    fVarA.b();
                }
                throw th;
            }
        }
        return cVarD;
    }

    private void q(com.google.firebase.installations.local.c cVar) {
        synchronized (m) {
            f fVarA = f.a(this.a.j(), "generatefid.lock");
            try {
                this.c.b(cVar);
                if (fVarA != null) {
                    fVarA.b();
                }
            } catch (Throwable th) {
                if (fVarA != null) {
                    fVarA.b();
                }
                throw th;
            }
        }
    }

    private void u() {
        r.h(j(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        r.h(p(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        r.h(i(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        r.b(n.h(j()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        r.b(n.g(i()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String v(com.google.firebase.installations.local.c cVar) {
        if ((!this.a.n().equals("CHIME_ANDROID_SDK") && !this.a.v()) || !cVar.m()) {
            return this.f.a();
        }
        String strF = this.f4719e.f();
        return TextUtils.isEmpty(strF) ? this.f.a() : strF;
    }

    private com.google.firebase.installations.local.c w(com.google.firebase.installations.local.c cVar) throws FirebaseInstallationsException {
        InstallationResponse installationResponseD = this.f4718b.d(i(), cVar.d(), p(), j(), (cVar.d() == null || cVar.d().length() != 11) ? null : this.f4719e.i());
        int i = b.a[installationResponseD.e().ordinal()];
        if (i == 1) {
            return cVar.s(installationResponseD.c(), installationResponseD.d(), this.d.b(), installationResponseD.b().c(), installationResponseD.b().d());
        }
        if (i == 2) {
            return cVar.q("BAD CONFIG");
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    private void x(Exception exc) {
        synchronized (this.g) {
            Iterator<m> it = this.l.iterator();
            while (it.hasNext()) {
                if (it.next().a(exc)) {
                    it.remove();
                }
            }
        }
    }

    private void y(com.google.firebase.installations.local.c cVar) {
        synchronized (this.g) {
            Iterator<m> it = this.l.iterator();
            while (it.hasNext()) {
                if (it.next().b(cVar)) {
                    it.remove();
                }
            }
        }
    }

    private synchronized void z(String str) {
        this.j = str;
    }

    @Override // com.google.firebase.installations.h
    public Task<String> a() {
        u();
        String strK = k();
        if (strK != null) {
            return com.google.android.gms.tasks.h.f(strK);
        }
        Task<String> taskD = d();
        this.h.execute(new Runnable() { // from class: com.google.firebase.installations.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.s();
            }
        });
        return taskD;
    }

    @Override // com.google.firebase.installations.h
    public Task<k> b(final boolean z) {
        u();
        Task<k> taskC = c();
        this.h.execute(new Runnable() { // from class: com.google.firebase.installations.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.t(z);
            }
        });
        return taskC;
    }

    String i() {
        return this.a.o().b();
    }

    String j() {
        return this.a.o().c();
    }

    String p() {
        return this.a.o().g();
    }

    public /* synthetic */ void s() {
        t(false);
    }

    g(ExecutorService executorService, com.google.firebase.h hVar, com.google.firebase.installations.remote.c cVar, PersistedInstallation persistedInstallation, n nVar, com.google.firebase.installations.local.b bVar, l lVar) {
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = hVar;
        this.f4718b = cVar;
        this.c = persistedInstallation;
        this.d = nVar;
        this.f4719e = bVar;
        this.f = lVar;
        this.h = executorService;
        this.i = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), n);
    }
}
