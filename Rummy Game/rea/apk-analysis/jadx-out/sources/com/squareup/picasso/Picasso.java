package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.widget.ImageView;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public class Picasso {
    static final Handler p = new a(Looper.getMainLooper());
    static volatile Picasso q = null;
    private final d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f5188b;
    private final c c;
    private final List<t> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Context f5189e;
    final i f;
    final com.squareup.picasso.d g;
    final v h;
    final Map<Object, com.squareup.picasso.a> i;
    final Map<ImageView, h> j;
    final ReferenceQueue<Object> k;
    final Bitmap.Config l;
    boolean m;
    volatile boolean n;
    boolean o;

    public enum LoadedFrom {
        MEMORY(-16711936),
        DISK(-16776961),
        NETWORK(-65536);

        final int debugColor;

        LoadedFrom(int i) {
            this.debugColor = i;
        }
    }

    public enum Priority {
        LOW,
        NORMAL,
        HIGH
    }

    static class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 3) {
                com.squareup.picasso.a aVar = (com.squareup.picasso.a) message.obj;
                if (aVar.g().n) {
                    b0.v("Main", "canceled", aVar.f5193b.d(), "target got garbage collected");
                }
                aVar.a.b(aVar.k());
                return;
            }
            int i2 = 0;
            if (i == 8) {
                List list = (List) message.obj;
                int size = list.size();
                while (i2 < size) {
                    com.squareup.picasso.c cVar = (com.squareup.picasso.c) list.get(i2);
                    cVar.f5199b.e(cVar);
                    i2++;
                }
                return;
            }
            if (i != 13) {
                throw new AssertionError("Unknown handler message received: " + message.what);
            }
            List list2 = (List) message.obj;
            int size2 = list2.size();
            while (i2 < size2) {
                com.squareup.picasso.a aVar2 = (com.squareup.picasso.a) list2.get(i2);
                aVar2.a.m(aVar2);
                i2++;
            }
        }
    }

    public static class b {
        private final Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Downloader f5190b;
        private ExecutorService c;
        private com.squareup.picasso.d d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f5191e;
        private e f;
        private List<t> g;
        private Bitmap.Config h;
        private boolean i;
        private boolean j;

        public b(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null.");
            }
            this.a = context.getApplicationContext();
        }

        public Picasso a() {
            Context context = this.a;
            if (this.f5190b == null) {
                this.f5190b = b0.g(context);
            }
            if (this.d == null) {
                this.d = new l(context);
            }
            if (this.c == null) {
                this.c = new q();
            }
            if (this.f == null) {
                this.f = e.a;
            }
            v vVar = new v(this.d);
            return new Picasso(context, new i(context, this.c, Picasso.p, this.f5190b, this.d, vVar), this.d, this.f5191e, this.f, this.g, vVar, this.h, this.i, this.j);
        }
    }

    private static class c extends Thread {
        private final ReferenceQueue<Object> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f5192b;

        class a implements Runnable {
            final /* synthetic */ Exception a;

            a(c cVar, Exception exc) {
                this.a = exc;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new RuntimeException(this.a);
            }
        }

        c(ReferenceQueue<Object> referenceQueue, Handler handler) {
            this.a = referenceQueue;
            this.f5192b = handler;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    com.squareup.picasso.a.C0301a c0301a = (com.squareup.picasso.a.C0301a) this.a.remove(1000L);
                    Message messageObtainMessage = this.f5192b.obtainMessage();
                    if (c0301a != null) {
                        messageObtainMessage.what = 3;
                        messageObtainMessage.obj = c0301a.a;
                        this.f5192b.sendMessage(messageObtainMessage);
                    } else {
                        messageObtainMessage.recycle();
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e2) {
                    this.f5192b.post(new a(this, e2));
                    return;
                }
            }
        }
    }

    public interface d {
        void a(Picasso picasso, Uri uri, Exception exc);
    }

    public interface e {
        public static final e a = new a();

        static class a implements e {
            a() {
            }

            @Override // com.squareup.picasso.Picasso.e
            public r a(r rVar) {
                return rVar;
            }
        }

        r a(r rVar);
    }

    Picasso(Context context, i iVar, com.squareup.picasso.d dVar, d dVar2, e eVar, List<t> list, v vVar, Bitmap.Config config, boolean z, boolean z2) {
        this.f5189e = context;
        this.f = iVar;
        this.g = dVar;
        this.a = dVar2;
        this.f5188b = eVar;
        this.l = config;
        ArrayList arrayList = new ArrayList((list != null ? list.size() : 0) + 7);
        arrayList.add(new u(context));
        if (list != null) {
            arrayList.addAll(list);
        }
        arrayList.add(new f(context));
        arrayList.add(new MediaStoreRequestHandler(context));
        arrayList.add(new g(context));
        arrayList.add(new com.squareup.picasso.b(context));
        arrayList.add(new j(context));
        arrayList.add(new n(iVar.d, vVar));
        this.d = Collections.unmodifiableList(arrayList);
        this.h = vVar;
        this.i = new WeakHashMap();
        this.j = new WeakHashMap();
        this.m = z;
        this.n = z2;
        this.k = new ReferenceQueue<>();
        c cVar = new c(this.k, p);
        this.c = cVar;
        cVar.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Object obj) {
        b0.c();
        com.squareup.picasso.a aVarRemove = this.i.remove(obj);
        if (aVarRemove != null) {
            aVarRemove.a();
            this.f.c(aVarRemove);
        }
        if (obj instanceof ImageView) {
            h hVarRemove = this.j.remove((ImageView) obj);
            if (hVarRemove != null) {
                hVarRemove.a();
            }
        }
    }

    private void g(Bitmap bitmap, LoadedFrom loadedFrom, com.squareup.picasso.a aVar) {
        if (aVar.l()) {
            return;
        }
        if (!aVar.m()) {
            this.i.remove(aVar.k());
        }
        if (bitmap == null) {
            aVar.c();
            if (this.n) {
                b0.u("Main", "errored", aVar.f5193b.d());
                return;
            }
            return;
        }
        if (loadedFrom == null) {
            throw new AssertionError("LoadedFrom cannot be null.");
        }
        aVar.b(bitmap, loadedFrom);
        if (this.n) {
            b0.v("Main", "completed", aVar.f5193b.d(), "from " + loadedFrom);
        }
    }

    public static Picasso p(Context context) {
        if (q == null) {
            synchronized (Picasso.class) {
                if (q == null) {
                    q = new b(context).a();
                }
            }
        }
        return q;
    }

    public void c(ImageView imageView) {
        b(imageView);
    }

    public void d(x xVar) {
        b(xVar);
    }

    void e(com.squareup.picasso.c cVar) {
        com.squareup.picasso.a aVarH = cVar.h();
        List<com.squareup.picasso.a> listI = cVar.i();
        boolean z = true;
        boolean z2 = (listI == null || listI.isEmpty()) ? false : true;
        if (aVarH == null && !z2) {
            z = false;
        }
        if (z) {
            Uri uri = cVar.j().d;
            Exception excK = cVar.k();
            Bitmap bitmapQ = cVar.q();
            LoadedFrom loadedFromM = cVar.m();
            if (aVarH != null) {
                g(bitmapQ, loadedFromM, aVarH);
            }
            if (z2) {
                int size = listI.size();
                for (int i = 0; i < size; i++) {
                    g(bitmapQ, loadedFromM, listI.get(i));
                }
            }
            d dVar = this.a;
            if (dVar == null || excK == null) {
                return;
            }
            dVar.a(this, uri, excK);
        }
    }

    void f(ImageView imageView, h hVar) {
        this.j.put(imageView, hVar);
    }

    void h(com.squareup.picasso.a aVar) {
        Object objK = aVar.k();
        if (objK != null && this.i.get(objK) != aVar) {
            b(objK);
            this.i.put(objK, aVar);
        }
        n(aVar);
    }

    List<t> i() {
        return this.d;
    }

    public s j(Uri uri) {
        return new s(this, uri, 0);
    }

    public s k(String str) {
        if (str == null) {
            return new s(this, null, 0);
        }
        if (str.trim().length() != 0) {
            return j(Uri.parse(str));
        }
        throw new IllegalArgumentException("Path must not be empty.");
    }

    Bitmap l(String str) {
        Bitmap bitmapA = this.g.a(str);
        if (bitmapA != null) {
            this.h.d();
        } else {
            this.h.e();
        }
        return bitmapA;
    }

    void m(com.squareup.picasso.a aVar) {
        Bitmap bitmapL = MemoryPolicy.shouldReadFromMemoryCache(aVar.f5194e) ? l(aVar.d()) : null;
        if (bitmapL == null) {
            h(aVar);
            if (this.n) {
                b0.u("Main", "resumed", aVar.f5193b.d());
                return;
            }
            return;
        }
        g(bitmapL, LoadedFrom.MEMORY, aVar);
        if (this.n) {
            b0.v("Main", "completed", aVar.f5193b.d(), "from " + LoadedFrom.MEMORY);
        }
    }

    void n(com.squareup.picasso.a aVar) {
        this.f.h(aVar);
    }

    r o(r rVar) {
        this.f5188b.a(rVar);
        if (rVar != null) {
            return rVar;
        }
        throw new IllegalStateException("Request transformer " + this.f5188b.getClass().getCanonicalName() + " returned null for " + rVar);
    }
}
