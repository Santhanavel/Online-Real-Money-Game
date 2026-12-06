package com.google.android.datatransport.runtime.z.j;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes2.dex */
public class r0 implements j0, com.google.android.datatransport.runtime.synchronization.a, i0 {
    private static final com.google.android.datatransport.b f = com.google.android.datatransport.b.b("proto");
    private final t0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.a0.a f3396b;
    private final com.google.android.datatransport.runtime.a0.a c;
    private final k0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.w.a<String> f3397e;

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    interface b<T, U> {
        U apply(T t2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SQLiteEventStore.java */
    static class c {
        final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f3398b;

        private c(String str, String str2) {
            this.a = str;
            this.f3398b = str2;
        }
    }

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    interface d<T> {
        T a();
    }

    r0(com.google.android.datatransport.runtime.a0.a aVar, com.google.android.datatransport.runtime.a0.a aVar2, k0 k0Var, t0 t0Var, com.google.android.datatransport.runtime.w.a<String> aVar3) {
        this.a = t0Var;
        this.f3396b = aVar;
        this.c = aVar2;
        this.d = k0Var;
        this.f3397e = aVar3;
    }

    private Long D(SQLiteDatabase sQLiteDatabase, com.google.android.datatransport.runtime.p pVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(pVar.b(), String.valueOf(com.google.android.datatransport.runtime.b0.a.a(pVar.d()))));
        if (pVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(pVar.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) Z0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: com.google.android.datatransport.runtime.z.j.n
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return r0.i0((Cursor) obj);
            }
        });
    }

    private boolean F() {
        return x() * y() >= this.d.f();
    }

    static /* synthetic */ Object F0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    private List<q0> G(List<q0> list, Map<Long, Set<c>> map) {
        ListIterator<q0> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            q0 next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                com.google.android.datatransport.runtime.j.a aVarL = next.b().l();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    aVarL.c(cVar.a, cVar.f3398b);
                }
                listIterator.set(q0.a(next.c(), next.d(), aVarL.d()));
            }
        }
        return list;
    }

    static /* synthetic */ byte[] K0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            byte[] bArr2 = (byte[]) arrayList.get(i);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    static /* synthetic */ Object L(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    static /* synthetic */ Object N(Throwable th) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th);
    }

    static /* synthetic */ Object O0(String str, LogEventDropped.Reason reason, long j, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) Z0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())}), new b() { // from class: com.google.android.datatransport.runtime.z.j.q
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())});
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(reason.getNumber()));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        }
        return null;
    }

    static /* synthetic */ Object P0(long j, com.google.android.datatransport.runtime.p pVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{pVar.b(), String.valueOf(com.google.android.datatransport.runtime.b0.a.a(pVar.d()))}) < 1) {
            contentValues.put("backend_name", pVar.b());
            contentValues.put("priority", Integer.valueOf(com.google.android.datatransport.runtime.b0.a.a(pVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    private List<q0> R0(SQLiteDatabase sQLiteDatabase, final com.google.android.datatransport.runtime.p pVar) {
        final ArrayList arrayList = new ArrayList();
        Long lD = D(sQLiteDatabase, pVar);
        if (lD == null) {
            return arrayList;
        }
        Z0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", PaymentConstants.PAYLOAD, "code", "inline"}, "context_id = ?", new String[]{lD.toString()}, null, null, null, String.valueOf(this.d.d())), new b() { // from class: com.google.android.datatransport.runtime.z.j.h
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return this.a.A0(arrayList, pVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    private Map<Long, Set<c>> S0(SQLiteDatabase sQLiteDatabase, List<q0> list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).c());
            if (i < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Z0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new b() { // from class: com.google.android.datatransport.runtime.z.j.m
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return r0.F0(map, (Cursor) obj);
            }
        });
        return map;
    }

    static /* synthetic */ SQLiteDatabase T(Throwable th) {
        throw new SynchronizationException("Timed out while trying to open db.", th);
    }

    private static byte[] T0(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void U0(com.google.android.datatransport.runtime.firebase.transport.a.C0217a c0217a, Map<String, List<LogEventDropped>> map) {
        for (Map.Entry<String, List<LogEventDropped>> entry : map.entrySet()) {
            com.google.android.datatransport.runtime.firebase.transport.c.a aVarC = com.google.android.datatransport.runtime.firebase.transport.c.c();
            aVarC.c(entry.getKey());
            aVarC.b(entry.getValue());
            c0217a.a(aVarC.a());
        }
    }

    private byte[] V0(long j) {
        return (byte[]) Z0(s().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), new b() { // from class: com.google.android.datatransport.runtime.z.j.l
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return r0.K0((Cursor) obj);
            }
        });
    }

    static /* synthetic */ Long W(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    private <T> T W0(d<T> dVar, b<Throwable, T> bVar) {
        long jA = this.c.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e2) {
                if (this.c.a() >= ((long) this.d.b()) + jA) {
                    return bVar.apply(e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static com.google.android.datatransport.b X0(String str) {
        return str == null ? f : com.google.android.datatransport.b.b(str);
    }

    static /* synthetic */ com.google.android.datatransport.runtime.firebase.transport.e Y(long j, Cursor cursor) {
        cursor.moveToNext();
        long j2 = cursor.getLong(0);
        com.google.android.datatransport.runtime.firebase.transport.e.a aVarC = com.google.android.datatransport.runtime.firebase.transport.e.c();
        aVarC.c(j2);
        aVarC.b(j);
        return aVarC.a();
    }

    private static String Y0(Iterable<q0> iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator<q0> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next().c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    static <T> T Z0(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    static /* synthetic */ com.google.android.datatransport.runtime.firebase.transport.e a0(final long j, SQLiteDatabase sQLiteDatabase) {
        return (com.google.android.datatransport.runtime.firebase.transport.e) Z0(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: com.google.android.datatransport.runtime.z.j.p
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return r0.Y(j, (Cursor) obj);
            }
        });
    }

    private LogEventDropped.Reason g(int i) {
        if (i == LogEventDropped.Reason.REASON_UNKNOWN.getNumber()) {
            return LogEventDropped.Reason.REASON_UNKNOWN;
        }
        if (i == LogEventDropped.Reason.MESSAGE_TOO_OLD.getNumber()) {
            return LogEventDropped.Reason.MESSAGE_TOO_OLD;
        }
        if (i == LogEventDropped.Reason.CACHE_FULL.getNumber()) {
            return LogEventDropped.Reason.CACHE_FULL;
        }
        if (i == LogEventDropped.Reason.PAYLOAD_TOO_BIG.getNumber()) {
            return LogEventDropped.Reason.PAYLOAD_TOO_BIG;
        }
        if (i == LogEventDropped.Reason.MAX_RETRIES_REACHED.getNumber()) {
            return LogEventDropped.Reason.MAX_RETRIES_REACHED;
        }
        if (i == LogEventDropped.Reason.INVALID_PAYLOD.getNumber()) {
            return LogEventDropped.Reason.INVALID_PAYLOD;
        }
        if (i == LogEventDropped.Reason.SERVER_ERROR.getNumber()) {
            return LogEventDropped.Reason.SERVER_ERROR;
        }
        com.google.android.datatransport.runtime.x.a.b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
        return LogEventDropped.Reason.REASON_UNKNOWN;
    }

    static /* synthetic */ Long i0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    private void l(final SQLiteDatabase sQLiteDatabase) {
        W0(new d() { // from class: com.google.android.datatransport.runtime.z.j.r
            @Override // com.google.android.datatransport.runtime.z.j.r0.d
            public final Object a() {
                return r0.L(sQLiteDatabase);
            }
        }, new b() { // from class: com.google.android.datatransport.runtime.z.j.u
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                r0.N((Throwable) obj);
                throw null;
            }
        });
    }

    private long m(SQLiteDatabase sQLiteDatabase, com.google.android.datatransport.runtime.p pVar) {
        Long lD = D(sQLiteDatabase, pVar);
        if (lD != null) {
            return lD.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", pVar.b());
        contentValues.put("priority", Integer.valueOf(com.google.android.datatransport.runtime.b0.a.a(pVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (pVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(pVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    static /* synthetic */ List m0(SQLiteDatabase sQLiteDatabase) {
        return (List) Z0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: com.google.android.datatransport.runtime.z.j.a
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return r0.r0((Cursor) obj);
            }
        });
    }

    static /* synthetic */ List r0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            com.google.android.datatransport.runtime.p.a aVarA = com.google.android.datatransport.runtime.p.a();
            aVarA.b(cursor.getString(1));
            aVarA.d(com.google.android.datatransport.runtime.b0.a.b(cursor.getInt(2)));
            aVarA.c(T0(cursor.getString(3)));
            arrayList.add(aVarA.a());
        }
        return arrayList;
    }

    private com.google.android.datatransport.runtime.firebase.transport.b w() {
        com.google.android.datatransport.runtime.firebase.transport.b.a aVarB = com.google.android.datatransport.runtime.firebase.transport.b.b();
        com.google.android.datatransport.runtime.firebase.transport.d.a aVarC = com.google.android.datatransport.runtime.firebase.transport.d.c();
        aVarC.b(p());
        aVarC.c(k0.a.f());
        aVarB.b(aVarC.a());
        return aVarB.a();
    }

    private long x() {
        return s().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long y() {
        return s().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private com.google.android.datatransport.runtime.firebase.transport.e z() {
        final long jA = this.f3396b.a();
        return (com.google.android.datatransport.runtime.firebase.transport.e) E(new b() { // from class: com.google.android.datatransport.runtime.z.j.v
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return r0.a0(jA, (SQLiteDatabase) obj);
            }
        });
    }

    public /* synthetic */ Object A0(List list, com.google.android.datatransport.runtime.p pVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            com.google.android.datatransport.runtime.j.a aVarA = com.google.android.datatransport.runtime.j.a();
            aVarA.j(cursor.getString(1));
            aVarA.i(cursor.getLong(2));
            aVarA.k(cursor.getLong(3));
            if (z) {
                aVarA.h(new com.google.android.datatransport.runtime.i(X0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarA.h(new com.google.android.datatransport.runtime.i(X0(cursor.getString(4)), V0(j)));
            }
            if (!cursor.isNull(6)) {
                aVarA.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(q0.a(j, pVar, aVarA.d()));
        }
        return null;
    }

    @Override // com.google.android.datatransport.runtime.z.j.j0
    public void B(final com.google.android.datatransport.runtime.p pVar, final long j) {
        E(new b() { // from class: com.google.android.datatransport.runtime.z.j.t
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return r0.P0(j, pVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.z.j.j0
    public void B0(Iterable<q0> iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + Y0(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            E(new b() { // from class: com.google.android.datatransport.runtime.z.j.e
                @Override // com.google.android.datatransport.runtime.z.j.r0.b
                public final Object apply(Object obj) {
                    return this.a.M0(str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    <T> T E(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseS = s();
        sQLiteDatabaseS.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseS);
            sQLiteDatabaseS.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseS.endTransaction();
        }
    }

    public /* synthetic */ Object H(Cursor cursor) {
        while (cursor.moveToNext()) {
            f(cursor.getInt(0), LogEventDropped.Reason.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    public /* synthetic */ Integer J(long j, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {String.valueOf(j)};
        Z0(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: com.google.android.datatransport.runtime.z.j.g
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return this.a.H((Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    public /* synthetic */ Long J0(com.google.android.datatransport.runtime.j jVar, com.google.android.datatransport.runtime.p pVar, SQLiteDatabase sQLiteDatabase) {
        if (F()) {
            f(1L, LogEventDropped.Reason.CACHE_FULL, jVar.j());
            return -1L;
        }
        long jM = m(sQLiteDatabase, pVar);
        int iE = this.d.e();
        byte[] bArrA = jVar.e().a();
        boolean z = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jM));
        contentValues.put("transport_name", jVar.j());
        contentValues.put("timestamp_ms", Long.valueOf(jVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(jVar.k()));
        contentValues.put("payload_encoding", jVar.e().b().a());
        contentValues.put("code", jVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z));
        contentValues.put(PaymentConstants.PAYLOAD, z ? bArrA : new byte[0]);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z) {
            int iCeil = (int) Math.ceil(((double) bArrA.length) / ((double) iE));
            for (int i = 1; i <= iCeil; i++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i - 1) * iE, Math.min(i * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : jVar.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    public /* synthetic */ Object L0(Cursor cursor) {
        while (cursor.moveToNext()) {
            f(cursor.getInt(0), LogEventDropped.Reason.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    public /* synthetic */ Object M0(String str, String str2, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        Z0(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: com.google.android.datatransport.runtime.z.j.y
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return this.a.L0((Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    @Override // com.google.android.datatransport.runtime.z.j.j0
    public Iterable<com.google.android.datatransport.runtime.p> O() {
        return (Iterable) E(new b() { // from class: com.google.android.datatransport.runtime.z.j.i
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return r0.m0((SQLiteDatabase) obj);
            }
        });
    }

    public /* synthetic */ Object Q0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.f3396b.a()).execute();
        return null;
    }

    @Override // com.google.android.datatransport.runtime.z.j.i0
    public void a() {
        E(new b() { // from class: com.google.android.datatransport.runtime.z.j.j
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return this.a.Q0((SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a
    public <T> T b(com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a<T> interfaceC0218a) {
        SQLiteDatabase sQLiteDatabaseS = s();
        l(sQLiteDatabaseS);
        try {
            T tG = interfaceC0218a.G();
            sQLiteDatabaseS.setTransactionSuccessful();
            return tG;
        } finally {
            sQLiteDatabaseS.endTransaction();
        }
    }

    @Override // com.google.android.datatransport.runtime.z.j.i0
    public com.google.android.datatransport.runtime.firebase.transport.a c() {
        final com.google.android.datatransport.runtime.firebase.transport.a.C0217a c0217aE = com.google.android.datatransport.runtime.firebase.transport.a.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (com.google.android.datatransport.runtime.firebase.transport.a) E(new b() { // from class: com.google.android.datatransport.runtime.z.j.d
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return this.a.z0(str, map, c0217aE, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // com.google.android.datatransport.runtime.z.j.i0
    public void f(final long j, final LogEventDropped.Reason reason, final String str) {
        E(new b() { // from class: com.google.android.datatransport.runtime.z.j.f
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return r0.O0(str, reason, j, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.z.j.j0
    public int h() {
        final long jA = this.f3396b.a() - this.d.c();
        return ((Integer) E(new b() { // from class: com.google.android.datatransport.runtime.z.j.o
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return this.a.J(jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    public /* synthetic */ Boolean j0(com.google.android.datatransport.runtime.p pVar, SQLiteDatabase sQLiteDatabase) {
        Long lD = D(sQLiteDatabase, pVar);
        return lD == null ? Boolean.FALSE : (Boolean) Z0(s().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lD.toString()}), new b() { // from class: com.google.android.datatransport.runtime.z.j.f0
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.z.j.j0
    public void n(Iterable<q0> iterable) {
        if (iterable.iterator().hasNext()) {
            s().compileStatement("DELETE FROM events WHERE _id in " + Y0(iterable)).execute();
        }
    }

    long p() {
        return x() * y();
    }

    @Override // com.google.android.datatransport.runtime.z.j.j0
    public q0 p0(final com.google.android.datatransport.runtime.p pVar, final com.google.android.datatransport.runtime.j jVar) {
        com.google.android.datatransport.runtime.x.a.c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", pVar.d(), jVar.j(), pVar.b());
        long jLongValue = ((Long) E(new b() { // from class: com.google.android.datatransport.runtime.z.j.k
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return this.a.J0(jVar, pVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return q0.a(jLongValue, pVar, jVar);
    }

    SQLiteDatabase s() {
        final t0 t0Var = this.a;
        Objects.requireNonNull(t0Var);
        return (SQLiteDatabase) W0(new d() { // from class: com.google.android.datatransport.runtime.z.j.e0
            @Override // com.google.android.datatransport.runtime.z.j.r0.d
            public final Object a() {
                return t0Var.getWritableDatabase();
            }
        }, new b() { // from class: com.google.android.datatransport.runtime.z.j.s
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                r0.T((Throwable) obj);
                throw null;
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.z.j.j0
    public long t0(com.google.android.datatransport.runtime.p pVar) {
        return ((Long) Z0(s().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{pVar.b(), String.valueOf(com.google.android.datatransport.runtime.b0.a.a(pVar.d()))}), new b() { // from class: com.google.android.datatransport.runtime.z.j.x
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return r0.W((Cursor) obj);
            }
        })).longValue();
    }

    @Override // com.google.android.datatransport.runtime.z.j.j0
    public Iterable<q0> v(final com.google.android.datatransport.runtime.p pVar) {
        return (Iterable) E(new b() { // from class: com.google.android.datatransport.runtime.z.j.w
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return this.a.x0(pVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.z.j.j0
    public boolean w0(final com.google.android.datatransport.runtime.p pVar) {
        return ((Boolean) E(new b() { // from class: com.google.android.datatransport.runtime.z.j.c
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return this.a.j0(pVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    public /* synthetic */ List x0(com.google.android.datatransport.runtime.p pVar, SQLiteDatabase sQLiteDatabase) {
        List<q0> listR0 = R0(sQLiteDatabase, pVar);
        return G(listR0, S0(sQLiteDatabase, listR0));
    }

    public /* synthetic */ com.google.android.datatransport.runtime.firebase.transport.a y0(Map map, com.google.android.datatransport.runtime.firebase.transport.a.C0217a c0217a, Cursor cursor) {
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            LogEventDropped.Reason reasonG = g(cursor.getInt(1));
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            List list = (List) map.get(string);
            LogEventDropped.a aVarC = LogEventDropped.c();
            aVarC.c(reasonG);
            aVarC.b(j);
            list.add(aVarC.a());
        }
        U0(c0217a, map);
        c0217a.e(z());
        c0217a.d(w());
        c0217a.c(this.f3397e.get());
        return c0217a.b();
    }

    public /* synthetic */ com.google.android.datatransport.runtime.firebase.transport.a z0(String str, final Map map, final com.google.android.datatransport.runtime.firebase.transport.a.C0217a c0217a, SQLiteDatabase sQLiteDatabase) {
        return (com.google.android.datatransport.runtime.firebase.transport.a) Z0(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: com.google.android.datatransport.runtime.z.j.b
            @Override // com.google.android.datatransport.runtime.z.j.r0.b
            public final Object apply(Object obj) {
                return this.a.y0(map, c0217a, (Cursor) obj);
            }
        });
    }
}
