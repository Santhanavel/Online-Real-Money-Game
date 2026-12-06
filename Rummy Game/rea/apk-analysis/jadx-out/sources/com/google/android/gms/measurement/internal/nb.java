package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class nb {
    private com.google.android.gms.internal.measurement.n4 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f3955b;
    private long c;
    final /* synthetic */ b d;

    /* synthetic */ nb(b bVar, mb mbVar) {
        this.d = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0101 A[PHI: r14
  0x0101: PHI (r14v3 android.database.Cursor) = (r14v2 android.database.Cursor), (r14v6 android.database.Cursor) binds: [B:40:0x00ff, B:31:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x01e7  */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x01e4: MOVE (r5 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:70:0x01e4 */
    final com.google.android.gms.internal.measurement.n4 a(String str, com.google.android.gms.internal.measurement.n4 n4Var) {
        Cursor cursor;
        Cursor cursorRawQuery;
        Cursor cursor2;
        Pair pairCreate;
        Object obj;
        String strE = n4Var.E();
        List listF = n4Var.F();
        this.d.f3901b.e0();
        Long l = (Long) wa.o(n4Var, "_eid");
        if (l != null) {
            if (strE.equals("_ep")) {
                com.google.android.gms.common.internal.r.k(l);
                this.d.f3901b.e0();
                String str2 = (String) wa.o(n4Var, "_en");
                if (TextUtils.isEmpty(str2)) {
                    this.d.a.b().t().b("Extra parameter without an event name. eventId", l);
                    return null;
                }
                if (this.a == null || this.f3955b == null || l.longValue() != this.f3955b.longValue()) {
                    m mVarU = this.d.f3901b.U();
                    mVarU.h();
                    mVarU.i();
                    try {
                        try {
                            cursorRawQuery = mVarU.P().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l.toString()});
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    byte[] blob = cursorRawQuery.getBlob(0);
                                    Long lValueOf = Long.valueOf(cursorRawQuery.getLong(1));
                                    try {
                                        com.google.android.gms.internal.measurement.m4 m4VarB = com.google.android.gms.internal.measurement.n4.B();
                                        wa.C(m4VarB, blob);
                                        pairCreate = Pair.create((com.google.android.gms.internal.measurement.n4) m4VarB.n(), lValueOf);
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                    } catch (IOException e2) {
                                        mVarU.a.b().r().d("Failed to merge main event. appId, eventId", f4.z(str), l, e2);
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        pairCreate = null;
                                    }
                                } else {
                                    mVarU.a.b().v().a("Main event not found");
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    pairCreate = null;
                                }
                            } catch (SQLiteException e3) {
                                e = e3;
                                mVarU.a.b().r().b("Error selecting main event", e);
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                pairCreate = null;
                                if (pairCreate != null) {
                                }
                                this.d.a.b().t().c("Extra parameter without existing main event. eventName, eventId", str2, l);
                                return null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = cursor2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                        cursorRawQuery = null;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = null;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                    if (pairCreate != null || (obj = pairCreate.first) == null) {
                        this.d.a.b().t().c("Extra parameter without existing main event. eventName, eventId", str2, l);
                        return null;
                    }
                    this.a = (com.google.android.gms.internal.measurement.n4) obj;
                    this.c = ((Long) pairCreate.second).longValue();
                    this.d.f3901b.e0();
                    this.f3955b = (Long) wa.o(this.a, "_eid");
                }
                long j = this.c - 1;
                this.c = j;
                if (j <= 0) {
                    m mVarU2 = this.d.f3901b.U();
                    mVarU2.h();
                    mVarU2.a.b().v().b("Clearing complex main event info. appId", str);
                    try {
                        mVarU2.P().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e5) {
                        mVarU2.a.b().r().b("Error clearing complex main event", e5);
                    }
                } else {
                    this.d.f3901b.U().v(str, l, this.c, this.a);
                }
                ArrayList arrayList = new ArrayList();
                for (com.google.android.gms.internal.measurement.r4 r4Var : this.a.F()) {
                    this.d.f3901b.e0();
                    if (wa.n(n4Var, r4Var.D()) == null) {
                        arrayList.add(r4Var);
                    }
                }
                if (arrayList.isEmpty()) {
                    this.d.a.b().t().b("No unique parameters in main event. eventName", str2);
                } else {
                    arrayList.addAll(listF);
                    listF = arrayList;
                }
                strE = str2;
            } else {
                this.f3955b = l;
                this.a = n4Var;
                this.d.f3901b.e0();
                Object objO = wa.o(n4Var, "_epc");
                long jLongValue = ((Long) (objO != null ? objO : 0L)).longValue();
                this.c = jLongValue;
                if (jLongValue <= 0) {
                    this.d.a.b().t().b("Complex event with zero extra param count. eventName", strE);
                } else {
                    m mVarU3 = this.d.f3901b.U();
                    com.google.android.gms.common.internal.r.k(l);
                    mVarU3.v(str, l, this.c, n4Var);
                }
            }
        }
        com.google.android.gms.internal.measurement.m4 m4Var = (com.google.android.gms.internal.measurement.m4) n4Var.l();
        m4Var.z(strE);
        m4Var.x();
        m4Var.t(listF);
        return (com.google.android.gms.internal.measurement.n4) m4Var.n();
    }
}
