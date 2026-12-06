package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class CustomTabsService extends Service {
    final Map<IBinder, IBinder.DeathRecipient> a = new u.b.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private t.a.a.b.a f1109b = new a();

    class a extends t.a.a.b.a {

        /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsService$a$a, reason: collision with other inner class name */
        class C0021a implements IBinder.DeathRecipient {
            final /* synthetic */ c a;

            C0021a(c cVar) {
                this.a = cVar;
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                CustomTabsService.this.a(this.a);
            }
        }

        a() {
        }

        @Override // t.a.a.b
        public boolean G(t.a.a.a aVar, int i, Uri uri, Bundle bundle) {
            return CustomTabsService.this.h(new c(aVar), i, uri, bundle);
        }

        @Override // t.a.a.b
        public int S0(t.a.a.a aVar, String str, Bundle bundle) {
            return CustomTabsService.this.e(new c(aVar), str, bundle);
        }

        @Override // t.a.a.b
        public boolean a1(t.a.a.a aVar) {
            c cVar = new c(aVar);
            try {
                C0021a c0021a = new C0021a(cVar);
                synchronized (CustomTabsService.this.a) {
                    aVar.asBinder().linkToDeath(c0021a, 0);
                    CustomTabsService.this.a.put(aVar.asBinder(), c0021a);
                }
                return CustomTabsService.this.d(cVar);
            } catch (RemoteException unused) {
                return false;
            }
        }

        @Override // t.a.a.b
        public Bundle g0(String str, Bundle bundle) {
            return CustomTabsService.this.b(str, bundle);
        }

        @Override // t.a.a.b
        public boolean m1(t.a.a.a aVar, Bundle bundle) {
            return CustomTabsService.this.g(new c(aVar), bundle);
        }

        @Override // t.a.a.b
        public boolean s0(long j) {
            return CustomTabsService.this.i(j);
        }

        @Override // t.a.a.b
        public boolean v1(t.a.a.a aVar, Uri uri) {
            return CustomTabsService.this.f(new c(aVar), uri);
        }

        @Override // t.a.a.b
        public boolean z(t.a.a.a aVar, Uri uri, Bundle bundle, List<Bundle> list) {
            return CustomTabsService.this.c(new c(aVar), uri, bundle, list);
        }
    }

    protected boolean a(c cVar) {
        try {
            synchronized (this.a) {
                IBinder iBinderA = cVar.a();
                iBinderA.unlinkToDeath(this.a.get(iBinderA), 0);
                this.a.remove(iBinderA);
            }
            return true;
        } catch (NoSuchElementException unused) {
            return false;
        }
    }

    protected abstract Bundle b(String str, Bundle bundle);

    protected abstract boolean c(c cVar, Uri uri, Bundle bundle, List<Bundle> list);

    protected abstract boolean d(c cVar);

    protected abstract int e(c cVar, String str, Bundle bundle);

    protected abstract boolean f(c cVar, Uri uri);

    protected abstract boolean g(c cVar, Bundle bundle);

    protected abstract boolean h(c cVar, int i, Uri uri, Bundle bundle);

    protected abstract boolean i(long j);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f1109b;
    }
}
