package org.greenrobot.eventbus;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;

/* JADX INFO: compiled from: EventBus.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static final Map<Class<?>, List<Class<?>>> s = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f6775e;
    private final k f;
    private final org.greenrobot.eventbus.b g;
    private final org.greenrobot.eventbus.a h;
    private final o i;
    private final ExecutorService j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private final boolean p;
    private final int q;
    private final f r;
    private final ThreadLocal<C0416c> d = new a(this);
    private final Map<Class<?>, CopyOnWriteArrayList<p>> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Object, List<Class<?>>> f6774b = new HashMap();
    private final Map<Class<?>, Object> c = new ConcurrentHashMap();

    /* JADX INFO: compiled from: EventBus.java */
    class a extends ThreadLocal<C0416c> {
        a(c cVar) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0416c initialValue() {
            return new C0416c();
        }
    }

    /* JADX INFO: compiled from: EventBus.java */
    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eventbus.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventBus.java */
    static final class C0416c {
        final List<Object> a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f6776b;
        boolean c;
        p d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f6777e;
        boolean f;

        C0416c() {
        }
    }

    c(d dVar) {
        this.r = dVar.c();
        g gVarD = dVar.d();
        this.f6775e = gVarD;
        this.f = gVarD != null ? gVarD.a(this) : null;
        this.g = new org.greenrobot.eventbus.b(this);
        this.h = new org.greenrobot.eventbus.a(this);
        List<org.greenrobot.eventbus.r.b> list = dVar.j;
        this.q = list != null ? list.size() : 0;
        this.i = new o(dVar.j, dVar.h, dVar.g);
        this.l = dVar.a;
        this.m = dVar.f6778b;
        this.n = dVar.c;
        this.o = dVar.d;
        this.k = dVar.f6779e;
        this.p = dVar.f;
        this.j = dVar.i;
    }

    static void a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    public static d b() {
        return new d();
    }

    private void c(p pVar, Object obj) {
        if (obj != null) {
            o(pVar, obj, i());
        }
    }

    private void f(p pVar, Object obj, Throwable th) {
        if (!(obj instanceof m)) {
            if (this.k) {
                throw new EventBusException("Invoking subscriber failed", th);
            }
            if (this.l) {
                this.r.b(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + pVar.a.getClass(), th);
            }
            if (this.n) {
                k(new m(this, th, obj, pVar.a));
                return;
            }
            return;
        }
        if (this.l) {
            this.r.b(Level.SEVERE, "SubscriberExceptionEvent subscriber " + pVar.a.getClass() + " threw an exception", th);
            m mVar = (m) obj;
            this.r.b(Level.SEVERE, "Initial event " + mVar.f6783b + " caused exception in " + mVar.c, mVar.a);
        }
    }

    private boolean i() {
        g gVar = this.f6775e;
        return gVar == null || gVar.b();
    }

    private static List<Class<?>> j(Class<?> cls) {
        List<Class<?>> arrayList;
        synchronized (s) {
            arrayList = s.get(cls);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                    arrayList.add(superclass);
                    a(arrayList, superclass.getInterfaces());
                }
                s.put(cls, arrayList);
            }
        }
        return arrayList;
    }

    private void l(Object obj, C0416c c0416c) throws Error {
        boolean zM;
        Class<?> cls = obj.getClass();
        if (this.p) {
            List<Class<?>> listJ = j(cls);
            int size = listJ.size();
            zM = false;
            for (int i = 0; i < size; i++) {
                zM |= m(obj, c0416c, listJ.get(i));
            }
        } else {
            zM = m(obj, c0416c, cls);
        }
        if (zM) {
            return;
        }
        if (this.m) {
            this.r.a(Level.FINE, "No subscribers registered for event " + cls);
        }
        if (!this.o || cls == h.class || cls == m.class) {
            return;
        }
        k(new h(this, obj));
    }

    private boolean m(Object obj, C0416c c0416c, Class<?> cls) {
        CopyOnWriteArrayList<p> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (p pVar : copyOnWriteArrayList) {
            c0416c.f6777e = obj;
            c0416c.d = pVar;
            try {
                o(pVar, obj, c0416c.c);
                boolean z = c0416c.f;
                c0416c.f6777e = null;
                c0416c.d = null;
                c0416c.f = false;
                if (z) {
                    return true;
                }
            } catch (Throwable th) {
                c0416c.f6777e = null;
                c0416c.d = null;
                c0416c.f = false;
                throw th;
            }
        }
        return true;
    }

    private void o(p pVar, Object obj, boolean z) {
        int i = b.a[pVar.f6790b.f6784b.ordinal()];
        if (i == 1) {
            h(pVar, obj);
            return;
        }
        if (i == 2) {
            if (z) {
                h(pVar, obj);
                return;
            } else {
                this.f.a(pVar, obj);
                return;
            }
        }
        if (i == 3) {
            k kVar = this.f;
            if (kVar != null) {
                kVar.a(pVar, obj);
                return;
            } else {
                h(pVar, obj);
                return;
            }
        }
        if (i == 4) {
            if (z) {
                this.g.a(pVar, obj);
                return;
            } else {
                h(pVar, obj);
                return;
            }
        }
        if (i == 5) {
            this.h.a(pVar, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + pVar.f6790b.f6784b);
    }

    private void r(Object obj, n nVar) {
        Class<?> cls = nVar.c;
        p pVar = new p(obj, nVar);
        CopyOnWriteArrayList<p> copyOnWriteArrayList = this.a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(pVar)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size || nVar.d > copyOnWriteArrayList.get(i).f6790b.d) {
                copyOnWriteArrayList.add(i, pVar);
                break;
            }
        }
        List<Class<?>> arrayList = this.f6774b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f6774b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (nVar.f6785e) {
            if (!this.p) {
                c(pVar, this.c.get(cls));
                return;
            }
            for (Map.Entry<Class<?>, Object> entry : this.c.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    c(pVar, entry.getValue());
                }
            }
        }
    }

    ExecutorService d() {
        return this.j;
    }

    public f e() {
        return this.r;
    }

    void g(i iVar) {
        Object obj = iVar.a;
        p pVar = iVar.f6781b;
        i.b(iVar);
        if (pVar.c) {
            h(pVar, obj);
        }
    }

    void h(p pVar, Object obj) {
        try {
            pVar.f6790b.a.invoke(pVar.a, obj);
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException("Unexpected exception", e2);
        } catch (InvocationTargetException e3) {
            f(pVar, obj, e3.getCause());
        }
    }

    public void k(Object obj) {
        C0416c c0416c = this.d.get();
        List<Object> list = c0416c.a;
        list.add(obj);
        if (c0416c.f6776b) {
            return;
        }
        c0416c.c = i();
        c0416c.f6776b = true;
        if (c0416c.f) {
            throw new EventBusException("Internal error. Abort state was not reset");
        }
        while (!list.isEmpty()) {
            try {
                l(list.remove(0), c0416c);
            } catch (Throwable th) {
                c0416c.f6776b = false;
                c0416c.c = false;
                throw th;
            }
        }
        c0416c.f6776b = false;
        c0416c.c = false;
    }

    public void n(Object obj) {
        synchronized (this.c) {
            this.c.put(obj.getClass(), obj);
        }
        k(obj);
    }

    public void p(Object obj) {
        List<n> listA = this.i.a(obj.getClass());
        synchronized (this) {
            Iterator<n> it = listA.iterator();
            while (it.hasNext()) {
                r(obj, it.next());
            }
        }
    }

    public <T> T q(Class<T> cls) {
        T tCast;
        synchronized (this.c) {
            tCast = cls.cast(this.c.remove(cls));
        }
        return tCast;
    }

    public String toString() {
        return "EventBus[indexCount=" + this.q + ", eventInheritance=" + this.p + "]";
    }
}
