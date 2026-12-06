package androidx.room;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class RoomDatabase {

    @Deprecated
    protected volatile u.g.a.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Executor f1560b;
    private Executor c;
    private u.g.a.c d;
    private boolean f;
    boolean g;

    @Deprecated
    protected List<b> h;
    private y j;
    private final ReentrantReadWriteLock i = new ReentrantReadWriteLock();
    private final ThreadLocal<Integer> k = new ThreadLocal<>();
    private final Map<String, Object> l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k0 f1561e = e();
    private final Map<Class<?>, Object> m = new HashMap();

    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private static boolean isLowRamDevice(ActivityManager activityManager) {
            if (Build.VERSION.SDK_INT >= 19) {
                return activityManager.isLowRamDevice();
            }
            return false;
        }

        @SuppressLint({"NewApi"})
        JournalMode resolve(Context context) {
            ActivityManager activityManager;
            if (this != AUTOMATIC) {
                return this;
            }
            return (Build.VERSION.SDK_INT < 16 || (activityManager = (ActivityManager) context.getSystemService("activity")) == null || isLowRamDevice(activityManager)) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    public static class a<T extends RoomDatabase> {
        private final Class<T> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f1562b;
        private final Context c;
        private ArrayList<b> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f1563e;
        private e f;
        private Executor g;
        private List<Object> h;
        private Executor i;
        private Executor j;
        private u.g.a.c.InterfaceC0435c k;
        private boolean l;
        private boolean n;
        private boolean p;
        private TimeUnit r;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private Set<Integer> f1564t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Set<Integer> f1565u;
        private String v;
        private File w;
        private Callable<InputStream> x;
        private long q = -1;
        private JournalMode m = JournalMode.AUTOMATIC;
        private boolean o = true;
        private final c s = new c();

        a(Context context, Class<T> cls, String str) {
            this.c = context;
            this.a = cls;
            this.f1562b = str;
        }

        public a<T> a(b bVar) {
            if (this.d == null) {
                this.d = new ArrayList<>();
            }
            this.d.add(bVar);
            return this;
        }

        public a<T> b(androidx.room.a1.a... aVarArr) {
            if (this.f1565u == null) {
                this.f1565u = new HashSet();
            }
            for (androidx.room.a1.a aVar : aVarArr) {
                this.f1565u.add(Integer.valueOf(aVar.a));
                this.f1565u.add(Integer.valueOf(aVar.f1567b));
            }
            this.s.b(aVarArr);
            return this;
        }

        public a<T> c() {
            this.l = true;
            return this;
        }

        @SuppressLint({"RestrictedApi"})
        public T d() {
            Executor executor;
            if (this.c == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            }
            if (this.a == null) {
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
            if (this.i == null && this.j == null) {
                Executor executorD = u.a.a.a.a.d();
                this.j = executorD;
                this.i = executorD;
            } else {
                Executor executor2 = this.i;
                if (executor2 != null && this.j == null) {
                    this.j = executor2;
                } else if (this.i == null && (executor = this.j) != null) {
                    this.i = executor;
                }
            }
            Set<Integer> set = this.f1565u;
            if (set != null && this.f1564t != null) {
                for (Integer num : set) {
                    if (this.f1564t.contains(num)) {
                        throw new IllegalArgumentException("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + num);
                    }
                }
            }
            u.g.a.c.InterfaceC0435c w0Var = this.k;
            if (w0Var == null) {
                w0Var = new u.g.a.g.c();
            }
            long j = this.q;
            if (j > 0) {
                if (this.f1562b == null) {
                    throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                }
                w0Var = new a0(w0Var, new y(j, this.r, this.j));
            }
            if (this.v != null || this.w != null || this.x != null) {
                if (this.f1562b == null) {
                    throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                }
                if ((this.v == null ? 0 : 1) + (this.w == null ? 0 : 1) + (this.x != null ? 1 : 0) != 1) {
                    throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                }
                w0Var = new w0(this.v, this.w, this.x, w0Var);
            }
            e eVar = this.f;
            u.g.a.c.InterfaceC0435c o0Var = eVar != null ? new o0(w0Var, eVar, this.g) : w0Var;
            Context context = this.c;
            d0 d0Var = new d0(context, this.f1562b, o0Var, this.s, this.d, this.l, this.m.resolve(context), this.i, this.j, this.n, this.o, this.p, this.f1564t, this.v, this.w, this.x, this.f1563e, this.h);
            T t2 = (T) r0.b(this.a, "_Impl");
            t2.o(d0Var);
            return t2;
        }

        public a<T> e() {
            this.o = false;
            this.p = true;
            return this;
        }

        public a<T> f(u.g.a.c.InterfaceC0435c interfaceC0435c) {
            this.k = interfaceC0435c;
            return this;
        }

        public a<T> g(Executor executor) {
            this.i = executor;
            return this;
        }
    }

    public static abstract class b {
        public void a(u.g.a.b bVar) {
        }

        public void b(u.g.a.b bVar) {
        }

        public void c(u.g.a.b bVar) {
        }
    }

    public static class c {
        private HashMap<Integer, TreeMap<Integer, androidx.room.a1.a>> a = new HashMap<>();

        private void a(androidx.room.a1.a aVar) {
            int i = aVar.a;
            int i2 = aVar.f1567b;
            TreeMap<Integer, androidx.room.a1.a> treeMap = this.a.get(Integer.valueOf(i));
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                this.a.put(Integer.valueOf(i), treeMap);
            }
            androidx.room.a1.a aVar2 = treeMap.get(Integer.valueOf(i2));
            if (aVar2 != null) {
                Log.w("ROOM", "Overriding migration " + aVar2 + " with " + aVar);
            }
            treeMap.put(Integer.valueOf(i2), aVar);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0019  */
        /* JADX WARN: Code duplicated, block: B:11:0x001e  */
        /* JADX WARN: Code duplicated, block: B:15:0x002e  */
        /* JADX WARN: Code duplicated, block: B:17:0x003a  */
        /* JADX WARN: Code duplicated, block: B:19:0x003e  */
        /* JADX WARN: Code duplicated, block: B:20:0x0040  */
        /* JADX WARN: Code duplicated, block: B:31:0x0016 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:36:0x0047 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:37:0x0056 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:43:? A[LOOP:1: B:13:0x0026->B:43:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:9:0x0017 A[DONT_INVERT] */
        private List<androidx.room.a1.a> d(List<androidx.room.a1.a> list, boolean z, int i, int i2) {
            TreeMap<Integer, androidx.room.a1.a> treeMap;
            Set<Integer> setKeySet;
            Iterator<Integer> it;
            boolean z2;
            boolean z3;
            int iIntValue;
            do {
                if (!z) {
                    if (i <= i2) {
                        return list;
                    }
                    treeMap = this.a.get(Integer.valueOf(i));
                    if (treeMap == null) {
                        if (z) {
                            setKeySet = treeMap.descendingKeySet();
                        } else {
                            setKeySet = treeMap.keySet();
                        }
                        it = setKeySet.iterator();
                        while (true) {
                            z2 = true;
                            z3 = false;
                            if (it.hasNext()) {
                                z2 = false;
                                break;
                                break;
                            }
                            iIntValue = it.next().intValue();
                            if (z) {
                                if (iIntValue > i2) {
                                }
                            } else if (iIntValue < i2) {
                            }
                            if (z3) {
                                list.add(treeMap.get(Integer.valueOf(iIntValue)));
                                i = iIntValue;
                                break;
                                break;
                            }
                        }
                    } else {
                        return null;
                    }
                } else {
                    if (i >= i2) {
                        return list;
                    }
                    treeMap = this.a.get(Integer.valueOf(i));
                    if (treeMap == null) {
                        if (z) {
                            setKeySet = treeMap.descendingKeySet();
                        } else {
                            setKeySet = treeMap.keySet();
                        }
                        it = setKeySet.iterator();
                        while (true) {
                            z2 = true;
                            z3 = false;
                            if (it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            iIntValue = it.next().intValue();
                            if (z) {
                                if (iIntValue > i2 && iIntValue > i) {
                                    z3 = true;
                                }
                            } else if (iIntValue < i2 && iIntValue < i) {
                                z3 = true;
                            }
                            if (z3) {
                                list.add(treeMap.get(Integer.valueOf(iIntValue)));
                                i = iIntValue;
                                break;
                            }
                        }
                    } else {
                        return null;
                    }
                }
            } while (z2);
            return null;
        }

        public void b(androidx.room.a1.a... aVarArr) {
            for (androidx.room.a1.a aVar : aVarArr) {
                a(aVar);
            }
        }

        public List<androidx.room.a1.a> c(int i, int i2) {
            if (i == i2) {
                return Collections.emptyList();
            }
            return d(new ArrayList(), i2 > i, i, i2);
        }
    }

    public static abstract class d {
        public abstract void a(u.g.a.b bVar);
    }

    public interface e {
        void a(String str, List<Object> list);
    }

    private void p() {
        a();
        u.g.a.b bVarZ = this.d.Z();
        this.f1561e.p(bVarZ);
        if (Build.VERSION.SDK_INT < 16 || !bVarZ.isWriteAheadLoggingEnabled()) {
            bVarZ.beginTransaction();
        } else {
            bVarZ.beginTransactionNonExclusive();
        }
    }

    private void q() {
        this.d.Z().endTransaction();
        if (n()) {
            return;
        }
        this.f1561e.h();
    }

    private static boolean s() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T z(Class<T> cls, u.g.a.c cVar) {
        if (cls.isInstance(cVar)) {
            return cVar;
        }
        if (cVar instanceof e0) {
            return (T) z(cls, ((e0) cVar).a());
        }
        return null;
    }

    public void a() {
        if (!this.f && s()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void b() {
        if (!n() && this.k.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @Deprecated
    public void c() {
        a();
        y yVar = this.j;
        if (yVar == null) {
            p();
        } else {
            yVar.c(new u.a.a.c.a() { // from class: androidx.room.u
                @Override // u.a.a.c.a
                public final Object apply(Object obj) {
                    return this.a.u((u.g.a.b) obj);
                }
            });
        }
    }

    public u.g.a.f d(String str) {
        a();
        b();
        return this.d.Z().t(str);
    }

    protected abstract k0 e();

    protected abstract u.g.a.c f(d0 d0Var);

    @Deprecated
    public void g() {
        y yVar = this.j;
        if (yVar == null) {
            q();
        } else {
            yVar.c(new u.a.a.c.a() { // from class: androidx.room.v
                @Override // u.a.a.c.a
                public final Object apply(Object obj) {
                    return this.a.v((u.g.a.b) obj);
                }
            });
        }
    }

    Map<String, Object> h() {
        return this.l;
    }

    Lock i() {
        return this.i.readLock();
    }

    public u.g.a.c j() {
        return this.d;
    }

    public Executor k() {
        return this.f1560b;
    }

    protected Map<Class<?>, List<Class<?>>> l() {
        return Collections.emptyMap();
    }

    public Executor m() {
        return this.c;
    }

    public boolean n() {
        return this.d.Z().inTransaction();
    }

    public void o(d0 d0Var) {
        u.g.a.c cVarF = f(d0Var);
        this.d = cVarF;
        v0 v0Var = (v0) z(v0.class, cVarF);
        if (v0Var != null) {
            v0Var.g(d0Var);
        }
        z zVar = (z) z(z.class, this.d);
        if (zVar != null) {
            y yVarB = zVar.b();
            this.j = yVarB;
            this.f1561e.k(yVarB);
        }
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 16) {
            z = d0Var.i == JournalMode.WRITE_AHEAD_LOGGING;
            this.d.setWriteAheadLoggingEnabled(z);
        }
        this.h = d0Var.f1583e;
        this.f1560b = d0Var.j;
        this.c = new z0(d0Var.k);
        this.f = d0Var.h;
        this.g = z;
        if (d0Var.l) {
            this.f1561e.l(d0Var.f1582b, d0Var.c);
        }
        Map<Class<?>, List<Class<?>>> mapL = l();
        BitSet bitSet = new BitSet();
        for (Map.Entry<Class<?>, List<Class<?>>> entry : mapL.entrySet()) {
            Class<?> key = entry.getKey();
            for (Class<?> cls : entry.getValue()) {
                int size = d0Var.g.size() - 1;
                while (true) {
                    if (size < 0) {
                        size = -1;
                        break;
                    } else {
                        if (cls.isAssignableFrom(d0Var.g.get(size).getClass())) {
                            bitSet.set(size);
                            break;
                        }
                        size--;
                    }
                }
                if (size < 0) {
                    throw new IllegalArgumentException("A required type converter (" + cls + ") for " + key.getCanonicalName() + " is missing in the database configuration.");
                }
                this.m.put(cls, d0Var.g.get(size));
            }
        }
        for (int size2 = d0Var.g.size() - 1; size2 >= 0; size2--) {
            if (!bitSet.get(size2)) {
                throw new IllegalArgumentException("Unexpected type converter " + d0Var.g.get(size2) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
            }
        }
    }

    protected void r(u.g.a.b bVar) {
        this.f1561e.e(bVar);
    }

    public boolean t() {
        y yVar = this.j;
        if (yVar != null) {
            return yVar.g();
        }
        u.g.a.b bVar = this.a;
        return bVar != null && bVar.isOpen();
    }

    public /* synthetic */ Object u(u.g.a.b bVar) {
        p();
        return null;
    }

    public /* synthetic */ Object v(u.g.a.b bVar) {
        q();
        return null;
    }

    public Cursor w(u.g.a.e eVar) {
        return x(eVar, null);
    }

    public Cursor x(u.g.a.e eVar, CancellationSignal cancellationSignal) {
        a();
        b();
        return (cancellationSignal == null || Build.VERSION.SDK_INT < 16) ? this.d.Z().l0(eVar) : this.d.Z().M(eVar, cancellationSignal);
    }

    @Deprecated
    public void y() {
        this.d.Z().setTransactionSuccessful();
    }
}
