package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: InvalidationTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class k0 {
    private static final String[] l = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String[] f1589b;
    private Map<String, Set<String>> c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final RoomDatabase f1590e;
    volatile u.g.a.f h;
    private b i;
    y d = null;
    AtomicBoolean f = new AtomicBoolean(false);
    private volatile boolean g = false;

    @SuppressLint({"RestrictedApi"})
    final u.a.a.b.b<c, d> j = new u.a.a.b.b<>();
    Runnable k = new a();
    final HashMap<String, Integer> a = new HashMap<>();

    /* JADX INFO: compiled from: InvalidationTracker.java */
    class a implements Runnable {
        a() {
        }

        private Set<Integer> a() {
            HashSet hashSet = new HashSet();
            Cursor cursorW = k0.this.f1590e.w(new u.g.a.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
            while (cursorW.moveToNext()) {
                try {
                    hashSet.add(Integer.valueOf(cursorW.getInt(0)));
                } catch (Throwable th) {
                    cursorW.close();
                    throw th;
                }
            }
            cursorW.close();
            if (!hashSet.isEmpty()) {
                k0.this.h.executeUpdateDelete();
            }
            return hashSet;
        }

        @Override // java.lang.Runnable
        public void run() {
            y yVar;
            Lock lockI = k0.this.f1590e.i();
            lockI.lock();
            Set<Integer> setA = null;
            try {
                try {
                    if (!k0.this.d()) {
                        lockI.unlock();
                        y yVar2 = k0.this.d;
                        if (yVar2 != null) {
                            yVar2.b();
                            return;
                        }
                        return;
                    }
                    if (!k0.this.f.compareAndSet(true, false)) {
                        lockI.unlock();
                        y yVar3 = k0.this.d;
                        if (yVar3 != null) {
                            yVar3.b();
                            return;
                        }
                        return;
                    }
                    if (k0.this.f1590e.n()) {
                        lockI.unlock();
                        y yVar4 = k0.this.d;
                        if (yVar4 != null) {
                            yVar4.b();
                            return;
                        }
                        return;
                    }
                    if (k0.this.f1590e.g) {
                        u.g.a.b bVarZ = k0.this.f1590e.j().Z();
                        bVarZ.beginTransactionNonExclusive();
                        try {
                            setA = a();
                            bVarZ.setTransactionSuccessful();
                            bVarZ.endTransaction();
                        } catch (Throwable th) {
                            bVarZ.endTransaction();
                            throw th;
                        }
                    } else {
                        setA = a();
                    }
                    lockI.unlock();
                    yVar = k0.this.d;
                    if (yVar != null) {
                        yVar.b();
                    }
                    if (setA == null || setA.isEmpty()) {
                        return;
                    }
                    synchronized (k0.this.j) {
                        Iterator<Map.Entry<c, d>> it = k0.this.j.iterator();
                        while (it.hasNext()) {
                            it.next().getValue().a(setA);
                        }
                    }
                } catch (Throwable th2) {
                    lockI.unlock();
                    y yVar5 = k0.this.d;
                    if (yVar5 != null) {
                        yVar5.b();
                    }
                    throw th2;
                }
            } catch (SQLiteException | IllegalStateException e2) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
                lockI.unlock();
                yVar = k0.this.d;
                if (yVar != null) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.java */
    static class b {
        final long[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean[] f1591b;
        final int[] c;
        boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f1592e;

        b(int i) {
            long[] jArr = new long[i];
            this.a = jArr;
            this.f1591b = new boolean[i];
            this.c = new int[i];
            Arrays.fill(jArr, 0L);
            Arrays.fill(this.f1591b, false);
        }

        int[] a() {
            synchronized (this) {
                if (this.d && !this.f1592e) {
                    int length = this.a.length;
                    int i = 0;
                    while (true) {
                        int i2 = 1;
                        if (i >= length) {
                            this.f1592e = true;
                            this.d = false;
                            return this.c;
                        }
                        boolean z = this.a[i] > 0;
                        if (z != this.f1591b[i]) {
                            int[] iArr = this.c;
                            if (!z) {
                                i2 = 2;
                            }
                            iArr[i] = i2;
                        } else {
                            this.c[i] = 0;
                        }
                        this.f1591b[i] = z;
                        i++;
                    }
                }
                return null;
            }
        }

        boolean b(int... iArr) {
            boolean z;
            synchronized (this) {
                z = false;
                for (int i : iArr) {
                    long j = this.a[i];
                    this.a[i] = 1 + j;
                    if (j == 0) {
                        this.d = true;
                        z = true;
                    }
                }
            }
            return z;
        }

        boolean c(int... iArr) {
            boolean z;
            synchronized (this) {
                z = false;
                for (int i : iArr) {
                    long j = this.a[i];
                    this.a[i] = j - 1;
                    if (j == 1) {
                        this.d = true;
                        z = true;
                    }
                }
            }
            return z;
        }

        void d() {
            synchronized (this) {
                this.f1592e = false;
            }
        }

        void e() {
            synchronized (this) {
                Arrays.fill(this.f1591b, false);
                this.d = true;
            }
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.java */
    public static abstract class c {
        final String[] a;

        public c(String[] strArr) {
            this.a = (String[]) Arrays.copyOf(strArr, strArr.length);
        }

        boolean a() {
            return false;
        }

        public abstract void b(Set<String> set);
    }

    /* JADX INFO: compiled from: InvalidationTracker.java */
    static class d {
        final int[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f1593b;
        final c c;
        private final Set<String> d;

        d(c cVar, int[] iArr, String[] strArr) {
            this.c = cVar;
            this.a = iArr;
            this.f1593b = strArr;
            if (iArr.length != 1) {
                this.d = null;
                return;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(this.f1593b[0]);
            this.d = Collections.unmodifiableSet(hashSet);
        }

        void a(Set<Integer> set) {
            int length = this.a.length;
            Set<String> hashSet = null;
            for (int i = 0; i < length; i++) {
                if (set.contains(Integer.valueOf(this.a[i]))) {
                    if (length == 1) {
                        hashSet = this.d;
                    } else {
                        if (hashSet == null) {
                            hashSet = new HashSet<>(length);
                        }
                        hashSet.add(this.f1593b[i]);
                    }
                }
            }
            if (hashSet != null) {
                this.c.b(hashSet);
            }
        }

        void b(String[] strArr) {
            Set<String> set = null;
            if (this.f1593b.length == 1) {
                for (String str : strArr) {
                    if (str.equalsIgnoreCase(this.f1593b[0])) {
                        set = this.d;
                        break;
                    }
                }
            } else {
                HashSet hashSet = new HashSet();
                for (String str2 : strArr) {
                    for (String str3 : this.f1593b) {
                        if (str3.equalsIgnoreCase(str2)) {
                            hashSet.add(str3);
                            break;
                        }
                    }
                }
                if (hashSet.size() > 0) {
                    set = hashSet;
                }
            }
            if (set != null) {
                this.c.b(set);
            }
        }
    }

    public k0(RoomDatabase roomDatabase, Map<String, String> map, Map<String, Set<String>> map2, String... strArr) {
        this.f1590e = roomDatabase;
        this.i = new b(strArr.length);
        this.c = map2;
        new j0(this.f1590e);
        int length = strArr.length;
        this.f1589b = new String[length];
        for (int i = 0; i < length; i++) {
            String lowerCase = strArr[i].toLowerCase(Locale.US);
            this.a.put(lowerCase, Integer.valueOf(i));
            String str = map.get(strArr[i]);
            if (str != null) {
                this.f1589b[i] = str.toLowerCase(Locale.US);
            } else {
                this.f1589b[i] = lowerCase;
            }
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String lowerCase2 = entry.getValue().toLowerCase(Locale.US);
            if (this.a.containsKey(lowerCase2)) {
                String lowerCase3 = entry.getKey().toLowerCase(Locale.US);
                HashMap<String, Integer> map3 = this.a;
                map3.put(lowerCase3, map3.get(lowerCase2));
            }
        }
    }

    private static void b(StringBuilder sb, String str, String str2) {
        sb.append("`");
        sb.append("room_table_modification_trigger_");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("`");
    }

    private static void c(u.g.a.b bVar) {
        if (Build.VERSION.SDK_INT < 16 || !bVar.isWriteAheadLoggingEnabled()) {
            bVar.beginTransaction();
        } else {
            bVar.beginTransactionNonExclusive();
        }
    }

    private String[] j(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.c.containsKey(lowerCase)) {
                hashSet.addAll(this.c.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    private void m(u.g.a.b bVar, int i) {
        bVar.execSQL("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.f1589b[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : l) {
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            b(sb, str, str2);
            sb.append(" AFTER ");
            sb.append(str2);
            sb.append(" ON `");
            sb.append(str);
            sb.append("` BEGIN UPDATE ");
            sb.append("room_table_modification_log");
            sb.append(" SET ");
            sb.append("invalidated");
            sb.append(" = 1");
            sb.append(" WHERE ");
            sb.append("table_id");
            sb.append(" = ");
            sb.append(i);
            sb.append(" AND ");
            sb.append("invalidated");
            sb.append(" = 0");
            sb.append("; END");
            bVar.execSQL(sb.toString());
        }
    }

    private void n(u.g.a.b bVar, int i) {
        String str = this.f1589b[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : l) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            b(sb, str, str2);
            bVar.execSQL(sb.toString());
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void a(c cVar) {
        d dVarJ;
        String[] strArrJ = j(cVar.a);
        int[] iArr = new int[strArrJ.length];
        int length = strArrJ.length;
        for (int i = 0; i < length; i++) {
            Integer num = this.a.get(strArrJ[i].toLowerCase(Locale.US));
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + strArrJ[i]);
            }
            iArr[i] = num.intValue();
        }
        d dVar = new d(cVar, iArr, strArrJ);
        synchronized (this.j) {
            dVarJ = this.j.j(cVar, dVar);
        }
        if (dVarJ == null && this.i.b(iArr)) {
            o();
        }
    }

    boolean d() {
        if (!this.f1590e.t()) {
            return false;
        }
        if (!this.g) {
            this.f1590e.j().Z();
        }
        if (this.g) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    void e(u.g.a.b bVar) {
        synchronized (this) {
            if (this.g) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            bVar.execSQL("PRAGMA temp_store = MEMORY;");
            bVar.execSQL("PRAGMA recursive_triggers='ON';");
            bVar.execSQL("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            p(bVar);
            this.h = bVar.t("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
            this.g = true;
        }
    }

    public void f(String... strArr) {
        synchronized (this.j) {
            for (Map.Entry<c, d> entry : this.j) {
                if (!entry.getKey().a()) {
                    entry.getValue().b(strArr);
                }
            }
        }
    }

    void g() {
        synchronized (this) {
            this.g = false;
            this.i.e();
        }
    }

    public void h() {
        if (this.f.compareAndSet(false, true)) {
            y yVar = this.d;
            if (yVar != null) {
                yVar.e();
            }
            this.f1590e.k().execute(this.k);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void i(c cVar) {
        d dVarK;
        synchronized (this.j) {
            dVarK = this.j.k(cVar);
        }
        if (dVarK == null || !this.i.c(dVarK.a)) {
            return;
        }
        o();
    }

    void k(y yVar) {
        this.d = yVar;
        yVar.h(new Runnable() { // from class: androidx.room.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.g();
            }
        });
    }

    void l(Context context, String str) {
        new l0(context, str, this, this.f1590e.k());
    }

    void o() {
        if (this.f1590e.t()) {
            p(this.f1590e.j().Z());
        }
    }

    void p(u.g.a.b bVar) {
        if (bVar.inTransaction()) {
            return;
        }
        while (true) {
            try {
                Lock lockI = this.f1590e.i();
                lockI.lock();
                try {
                    int[] iArrA = this.i.a();
                    if (iArrA == null) {
                        lockI.unlock();
                        return;
                    }
                    int length = iArrA.length;
                    c(bVar);
                    for (int i = 0; i < length; i++) {
                        try {
                            int i2 = iArrA[i];
                            if (i2 == 1) {
                                m(bVar, i);
                            } else if (i2 == 2) {
                                n(bVar, i);
                            }
                        } catch (Throwable th) {
                            bVar.endTransaction();
                            throw th;
                        }
                    }
                    bVar.setTransactionSuccessful();
                    bVar.endTransaction();
                    this.i.d();
                    lockI.unlock();
                } catch (Throwable th2) {
                    lockI.unlock();
                    throw th2;
                }
            } catch (SQLiteException | IllegalStateException e2) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
                return;
            }
        }
    }
}
