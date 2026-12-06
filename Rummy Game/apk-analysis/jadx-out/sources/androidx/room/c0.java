package androidx.room;

import java.util.Map;
import java.util.concurrent.Executor;
import kotlinx.coroutines.r1;

/* JADX INFO: compiled from: CoroutinesRoom.kt */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    public static final kotlinx.coroutines.i0 a(RoomDatabase roomDatabase) {
        kotlin.u.d.l.e(roomDatabase, "$this$queryDispatcher");
        Map<String, Object> mapH = roomDatabase.h();
        kotlin.u.d.l.d(mapH, "backingFieldMap");
        Object objA = mapH.get("QueryDispatcher");
        if (objA == null) {
            Executor executorK = roomDatabase.k();
            kotlin.u.d.l.d(executorK, "queryExecutor");
            objA = r1.a(executorK);
            mapH.put("QueryDispatcher", objA);
        }
        if (objA != null) {
            return (kotlinx.coroutines.i0) objA;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
    }

    public static final kotlinx.coroutines.i0 b(RoomDatabase roomDatabase) {
        kotlin.u.d.l.e(roomDatabase, "$this$transactionDispatcher");
        Map<String, Object> mapH = roomDatabase.h();
        kotlin.u.d.l.d(mapH, "backingFieldMap");
        Object objA = mapH.get("TransactionDispatcher");
        if (objA == null) {
            Executor executorM = roomDatabase.m();
            kotlin.u.d.l.d(executorM, "transactionExecutor");
            objA = r1.a(executorM);
            mapH.put("TransactionDispatcher", objA);
        }
        if (objA != null) {
            return (kotlinx.coroutines.i0) objA;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
    }
}
