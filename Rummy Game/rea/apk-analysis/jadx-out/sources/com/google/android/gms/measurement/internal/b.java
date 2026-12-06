package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.google.android.gms.internal.measurement.wc;
import com.google.android.gms.internal.measurement.zc;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.Labels;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class b extends ha {
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set f3847e;
    private Map f;
    private Long g;
    private Long h;

    b(ua uaVar) {
        super(uaVar);
    }

    private final lb n(Integer num) {
        if (this.f.containsKey(num)) {
            return (lb) this.f.get(num);
        }
        lb lbVar = new lb(this, this.d, null);
        this.f.put(num, lbVar);
        return lbVar;
    }

    private final boolean o(int i, int i2) {
        lb lbVar = (lb) this.f.get(Integer.valueOf(i));
        if (lbVar == null) {
            return false;
        }
        return lbVar.d.get(i2);
    }

    @Override // com.google.android.gms.measurement.internal.ha
    protected final boolean l() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0253  */
    /* JADX WARN: Code duplicated, block: B:104:0x025e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0266  */
    /* JADX WARN: Code duplicated, block: B:107:0x0271  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a3 A[Catch: all -> 0x02db, SQLiteException -> 0x02de, LOOP:11: B:111:0x02a3->B:527:?, LOOP_START, TryCatch #9 {SQLiteException -> 0x02de, blocks: (B:109:0x029d, B:111:0x02a3, B:113:0x02b4, B:114:0x02bc, B:118:0x02d4), top: B:459:0x029d }] */
    /* JADX WARN: Code duplicated, block: B:113:0x02b4 A[Catch: all -> 0x02db, SQLiteException -> 0x02de, TryCatch #9 {SQLiteException -> 0x02de, blocks: (B:109:0x029d, B:111:0x02a3, B:113:0x02b4, B:114:0x02bc, B:118:0x02d4), top: B:459:0x029d }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02d0 A[PHI: r0 r5
  0x02d0: PHI (r0v69 java.util.Map) = (r0v45 java.util.Map), (r0v71 java.util.Map), (r0v39 java.util.Map) binds: [B:130:0x02fd, B:119:0x02d8, B:116:0x02ce] A[DONT_GENERATE, DONT_INLINE]
  0x02d0: PHI (r5v16 android.database.Cursor) = (r5v9 android.database.Cursor), (r5v17 android.database.Cursor), (r5v17 android.database.Cursor) binds: [B:130:0x02fd, B:119:0x02d8, B:116:0x02ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x02d4 A[Catch: all -> 0x02db, SQLiteException -> 0x02de, TRY_ENTER, TRY_LEAVE, TryCatch #9 {SQLiteException -> 0x02de, blocks: (B:109:0x029d, B:111:0x02a3, B:113:0x02b4, B:114:0x02bc, B:118:0x02d4), top: B:459:0x029d }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0315  */
    /* JADX WARN: Code duplicated, block: B:138:0x0323  */
    /* JADX WARN: Code duplicated, block: B:140:0x033f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0462  */
    /* JADX WARN: Code duplicated, block: B:183:0x0466  */
    /* JADX WARN: Code duplicated, block: B:187:0x0473  */
    /* JADX WARN: Code duplicated, block: B:189:0x0498  */
    /* JADX WARN: Code duplicated, block: B:195:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:199:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:200:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:204:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:210:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:217:0x0525  */
    /* JADX WARN: Code duplicated, block: B:220:0x052e  */
    /* JADX WARN: Code duplicated, block: B:222:0x0538  */
    /* JADX WARN: Code duplicated, block: B:224:0x055e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0562  */
    /* JADX WARN: Code duplicated, block: B:230:0x057f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:255:0x0619  */
    /* JADX WARN: Code duplicated, block: B:258:0x062e  */
    /* JADX WARN: Code duplicated, block: B:262:0x0652  */
    /* JADX WARN: Code duplicated, block: B:263:0x0691  */
    /* JADX WARN: Code duplicated, block: B:266:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:272:0x072b  */
    /* JADX WARN: Code duplicated, block: B:279:0x0752  */
    /* JADX WARN: Code duplicated, block: B:281:0x075d  */
    /* JADX WARN: Code duplicated, block: B:288:0x0781  */
    /* JADX WARN: Code duplicated, block: B:290:0x0786 A[LOOP:8: B:273:0x072d->B:290:0x0786, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:293:0x078d  */
    /* JADX WARN: Code duplicated, block: B:296:0x0797 A[PHI: r0 r5 r22 r28 r29
  0x0797: PHI (r0v92 java.util.Map) = (r0v94 java.util.Map), (r0v101 java.util.Map) binds: [B:313:0x07c9, B:295:0x0795] A[DONT_GENERATE, DONT_INLINE]
  0x0797: PHI (r5v33 android.database.Cursor) = (r5v34 android.database.Cursor), (r5v36 android.database.Cursor) binds: [B:313:0x07c9, B:295:0x0795] A[DONT_GENERATE, DONT_INLINE]
  0x0797: PHI (r22v13 com.google.android.gms.measurement.internal.s) = (r22v14 com.google.android.gms.measurement.internal.s), (r22v18 com.google.android.gms.measurement.internal.s) binds: [B:313:0x07c9, B:295:0x0795] A[DONT_GENERATE, DONT_INLINE]
  0x0797: PHI (r28v7 java.lang.String) = (r28v8 java.lang.String), (r28v11 java.lang.String) binds: [B:313:0x07c9, B:295:0x0795] A[DONT_GENERATE, DONT_INLINE]
  0x0797: PHI (r29v8 java.lang.String) = (r29v9 java.lang.String), (r29v11 java.lang.String) binds: [B:313:0x07c9, B:295:0x0795] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:319:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:323:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:329:0x0821  */
    /* JADX WARN: Code duplicated, block: B:331:0x084a A[LOOP:10: B:327:0x081b->B:331:0x084a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:339:0x087f  */
    /* JADX WARN: Code duplicated, block: B:342:0x088e  */
    /* JADX WARN: Code duplicated, block: B:344:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:348:0x08e5 A[Catch: SQLiteException -> 0x094f, all -> 0x0978, LOOP:4: B:348:0x08e5->B:365:0x093e, LOOP_START, PHI: r3
  0x08e5: PHI (r3v68 java.util.Iterator) = (r3v61 java.util.Iterator), (r3v70 java.util.Iterator) binds: [B:347:0x08e3, B:365:0x093e] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #17 {all -> 0x0978, blocks: (B:346:0x08df, B:348:0x08e5, B:349:0x08ea, B:351:0x08fa, B:353:0x090a, B:355:0x0915, B:360:0x0931, B:357:0x091c, B:359:0x092a, B:380:0x095c, B:367:0x0943), top: B:467:0x08df }] */
    /* JADX WARN: Code duplicated, block: B:353:0x090a A[Catch: SQLiteException -> 0x094f, all -> 0x0978, TryCatch #17 {all -> 0x0978, blocks: (B:346:0x08df, B:348:0x08e5, B:349:0x08ea, B:351:0x08fa, B:353:0x090a, B:355:0x0915, B:360:0x0931, B:357:0x091c, B:359:0x092a, B:380:0x095c, B:367:0x0943), top: B:467:0x08df }] */
    /* JADX WARN: Code duplicated, block: B:354:0x0913  */
    /* JADX WARN: Code duplicated, block: B:363:0x0939  */
    /* JADX WARN: Code duplicated, block: B:365:0x093e A[LOOP:4: B:348:0x08e5->B:365:0x093e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:366:0x0941  */
    /* JADX WARN: Code duplicated, block: B:369:0x0949 A[PHI: r0 r13 r65
  0x0949: PHI (r0v140 java.util.Map) = (r0v142 java.util.Map), (r0v148 java.util.Map) binds: [B:381:0x0971, B:368:0x0947] A[DONT_GENERATE, DONT_INLINE]
  0x0949: PHI (r13v16 android.database.Cursor) = (r13v17 android.database.Cursor), (r13v18 android.database.Cursor) binds: [B:381:0x0971, B:368:0x0947] A[DONT_GENERATE, DONT_INLINE]
  0x0949: PHI (r65v8 java.util.Iterator) = (r65v9 java.util.Iterator), (r65v12 java.util.Iterator) binds: [B:381:0x0971, B:368:0x0947] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:389:0x0980  */
    /* JADX WARN: Code duplicated, block: B:393:0x0994  */
    /* JADX WARN: Code duplicated, block: B:396:0x09b9  */
    /* JADX WARN: Code duplicated, block: B:399:0x09ca  */
    /* JADX WARN: Code duplicated, block: B:401:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:403:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:404:0x09fe  */
    /* JADX WARN: Code duplicated, block: B:406:0x0a2e  */
    /* JADX WARN: Code duplicated, block: B:409:0x0a36  */
    /* JADX WARN: Code duplicated, block: B:418:0x0a87  */
    /* JADX WARN: Code duplicated, block: B:419:0x0a90  */
    /* JADX WARN: Code duplicated, block: B:423:0x0a9f A[PHI: r66
  0x0a9f: PHI (r66v6 java.util.Map) = (r66v7 java.util.Map), (r0v120 java.util.Map) binds: [B:422:0x0a9d, B:420:0x0a91] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:429:0x0ace  */
    /* JADX WARN: Code duplicated, block: B:434:0x0b2e A[Catch: SQLiteException -> 0x0b42, TRY_LEAVE, TryCatch #19 {SQLiteException -> 0x0b42, blocks: (B:432:0x0b24, B:434:0x0b2e), top: B:469:0x0b24 }] */
    /* JADX WARN: Code duplicated, block: B:497:0x0b59 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:0x0937 A[EDGE_INSN: B:502:0x0937->B:362:0x0937 BREAK  A[LOOP:4: B:348:0x08e5->B:365:0x093e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:503:0x09aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:505:0x0aa8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:506:0x0a9b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:507:0x0a71 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:511:0x063c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:513:0x0628 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:515:0x077f A[EDGE_INSN: B:515:0x077f->B:287:0x077f BREAK  A[LOOP:8: B:273:0x072d->B:290:0x0786], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:517:0x0810 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:518:0x0802 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:519:0x0861 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:521:0x07e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:525:0x0856 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:529:0x05dd A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:536:0x04b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:538:0x04a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:541:0x04fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:544:0x04eb A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:557:0x044d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:576:0x0215 A[EDGE_INSN: B:576:0x0215->B:81:0x0215 BREAK  A[LOOP:22: B:70:0x01ca->B:84:0x021d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x017b  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b5 A[Catch: SQLiteException -> 0x0228, all -> 0x0b5e, TRY_LEAVE, TryCatch #11 {SQLiteException -> 0x0228, blocks: (B:63:0x01af, B:65:0x01b5, B:69:0x01c5, B:70:0x01ca, B:71:0x01d4, B:72:0x01e3, B:74:0x01f2), top: B:460:0x01af }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c5 A[Catch: SQLiteException -> 0x0228, all -> 0x0b5e, TRY_ENTER, TryCatch #11 {SQLiteException -> 0x0228, blocks: (B:63:0x01af, B:65:0x01b5, B:69:0x01c5, B:70:0x01ca, B:71:0x01d4, B:72:0x01e3, B:74:0x01f2), top: B:460:0x01af }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0217  */
    /* JADX WARN: Code duplicated, block: B:84:0x021d A[LOOP:22: B:70:0x01ca->B:84:0x021d, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v29, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v55, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v59, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    final List m(String str, List list, List list2, Long l, Long l2) throws Throwable {
        int i;
        int i2;
        boolean z;
        ?? r5;
        Map map;
        Cursor cursor;
        String str2;
        Cursor cursorQuery;
        Map map2;
        String str3;
        Map map3;
        Iterator it;
        String str4;
        String str5;
        int iIntValue;
        com.google.android.gms.internal.measurement.d5 d5Var;
        BitSet bitSet;
        BitSet bitSet2;
        u.b.a aVar;
        List<com.google.android.gms.internal.measurement.f3> list3;
        int i3;
        String str6;
        Long lValueOf;
        String str7;
        Map aVar2;
        ?? P;
        Cursor cursorRawQuery;
        u.b.a aVar3;
        Iterator it2;
        com.google.android.gms.internal.measurement.d5 d5Var2;
        List list4;
        Map map4;
        Integer numValueOf;
        List arrayList;
        nb nbVar;
        u.b.a aVar4;
        Iterator it3;
        com.google.android.gms.internal.measurement.n4 n4Var;
        com.google.android.gms.internal.measurement.n4 n4VarA;
        m mVarU;
        String str8;
        String strE;
        s sVarV;
        s sVar;
        long j;
        String strE2;
        Map mapEmptyMap;
        s sVar2;
        Iterator it4;
        int iIntValue2;
        Set set;
        Integer numValueOf2;
        boolean zK;
        ob obVar;
        m mVarU2;
        String str9;
        u.b.a aVar5;
        String str10;
        String str11;
        Cursor cursorQuery2;
        Integer numValueOf3;
        List list5;
        List arrayList2;
        String str12;
        u.b.a aVar6;
        Iterator it5;
        String strC;
        Map mapEmptyMap2;
        String str13;
        String str14;
        Iterator it6;
        int iIntValue3;
        Set set2;
        Integer numValueOf4;
        Iterator it7;
        boolean zK2;
        com.google.android.gms.internal.measurement.n3 n3Var;
        Integer numValueOf5;
        qb qbVar;
        Integer numValueOf6;
        m mVarU3;
        String str15;
        u.b.a aVar7;
        Cursor cursor2;
        Cursor cursorQuery3;
        Integer numValueOf7;
        List list6;
        List arrayList3;
        String str16;
        ArrayList arrayList4;
        Iterator it8;
        m mVarU4;
        String str17;
        ContentValues contentValues;
        u.b.a aVar8;
        int i4;
        Cursor cursorQuery4;
        List arrayList5;
        String str18 = "current_results";
        com.google.android.gms.common.internal.r.g(str);
        com.google.android.gms.common.internal.r.k(list);
        com.google.android.gms.common.internal.r.k(list2);
        this.d = str;
        this.f3847e = new HashSet();
        this.f = new u.b.a();
        this.g = l;
        this.h = l2;
        Iterator it9 = list.iterator();
        while (true) {
            i = 0;
            i2 = 1;
            if (!it9.hasNext()) {
                z = false;
                break;
            }
            if ("_s".equals(((com.google.android.gms.internal.measurement.n4) it9.next()).E())) {
                z = true;
                break;
            }
        }
        wc.b();
        boolean zB = this.a.z().B(this.d, r3.Y);
        wc.b();
        boolean zB2 = this.a.z().B(this.d, r3.X);
        if (z) {
            m mVarU5 = this.f3901b.U();
            String str19 = this.d;
            mVarU5.i();
            mVarU5.h();
            com.google.android.gms.common.internal.r.g(str19);
            ContentValues contentValues2 = new ContentValues();
            ?? r6 = "current_session_count";
            contentValues2.put("current_session_count", (Integer) 0);
            try {
                r6 = new String[]{str19};
                mVarU5.P().update("events", contentValues2, "app_id = ?", r6);
                r5 = r6;
            } catch (SQLiteException e2) {
                mVarU5.a.b().r().c("Error resetting session-scoped event counts. appId", f4.z(str19), e2);
                r5 = r6;
            }
        }
        Map mapEmptyMap3 = Collections.emptyMap();
        String str20 = "Failed to merge filter. appId";
        String str21 = "Database error querying filters. appId";
        String str22 = Labels.Device.DATA;
        String str23 = "audience_id";
        if (zB2 && zB) {
            m mVarU6 = this.f3901b.U();
            String str24 = this.d;
            com.google.android.gms.common.internal.r.g(str24);
            u.b.a aVar9 = new u.b.a();
            try {
                try {
                    cursorQuery4 = mVarU6.P().query("event_filters", new String[]{"audience_id", Labels.Device.DATA}, "app_id=?", new String[]{str24}, null, null, null);
                    try {
                        if (cursorQuery4.moveToFirst()) {
                            while (true) {
                                byte[] blob = cursorQuery4.getBlob(i2);
                                try {
                                    com.google.android.gms.internal.measurement.e3 e3VarZ = com.google.android.gms.internal.measurement.f3.z();
                                    wa.C(e3VarZ, blob);
                                    com.google.android.gms.internal.measurement.f3 f3Var = (com.google.android.gms.internal.measurement.f3) e3VarZ.n();
                                    if (f3Var.K()) {
                                        Integer numValueOf8 = Integer.valueOf(cursorQuery4.getInt(i));
                                        List list7 = (List) aVar9.get(numValueOf8);
                                        if (list7 == null) {
                                            arrayList5 = new ArrayList();
                                            aVar9.put(numValueOf8, arrayList5);
                                        } else {
                                            arrayList5 = list7;
                                        }
                                        arrayList5.add(f3Var);
                                    }
                                } catch (IOException e3) {
                                    mVarU6.a.b().r().c("Failed to merge filter. appId", f4.z(str24), e3);
                                }
                                if (!cursorQuery4.moveToNext()) {
                                    break;
                                }
                                i = 0;
                                i2 = 1;
                            }
                            if (cursorQuery4 != null) {
                                cursorQuery4.close();
                            }
                            map = aVar9;
                        } else {
                            mapEmptyMap3 = Collections.emptyMap();
                            if (cursorQuery4 != null) {
                                cursorQuery4.close();
                            }
                            map = mapEmptyMap3;
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                        mVarU6.a.b().r().c("Database error querying filters. appId", f4.z(str24), e);
                        mapEmptyMap3 = Collections.emptyMap();
                        if (cursorQuery4 != null) {
                        }
                        map = mapEmptyMap3;
                        m mVarU7 = this.f3901b.U();
                        String str25 = this.d;
                        mVarU7.i();
                        mVarU7.h();
                        com.google.android.gms.common.internal.r.g(str25);
                        cursorQuery = mVarU7.P().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str25}, null, null, null);
                        try {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    aVar8 = new u.b.a();
                                    while (true) {
                                        i4 = cursorQuery.getInt(0);
                                        byte[] blob2 = cursorQuery.getBlob(1);
                                        try {
                                            com.google.android.gms.internal.measurement.c5 c5VarC = com.google.android.gms.internal.measurement.d5.C();
                                            wa.C(c5VarC, blob2);
                                            aVar8.put(Integer.valueOf(i4), (com.google.android.gms.internal.measurement.d5) c5VarC.n());
                                            str2 = str23;
                                        } catch (IOException e5) {
                                            str2 = str23;
                                            try {
                                                mVarU7.a.b().r().d("Failed to merge filter results. appId, audienceId, error", f4.z(str25), Integer.valueOf(i4), e5);
                                            } catch (SQLiteException e6) {
                                                e = e6;
                                                str22 = str22;
                                                mVarU7.a.b().r().c("Database error querying filter results. appId", f4.z(str25), e);
                                                Map mapEmptyMap4 = Collections.emptyMap();
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                map2 = mapEmptyMap4;
                                                if (map2.isEmpty()) {
                                                    str5 = "Database error querying filters. appId";
                                                    str4 = "Failed to merge filter. appId";
                                                } else {
                                                    HashSet hashSet = new HashSet(map2.keySet());
                                                    if (z) {
                                                        String str26 = this.d;
                                                        m mVarU8 = this.f3901b.U();
                                                        str7 = this.d;
                                                        mVarU8.i();
                                                        mVarU8.h();
                                                        com.google.android.gms.common.internal.r.g(str7);
                                                        aVar2 = new u.b.a();
                                                        P = mVarU8.P();
                                                        try {
                                                            try {
                                                                cursorRawQuery = P.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str7, str7});
                                                                try {
                                                                    if (cursorRawQuery.moveToFirst()) {
                                                                        do {
                                                                            numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                            arrayList = (List) aVar2.get(numValueOf);
                                                                            if (arrayList == null) {
                                                                                arrayList = new ArrayList();
                                                                                aVar2.put(numValueOf, arrayList);
                                                                            }
                                                                            arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                        } while (cursorRawQuery.moveToNext());
                                                                        if (cursorRawQuery != null) {
                                                                            cursorRawQuery.close();
                                                                        }
                                                                    } else {
                                                                        aVar2 = Collections.emptyMap();
                                                                        if (cursorRawQuery != null) {
                                                                            cursorRawQuery.close();
                                                                        }
                                                                    }
                                                                } catch (SQLiteException e7) {
                                                                    e = e7;
                                                                    mVarU8.a.b().r().c("Database error querying scoped filters. appId", f4.z(str7), e);
                                                                    aVar2 = Collections.emptyMap();
                                                                    if (cursorRawQuery != null) {
                                                                    }
                                                                    com.google.android.gms.common.internal.r.g(str26);
                                                                    com.google.android.gms.common.internal.r.k(map2);
                                                                    aVar3 = new u.b.a();
                                                                    if (!map2.isEmpty()) {
                                                                        it2 = map2.keySet().iterator();
                                                                        while (it2.hasNext()) {
                                                                            int iIntValue4 = ((Integer) it2.next()).intValue();
                                                                            Integer numValueOf9 = Integer.valueOf(iIntValue4);
                                                                            d5Var2 = (com.google.android.gms.internal.measurement.d5) map2.get(numValueOf9);
                                                                            list4 = (List) aVar2.get(numValueOf9);
                                                                            if (list4 != null) {
                                                                            }
                                                                            map4 = aVar2;
                                                                            aVar3.put(numValueOf9, d5Var2);
                                                                            aVar2 = map4;
                                                                            it2 = it2;
                                                                            str21 = str21;
                                                                        }
                                                                    }
                                                                    str3 = str21;
                                                                    map3 = aVar3;
                                                                    it = hashSet.iterator();
                                                                    while (it.hasNext()) {
                                                                        iIntValue = ((Integer) it.next()).intValue();
                                                                        d5Var = (com.google.android.gms.internal.measurement.d5) map3.get(Integer.valueOf(iIntValue));
                                                                        bitSet = new BitSet();
                                                                        bitSet2 = new BitSet();
                                                                        aVar = new u.b.a();
                                                                        if (d5Var != null) {
                                                                            for (com.google.android.gms.internal.measurement.l4 l4Var : d5Var.G()) {
                                                                                if (l4Var.E()) {
                                                                                    Integer numValueOf10 = Integer.valueOf(l4Var.x());
                                                                                    if (l4Var.D()) {
                                                                                        lValueOf = Long.valueOf(l4Var.y());
                                                                                    } else {
                                                                                        lValueOf = null;
                                                                                    }
                                                                                    aVar.put(numValueOf10, lValueOf);
                                                                                }
                                                                            }
                                                                        }
                                                                        u.b.a aVar10 = new u.b.a();
                                                                        if (d5Var != null) {
                                                                            for (com.google.android.gms.internal.measurement.f5 f5Var : d5Var.I()) {
                                                                                if (!f5Var.F()) {
                                                                                }
                                                                            }
                                                                        }
                                                                        Map map5 = map3;
                                                                        if (d5Var != null) {
                                                                            i3 = 0;
                                                                            while (i3 < d5Var.A() * 64) {
                                                                                if (wa.L(d5Var.J(), i3)) {
                                                                                    str6 = str20;
                                                                                    this.a.b().v().c("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue), Integer.valueOf(i3));
                                                                                    bitSet2.set(i3);
                                                                                    if (wa.L(d5Var.H(), i3)) {
                                                                                        bitSet.set(i3);
                                                                                    }
                                                                                    i3++;
                                                                                    str20 = str6;
                                                                                } else {
                                                                                    str6 = str20;
                                                                                }
                                                                                aVar.remove(Integer.valueOf(i3));
                                                                                i3++;
                                                                                str20 = str6;
                                                                            }
                                                                        }
                                                                        String str27 = str20;
                                                                        Integer numValueOf11 = Integer.valueOf(iIntValue);
                                                                        com.google.android.gms.internal.measurement.d5 d5Var3 = (com.google.android.gms.internal.measurement.d5) map2.get(numValueOf11);
                                                                        if (!zB2) {
                                                                        }
                                                                        this.f.put(Integer.valueOf(iIntValue), new lb(this, this.d, d5Var3, bitSet, bitSet2, aVar, aVar10, null));
                                                                        str20 = str27;
                                                                        map = map;
                                                                        map3 = map5;
                                                                        map2 = map2;
                                                                    }
                                                                    str4 = str20;
                                                                    str5 = str3;
                                                                    if (!list.isEmpty()) {
                                                                        nbVar = new nb(this, null);
                                                                        aVar4 = new u.b.a();
                                                                        it3 = list.iterator();
                                                                        while (it3.hasNext()) {
                                                                            n4Var = (com.google.android.gms.internal.measurement.n4) it3.next();
                                                                            n4VarA = nbVar.a(this.d, n4Var);
                                                                            if (n4VarA != null) {
                                                                                mVarU = this.f3901b.U();
                                                                                str8 = this.d;
                                                                                strE = n4VarA.E();
                                                                                sVarV = mVarU.V(str8, n4Var.E());
                                                                                if (sVarV == null) {
                                                                                    mVarU.a.b().w().c("Event aggregate wasn't created during raw event logging. appId, event", f4.z(str8), mVarU.a.D().d(strE));
                                                                                    sVar = new s(str8, n4Var.E(), 1L, 1L, 1L, n4Var.A(), 0L, null, null, null, null);
                                                                                } else {
                                                                                    sVar = new s(sVarV.a, sVarV.f4000b, sVarV.c + 1, sVarV.d + 1, sVarV.f4001e + 1, sVarV.f, sVarV.g, sVarV.h, sVarV.i, sVarV.j, sVarV.k);
                                                                                }
                                                                                this.f3901b.U().q(sVar);
                                                                                j = sVar.c;
                                                                                strE2 = n4VarA.E();
                                                                                mapEmptyMap = (Map) aVar4.get(strE2);
                                                                                if (mapEmptyMap == null) {
                                                                                    mVarU2 = this.f3901b.U();
                                                                                    str9 = this.d;
                                                                                    mVarU2.i();
                                                                                    mVarU2.h();
                                                                                    com.google.android.gms.common.internal.r.g(str9);
                                                                                    com.google.android.gms.common.internal.r.g(strE2);
                                                                                    aVar5 = new u.b.a();
                                                                                    str10 = str2;
                                                                                    str11 = str22;
                                                                                    try {
                                                                                        try {
                                                                                            str22 = str11;
                                                                                            try {
                                                                                                cursorQuery2 = mVarU2.P().query("event_filters", new String[]{str10, str11}, "app_id=? AND event_name=?", new String[]{str9, strE2}, null, null, null);
                                                                                                try {
                                                                                                    try {
                                                                                                        if (cursorQuery2.moveToFirst()) {
                                                                                                            str2 = str10;
                                                                                                            while (true) {
                                                                                                                try {
                                                                                                                    byte[] blob3 = cursorQuery2.getBlob(1);
                                                                                                                    try {
                                                                                                                        com.google.android.gms.internal.measurement.e3 e3VarZ2 = com.google.android.gms.internal.measurement.f3.z();
                                                                                                                        wa.C(e3VarZ2, blob3);
                                                                                                                        com.google.android.gms.internal.measurement.f3 f3Var2 = (com.google.android.gms.internal.measurement.f3) e3VarZ2.n();
                                                                                                                        numValueOf3 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                                                        list5 = (List) aVar5.get(numValueOf3);
                                                                                                                        if (list5 == null) {
                                                                                                                            sVar2 = sVar;
                                                                                                                            try {
                                                                                                                                arrayList2 = new ArrayList();
                                                                                                                                aVar5.put(numValueOf3, arrayList2);
                                                                                                                            } catch (SQLiteException e8) {
                                                                                                                                e = e8;
                                                                                                                                mVarU2.a.b().r().c(str5, f4.z(str9), e);
                                                                                                                                mapEmptyMap = Collections.emptyMap();
                                                                                                                                if (cursorQuery2 != null) {
                                                                                                                                    cursorQuery2.close();
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            sVar2 = sVar;
                                                                                                                            arrayList2 = list5;
                                                                                                                        }
                                                                                                                        arrayList2.add(f3Var2);
                                                                                                                    } catch (IOException e9) {
                                                                                                                        sVar2 = sVar;
                                                                                                                        mVarU2.a.b().r().c(str4, f4.z(str9), e9);
                                                                                                                    }
                                                                                                                    if (!cursorQuery2.moveToNext()) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    sVar = sVar2;
                                                                                                                } catch (SQLiteException e10) {
                                                                                                                    e = e10;
                                                                                                                    sVar2 = sVar;
                                                                                                                }
                                                                                                            }
                                                                                                            if (cursorQuery2 != null) {
                                                                                                                cursorQuery2.close();
                                                                                                            }
                                                                                                            mapEmptyMap = aVar5;
                                                                                                        } else {
                                                                                                            sVar2 = sVar;
                                                                                                            str2 = str10;
                                                                                                            mapEmptyMap = Collections.emptyMap();
                                                                                                            if (cursorQuery2 != null) {
                                                                                                                cursorQuery2.close();
                                                                                                            }
                                                                                                        }
                                                                                                    } catch (SQLiteException e11) {
                                                                                                        e = e11;
                                                                                                        sVar2 = sVar;
                                                                                                        str2 = str10;
                                                                                                    }
                                                                                                    aVar4.put(strE2, mapEmptyMap);
                                                                                                } catch (Throwable th) {
                                                                                                    th = th;
                                                                                                    if (cursorQuery2 != null) {
                                                                                                        cursorQuery2.close();
                                                                                                    }
                                                                                                    throw th;
                                                                                                }
                                                                                            } catch (SQLiteException e12) {
                                                                                                e = e12;
                                                                                                sVar2 = sVar;
                                                                                                str2 = str10;
                                                                                                cursorQuery2 = null;
                                                                                                mVarU2.a.b().r().c(str5, f4.z(str9), e);
                                                                                                mapEmptyMap = Collections.emptyMap();
                                                                                                if (cursorQuery2 != null) {
                                                                                                    cursorQuery2.close();
                                                                                                }
                                                                                                aVar4.put(strE2, mapEmptyMap);
                                                                                                it4 = mapEmptyMap.keySet().iterator();
                                                                                                while (it4.hasNext()) {
                                                                                                    iIntValue2 = ((Integer) it4.next()).intValue();
                                                                                                    set = this.f3847e;
                                                                                                    numValueOf2 = Integer.valueOf(iIntValue2);
                                                                                                    if (set.contains(numValueOf2)) {
                                                                                                        this.a.b().v().b("Skipping failed audience ID", numValueOf2);
                                                                                                    } else {
                                                                                                        zK = true;
                                                                                                        for (com.google.android.gms.internal.measurement.f3 f3Var3 : (List) mapEmptyMap.get(numValueOf2)) {
                                                                                                            obVar = new ob(this, this.d, iIntValue2, f3Var3);
                                                                                                            zK = obVar.k(this.g, this.h, n4VarA, j, sVar2, o(iIntValue2, f3Var3.y()));
                                                                                                            if (!zK) {
                                                                                                                this.f3847e.add(Integer.valueOf(iIntValue2));
                                                                                                                break;
                                                                                                            }
                                                                                                            n(Integer.valueOf(iIntValue2)).c(obVar);
                                                                                                        }
                                                                                                        if (!zK) {
                                                                                                            this.f3847e.add(Integer.valueOf(iIntValue2));
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                nbVar = nbVar;
                                                                                                it3 = it3;
                                                                                                str18 = str18;
                                                                                            }
                                                                                        } catch (Throwable th2) {
                                                                                            th = th2;
                                                                                            cursorQuery2 = null;
                                                                                        }
                                                                                    } catch (SQLiteException e13) {
                                                                                        e = e13;
                                                                                        str22 = str11;
                                                                                    }
                                                                                } else {
                                                                                    sVar2 = sVar;
                                                                                }
                                                                                it4 = mapEmptyMap.keySet().iterator();
                                                                                while (it4.hasNext()) {
                                                                                    iIntValue2 = ((Integer) it4.next()).intValue();
                                                                                    set = this.f3847e;
                                                                                    numValueOf2 = Integer.valueOf(iIntValue2);
                                                                                    if (set.contains(numValueOf2)) {
                                                                                        this.a.b().v().b("Skipping failed audience ID", numValueOf2);
                                                                                    } else {
                                                                                        zK = true;
                                                                                        while (r5.hasNext()) {
                                                                                            obVar = new ob(this, this.d, iIntValue2, f3Var3);
                                                                                            zK = obVar.k(this.g, this.h, n4VarA, j, sVar2, o(iIntValue2, f3Var3.y()));
                                                                                            if (!zK) {
                                                                                                this.f3847e.add(Integer.valueOf(iIntValue2));
                                                                                                break;
                                                                                            }
                                                                                            n(Integer.valueOf(iIntValue2)).c(obVar);
                                                                                        }
                                                                                        if (!zK) {
                                                                                            this.f3847e.add(Integer.valueOf(iIntValue2));
                                                                                        }
                                                                                    }
                                                                                }
                                                                                nbVar = nbVar;
                                                                                it3 = it3;
                                                                                str18 = str18;
                                                                            }
                                                                        }
                                                                    }
                                                                    str12 = str18;
                                                                    if (!list2.isEmpty()) {
                                                                        aVar6 = new u.b.a();
                                                                        it5 = list2.iterator();
                                                                        while (it5.hasNext()) {
                                                                            com.google.android.gms.internal.measurement.h5 h5Var = (com.google.android.gms.internal.measurement.h5) it5.next();
                                                                            strC = h5Var.C();
                                                                            mapEmptyMap2 = (Map) aVar6.get(strC);
                                                                            if (mapEmptyMap2 == null) {
                                                                                mVarU3 = this.f3901b.U();
                                                                                str15 = this.d;
                                                                                mVarU3.i();
                                                                                mVarU3.h();
                                                                                com.google.android.gms.common.internal.r.g(str15);
                                                                                com.google.android.gms.common.internal.r.g(strC);
                                                                                aVar7 = new u.b.a();
                                                                                str13 = str2;
                                                                                str14 = str22;
                                                                                try {
                                                                                    cursorQuery3 = mVarU3.P().query("property_filters", new String[]{str13, str14}, "app_id=? AND property_name=?", new String[]{str15, strC}, null, null, null);
                                                                                    try {
                                                                                        try {
                                                                                            if (cursorQuery3.moveToFirst()) {
                                                                                                while (true) {
                                                                                                    byte[] blob4 = cursorQuery3.getBlob(1);
                                                                                                    try {
                                                                                                        com.google.android.gms.internal.measurement.m3 m3VarZ = com.google.android.gms.internal.measurement.n3.z();
                                                                                                        wa.C(m3VarZ, blob4);
                                                                                                        com.google.android.gms.internal.measurement.n3 n3Var2 = (com.google.android.gms.internal.measurement.n3) m3VarZ.n();
                                                                                                        numValueOf7 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                                                        list6 = (List) aVar7.get(numValueOf7);
                                                                                                        if (list6 == null) {
                                                                                                            arrayList3 = new ArrayList();
                                                                                                            aVar7.put(numValueOf7, arrayList3);
                                                                                                        } else {
                                                                                                            arrayList3 = list6;
                                                                                                        }
                                                                                                        arrayList3.add(n3Var2);
                                                                                                    } catch (IOException e14) {
                                                                                                        mVarU3.a.b().r().c("Failed to merge filter", f4.z(str15), e14);
                                                                                                    }
                                                                                                    try {
                                                                                                        if (!cursorQuery3.moveToNext()) {
                                                                                                            break;
                                                                                                        }
                                                                                                        it5 = it5;
                                                                                                    } catch (SQLiteException e15) {
                                                                                                        e = e15;
                                                                                                        mVarU3.a.b().r().c(str5, f4.z(str15), e);
                                                                                                        mapEmptyMap2 = Collections.emptyMap();
                                                                                                        if (cursorQuery3 != null) {
                                                                                                            cursorQuery3.close();
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                if (cursorQuery3 != null) {
                                                                                                    cursorQuery3.close();
                                                                                                }
                                                                                                mapEmptyMap2 = aVar7;
                                                                                            } else {
                                                                                                it5 = it5;
                                                                                                mapEmptyMap2 = Collections.emptyMap();
                                                                                                if (cursorQuery3 != null) {
                                                                                                    cursorQuery3.close();
                                                                                                }
                                                                                            }
                                                                                        } catch (Throwable th3) {
                                                                                            th = th3;
                                                                                            cursor2 = cursorQuery3;
                                                                                            if (cursor2 != null) {
                                                                                                cursor2.close();
                                                                                            }
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (SQLiteException e16) {
                                                                                        e = e16;
                                                                                        it5 = it5;
                                                                                    }
                                                                                } catch (SQLiteException e17) {
                                                                                    e = e17;
                                                                                    it5 = it5;
                                                                                    cursorQuery3 = null;
                                                                                } catch (Throwable th4) {
                                                                                    th = th4;
                                                                                    cursor2 = null;
                                                                                }
                                                                                aVar6.put(strC, mapEmptyMap2);
                                                                            } else {
                                                                                it5 = it5;
                                                                                str13 = str2;
                                                                                str14 = str22;
                                                                            }
                                                                            it6 = mapEmptyMap2.keySet().iterator();
                                                                            while (it6.hasNext()) {
                                                                                iIntValue3 = ((Integer) it6.next()).intValue();
                                                                                set2 = this.f3847e;
                                                                                numValueOf4 = Integer.valueOf(iIntValue3);
                                                                                if (set2.contains(numValueOf4)) {
                                                                                    this.a.b().v().b("Skipping failed audience ID", numValueOf4);
                                                                                    break;
                                                                                }
                                                                                it7 = ((List) mapEmptyMap2.get(numValueOf4)).iterator();
                                                                                zK2 = true;
                                                                                while (true) {
                                                                                    if (it7.hasNext()) {
                                                                                        n3Var = (com.google.android.gms.internal.measurement.n3) it7.next();
                                                                                        if (Log.isLoggable(this.a.b().C(), 2)) {
                                                                                            c4 c4VarV = this.a.b().v();
                                                                                            Integer numValueOf12 = Integer.valueOf(iIntValue3);
                                                                                            if (n3Var.G()) {
                                                                                                numValueOf6 = Integer.valueOf(n3Var.x());
                                                                                            } else {
                                                                                                numValueOf6 = null;
                                                                                            }
                                                                                            c4VarV.d("Evaluating filter. audience, filter, property", numValueOf12, numValueOf6, this.a.D().f(n3Var.B()));
                                                                                            this.a.b().v().b("Filter definition", this.f3901b.e0().F(n3Var));
                                                                                        }
                                                                                        if (n3Var.G()) {
                                                                                        }
                                                                                        c4 c4VarW = this.a.b().w();
                                                                                        Object objZ = f4.z(this.d);
                                                                                        if (n3Var.G()) {
                                                                                            numValueOf5 = Integer.valueOf(n3Var.x());
                                                                                        } else {
                                                                                            numValueOf5 = null;
                                                                                        }
                                                                                        c4VarW.c("Invalid property filter ID. appId, id", objZ, String.valueOf(numValueOf5));
                                                                                        this.f3847e.add(Integer.valueOf(iIntValue3));
                                                                                        mapEmptyMap2 = mapEmptyMap2;
                                                                                    } else {
                                                                                        mapEmptyMap2 = mapEmptyMap2;
                                                                                    }
                                                                                    if (!zK2) {
                                                                                        this.f3847e.add(Integer.valueOf(iIntValue3));
                                                                                    }
                                                                                    mapEmptyMap2 = mapEmptyMap2;
                                                                                    n(Integer.valueOf(iIntValue3)).c(qbVar);
                                                                                    mapEmptyMap2 = mapEmptyMap2;
                                                                                }
                                                                            }
                                                                            it5 = it5;
                                                                            str22 = str14;
                                                                            str2 = str13;
                                                                        }
                                                                    }
                                                                    str16 = str2;
                                                                    arrayList4 = new ArrayList();
                                                                    Set setKeySet = this.f.keySet();
                                                                    setKeySet.removeAll(this.f3847e);
                                                                    it8 = setKeySet.iterator();
                                                                    while (it8.hasNext()) {
                                                                        int iIntValue5 = ((Integer) it8.next()).intValue();
                                                                        Map map6 = this.f;
                                                                        Integer numValueOf13 = Integer.valueOf(iIntValue5);
                                                                        lb lbVar = (lb) map6.get(numValueOf13);
                                                                        com.google.android.gms.common.internal.r.k(lbVar);
                                                                        com.google.android.gms.internal.measurement.j4 j4VarA = lbVar.a(iIntValue5);
                                                                        arrayList4.add(j4VarA);
                                                                        mVarU4 = this.f3901b.U();
                                                                        str17 = this.d;
                                                                        com.google.android.gms.internal.measurement.d5 d5VarA = j4VarA.A();
                                                                        mVarU4.i();
                                                                        mVarU4.h();
                                                                        com.google.android.gms.common.internal.r.g(str17);
                                                                        com.google.android.gms.common.internal.r.k(d5VarA);
                                                                        byte[] bArrJ = d5VarA.j();
                                                                        contentValues = new ContentValues();
                                                                        contentValues.put(Constants.APP_ID, str17);
                                                                        contentValues.put(str16, numValueOf13);
                                                                        String str28 = str12;
                                                                        contentValues.put(str28, bArrJ);
                                                                        try {
                                                                            try {
                                                                                if (mVarU4.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                                    mVarU4.a.b().r().b("Failed to insert filter results (got -1). appId", f4.z(str17));
                                                                                }
                                                                            } catch (SQLiteException e18) {
                                                                                e = e18;
                                                                                mVarU4.a.b().r().c("Error storing filter results. appId", f4.z(str17), e);
                                                                            }
                                                                        } catch (SQLiteException e19) {
                                                                            e = e19;
                                                                        }
                                                                        str12 = str28;
                                                                    }
                                                                    return arrayList4;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                if (P != 0) {
                                                                    P.close();
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (SQLiteException e20) {
                                                            e = e20;
                                                            cursorRawQuery = null;
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            P = 0;
                                                            if (P != 0) {
                                                                P.close();
                                                            }
                                                            throw th;
                                                        }
                                                        com.google.android.gms.common.internal.r.g(str26);
                                                        com.google.android.gms.common.internal.r.k(map2);
                                                        aVar3 = new u.b.a();
                                                        if (!map2.isEmpty()) {
                                                            it2 = map2.keySet().iterator();
                                                            while (it2.hasNext()) {
                                                                int iIntValue6 = ((Integer) it2.next()).intValue();
                                                                Integer numValueOf14 = Integer.valueOf(iIntValue6);
                                                                d5Var2 = (com.google.android.gms.internal.measurement.d5) map2.get(numValueOf14);
                                                                list4 = (List) aVar2.get(numValueOf14);
                                                                if (list4 != null) {
                                                                }
                                                                map4 = aVar2;
                                                                aVar3.put(numValueOf14, d5Var2);
                                                                aVar2 = map4;
                                                                it2 = it2;
                                                                str21 = str21;
                                                            }
                                                        }
                                                        str3 = str21;
                                                        map3 = aVar3;
                                                    } else {
                                                        str3 = "Database error querying filters. appId";
                                                        map3 = map2;
                                                    }
                                                    it = hashSet.iterator();
                                                    while (it.hasNext()) {
                                                        iIntValue = ((Integer) it.next()).intValue();
                                                        d5Var = (com.google.android.gms.internal.measurement.d5) map3.get(Integer.valueOf(iIntValue));
                                                        bitSet = new BitSet();
                                                        bitSet2 = new BitSet();
                                                        aVar = new u.b.a();
                                                        if (d5Var != null) {
                                                            while (r2.hasNext()) {
                                                                if (l4Var.E()) {
                                                                    Integer numValueOf15 = Integer.valueOf(l4Var.x());
                                                                    if (l4Var.D()) {
                                                                        lValueOf = Long.valueOf(l4Var.y());
                                                                    } else {
                                                                        lValueOf = null;
                                                                    }
                                                                    aVar.put(numValueOf15, lValueOf);
                                                                }
                                                            }
                                                        }
                                                        u.b.a aVar11 = new u.b.a();
                                                        if (d5Var != null) {
                                                            while (r2.hasNext()) {
                                                                if (!f5Var.F()) {
                                                                }
                                                            }
                                                        }
                                                        Map map7 = map3;
                                                        if (d5Var != null) {
                                                            i3 = 0;
                                                            while (i3 < d5Var.A() * 64) {
                                                                if (wa.L(d5Var.J(), i3)) {
                                                                    str6 = str20;
                                                                    this.a.b().v().c("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue), Integer.valueOf(i3));
                                                                    bitSet2.set(i3);
                                                                    if (wa.L(d5Var.H(), i3)) {
                                                                        bitSet.set(i3);
                                                                    }
                                                                    i3++;
                                                                    str20 = str6;
                                                                } else {
                                                                    str6 = str20;
                                                                }
                                                                aVar.remove(Integer.valueOf(i3));
                                                                i3++;
                                                                str20 = str6;
                                                            }
                                                        }
                                                        String str29 = str20;
                                                        Integer numValueOf16 = Integer.valueOf(iIntValue);
                                                        com.google.android.gms.internal.measurement.d5 d5Var4 = (com.google.android.gms.internal.measurement.d5) map2.get(numValueOf16);
                                                        if (!zB2) {
                                                        }
                                                        this.f.put(Integer.valueOf(iIntValue), new lb(this, this.d, d5Var4, bitSet, bitSet2, aVar, aVar11, null));
                                                        str20 = str29;
                                                        map = map;
                                                        map3 = map7;
                                                        map2 = map2;
                                                    }
                                                    str4 = str20;
                                                    str5 = str3;
                                                }
                                                if (!list.isEmpty()) {
                                                    nbVar = new nb(this, null);
                                                    aVar4 = new u.b.a();
                                                    it3 = list.iterator();
                                                    while (it3.hasNext()) {
                                                        n4Var = (com.google.android.gms.internal.measurement.n4) it3.next();
                                                        n4VarA = nbVar.a(this.d, n4Var);
                                                        if (n4VarA != null) {
                                                            mVarU = this.f3901b.U();
                                                            str8 = this.d;
                                                            strE = n4VarA.E();
                                                            sVarV = mVarU.V(str8, n4Var.E());
                                                            if (sVarV == null) {
                                                                mVarU.a.b().w().c("Event aggregate wasn't created during raw event logging. appId, event", f4.z(str8), mVarU.a.D().d(strE));
                                                                sVar = new s(str8, n4Var.E(), 1L, 1L, 1L, n4Var.A(), 0L, null, null, null, null);
                                                            } else {
                                                                sVar = new s(sVarV.a, sVarV.f4000b, sVarV.c + 1, sVarV.d + 1, sVarV.f4001e + 1, sVarV.f, sVarV.g, sVarV.h, sVarV.i, sVarV.j, sVarV.k);
                                                            }
                                                            this.f3901b.U().q(sVar);
                                                            j = sVar.c;
                                                            strE2 = n4VarA.E();
                                                            mapEmptyMap = (Map) aVar4.get(strE2);
                                                            if (mapEmptyMap == null) {
                                                                mVarU2 = this.f3901b.U();
                                                                str9 = this.d;
                                                                mVarU2.i();
                                                                mVarU2.h();
                                                                com.google.android.gms.common.internal.r.g(str9);
                                                                com.google.android.gms.common.internal.r.g(strE2);
                                                                aVar5 = new u.b.a();
                                                                str10 = str2;
                                                                str11 = str22;
                                                                str22 = str11;
                                                                cursorQuery2 = mVarU2.P().query("event_filters", new String[]{str10, str11}, "app_id=? AND event_name=?", new String[]{str9, strE2}, null, null, null);
                                                                if (cursorQuery2.moveToFirst()) {
                                                                    str2 = str10;
                                                                    while (true) {
                                                                        byte[] blob5 = cursorQuery2.getBlob(1);
                                                                        com.google.android.gms.internal.measurement.e3 e3VarZ3 = com.google.android.gms.internal.measurement.f3.z();
                                                                        wa.C(e3VarZ3, blob5);
                                                                        com.google.android.gms.internal.measurement.f3 f3Var4 = (com.google.android.gms.internal.measurement.f3) e3VarZ3.n();
                                                                        numValueOf3 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                        list5 = (List) aVar5.get(numValueOf3);
                                                                        if (list5 == null) {
                                                                            sVar2 = sVar;
                                                                            arrayList2 = new ArrayList();
                                                                            aVar5.put(numValueOf3, arrayList2);
                                                                        } else {
                                                                            sVar2 = sVar;
                                                                            arrayList2 = list5;
                                                                        }
                                                                        arrayList2.add(f3Var4);
                                                                        if (!cursorQuery2.moveToNext()) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        sVar = sVar2;
                                                                    }
                                                                    if (cursorQuery2 != null) {
                                                                        cursorQuery2.close();
                                                                    }
                                                                    mapEmptyMap = aVar5;
                                                                } else {
                                                                    sVar2 = sVar;
                                                                    str2 = str10;
                                                                    mapEmptyMap = Collections.emptyMap();
                                                                    if (cursorQuery2 != null) {
                                                                        cursorQuery2.close();
                                                                    }
                                                                }
                                                                aVar4.put(strE2, mapEmptyMap);
                                                            } else {
                                                                sVar2 = sVar;
                                                            }
                                                            it4 = mapEmptyMap.keySet().iterator();
                                                            while (it4.hasNext()) {
                                                                iIntValue2 = ((Integer) it4.next()).intValue();
                                                                set = this.f3847e;
                                                                numValueOf2 = Integer.valueOf(iIntValue2);
                                                                if (set.contains(numValueOf2)) {
                                                                    this.a.b().v().b("Skipping failed audience ID", numValueOf2);
                                                                } else {
                                                                    zK = true;
                                                                    while (r5.hasNext()) {
                                                                        obVar = new ob(this, this.d, iIntValue2, f3Var3);
                                                                        zK = obVar.k(this.g, this.h, n4VarA, j, sVar2, o(iIntValue2, f3Var3.y()));
                                                                        if (!zK) {
                                                                            this.f3847e.add(Integer.valueOf(iIntValue2));
                                                                            break;
                                                                        }
                                                                        n(Integer.valueOf(iIntValue2)).c(obVar);
                                                                    }
                                                                    if (!zK) {
                                                                        this.f3847e.add(Integer.valueOf(iIntValue2));
                                                                    }
                                                                }
                                                            }
                                                            nbVar = nbVar;
                                                            it3 = it3;
                                                            str18 = str18;
                                                        }
                                                    }
                                                }
                                                str12 = str18;
                                                if (!list2.isEmpty()) {
                                                    aVar6 = new u.b.a();
                                                    it5 = list2.iterator();
                                                    while (it5.hasNext()) {
                                                        com.google.android.gms.internal.measurement.h5 h5Var2 = (com.google.android.gms.internal.measurement.h5) it5.next();
                                                        strC = h5Var2.C();
                                                        mapEmptyMap2 = (Map) aVar6.get(strC);
                                                        if (mapEmptyMap2 == null) {
                                                            mVarU3 = this.f3901b.U();
                                                            str15 = this.d;
                                                            mVarU3.i();
                                                            mVarU3.h();
                                                            com.google.android.gms.common.internal.r.g(str15);
                                                            com.google.android.gms.common.internal.r.g(strC);
                                                            aVar7 = new u.b.a();
                                                            str13 = str2;
                                                            str14 = str22;
                                                            cursorQuery3 = mVarU3.P().query("property_filters", new String[]{str13, str14}, "app_id=? AND property_name=?", new String[]{str15, strC}, null, null, null);
                                                            if (cursorQuery3.moveToFirst()) {
                                                                while (true) {
                                                                    byte[] blob6 = cursorQuery3.getBlob(1);
                                                                    com.google.android.gms.internal.measurement.m3 m3VarZ2 = com.google.android.gms.internal.measurement.n3.z();
                                                                    wa.C(m3VarZ2, blob6);
                                                                    com.google.android.gms.internal.measurement.n3 n3Var3 = (com.google.android.gms.internal.measurement.n3) m3VarZ2.n();
                                                                    numValueOf7 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                    list6 = (List) aVar7.get(numValueOf7);
                                                                    if (list6 == null) {
                                                                        arrayList3 = new ArrayList();
                                                                        aVar7.put(numValueOf7, arrayList3);
                                                                    } else {
                                                                        arrayList3 = list6;
                                                                    }
                                                                    arrayList3.add(n3Var3);
                                                                    if (!cursorQuery3.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    it5 = it5;
                                                                }
                                                                if (cursorQuery3 != null) {
                                                                    cursorQuery3.close();
                                                                }
                                                                mapEmptyMap2 = aVar7;
                                                            } else {
                                                                it5 = it5;
                                                                mapEmptyMap2 = Collections.emptyMap();
                                                                if (cursorQuery3 != null) {
                                                                    cursorQuery3.close();
                                                                }
                                                            }
                                                            aVar6.put(strC, mapEmptyMap2);
                                                        } else {
                                                            it5 = it5;
                                                            str13 = str2;
                                                            str14 = str22;
                                                        }
                                                        it6 = mapEmptyMap2.keySet().iterator();
                                                        while (it6.hasNext()) {
                                                            iIntValue3 = ((Integer) it6.next()).intValue();
                                                            set2 = this.f3847e;
                                                            numValueOf4 = Integer.valueOf(iIntValue3);
                                                            if (set2.contains(numValueOf4)) {
                                                                this.a.b().v().b("Skipping failed audience ID", numValueOf4);
                                                                break;
                                                                break;
                                                            }
                                                            it7 = ((List) mapEmptyMap2.get(numValueOf4)).iterator();
                                                            zK2 = true;
                                                            while (true) {
                                                                if (it7.hasNext()) {
                                                                    n3Var = (com.google.android.gms.internal.measurement.n3) it7.next();
                                                                    if (Log.isLoggable(this.a.b().C(), 2)) {
                                                                        c4 c4VarV2 = this.a.b().v();
                                                                        Integer numValueOf17 = Integer.valueOf(iIntValue3);
                                                                        if (n3Var.G()) {
                                                                            numValueOf6 = Integer.valueOf(n3Var.x());
                                                                        } else {
                                                                            numValueOf6 = null;
                                                                        }
                                                                        c4VarV2.d("Evaluating filter. audience, filter, property", numValueOf17, numValueOf6, this.a.D().f(n3Var.B()));
                                                                        this.a.b().v().b("Filter definition", this.f3901b.e0().F(n3Var));
                                                                    }
                                                                    if (n3Var.G()) {
                                                                    }
                                                                    c4 c4VarW2 = this.a.b().w();
                                                                    Object objZ2 = f4.z(this.d);
                                                                    if (n3Var.G()) {
                                                                        numValueOf5 = Integer.valueOf(n3Var.x());
                                                                    } else {
                                                                        numValueOf5 = null;
                                                                    }
                                                                    c4VarW2.c("Invalid property filter ID. appId, id", objZ2, String.valueOf(numValueOf5));
                                                                    this.f3847e.add(Integer.valueOf(iIntValue3));
                                                                    mapEmptyMap2 = mapEmptyMap2;
                                                                } else {
                                                                    mapEmptyMap2 = mapEmptyMap2;
                                                                }
                                                                if (!zK2) {
                                                                    this.f3847e.add(Integer.valueOf(iIntValue3));
                                                                }
                                                                mapEmptyMap2 = mapEmptyMap2;
                                                                n(Integer.valueOf(iIntValue3)).c(qbVar);
                                                                mapEmptyMap2 = mapEmptyMap2;
                                                            }
                                                        }
                                                        it5 = it5;
                                                        str22 = str14;
                                                        str2 = str13;
                                                    }
                                                }
                                                str16 = str2;
                                                arrayList4 = new ArrayList();
                                                Set setKeySet2 = this.f.keySet();
                                                setKeySet2.removeAll(this.f3847e);
                                                it8 = setKeySet2.iterator();
                                                while (it8.hasNext()) {
                                                    int iIntValue7 = ((Integer) it8.next()).intValue();
                                                    Map map8 = this.f;
                                                    Integer numValueOf18 = Integer.valueOf(iIntValue7);
                                                    lb lbVar2 = (lb) map8.get(numValueOf18);
                                                    com.google.android.gms.common.internal.r.k(lbVar2);
                                                    com.google.android.gms.internal.measurement.j4 j4VarA2 = lbVar2.a(iIntValue7);
                                                    arrayList4.add(j4VarA2);
                                                    mVarU4 = this.f3901b.U();
                                                    str17 = this.d;
                                                    com.google.android.gms.internal.measurement.d5 d5VarA2 = j4VarA2.A();
                                                    mVarU4.i();
                                                    mVarU4.h();
                                                    com.google.android.gms.common.internal.r.g(str17);
                                                    com.google.android.gms.common.internal.r.k(d5VarA2);
                                                    byte[] bArrJ2 = d5VarA2.j();
                                                    contentValues = new ContentValues();
                                                    contentValues.put(Constants.APP_ID, str17);
                                                    contentValues.put(str16, numValueOf18);
                                                    String str210 = str12;
                                                    contentValues.put(str210, bArrJ2);
                                                    if (mVarU4.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                        mVarU4.a.b().r().b("Failed to insert filter results (got -1). appId", f4.z(str17));
                                                    }
                                                    str12 = str210;
                                                }
                                                return arrayList4;
                                            }
                                        }
                                        try {
                                            if (!cursorQuery.moveToNext()) {
                                                break;
                                            }
                                            aVar8 = aVar8;
                                            str23 = str2;
                                            str22 = str22;
                                        } catch (SQLiteException e21) {
                                            e = e21;
                                            mVarU7.a.b().r().c("Database error querying filter results. appId", f4.z(str25), e);
                                            Map mapEmptyMap5 = Collections.emptyMap();
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            map2 = mapEmptyMap5;
                                        }
                                    }
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    map2 = aVar8;
                                } else {
                                    Map mapEmptyMap6 = Collections.emptyMap();
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    map2 = mapEmptyMap6;
                                    str2 = "audience_id";
                                    str22 = Labels.Device.DATA;
                                }
                            } catch (SQLiteException e22) {
                                e = e22;
                                str2 = "audience_id";
                            }
                            if (map2.isEmpty()) {
                                str5 = "Database error querying filters. appId";
                                str4 = "Failed to merge filter. appId";
                            } else {
                                HashSet hashSet2 = new HashSet(map2.keySet());
                                if (z) {
                                    String str211 = this.d;
                                    m mVarU9 = this.f3901b.U();
                                    str7 = this.d;
                                    mVarU9.i();
                                    mVarU9.h();
                                    com.google.android.gms.common.internal.r.g(str7);
                                    aVar2 = new u.b.a();
                                    P = mVarU9.P();
                                    cursorRawQuery = P.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str7, str7});
                                    if (cursorRawQuery.moveToFirst()) {
                                        do {
                                            numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                            arrayList = (List) aVar2.get(numValueOf);
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                                aVar2.put(numValueOf, arrayList);
                                            }
                                            arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                        } while (cursorRawQuery.moveToNext());
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                    } else {
                                        aVar2 = Collections.emptyMap();
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                    }
                                    com.google.android.gms.common.internal.r.g(str211);
                                    com.google.android.gms.common.internal.r.k(map2);
                                    aVar3 = new u.b.a();
                                    if (!map2.isEmpty()) {
                                        it2 = map2.keySet().iterator();
                                        while (it2.hasNext()) {
                                            int iIntValue8 = ((Integer) it2.next()).intValue();
                                            Integer numValueOf19 = Integer.valueOf(iIntValue8);
                                            d5Var2 = (com.google.android.gms.internal.measurement.d5) map2.get(numValueOf19);
                                            list4 = (List) aVar2.get(numValueOf19);
                                            if (list4 != null) {
                                            }
                                            map4 = aVar2;
                                            aVar3.put(numValueOf19, d5Var2);
                                            aVar2 = map4;
                                            it2 = it2;
                                            str21 = str21;
                                        }
                                    }
                                    str3 = str21;
                                    map3 = aVar3;
                                } else {
                                    str3 = "Database error querying filters. appId";
                                    map3 = map2;
                                }
                                it = hashSet2.iterator();
                                while (it.hasNext()) {
                                    iIntValue = ((Integer) it.next()).intValue();
                                    d5Var = (com.google.android.gms.internal.measurement.d5) map3.get(Integer.valueOf(iIntValue));
                                    bitSet = new BitSet();
                                    bitSet2 = new BitSet();
                                    aVar = new u.b.a();
                                    if (d5Var != null) {
                                        while (r2.hasNext()) {
                                            if (l4Var.E()) {
                                                Integer numValueOf110 = Integer.valueOf(l4Var.x());
                                                if (l4Var.D()) {
                                                    lValueOf = Long.valueOf(l4Var.y());
                                                } else {
                                                    lValueOf = null;
                                                }
                                                aVar.put(numValueOf110, lValueOf);
                                            }
                                        }
                                    }
                                    u.b.a aVar12 = new u.b.a();
                                    if (d5Var != null) {
                                        while (r2.hasNext()) {
                                            if (!f5Var.F()) {
                                            }
                                        }
                                    }
                                    Map map9 = map3;
                                    if (d5Var != null) {
                                        i3 = 0;
                                        while (i3 < d5Var.A() * 64) {
                                            if (wa.L(d5Var.J(), i3)) {
                                                str6 = str20;
                                                this.a.b().v().c("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue), Integer.valueOf(i3));
                                                bitSet2.set(i3);
                                                if (wa.L(d5Var.H(), i3)) {
                                                    bitSet.set(i3);
                                                }
                                                i3++;
                                                str20 = str6;
                                            } else {
                                                str6 = str20;
                                            }
                                            aVar.remove(Integer.valueOf(i3));
                                            i3++;
                                            str20 = str6;
                                        }
                                    }
                                    String str212 = str20;
                                    Integer numValueOf111 = Integer.valueOf(iIntValue);
                                    com.google.android.gms.internal.measurement.d5 d5Var5 = (com.google.android.gms.internal.measurement.d5) map2.get(numValueOf111);
                                    if (!zB2) {
                                    }
                                    this.f.put(Integer.valueOf(iIntValue), new lb(this, this.d, d5Var5, bitSet, bitSet2, aVar, aVar12, null));
                                    str20 = str212;
                                    map = map;
                                    map3 = map9;
                                    map2 = map2;
                                }
                                str4 = str20;
                                str5 = str3;
                            }
                            if (!list.isEmpty()) {
                                nbVar = new nb(this, null);
                                aVar4 = new u.b.a();
                                it3 = list.iterator();
                                while (it3.hasNext()) {
                                    n4Var = (com.google.android.gms.internal.measurement.n4) it3.next();
                                    n4VarA = nbVar.a(this.d, n4Var);
                                    if (n4VarA != null) {
                                        mVarU = this.f3901b.U();
                                        str8 = this.d;
                                        strE = n4VarA.E();
                                        sVarV = mVarU.V(str8, n4Var.E());
                                        if (sVarV == null) {
                                            mVarU.a.b().w().c("Event aggregate wasn't created during raw event logging. appId, event", f4.z(str8), mVarU.a.D().d(strE));
                                            sVar = new s(str8, n4Var.E(), 1L, 1L, 1L, n4Var.A(), 0L, null, null, null, null);
                                        } else {
                                            sVar = new s(sVarV.a, sVarV.f4000b, sVarV.c + 1, sVarV.d + 1, sVarV.f4001e + 1, sVarV.f, sVarV.g, sVarV.h, sVarV.i, sVarV.j, sVarV.k);
                                        }
                                        this.f3901b.U().q(sVar);
                                        j = sVar.c;
                                        strE2 = n4VarA.E();
                                        mapEmptyMap = (Map) aVar4.get(strE2);
                                        if (mapEmptyMap == null) {
                                            mVarU2 = this.f3901b.U();
                                            str9 = this.d;
                                            mVarU2.i();
                                            mVarU2.h();
                                            com.google.android.gms.common.internal.r.g(str9);
                                            com.google.android.gms.common.internal.r.g(strE2);
                                            aVar5 = new u.b.a();
                                            str10 = str2;
                                            str11 = str22;
                                            str22 = str11;
                                            cursorQuery2 = mVarU2.P().query("event_filters", new String[]{str10, str11}, "app_id=? AND event_name=?", new String[]{str9, strE2}, null, null, null);
                                            if (cursorQuery2.moveToFirst()) {
                                                str2 = str10;
                                                while (true) {
                                                    byte[] blob7 = cursorQuery2.getBlob(1);
                                                    com.google.android.gms.internal.measurement.e3 e3VarZ4 = com.google.android.gms.internal.measurement.f3.z();
                                                    wa.C(e3VarZ4, blob7);
                                                    com.google.android.gms.internal.measurement.f3 f3Var5 = (com.google.android.gms.internal.measurement.f3) e3VarZ4.n();
                                                    numValueOf3 = Integer.valueOf(cursorQuery2.getInt(0));
                                                    list5 = (List) aVar5.get(numValueOf3);
                                                    if (list5 == null) {
                                                        sVar2 = sVar;
                                                        arrayList2 = new ArrayList();
                                                        aVar5.put(numValueOf3, arrayList2);
                                                    } else {
                                                        sVar2 = sVar;
                                                        arrayList2 = list5;
                                                    }
                                                    arrayList2.add(f3Var5);
                                                    if (!cursorQuery2.moveToNext()) {
                                                        break;
                                                        break;
                                                    }
                                                    sVar = sVar2;
                                                }
                                                if (cursorQuery2 != null) {
                                                    cursorQuery2.close();
                                                }
                                                mapEmptyMap = aVar5;
                                            } else {
                                                sVar2 = sVar;
                                                str2 = str10;
                                                mapEmptyMap = Collections.emptyMap();
                                                if (cursorQuery2 != null) {
                                                    cursorQuery2.close();
                                                }
                                            }
                                            aVar4.put(strE2, mapEmptyMap);
                                        } else {
                                            sVar2 = sVar;
                                        }
                                        it4 = mapEmptyMap.keySet().iterator();
                                        while (it4.hasNext()) {
                                            iIntValue2 = ((Integer) it4.next()).intValue();
                                            set = this.f3847e;
                                            numValueOf2 = Integer.valueOf(iIntValue2);
                                            if (set.contains(numValueOf2)) {
                                                this.a.b().v().b("Skipping failed audience ID", numValueOf2);
                                            } else {
                                                zK = true;
                                                while (r5.hasNext()) {
                                                    obVar = new ob(this, this.d, iIntValue2, f3Var3);
                                                    zK = obVar.k(this.g, this.h, n4VarA, j, sVar2, o(iIntValue2, f3Var3.y()));
                                                    if (!zK) {
                                                        this.f3847e.add(Integer.valueOf(iIntValue2));
                                                        break;
                                                    }
                                                    n(Integer.valueOf(iIntValue2)).c(obVar);
                                                }
                                                if (!zK) {
                                                    this.f3847e.add(Integer.valueOf(iIntValue2));
                                                }
                                            }
                                        }
                                        nbVar = nbVar;
                                        it3 = it3;
                                        str18 = str18;
                                    }
                                }
                            }
                            str12 = str18;
                            if (!list2.isEmpty()) {
                                aVar6 = new u.b.a();
                                it5 = list2.iterator();
                                while (it5.hasNext()) {
                                    com.google.android.gms.internal.measurement.h5 h5Var3 = (com.google.android.gms.internal.measurement.h5) it5.next();
                                    strC = h5Var3.C();
                                    mapEmptyMap2 = (Map) aVar6.get(strC);
                                    if (mapEmptyMap2 == null) {
                                        mVarU3 = this.f3901b.U();
                                        str15 = this.d;
                                        mVarU3.i();
                                        mVarU3.h();
                                        com.google.android.gms.common.internal.r.g(str15);
                                        com.google.android.gms.common.internal.r.g(strC);
                                        aVar7 = new u.b.a();
                                        str13 = str2;
                                        str14 = str22;
                                        cursorQuery3 = mVarU3.P().query("property_filters", new String[]{str13, str14}, "app_id=? AND property_name=?", new String[]{str15, strC}, null, null, null);
                                        if (cursorQuery3.moveToFirst()) {
                                            while (true) {
                                                byte[] blob8 = cursorQuery3.getBlob(1);
                                                com.google.android.gms.internal.measurement.m3 m3VarZ3 = com.google.android.gms.internal.measurement.n3.z();
                                                wa.C(m3VarZ3, blob8);
                                                com.google.android.gms.internal.measurement.n3 n3Var4 = (com.google.android.gms.internal.measurement.n3) m3VarZ3.n();
                                                numValueOf7 = Integer.valueOf(cursorQuery3.getInt(0));
                                                list6 = (List) aVar7.get(numValueOf7);
                                                if (list6 == null) {
                                                    arrayList3 = new ArrayList();
                                                    aVar7.put(numValueOf7, arrayList3);
                                                } else {
                                                    arrayList3 = list6;
                                                }
                                                arrayList3.add(n3Var4);
                                                if (!cursorQuery3.moveToNext()) {
                                                    break;
                                                    break;
                                                }
                                                it5 = it5;
                                            }
                                            if (cursorQuery3 != null) {
                                                cursorQuery3.close();
                                            }
                                            mapEmptyMap2 = aVar7;
                                        } else {
                                            it5 = it5;
                                            mapEmptyMap2 = Collections.emptyMap();
                                            if (cursorQuery3 != null) {
                                                cursorQuery3.close();
                                            }
                                        }
                                        aVar6.put(strC, mapEmptyMap2);
                                    } else {
                                        it5 = it5;
                                        str13 = str2;
                                        str14 = str22;
                                    }
                                    it6 = mapEmptyMap2.keySet().iterator();
                                    while (it6.hasNext()) {
                                        iIntValue3 = ((Integer) it6.next()).intValue();
                                        set2 = this.f3847e;
                                        numValueOf4 = Integer.valueOf(iIntValue3);
                                        if (set2.contains(numValueOf4)) {
                                            this.a.b().v().b("Skipping failed audience ID", numValueOf4);
                                            break;
                                            break;
                                        }
                                        it7 = ((List) mapEmptyMap2.get(numValueOf4)).iterator();
                                        zK2 = true;
                                        while (true) {
                                            if (it7.hasNext()) {
                                                n3Var = (com.google.android.gms.internal.measurement.n3) it7.next();
                                                if (Log.isLoggable(this.a.b().C(), 2)) {
                                                    c4 c4VarV3 = this.a.b().v();
                                                    Integer numValueOf112 = Integer.valueOf(iIntValue3);
                                                    if (n3Var.G()) {
                                                        numValueOf6 = Integer.valueOf(n3Var.x());
                                                    } else {
                                                        numValueOf6 = null;
                                                    }
                                                    c4VarV3.d("Evaluating filter. audience, filter, property", numValueOf112, numValueOf6, this.a.D().f(n3Var.B()));
                                                    this.a.b().v().b("Filter definition", this.f3901b.e0().F(n3Var));
                                                }
                                                if (n3Var.G()) {
                                                }
                                                c4 c4VarW3 = this.a.b().w();
                                                Object objZ3 = f4.z(this.d);
                                                if (n3Var.G()) {
                                                    numValueOf5 = Integer.valueOf(n3Var.x());
                                                } else {
                                                    numValueOf5 = null;
                                                }
                                                c4VarW3.c("Invalid property filter ID. appId, id", objZ3, String.valueOf(numValueOf5));
                                                this.f3847e.add(Integer.valueOf(iIntValue3));
                                                mapEmptyMap2 = mapEmptyMap2;
                                            } else {
                                                mapEmptyMap2 = mapEmptyMap2;
                                            }
                                            if (!zK2) {
                                                this.f3847e.add(Integer.valueOf(iIntValue3));
                                            }
                                            mapEmptyMap2 = mapEmptyMap2;
                                            n(Integer.valueOf(iIntValue3)).c(qbVar);
                                            mapEmptyMap2 = mapEmptyMap2;
                                        }
                                    }
                                    it5 = it5;
                                    str22 = str14;
                                    str2 = str13;
                                }
                            }
                            str16 = str2;
                            arrayList4 = new ArrayList();
                            Set setKeySet3 = this.f.keySet();
                            setKeySet3.removeAll(this.f3847e);
                            it8 = setKeySet3.iterator();
                            while (it8.hasNext()) {
                                int iIntValue9 = ((Integer) it8.next()).intValue();
                                Map map10 = this.f;
                                Integer numValueOf113 = Integer.valueOf(iIntValue9);
                                lb lbVar3 = (lb) map10.get(numValueOf113);
                                com.google.android.gms.common.internal.r.k(lbVar3);
                                com.google.android.gms.internal.measurement.j4 j4VarA3 = lbVar3.a(iIntValue9);
                                arrayList4.add(j4VarA3);
                                mVarU4 = this.f3901b.U();
                                str17 = this.d;
                                com.google.android.gms.internal.measurement.d5 d5VarA3 = j4VarA3.A();
                                mVarU4.i();
                                mVarU4.h();
                                com.google.android.gms.common.internal.r.g(str17);
                                com.google.android.gms.common.internal.r.k(d5VarA3);
                                byte[] bArrJ3 = d5VarA3.j();
                                contentValues = new ContentValues();
                                contentValues.put(Constants.APP_ID, str17);
                                contentValues.put(str16, numValueOf113);
                                String str213 = str12;
                                contentValues.put(str213, bArrJ3);
                                if (mVarU4.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                    mVarU4.a.b().r().b("Failed to insert filter results (got -1). appId", f4.z(str17));
                                }
                                str12 = str213;
                            }
                            return arrayList4;
                        } catch (Throwable th7) {
                            th = th7;
                            cursor = cursorQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    if (r5 != 0) {
                        r5.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e23) {
                e = e23;
                cursorQuery4 = null;
            } catch (Throwable th9) {
                th = th9;
                r5 = 0;
                if (r5 != 0) {
                    r5.close();
                }
                throw th;
            }
        } else {
            map = mapEmptyMap3;
        }
        m mVarU10 = this.f3901b.U();
        String str214 = this.d;
        mVarU10.i();
        mVarU10.h();
        com.google.android.gms.common.internal.r.g(str214);
        try {
            cursorQuery = mVarU10.P().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str214}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                Map mapEmptyMap7 = Collections.emptyMap();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                map2 = mapEmptyMap7;
                str2 = "audience_id";
                str22 = Labels.Device.DATA;
            } else {
                aVar8 = new u.b.a();
                while (true) {
                    i4 = cursorQuery.getInt(0);
                    byte[] blob9 = cursorQuery.getBlob(1);
                    com.google.android.gms.internal.measurement.c5 c5VarC2 = com.google.android.gms.internal.measurement.d5.C();
                    wa.C(c5VarC2, blob9);
                    aVar8.put(Integer.valueOf(i4), (com.google.android.gms.internal.measurement.d5) c5VarC2.n());
                    str2 = str23;
                    if (!cursorQuery.moveToNext()) {
                        break;
                        break;
                    }
                    aVar8 = aVar8;
                    str23 = str2;
                    str22 = str22;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                map2 = aVar8;
            }
        } catch (SQLiteException e24) {
            e = e24;
            str2 = "audience_id";
            str22 = Labels.Device.DATA;
            cursorQuery = null;
        } catch (Throwable th10) {
            th = th10;
            cursor = null;
        }
        if (map2.isEmpty()) {
            str5 = "Database error querying filters. appId";
            str4 = "Failed to merge filter. appId";
        } else {
            HashSet hashSet3 = new HashSet(map2.keySet());
            if (z) {
                String str215 = this.d;
                m mVarU11 = this.f3901b.U();
                str7 = this.d;
                mVarU11.i();
                mVarU11.h();
                com.google.android.gms.common.internal.r.g(str7);
                aVar2 = new u.b.a();
                P = mVarU11.P();
                cursorRawQuery = P.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str7, str7});
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                        arrayList = (List) aVar2.get(numValueOf);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            aVar2.put(numValueOf, arrayList);
                        }
                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                    } while (cursorRawQuery.moveToNext());
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                } else {
                    aVar2 = Collections.emptyMap();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
                com.google.android.gms.common.internal.r.g(str215);
                com.google.android.gms.common.internal.r.k(map2);
                aVar3 = new u.b.a();
                if (!map2.isEmpty()) {
                    it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        int iIntValue10 = ((Integer) it2.next()).intValue();
                        Integer numValueOf114 = Integer.valueOf(iIntValue10);
                        d5Var2 = (com.google.android.gms.internal.measurement.d5) map2.get(numValueOf114);
                        list4 = (List) aVar2.get(numValueOf114);
                        if (list4 != null || list4.isEmpty()) {
                            map4 = aVar2;
                            aVar3.put(numValueOf114, d5Var2);
                            aVar2 = map4;
                            it2 = it2;
                            str21 = str21;
                        } else {
                            map4 = aVar2;
                            List listG = this.f3901b.e0().G(d5Var2.H(), list4);
                            if (listG.isEmpty()) {
                                aVar2 = map4;
                            } else {
                                com.google.android.gms.internal.measurement.c5 c5Var = (com.google.android.gms.internal.measurement.c5) d5Var2.l();
                                c5Var.v();
                                c5Var.r(listG);
                                List listG2 = this.f3901b.e0().G(d5Var2.J(), list4);
                                c5Var.y();
                                c5Var.t(listG2);
                                zc.b();
                                if (this.a.z().B(null, r3.M0)) {
                                    ArrayList arrayList6 = new ArrayList();
                                    Iterator it10 = d5Var2.G().iterator();
                                    while (it10.hasNext()) {
                                        com.google.android.gms.internal.measurement.l4 l4Var2 = (com.google.android.gms.internal.measurement.l4) it10.next();
                                        Iterator it11 = it10;
                                        if (!list4.contains(Integer.valueOf(l4Var2.x()))) {
                                            arrayList6.add(l4Var2);
                                        }
                                        it10 = it11;
                                    }
                                    c5Var.u();
                                    c5Var.q(arrayList6);
                                    ArrayList arrayList7 = new ArrayList();
                                    for (com.google.android.gms.internal.measurement.f5 f5Var2 : d5Var2.I()) {
                                        if (!list4.contains(Integer.valueOf(f5Var2.y()))) {
                                            arrayList7.add(f5Var2);
                                        }
                                    }
                                    c5Var.x();
                                    c5Var.s(arrayList7);
                                } else {
                                    for (int i5 = 0; i5 < d5Var2.x(); i5++) {
                                        if (list4.contains(Integer.valueOf(d5Var2.B(i5).x()))) {
                                            c5Var.z(i5);
                                        }
                                    }
                                    for (int i6 = 0; i6 < d5Var2.z(); i6++) {
                                        if (list4.contains(Integer.valueOf(d5Var2.F(i6).y()))) {
                                            c5Var.A(i6);
                                        }
                                    }
                                }
                                aVar3.put(Integer.valueOf(iIntValue10), (com.google.android.gms.internal.measurement.d5) c5Var.n());
                                aVar2 = map4;
                                it2 = it2;
                                str21 = str21;
                            }
                        }
                    }
                }
                str3 = str21;
                map3 = aVar3;
            } else {
                str3 = "Database error querying filters. appId";
                map3 = map2;
            }
            it = hashSet3.iterator();
            while (it.hasNext()) {
                iIntValue = ((Integer) it.next()).intValue();
                d5Var = (com.google.android.gms.internal.measurement.d5) map3.get(Integer.valueOf(iIntValue));
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                aVar = new u.b.a();
                if (d5Var != null && d5Var.x() != 0) {
                    while (r2.hasNext()) {
                        if (l4Var.E()) {
                            Integer numValueOf115 = Integer.valueOf(l4Var.x());
                            if (l4Var.D()) {
                                lValueOf = Long.valueOf(l4Var.y());
                            } else {
                                lValueOf = null;
                            }
                            aVar.put(numValueOf115, lValueOf);
                        }
                    }
                }
                u.b.a aVar13 = new u.b.a();
                if (d5Var != null && d5Var.z() != 0) {
                    while (r2.hasNext()) {
                        if (!f5Var.F() && f5Var.x() > 0) {
                            aVar13.put(Integer.valueOf(f5Var.y()), Long.valueOf(f5Var.z(f5Var.x() - 1)));
                            map3 = map3;
                        }
                    }
                }
                Map map11 = map3;
                if (d5Var != null) {
                    i3 = 0;
                    while (i3 < d5Var.A() * 64) {
                        if (wa.L(d5Var.J(), i3)) {
                            str6 = str20;
                            this.a.b().v().c("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue), Integer.valueOf(i3));
                            bitSet2.set(i3);
                            if (wa.L(d5Var.H(), i3)) {
                                bitSet.set(i3);
                            }
                            i3++;
                            str20 = str6;
                        } else {
                            str6 = str20;
                        }
                        aVar.remove(Integer.valueOf(i3));
                        i3++;
                        str20 = str6;
                    }
                }
                String str216 = str20;
                Integer numValueOf116 = Integer.valueOf(iIntValue);
                com.google.android.gms.internal.measurement.d5 d5Var6 = (com.google.android.gms.internal.measurement.d5) map2.get(numValueOf116);
                if (!zB2 && zB && (list3 = (List) map.get(numValueOf116)) != null && this.h != null && this.g != null) {
                    for (com.google.android.gms.internal.measurement.f3 f3Var6 : list3) {
                        int iY = f3Var6.y();
                        long jLongValue = this.h.longValue() / 1000;
                        if (f3Var6.I()) {
                            jLongValue = this.g.longValue() / 1000;
                        }
                        Integer numValueOf20 = Integer.valueOf(iY);
                        if (aVar.containsKey(numValueOf20)) {
                            aVar.put(numValueOf20, Long.valueOf(jLongValue));
                        }
                        if (aVar13.containsKey(numValueOf20)) {
                            aVar13.put(numValueOf20, Long.valueOf(jLongValue));
                        }
                    }
                }
                this.f.put(Integer.valueOf(iIntValue), new lb(this, this.d, d5Var6, bitSet, bitSet2, aVar, aVar13, null));
                str20 = str216;
                map = map;
                map3 = map11;
                map2 = map2;
            }
            str4 = str20;
            str5 = str3;
        }
        if (!list.isEmpty()) {
            nbVar = new nb(this, null);
            aVar4 = new u.b.a();
            it3 = list.iterator();
            while (it3.hasNext()) {
                n4Var = (com.google.android.gms.internal.measurement.n4) it3.next();
                n4VarA = nbVar.a(this.d, n4Var);
                if (n4VarA != null) {
                    mVarU = this.f3901b.U();
                    str8 = this.d;
                    strE = n4VarA.E();
                    sVarV = mVarU.V(str8, n4Var.E());
                    if (sVarV == null) {
                        mVarU.a.b().w().c("Event aggregate wasn't created during raw event logging. appId, event", f4.z(str8), mVarU.a.D().d(strE));
                        sVar = new s(str8, n4Var.E(), 1L, 1L, 1L, n4Var.A(), 0L, null, null, null, null);
                    } else {
                        sVar = new s(sVarV.a, sVarV.f4000b, sVarV.c + 1, sVarV.d + 1, sVarV.f4001e + 1, sVarV.f, sVarV.g, sVarV.h, sVarV.i, sVarV.j, sVarV.k);
                    }
                    this.f3901b.U().q(sVar);
                    j = sVar.c;
                    strE2 = n4VarA.E();
                    mapEmptyMap = (Map) aVar4.get(strE2);
                    if (mapEmptyMap == null) {
                        mVarU2 = this.f3901b.U();
                        str9 = this.d;
                        mVarU2.i();
                        mVarU2.h();
                        com.google.android.gms.common.internal.r.g(str9);
                        com.google.android.gms.common.internal.r.g(strE2);
                        aVar5 = new u.b.a();
                        str10 = str2;
                        str11 = str22;
                        str22 = str11;
                        cursorQuery2 = mVarU2.P().query("event_filters", new String[]{str10, str11}, "app_id=? AND event_name=?", new String[]{str9, strE2}, null, null, null);
                        if (cursorQuery2.moveToFirst()) {
                            str2 = str10;
                            while (true) {
                                byte[] blob10 = cursorQuery2.getBlob(1);
                                com.google.android.gms.internal.measurement.e3 e3VarZ5 = com.google.android.gms.internal.measurement.f3.z();
                                wa.C(e3VarZ5, blob10);
                                com.google.android.gms.internal.measurement.f3 f3Var7 = (com.google.android.gms.internal.measurement.f3) e3VarZ5.n();
                                numValueOf3 = Integer.valueOf(cursorQuery2.getInt(0));
                                list5 = (List) aVar5.get(numValueOf3);
                                if (list5 == null) {
                                    sVar2 = sVar;
                                    arrayList2 = new ArrayList();
                                    aVar5.put(numValueOf3, arrayList2);
                                } else {
                                    sVar2 = sVar;
                                    arrayList2 = list5;
                                }
                                arrayList2.add(f3Var7);
                                if (!cursorQuery2.moveToNext()) {
                                    break;
                                    break;
                                }
                                sVar = sVar2;
                            }
                            if (cursorQuery2 != null) {
                                cursorQuery2.close();
                            }
                            mapEmptyMap = aVar5;
                        } else {
                            sVar2 = sVar;
                            str2 = str10;
                            mapEmptyMap = Collections.emptyMap();
                            if (cursorQuery2 != null) {
                                cursorQuery2.close();
                            }
                        }
                        aVar4.put(strE2, mapEmptyMap);
                    } else {
                        sVar2 = sVar;
                    }
                    it4 = mapEmptyMap.keySet().iterator();
                    while (it4.hasNext()) {
                        iIntValue2 = ((Integer) it4.next()).intValue();
                        set = this.f3847e;
                        numValueOf2 = Integer.valueOf(iIntValue2);
                        if (set.contains(numValueOf2)) {
                            this.a.b().v().b("Skipping failed audience ID", numValueOf2);
                        } else {
                            zK = true;
                            while (r5.hasNext()) {
                                obVar = new ob(this, this.d, iIntValue2, f3Var3);
                                zK = obVar.k(this.g, this.h, n4VarA, j, sVar2, o(iIntValue2, f3Var3.y()));
                                if (!zK) {
                                    this.f3847e.add(Integer.valueOf(iIntValue2));
                                    break;
                                }
                                n(Integer.valueOf(iIntValue2)).c(obVar);
                            }
                            if (!zK) {
                                this.f3847e.add(Integer.valueOf(iIntValue2));
                            }
                        }
                    }
                    nbVar = nbVar;
                    it3 = it3;
                    str18 = str18;
                }
            }
        }
        str12 = str18;
        if (!list2.isEmpty()) {
            aVar6 = new u.b.a();
            it5 = list2.iterator();
            while (it5.hasNext()) {
                com.google.android.gms.internal.measurement.h5 h5Var4 = (com.google.android.gms.internal.measurement.h5) it5.next();
                strC = h5Var4.C();
                mapEmptyMap2 = (Map) aVar6.get(strC);
                if (mapEmptyMap2 == null) {
                    mVarU3 = this.f3901b.U();
                    str15 = this.d;
                    mVarU3.i();
                    mVarU3.h();
                    com.google.android.gms.common.internal.r.g(str15);
                    com.google.android.gms.common.internal.r.g(strC);
                    aVar7 = new u.b.a();
                    str13 = str2;
                    str14 = str22;
                    cursorQuery3 = mVarU3.P().query("property_filters", new String[]{str13, str14}, "app_id=? AND property_name=?", new String[]{str15, strC}, null, null, null);
                    if (cursorQuery3.moveToFirst()) {
                        while (true) {
                            byte[] blob11 = cursorQuery3.getBlob(1);
                            com.google.android.gms.internal.measurement.m3 m3VarZ4 = com.google.android.gms.internal.measurement.n3.z();
                            wa.C(m3VarZ4, blob11);
                            com.google.android.gms.internal.measurement.n3 n3Var5 = (com.google.android.gms.internal.measurement.n3) m3VarZ4.n();
                            numValueOf7 = Integer.valueOf(cursorQuery3.getInt(0));
                            list6 = (List) aVar7.get(numValueOf7);
                            if (list6 == null) {
                                arrayList3 = new ArrayList();
                                aVar7.put(numValueOf7, arrayList3);
                            } else {
                                arrayList3 = list6;
                            }
                            arrayList3.add(n3Var5);
                            if (!cursorQuery3.moveToNext()) {
                                break;
                                break;
                            }
                            it5 = it5;
                        }
                        if (cursorQuery3 != null) {
                            cursorQuery3.close();
                        }
                        mapEmptyMap2 = aVar7;
                    } else {
                        it5 = it5;
                        mapEmptyMap2 = Collections.emptyMap();
                        if (cursorQuery3 != null) {
                            cursorQuery3.close();
                        }
                    }
                    aVar6.put(strC, mapEmptyMap2);
                } else {
                    it5 = it5;
                    str13 = str2;
                    str14 = str22;
                }
                it6 = mapEmptyMap2.keySet().iterator();
                while (it6.hasNext()) {
                    iIntValue3 = ((Integer) it6.next()).intValue();
                    set2 = this.f3847e;
                    numValueOf4 = Integer.valueOf(iIntValue3);
                    if (set2.contains(numValueOf4)) {
                        this.a.b().v().b("Skipping failed audience ID", numValueOf4);
                        break;
                        break;
                    }
                    it7 = ((List) mapEmptyMap2.get(numValueOf4)).iterator();
                    zK2 = true;
                    while (true) {
                        if (it7.hasNext()) {
                            n3Var = (com.google.android.gms.internal.measurement.n3) it7.next();
                            if (Log.isLoggable(this.a.b().C(), 2)) {
                                c4 c4VarV4 = this.a.b().v();
                                Integer numValueOf117 = Integer.valueOf(iIntValue3);
                                if (n3Var.G()) {
                                    numValueOf6 = Integer.valueOf(n3Var.x());
                                } else {
                                    numValueOf6 = null;
                                }
                                c4VarV4.d("Evaluating filter. audience, filter, property", numValueOf117, numValueOf6, this.a.D().f(n3Var.B()));
                                this.a.b().v().b("Filter definition", this.f3901b.e0().F(n3Var));
                            }
                            if (n3Var.G() || n3Var.x() > 256) {
                                c4 c4VarW4 = this.a.b().w();
                                Object objZ4 = f4.z(this.d);
                                if (n3Var.G()) {
                                    numValueOf5 = Integer.valueOf(n3Var.x());
                                } else {
                                    numValueOf5 = null;
                                }
                                c4VarW4.c("Invalid property filter ID. appId, id", objZ4, String.valueOf(numValueOf5));
                                this.f3847e.add(Integer.valueOf(iIntValue3));
                                mapEmptyMap2 = mapEmptyMap2;
                            } else {
                                qbVar = new qb(this, this.d, iIntValue3, n3Var);
                                zK2 = qbVar.k(this.g, this.h, h5Var4, o(iIntValue3, n3Var.x()));
                                if (zK2) {
                                    n(Integer.valueOf(iIntValue3)).c(qbVar);
                                    mapEmptyMap2 = mapEmptyMap2;
                                } else {
                                    this.f3847e.add(Integer.valueOf(iIntValue3));
                                }
                            }
                        } else {
                            mapEmptyMap2 = mapEmptyMap2;
                        }
                        if (!zK2) {
                            this.f3847e.add(Integer.valueOf(iIntValue3));
                        }
                        mapEmptyMap2 = mapEmptyMap2;
                    }
                }
                it5 = it5;
                str22 = str14;
                str2 = str13;
            }
        }
        str16 = str2;
        arrayList4 = new ArrayList();
        Set setKeySet4 = this.f.keySet();
        setKeySet4.removeAll(this.f3847e);
        it8 = setKeySet4.iterator();
        while (it8.hasNext()) {
            int iIntValue11 = ((Integer) it8.next()).intValue();
            Map map12 = this.f;
            Integer numValueOf118 = Integer.valueOf(iIntValue11);
            lb lbVar4 = (lb) map12.get(numValueOf118);
            com.google.android.gms.common.internal.r.k(lbVar4);
            com.google.android.gms.internal.measurement.j4 j4VarA4 = lbVar4.a(iIntValue11);
            arrayList4.add(j4VarA4);
            mVarU4 = this.f3901b.U();
            str17 = this.d;
            com.google.android.gms.internal.measurement.d5 d5VarA4 = j4VarA4.A();
            mVarU4.i();
            mVarU4.h();
            com.google.android.gms.common.internal.r.g(str17);
            com.google.android.gms.common.internal.r.k(d5VarA4);
            byte[] bArrJ4 = d5VarA4.j();
            contentValues = new ContentValues();
            contentValues.put(Constants.APP_ID, str17);
            contentValues.put(str16, numValueOf118);
            String str217 = str12;
            contentValues.put(str217, bArrJ4);
            if (mVarU4.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                mVarU4.a.b().r().b("Failed to insert filter results (got -1). appId", f4.z(str17));
            }
            str12 = str217;
        }
        return arrayList4;
    }
}
