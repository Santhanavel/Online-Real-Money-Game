package androidx.media;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class MediaBrowserServiceCompat extends Service {
    static final boolean f = Log.isLoggable("MBServiceCompat", 3);
    private g a;
    f c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    MediaSessionCompat.Token f1447e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final u.b.a<IBinder, f> f1446b = new u.b.a<>();
    final q d = new q();

    class a extends m<List<MediaBrowserCompat.MediaItem>> {
        final /* synthetic */ f f;
        final /* synthetic */ String g;
        final /* synthetic */ Bundle h;
        final /* synthetic */ Bundle i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object obj, f fVar, String str, Bundle bundle, Bundle bundle2) {
            super(obj);
            this.f = fVar;
            this.g = str;
            this.h = bundle;
            this.i = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.MediaBrowserServiceCompat.m
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(List<MediaBrowserCompat.MediaItem> list) {
            if (MediaBrowserServiceCompat.this.f1446b.get(this.f.c.asBinder()) != this.f) {
                if (MediaBrowserServiceCompat.f) {
                    Log.d("MBServiceCompat", "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + this.f.a + " id=" + this.g);
                    return;
                }
                return;
            }
            if ((a() & 1) != 0) {
                list = MediaBrowserServiceCompat.this.b(list, this.h);
            }
            try {
                this.f.c.a(this.g, list, this.h, this.i);
            } catch (RemoteException unused) {
                Log.w("MBServiceCompat", "Calling onLoadChildren() failed for id=" + this.g + " package=" + this.f.a);
            }
        }
    }

    class b extends m<MediaBrowserCompat.MediaItem> {
        final /* synthetic */ t.a.b.a.b f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(MediaBrowserServiceCompat mediaBrowserServiceCompat, Object obj, t.a.b.a.b bVar) {
            super(obj);
            this.f = bVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.MediaBrowserServiceCompat.m
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(MediaBrowserCompat.MediaItem mediaItem) {
            if ((a() & 2) != 0) {
                this.f.b(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("media_item", mediaItem);
            this.f.b(0, bundle);
        }
    }

    class c extends m<List<MediaBrowserCompat.MediaItem>> {
        final /* synthetic */ t.a.b.a.b f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(MediaBrowserServiceCompat mediaBrowserServiceCompat, Object obj, t.a.b.a.b bVar) {
            super(obj);
            this.f = bVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.MediaBrowserServiceCompat.m
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(List<MediaBrowserCompat.MediaItem> list) {
            if ((a() & 4) != 0 || list == null) {
                this.f.b(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArray("search_results", (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
            this.f.b(0, bundle);
        }
    }

    class d extends m<Bundle> {
        final /* synthetic */ t.a.b.a.b f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(MediaBrowserServiceCompat mediaBrowserServiceCompat, Object obj, t.a.b.a.b bVar) {
            super(obj);
            this.f = bVar;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.m
        void c(Bundle bundle) {
            this.f.b(-1, bundle);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.MediaBrowserServiceCompat.m
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(Bundle bundle) {
            this.f.b(0, bundle);
        }
    }

    public static final class e {
        public abstract Bundle a();

        public abstract String b();
    }

    private class f implements IBinder.DeathRecipient {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bundle f1448b;
        public final o c;
        public final HashMap<String, List<androidx.core.util.d<IBinder, Bundle>>> d = new HashMap<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public e f1449e;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = f.this;
                MediaBrowserServiceCompat.this.f1446b.remove(fVar.c.asBinder());
            }
        }

        f(String str, int i, int i2, Bundle bundle, o oVar) {
            this.a = str;
            new androidx.media.e(str, i, i2);
            this.f1448b = bundle;
            this.c = oVar;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            MediaBrowserServiceCompat.this.d.post(new a());
        }
    }

    interface g {
        void a();

        IBinder d(Intent intent);
    }

    class h implements g, androidx.media.b.d {
        final List<Bundle> a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1450b;
        Messenger c;

        class a extends m<List<MediaBrowserCompat.MediaItem>> {
            final /* synthetic */ androidx.media.b.c f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h hVar, Object obj, androidx.media.b.c cVar) {
                super(obj);
                this.f = cVar;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.m
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void d(List<MediaBrowserCompat.MediaItem> list) {
                ArrayList arrayList;
                if (list != null) {
                    arrayList = new ArrayList();
                    for (MediaBrowserCompat.MediaItem mediaItem : list) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaItem.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                } else {
                    arrayList = null;
                }
                this.f.b(arrayList);
            }
        }

        h() {
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void a() {
            Object objA = androidx.media.b.a(MediaBrowserServiceCompat.this, this);
            this.f1450b = objA;
            androidx.media.b.c(objA);
        }

        @Override // androidx.media.b.d
        public void c(String str, androidx.media.b.c<List<Parcel>> cVar) {
            MediaBrowserServiceCompat.this.f(str, new a(this, str, cVar));
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public IBinder d(Intent intent) {
            return androidx.media.b.b(this.f1450b, intent);
        }

        @Override // androidx.media.b.d
        public androidx.media.b.a f(String str, int i, Bundle bundle) {
            Bundle bundleA;
            if (bundle == null || bundle.getInt("extra_client_version", 0) == 0) {
                bundleA = null;
            } else {
                bundle.remove("extra_client_version");
                this.c = new Messenger(MediaBrowserServiceCompat.this.d);
                bundleA = new Bundle();
                bundleA.putInt("extra_service_version", 2);
                androidx.core.app.f.b(bundleA, "extra_messenger", this.c.getBinder());
                MediaSessionCompat.Token token = MediaBrowserServiceCompat.this.f1447e;
                if (token != null) {
                    android.support.v4.media.session.b bVarC = token.c();
                    androidx.core.app.f.b(bundleA, "extra_session_binder", bVarC == null ? null : bVarC.asBinder());
                } else {
                    this.a.add(bundleA);
                }
            }
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.c = mediaBrowserServiceCompat.new f(str, -1, i, bundle, null);
            e eVarE = MediaBrowserServiceCompat.this.e(str, i, bundle);
            MediaBrowserServiceCompat.this.c = null;
            if (eVarE == null) {
                return null;
            }
            if (bundleA == null) {
                bundleA = eVarE.a();
            } else if (eVarE.a() != null) {
                bundleA.putAll(eVarE.a());
            }
            return new androidx.media.b.a(eVarE.b(), bundleA);
        }
    }

    class i extends h implements androidx.media.c.b {

        class a extends m<MediaBrowserCompat.MediaItem> {
            final /* synthetic */ androidx.media.b.c f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i iVar, Object obj, androidx.media.b.c cVar) {
                super(obj);
                this.f = cVar;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.m
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void d(MediaBrowserCompat.MediaItem mediaItem) {
                if (mediaItem == null) {
                    this.f.b(null);
                    return;
                }
                Parcel parcelObtain = Parcel.obtain();
                mediaItem.writeToParcel(parcelObtain, 0);
                this.f.b(parcelObtain);
            }
        }

        i() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public void a() {
            Object objA = androidx.media.c.a(MediaBrowserServiceCompat.this, this);
            this.f1450b = objA;
            androidx.media.b.c(objA);
        }

        @Override // androidx.media.c.b
        public void b(String str, androidx.media.b.c<Parcel> cVar) {
            MediaBrowserServiceCompat.this.h(str, new a(this, str, cVar));
        }
    }

    class j extends i implements androidx.media.d.c {

        class a extends m<List<MediaBrowserCompat.MediaItem>> {
            final /* synthetic */ androidx.media.d.b f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(j jVar, Object obj, androidx.media.d.b bVar) {
                super(obj);
                this.f = bVar;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.m
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void d(List<MediaBrowserCompat.MediaItem> list) {
                ArrayList arrayList;
                if (list != null) {
                    arrayList = new ArrayList();
                    for (MediaBrowserCompat.MediaItem mediaItem : list) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaItem.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                } else {
                    arrayList = null;
                }
                this.f.b(arrayList, a());
            }
        }

        j() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.i, androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public void a() {
            Object objA = androidx.media.d.a(MediaBrowserServiceCompat.this, this);
            this.f1450b = objA;
            androidx.media.b.c(objA);
        }

        @Override // androidx.media.d.c
        public void e(String str, androidx.media.d.b bVar, Bundle bundle) {
            MediaBrowserServiceCompat.this.g(str, new a(this, str, bVar), bundle);
        }
    }

    class k extends j {
        k(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
            super();
        }
    }

    class l implements g {
        private Messenger a;

        l() {
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void a() {
            this.a = new Messenger(MediaBrowserServiceCompat.this.d);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public IBinder d(Intent intent) {
            if ("android.media.browse.MediaBrowserService".equals(intent.getAction())) {
                return this.a.getBinder();
            }
            return null;
        }
    }

    public static class m<T> {
        private final Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f1453b;
        private boolean c;
        private boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1454e;

        m(Object obj) {
            this.a = obj;
        }

        int a() {
            return this.f1454e;
        }

        boolean b() {
            return this.f1453b || this.c || this.d;
        }

        void c(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.a);
        }

        abstract void d(T t2);

        public void e(Bundle bundle) {
            if (!this.c && !this.d) {
                this.d = true;
                c(bundle);
            } else {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.a);
            }
        }

        public void f(T t2) {
            if (!this.c && !this.d) {
                this.c = true;
                d(t2);
            } else {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.a);
            }
        }

        void g(int i) {
            this.f1454e = i;
        }
    }

    private class n {

        class a implements Runnable {
            final /* synthetic */ o a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f1455b;
            final /* synthetic */ int c;
            final /* synthetic */ int d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Bundle f1456e;

            a(o oVar, String str, int i, int i2, Bundle bundle) {
                this.a = oVar;
                this.f1455b = str;
                this.c = i;
                this.d = i2;
                this.f1456e = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.a.asBinder();
                MediaBrowserServiceCompat.this.f1446b.remove(iBinderAsBinder);
                f fVar = MediaBrowserServiceCompat.this.new f(this.f1455b, this.c, this.d, this.f1456e, this.a);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat.c = fVar;
                e eVarE = mediaBrowserServiceCompat.e(this.f1455b, this.d, this.f1456e);
                fVar.f1449e = eVarE;
                MediaBrowserServiceCompat mediaBrowserServiceCompat2 = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat2.c = null;
                if (eVarE != null) {
                    try {
                        mediaBrowserServiceCompat2.f1446b.put(iBinderAsBinder, fVar);
                        iBinderAsBinder.linkToDeath(fVar, 0);
                        if (MediaBrowserServiceCompat.this.f1447e != null) {
                            this.a.c(fVar.f1449e.b(), MediaBrowserServiceCompat.this.f1447e, fVar.f1449e.a());
                            return;
                        }
                        return;
                    } catch (RemoteException unused) {
                        Log.w("MBServiceCompat", "Calling onConnect() failed. Dropping client. pkg=" + this.f1455b);
                        MediaBrowserServiceCompat.this.f1446b.remove(iBinderAsBinder);
                        return;
                    }
                }
                Log.i("MBServiceCompat", "No root for client " + this.f1455b + " from service " + a.class.getName());
                try {
                    this.a.b();
                } catch (RemoteException unused2) {
                    Log.w("MBServiceCompat", "Calling onConnectFailed() failed. Ignoring. pkg=" + this.f1455b);
                }
            }
        }

        class b implements Runnable {
            final /* synthetic */ o a;

            b(o oVar) {
                this.a = oVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVarRemove = MediaBrowserServiceCompat.this.f1446b.remove(this.a.asBinder());
                if (fVarRemove != null) {
                    fVarRemove.c.asBinder().unlinkToDeath(fVarRemove, 0);
                }
            }
        }

        class c implements Runnable {
            final /* synthetic */ o a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f1458b;
            final /* synthetic */ IBinder c;
            final /* synthetic */ Bundle d;

            c(o oVar, String str, IBinder iBinder, Bundle bundle) {
                this.a = oVar;
                this.f1458b = str;
                this.c = iBinder;
                this.d = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = MediaBrowserServiceCompat.this.f1446b.get(this.a.asBinder());
                if (fVar != null) {
                    MediaBrowserServiceCompat.this.a(this.f1458b, fVar, this.c, this.d);
                    return;
                }
                Log.w("MBServiceCompat", "addSubscription for callback that isn't registered id=" + this.f1458b);
            }
        }

        class d implements Runnable {
            final /* synthetic */ o a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f1460b;
            final /* synthetic */ IBinder c;

            d(o oVar, String str, IBinder iBinder) {
                this.a = oVar;
                this.f1460b = str;
                this.c = iBinder;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = MediaBrowserServiceCompat.this.f1446b.get(this.a.asBinder());
                if (fVar == null) {
                    Log.w("MBServiceCompat", "removeSubscription for callback that isn't registered id=" + this.f1460b);
                    return;
                }
                if (MediaBrowserServiceCompat.this.p(this.f1460b, fVar, this.c)) {
                    return;
                }
                Log.w("MBServiceCompat", "removeSubscription called for " + this.f1460b + " which is not subscribed");
            }
        }

        class e implements Runnable {
            final /* synthetic */ o a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f1461b;
            final /* synthetic */ t.a.b.a.b c;

            e(o oVar, String str, t.a.b.a.b bVar) {
                this.a = oVar;
                this.f1461b = str;
                this.c = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = MediaBrowserServiceCompat.this.f1446b.get(this.a.asBinder());
                if (fVar != null) {
                    MediaBrowserServiceCompat.this.n(this.f1461b, fVar, this.c);
                    return;
                }
                Log.w("MBServiceCompat", "getMediaItem for callback that isn't registered id=" + this.f1461b);
            }
        }

        class f implements Runnable {
            final /* synthetic */ o a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f1462b;
            final /* synthetic */ int c;
            final /* synthetic */ int d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Bundle f1463e;

            f(o oVar, String str, int i, int i2, Bundle bundle) {
                this.a = oVar;
                this.f1462b = str;
                this.c = i;
                this.d = i2;
                this.f1463e = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.a.asBinder();
                MediaBrowserServiceCompat.this.f1446b.remove(iBinderAsBinder);
                f fVar = MediaBrowserServiceCompat.this.new f(this.f1462b, this.c, this.d, this.f1463e, this.a);
                MediaBrowserServiceCompat.this.f1446b.put(iBinderAsBinder, fVar);
                try {
                    iBinderAsBinder.linkToDeath(fVar, 0);
                } catch (RemoteException unused) {
                    Log.w("MBServiceCompat", "IBinder is already dead.");
                }
            }
        }

        class g implements Runnable {
            final /* synthetic */ o a;

            g(o oVar) {
                this.a = oVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.a.asBinder();
                f fVarRemove = MediaBrowserServiceCompat.this.f1446b.remove(iBinderAsBinder);
                if (fVarRemove != null) {
                    iBinderAsBinder.unlinkToDeath(fVarRemove, 0);
                }
            }
        }

        class h implements Runnable {
            final /* synthetic */ o a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f1465b;
            final /* synthetic */ Bundle c;
            final /* synthetic */ t.a.b.a.b d;

            h(o oVar, String str, Bundle bundle, t.a.b.a.b bVar) {
                this.a = oVar;
                this.f1465b = str;
                this.c = bundle;
                this.d = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = MediaBrowserServiceCompat.this.f1446b.get(this.a.asBinder());
                if (fVar != null) {
                    MediaBrowserServiceCompat.this.o(this.f1465b, this.c, fVar, this.d);
                    return;
                }
                Log.w("MBServiceCompat", "search for callback that isn't registered query=" + this.f1465b);
            }
        }

        class i implements Runnable {
            final /* synthetic */ o a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f1467b;
            final /* synthetic */ Bundle c;
            final /* synthetic */ t.a.b.a.b d;

            i(o oVar, String str, Bundle bundle, t.a.b.a.b bVar) {
                this.a = oVar;
                this.f1467b = str;
                this.c = bundle;
                this.d = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = MediaBrowserServiceCompat.this.f1446b.get(this.a.asBinder());
                if (fVar != null) {
                    MediaBrowserServiceCompat.this.l(this.f1467b, this.c, fVar, this.d);
                    return;
                }
                Log.w("MBServiceCompat", "sendCustomAction for callback that isn't registered action=" + this.f1467b + ", extras=" + this.c);
            }
        }

        n() {
        }

        public void a(String str, IBinder iBinder, Bundle bundle, o oVar) {
            MediaBrowserServiceCompat.this.d.a(new c(oVar, str, iBinder, bundle));
        }

        public void b(String str, int i2, int i3, Bundle bundle, o oVar) {
            if (MediaBrowserServiceCompat.this.c(str, i3)) {
                MediaBrowserServiceCompat.this.d.a(new a(oVar, str, i2, i3, bundle));
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i3 + " package=" + str);
        }

        public void c(o oVar) {
            MediaBrowserServiceCompat.this.d.a(new b(oVar));
        }

        public void d(String str, t.a.b.a.b bVar, o oVar) {
            if (TextUtils.isEmpty(str) || bVar == null) {
                return;
            }
            MediaBrowserServiceCompat.this.d.a(new e(oVar, str, bVar));
        }

        public void e(o oVar, String str, int i2, int i3, Bundle bundle) {
            MediaBrowserServiceCompat.this.d.a(new f(oVar, str, i2, i3, bundle));
        }

        public void f(String str, IBinder iBinder, o oVar) {
            MediaBrowserServiceCompat.this.d.a(new d(oVar, str, iBinder));
        }

        public void g(String str, Bundle bundle, t.a.b.a.b bVar, o oVar) {
            if (TextUtils.isEmpty(str) || bVar == null) {
                return;
            }
            MediaBrowserServiceCompat.this.d.a(new h(oVar, str, bundle, bVar));
        }

        public void h(String str, Bundle bundle, t.a.b.a.b bVar, o oVar) {
            if (TextUtils.isEmpty(str) || bVar == null) {
                return;
            }
            MediaBrowserServiceCompat.this.d.a(new i(oVar, str, bundle, bVar));
        }

        public void i(o oVar) {
            MediaBrowserServiceCompat.this.d.a(new g(oVar));
        }
    }

    private interface o {
        void a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException;

        IBinder asBinder();

        void b() throws RemoteException;

        void c(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException;
    }

    private static class p implements o {
        final Messenger a;

        p(Messenger messenger) {
            this.a = messenger;
        }

        private void d(int i, Bundle bundle) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.arg1 = 2;
            messageObtain.setData(bundle);
            this.a.send(messageObtain);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.o
        public void a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList("data_media_item_list", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            d(3, bundle3);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.o
        public IBinder asBinder() {
            return this.a.getBinder();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.o
        public void b() throws RemoteException {
            d(2, null);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.o
        public void c(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("extra_service_version", 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            bundle2.putParcelable("data_media_session_token", token);
            bundle2.putBundle("data_root_hints", bundle);
            d(1, bundle2);
        }
    }

    private final class q extends Handler {
        private final n a;

        q() {
            this.a = MediaBrowserServiceCompat.this.new n();
        }

        public void a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.a(bundle);
                    this.a.b(data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle, new p(message.replyTo));
                    break;
                case 2:
                    this.a.c(new p(message.replyTo));
                    break;
                case 3:
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.a(bundle2);
                    this.a.a(data.getString("data_media_item_id"), androidx.core.app.f.a(data, "data_callback_token"), bundle2, new p(message.replyTo));
                    break;
                case 4:
                    this.a.f(data.getString("data_media_item_id"), androidx.core.app.f.a(data, "data_callback_token"), new p(message.replyTo));
                    break;
                case 5:
                    this.a.d(data.getString("data_media_item_id"), (t.a.b.a.b) data.getParcelable("data_result_receiver"), new p(message.replyTo));
                    break;
                case 6:
                    Bundle bundle3 = data.getBundle("data_root_hints");
                    MediaSessionCompat.a(bundle3);
                    this.a.e(new p(message.replyTo), data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle3);
                    break;
                case 7:
                    this.a.i(new p(message.replyTo));
                    break;
                case 8:
                    Bundle bundle4 = data.getBundle("data_search_extras");
                    MediaSessionCompat.a(bundle4);
                    this.a.g(data.getString("data_search_query"), bundle4, (t.a.b.a.b) data.getParcelable("data_result_receiver"), new p(message.replyTo));
                    break;
                case 9:
                    Bundle bundle5 = data.getBundle("data_custom_action_extras");
                    MediaSessionCompat.a(bundle5);
                    this.a.h(data.getString("data_custom_action"), bundle5, (t.a.b.a.b) data.getParcelable("data_result_receiver"), new p(message.replyTo));
                    break;
                default:
                    Log.w("MBServiceCompat", "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                    break;
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt("data_calling_uid", Binder.getCallingUid());
            data.putInt("data_calling_pid", Binder.getCallingPid());
            return super.sendMessageAtTime(message, j);
        }
    }

    void a(String str, f fVar, IBinder iBinder, Bundle bundle) {
        List<androidx.core.util.d<IBinder, Bundle>> arrayList = fVar.d.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        for (androidx.core.util.d<IBinder, Bundle> dVar : arrayList) {
            if (iBinder == dVar.a && androidx.media.a.a(bundle, dVar.f1255b)) {
                return;
            }
        }
        arrayList.add(new androidx.core.util.d<>(iBinder, bundle));
        fVar.d.put(str, arrayList);
        m(str, fVar, bundle, null);
        j(str, bundle);
    }

    List<MediaBrowserCompat.MediaItem> b(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i2 = bundle.getInt("android.media.browse.extra.PAGE", -1);
        int i3 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (i2 == -1 && i3 == -1) {
            return list;
        }
        int i4 = i3 * i2;
        int size = i4 + i3;
        if (i2 < 0 || i3 < 1 || i4 >= list.size()) {
            return Collections.emptyList();
        }
        if (size > list.size()) {
            size = list.size();
        }
        return list.subList(i4, size);
    }

    boolean c(String str, int i2) {
        if (str == null) {
            return false;
        }
        for (String str2 : getPackageManager().getPackagesForUid(i2)) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public void d(String str, Bundle bundle, m<Bundle> mVar) {
        mVar.e(null);
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public abstract e e(String str, int i2, Bundle bundle);

    public abstract void f(String str, m<List<MediaBrowserCompat.MediaItem>> mVar);

    public void g(String str, m<List<MediaBrowserCompat.MediaItem>> mVar, Bundle bundle) {
        mVar.g(1);
        f(str, mVar);
    }

    public void h(String str, m<MediaBrowserCompat.MediaItem> mVar) {
        mVar.g(2);
        mVar.f(null);
    }

    public void i(String str, Bundle bundle, m<List<MediaBrowserCompat.MediaItem>> mVar) {
        mVar.g(4);
        mVar.f(null);
    }

    public void j(String str, Bundle bundle) {
    }

    public void k(String str) {
    }

    void l(String str, Bundle bundle, f fVar, t.a.b.a.b bVar) {
        d dVar = new d(this, str, bVar);
        d(str, bundle, dVar);
        if (dVar.b()) {
            return;
        }
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
    }

    void m(String str, f fVar, Bundle bundle, Bundle bundle2) {
        a aVar = new a(str, fVar, str, bundle, bundle2);
        if (bundle == null) {
            f(str, aVar);
        } else {
            g(str, aVar, bundle);
        }
        if (aVar.b()) {
            return;
        }
        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + fVar.a + " id=" + str);
    }

    void n(String str, f fVar, t.a.b.a.b bVar) {
        b bVar2 = new b(this, str, bVar);
        h(str, bVar2);
        if (bVar2.b()) {
            return;
        }
        throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
    }

    void o(String str, Bundle bundle, f fVar, t.a.b.a.b bVar) {
        c cVar = new c(this, str, bVar);
        i(str, bundle, cVar);
        if (cVar.b()) {
            return;
        }
        throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.a.d(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            this.a = new k(this);
        } else if (i2 >= 26) {
            this.a = new j();
        } else if (i2 >= 23) {
            this.a = new i();
        } else if (i2 >= 21) {
            this.a = new h();
        } else {
            this.a = new l();
        }
        this.a.a();
    }

    boolean p(String str, f fVar, IBinder iBinder) {
        boolean z = false;
        try {
            if (iBinder == null) {
                boolean z2 = fVar.d.remove(str) != null;
                k(str);
                return z2;
            }
            List<androidx.core.util.d<IBinder, Bundle>> list = fVar.d.get(str);
            if (list != null) {
                Iterator<androidx.core.util.d<IBinder, Bundle>> it = list.iterator();
                while (it.hasNext()) {
                    if (iBinder == it.next().a) {
                        it.remove();
                        z = true;
                    }
                }
                if (list.size() == 0) {
                    fVar.d.remove(str);
                }
            }
            k(str);
            return z;
        } catch (Throwable th) {
            k(str);
            throw th;
        }
    }
}
