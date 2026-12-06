package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.IInterface;
import android.text.TextUtils;
import android.util.Log;
import com.amazon.identity.auth.device.AuthError;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class k {
    private static final String a = "k";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static String f5813b = "7cac391937981b6134bdce1fd9834c253181f5abf91ded6078210d0f91ace360";
    private static String c = "2f19adeb284eb36f7f07786152b9a1d14b21653203ad0b04ebbf9c73ab6d7625";
    private static Object d = new Object();

    class a implements b2 {
        final /* synthetic */ c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j f5814b;
        final /* synthetic */ Intent c;
        final /* synthetic */ CountDownLatch d;

        a(k kVar, c cVar, j jVar, Intent intent, CountDownLatch countDownLatch) {
            this.a = cVar;
            this.f5814b = jVar;
            this.c = intent;
            this.d = countDownLatch;
        }

        @Override // defpackage.b2
        public void a(IInterface iInterface) {
            this.a.j(iInterface);
            this.a.g(this.f5814b);
            this.a.i(this.c);
            this.d.countDown();
        }

        @Override // defpackage.b2
        public void b(AuthError authError) {
            this.a.j(null);
            this.a.g(null);
            this.a.i(null);
            q1.i(k.a, "Bind - error");
            this.d.countDown();
        }
    }

    static class b {
        static c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static long f5815b;

        public static c a() {
            return a;
        }

        static void b(c cVar) {
            a = cVar;
            f5815b = cVar == null ? 0L : new Date().getTime();
        }

        static boolean c() {
            return a == null || new Date().getTime() > f5815b + 86400000;
        }
    }

    class c {
        private final s1 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IInterface f5816b;
        private j c;
        private Intent d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ResolveInfo f5817e;

        public c(k kVar, s1 s1Var, IInterface iInterface, j jVar, boolean z, ResolveInfo resolveInfo, Intent intent) {
            this.a = s1Var;
            this.f5816b = iInterface;
            g(jVar);
            this.f5817e = resolveInfo;
            this.d = intent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ResolveInfo c() {
            return this.f5817e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(j jVar) {
            this.c = jVar;
        }

        public j a() {
            return this.c;
        }

        public Intent b() {
            return this.d;
        }

        public IInterface e() {
            return this.f5816b;
        }

        public s1 f() {
            return this.a;
        }

        public void i(Intent intent) {
            this.d = intent;
        }

        public void j(IInterface iInterface) {
            this.f5816b = iInterface;
        }
    }

    public static void f(Context context) {
        synchronized (d) {
            q1.i(a, "Unbinding Highest Versioned Service");
            c cVarA = b.a();
            if (cVarA != null && cVarA.a() != null) {
                g(context, cVarA.a(), cVarA.b());
                cVarA.j(null);
                cVarA.g(null);
                cVarA.i(null);
            }
        }
    }

    public static void g(Context context, ServiceConnection serviceConnection, Intent intent) {
        String packageName = intent != null ? intent.getComponent().getPackageName() : null;
        q1.a(a, "Unbinding pkg=" + packageName);
        if (serviceConnection != null) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException unused) {
                Log.w(a, String.format("IllegalArgumentException is received during unbinding from %s. Ignored.", packageName));
            }
        }
    }

    private static boolean i(Context context, Signature[] signatureArr) {
        String str;
        Signature signature;
        if (k1.f(context)) {
            q1.i(a, "Attempting to check fingerprint in development environment");
            str = f5813b;
            signature = signatureArr[0];
        } else {
            q1.i(a, "Attempting to check fingerprint in production environment");
            str = c;
            signature = signatureArr[0];
        }
        return j(str, signature);
    }

    static boolean j(String str, Signature signature) {
        String str2;
        String message;
        String str3;
        try {
            String strA = m1.a(signature, ce.SHA_256);
            q1.b(a, "Expected fingerprint", "Fingerprint=" + str);
            q1.b(a, "Extracted fingerprint", "Fingerprint=" + strA);
            return str.equals(strA);
        } catch (IOException e2) {
            str2 = a;
            message = e2.getMessage();
            str3 = "IOException getting Fingerprint. ";
            q1.b(str2, str3, message);
            return false;
        } catch (NoSuchAlgorithmException e3) {
            str2 = a;
            message = e3.getMessage();
            str3 = "NoSuchAlgorithmException getting Fingerprint. ";
            q1.b(str2, str3, message);
            return false;
        } catch (CertificateException e4) {
            str2 = a;
            message = e4.getMessage();
            str3 = "CertificateException getting Fingerprint. ";
            q1.b(str2, str3, message);
            return false;
        }
    }

    public static void k(Context context) {
        synchronized (d) {
            q1.i(a, "Clearing Highest Versioned Service");
            c cVarA = b.a();
            if (cVarA != null) {
                g(context, cVarA.a(), cVarA.b());
                b.b(null);
            }
        }
    }

    c a(List<c> list) {
        q1.i(a, "Number of MAP services to compare = " + list.size());
        c cVar = null;
        for (c cVar2 : list) {
            if (cVar == null || cVar2.f().a(cVar.f()) > 0) {
                cVar = cVar2;
            }
        }
        return cVar;
    }

    protected IInterface b(Context context, boolean z) throws AuthError {
        c cVarA;
        if (e1.b()) {
            q1.h(a, "getAuthorizationServiceInstance started on main thread");
            throw new IllegalStateException("getAuthorizationServiceInstance started on main thread");
        }
        q1.a(a, "getAuthorizationServiceInstance");
        synchronized (d) {
            try {
                if (z) {
                    cVarA = b.a();
                    if (cVarA != null) {
                        g(context, cVarA.a(), cVarA.b());
                        b.b(null);
                    }
                } else {
                    c cVarA2 = b.a();
                    if (cVarA2 != null) {
                        g(context, cVarA2.a(), cVarA2.b());
                        if (h(context)) {
                            return cVarA2.e();
                        }
                        b.b(null);
                    }
                    cVarA = null;
                }
                PackageManager packageManager = context.getPackageManager();
                Intent intent = new Intent();
                intent.setAction("com.amazon.identity.auth.device.authorization.MapAuthorizationService");
                List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                q1.i(a, "Number of services found : " + listQueryIntentServices.size());
                List<c> listD = d(context, listQueryIntentServices, cVarA);
                synchronized (d) {
                    b.b(a(listD));
                    if (b.a() == null) {
                        q1.i(a, "Returning no service to use");
                        return null;
                    }
                    h(context);
                    q1.i(a, "Returning service to use");
                    c cVarA3 = b.a();
                    return cVarA3 != null ? cVarA3.e() : null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    List<c> d(Context context, List<ResolveInfo> list, c cVar) throws AuthError {
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : list) {
            if (cVar == null || !resolveInfo.serviceInfo.applicationInfo.packageName.equals(cVar.f5817e.serviceInfo.applicationInfo.packageName)) {
                try {
                    q1.i(a, "Verifying signature for pkg=" + resolveInfo.serviceInfo.applicationInfo.packageName);
                    Signature[] signatureArr = context.getPackageManager().getPackageInfo(resolveInfo.serviceInfo.applicationInfo.packageName, 64).signatures;
                    if (signatureArr.length != 1) {
                        q1.b(a, "Security count failure", "Signature count (" + signatureArr.length + ") is incorrect.");
                    } else if (i(context, signatureArr)) {
                        ComponentName componentName = new ComponentName(resolveInfo.serviceInfo.applicationInfo.packageName, resolveInfo.serviceInfo.name);
                        Bundle bundle = context.getPackageManager().getServiceInfo(componentName, 128).metaData;
                        if (bundle != null) {
                            boolean z = bundle.getBoolean("map.primary");
                            String string = bundle.getString("map.version");
                            if (!TextUtils.isEmpty(string) || z) {
                                arrayList.add(new c(this, z ? s1.c : new s1(string), null, new j(), z, resolveInfo, new Intent().setComponent(componentName)));
                            }
                        }
                    } else {
                        q1.b(a, "Security check failure", "Signature is incorrect.");
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    q1.b(a, "NameNotFoundException.", "msg=" + e2.getMessage());
                }
            } else {
                q1.i(a, "Ignoring previous service =" + resolveInfo.serviceInfo.name);
            }
        }
        return arrayList;
    }

    public a2 e(Context context, boolean z) throws AuthError {
        q1.i(a, "Attempting to retrieve remote Android service. Ignore cached service=" + z);
        return (a2) b(context, z);
    }

    boolean h(Context context) throws AuthError {
        if (b.c()) {
            return false;
        }
        c cVarA = b.a();
        ServiceInfo serviceInfo = cVarA.c().serviceInfo;
        ComponentName componentName = new ComponentName(serviceInfo.applicationInfo.packageName, serviceInfo.name);
        Intent intent = new Intent();
        intent.setComponent(componentName);
        j jVar = new j();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        jVar.c(new a(this, cVarA, jVar, intent, countDownLatch));
        if (context.bindService(intent, jVar, 5)) {
            try {
                q1.i(a, "Awaiting latch");
                if (!countDownLatch.await(10L, TimeUnit.SECONDS)) {
                    q1.j(a, "Unable to establish bind within timelimit = 10");
                    b.b(null);
                    throw new AuthError("Binding to authorization service has timed out!", AuthError.ERROR_TYPE.ERROR_THREAD);
                }
            } catch (InterruptedException e2) {
                q1.b(a, "InterruptedException", "msg+=" + e2.getMessage());
                b.b(null);
                throw new AuthError("Binding to authorization service has timed out!", e2, AuthError.ERROR_TYPE.ERROR_THREAD);
            }
        } else {
            b.b(null);
            q1.j(a, "Bind Service " + intent.getComponent().flattenToString() + "unsuccessful");
        }
        return true;
    }
}
