package live.hms.video.a.d;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.x;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import live.hms.video.utils.HMSLogger;
import org.webrtc.m1;
import org.webrtc.n1;

/* JADX INFO: compiled from: WebRtcStatsMonitor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    private final live.hms.video.f.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f6117b;
    private final o0 c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6118e;
    private boolean f;
    private final x<i> g;

    /* JADX INFO: compiled from: WebRtcStatsMonitor.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.WebRtcStatsMonitor", f = "WebRtcStatsMonitor.kt", l = {36, 37}, m = "retrieveStats")
    static final class a extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6119b;
        /* synthetic */ Object c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6120e;

        a(kotlin.t.d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.f6120e |= RecyclerView.UNDEFINED_DURATION;
            return q.this.o(this);
        }
    }

    /* JADX INFO: compiled from: WebRtcStatsMonitor.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.WebRtcStatsMonitor$statsFlow$1", f = "WebRtcStatsMonitor.kt", l = {27, 27, 28}, m = "invokeSuspend")
    static final class b extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.flow.f<? super i>, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6121b;
        int c;
        private /* synthetic */ Object d;

        b(kotlin.t.d<? super b> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.flow.f<? super i> fVar, kotlin.t.d<? super kotlin.q> dVar) {
            return ((b) create(fVar, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            b bVar = q.this.new b(dVar);
            bVar.d = obj;
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0053 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:17:0x0054  */
        /* JADX WARN: Code duplicated, block: B:20:0x0066 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x0077 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:24:0x0078  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0078 -> B:14:0x0045). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.t.j.a.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
                int r1 = r9.c
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L3c
                if (r1 == r4) goto L2c
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                java.lang.Object r1 = r9.d
                kotlinx.coroutines.flow.f r1 = (kotlinx.coroutines.flow.f) r1
                kotlin.m.b(r10)
                goto L44
            L19:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L21:
                java.lang.Object r1 = r9.d
                kotlinx.coroutines.flow.f r1 = (kotlinx.coroutines.flow.f) r1
                kotlin.m.b(r10)
                r6 = r1
                r1 = r0
                r0 = r9
                goto L67
            L2c:
                java.lang.Object r1 = r9.f6121b
                kotlinx.coroutines.flow.f r1 = (kotlinx.coroutines.flow.f) r1
                java.lang.Object r5 = r9.d
                kotlinx.coroutines.flow.f r5 = (kotlinx.coroutines.flow.f) r5
                kotlin.m.b(r10)
                r6 = r5
                r5 = r1
                r1 = r0
                r0 = r9
                goto L59
            L3c:
                kotlin.m.b(r10)
                java.lang.Object r10 = r9.d
                kotlinx.coroutines.flow.f r10 = (kotlinx.coroutines.flow.f) r10
                r1 = r10
            L44:
                r10 = r9
            L45:
                live.hms.video.a.d.q r5 = live.hms.video.a.d.q.this
                r10.d = r1
                r10.f6121b = r1
                r10.c = r4
                java.lang.Object r5 = live.hms.video.a.d.q.b(r5, r10)
                if (r5 != r0) goto L54
                return r0
            L54:
                r6 = r1
                r1 = r0
                r0 = r10
                r10 = r5
                r5 = r6
            L59:
                r0.d = r6
                r7 = 0
                r0.f6121b = r7
                r0.c = r3
                java.lang.Object r10 = r5.b(r10, r0)
                if (r10 != r1) goto L67
                return r1
            L67:
                live.hms.video.a.d.q r10 = live.hms.video.a.d.q.this
                long r7 = live.hms.video.a.d.q.a(r10)
                r0.d = r6
                r0.c = r2
                java.lang.Object r10 = kotlinx.coroutines.y0.a(r7, r0)
                if (r10 != r1) goto L78
                return r1
            L78:
                r10 = r0
                r0 = r1
                r1 = r6
                goto L45
            */
            throw new UnsupportedOperationException("Method not decompiled: live.hms.video.a.d.q.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public q(live.hms.video.f.b bVar, long j, o0 o0Var) {
        kotlin.u.d.l.e(bVar, "transport");
        kotlin.u.d.l.e(o0Var, "coroutineScope");
        this.a = bVar;
        this.f6117b = j;
        this.c = o0Var;
        this.d = "HMSWebrtcStatsMonitor";
        this.f6118e = 1;
        this.g = kotlinx.coroutines.flow.g.y(kotlinx.coroutines.flow.g.m(new b(null)), this.c, c0.a.b(c0.a, 0L, 0L, 3, null), this.f6118e);
    }

    private final live.hms.video.a.d.b d(Map.Entry<String, m1> entry, Map<String, m1> map) {
        Map<String, Object> mapB = entry.getValue().b();
        double dC = entry.getValue().c();
        m1 m1VarN = n(entry, map);
        live.hms.video.a.d.b.a aVar = live.hms.video.a.d.b.C;
        kotlin.u.d.l.d(mapB, "primaryEntry");
        return aVar.a(mapB, m1VarN, dC);
    }

    private final l.a.C0353a e(Map.Entry<String, m1> entry, Map<String, m1> map, m1 m1Var) {
        Map<String, Object> mapB = entry.getValue().b();
        double dC = entry.getValue().c();
        m1 m1VarN = n(entry, map);
        l.a.C0353a.C0354a c0354a = l.a.C0353a.f;
        kotlin.u.d.l.d(mapB, "primaryEntry");
        return c0354a.a(mapB, m1VarN, m1Var, Double.valueOf(dC));
    }

    private final l.a.b f(Map.Entry<String, m1> entry, Map<String, m1> map, m1 m1Var) {
        Map<String, Object> mapB = entry.getValue().b();
        double dC = entry.getValue().c();
        m1 m1VarN = n(entry, map);
        l.a.b.C0355a c0355a = l.a.b.h;
        kotlin.u.d.l.d(mapB, "primaryEntry");
        return c0355a.a(mapB, m1VarN, m1Var, Double.valueOf(dC));
    }

    private final g g(Map<String, ? extends m1> map) {
        Map<String, Object> mapB;
        m1 m1Var = map.get("RTCTransport_0_1");
        m1 m1Var2 = map.get((m1Var == null || (mapB = m1Var.b()) == null) ? null : mapB.get("selectedCandidatePairId"));
        if (m1Var == null || m1Var2 == null) {
            return null;
        }
        return g.j.a(m1Var, m1Var2);
    }

    private final o h(Map.Entry<String, m1> entry, Map<String, m1> map) {
        Map<String, Object> mapB = entry.getValue().b();
        double dC = entry.getValue().c();
        m1 m1VarN = n(entry, map);
        o.a aVar = o.z;
        kotlin.u.d.l.d(mapB, "primaryEntry");
        return aVar.a(mapB, m1VarN, dC);
    }

    private final Number i(String str, Map.Entry<String, m1> entry, String str2) {
        if (!(str2 == null ? true : kotlin.u.d.l.a(entry.getValue().b().get("kind"), str2))) {
            return null;
        }
        Object obj = entry.getValue().b().get(str);
        if (!(obj instanceof Number)) {
            return null;
        }
        HMSLogger.a.n(this.d, "Got " + str + " from id " + entry.getKey());
        return (Number) obj;
    }

    static /* synthetic */ Number j(q qVar, String str, Map.Entry entry, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return qVar.i(str, entry, str2);
    }

    private final String k(Map.Entry<String, m1> entry) {
        return String.valueOf(entry.getValue().b().get("kind"));
    }

    private final m1 m(Map<String, ? extends m1> map) {
        m1 m1Var;
        Map<String, Object> mapB;
        Object obj = (map == null || (m1Var = map.get("RTCTransport_0_1")) == null || (mapB = m1Var.b()) == null) ? null : mapB.get("selectedCandidatePairId");
        if (obj != null) {
            return map.get(obj);
        }
        return null;
    }

    private final m1 n(Map.Entry<String, m1> entry, Map<String, m1> map) {
        return map.get(entry.getValue().b().get("trackId"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:103:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x01dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:44:0x0102  */
    /* JADX WARN: Code duplicated, block: B:53:0x0124  */
    /* JADX WARN: Code duplicated, block: B:55:0x012f  */
    /* JADX WARN: Code duplicated, block: B:57:0x014a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0154  */
    /* JADX WARN: Code duplicated, block: B:60:0x0159  */
    /* JADX WARN: Code duplicated, block: B:62:0x015f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    /* JADX WARN: Code duplicated, block: B:73:0x0187  */
    /* JADX WARN: Code duplicated, block: B:75:0x0197  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:95:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00c9 A[SYNTHETIC] */
    public final Object o(kotlin.t.d<? super i> dVar) throws Throwable {
        a aVar;
        q qVar;
        Map<String, m1> map;
        q qVar2;
        Map<String, m1> mapA;
        LinkedHashMap linkedHashMap;
        m1 m1VarM;
        m1 m1VarM2;
        ArrayList<c> arrayList;
        long jLongValue;
        long jLongValue2;
        g gVarG;
        Number numberJ;
        Number numberJ2;
        String strK;
        l lVarD;
        String strC;
        String strK2;
        l lVarE;
        String strC2;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i = aVar.f6120e;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                aVar.f6120e = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object objN = aVar.c;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = aVar.f6120e;
        if (i2 != 0) {
            if (i2 == 1) {
                qVar = (q) aVar.a;
                kotlin.m.b(objN);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Map<String, m1> map2 = (Map) aVar.f6119b;
                q qVar3 = (q) aVar.a;
                kotlin.m.b(objN);
                qVar2 = qVar3;
                map = map2;
            }
            mapA = ((n1) objN).a();
            linkedHashMap = new LinkedHashMap();
            kotlin.u.d.l.d(mapA, "allPublishStats");
            m1VarM = qVar2.m(mapA);
            kotlin.u.d.l.d(map, "allStats");
            m1VarM2 = qVar2.m(map);
            arrayList = new ArrayList();
            if (qVar2.f) {
                if (m1VarM != null) {
                    arrayList.add(c.a.f.a(m1VarM));
                }
                if (m1VarM2 != null) {
                    arrayList.add(c.b.f.a(m1VarM2));
                }
            }
            if (qVar2.f) {
                for (Map.Entry<String, m1> entry : mapA.entrySet()) {
                    if (!kotlin.u.d.l.a(entry.getValue().d(), "outbound-rtp")) {
                        strK2 = qVar2.k(entry);
                        if (kotlin.u.d.l.a(strK2, "video")) {
                            lVarE = qVar2.f(entry, mapA, m1VarM);
                        } else if (kotlin.u.d.l.a(strK2, "audio")) {
                            lVarE = qVar2.e(entry, mapA, m1VarM);
                        } else {
                            lVarE = null;
                        }
                        if (!(lVarE instanceof l) && (strC2 = lVarE.c()) != null) {
                            linkedHashMap.put(strC2, lVarE);
                        }
                    }
                }
            }
            jLongValue = 0;
            jLongValue2 = 0;
            for (Map.Entry<String, m1> entry2 : map.entrySet()) {
                if (qVar2.f) {
                    HMSLogger.a.n(qVar2.d, "Extra time to log all stats start");
                    if (kotlin.u.d.l.a(entry2.getValue().d(), "inbound-rtp")) {
                        strK = qVar2.k(entry2);
                        if (kotlin.u.d.l.a(strK, "video")) {
                            lVarD = qVar2.h(entry2, map);
                        } else if (kotlin.u.d.l.a(strK, "audio")) {
                            lVarD = qVar2.d(entry2, map);
                        } else {
                            lVarD = null;
                        }
                        if (lVarD != null && (lVarD instanceof l) && (strC = lVarD.c()) != null) {
                            linkedHashMap.put(strC, lVarD);
                        }
                    }
                    numberJ2 = j(qVar2, "packetsReceived", entry2, null, 4, null);
                    if (numberJ2 != null) {
                        jLongValue2 += numberJ2.longValue();
                    }
                    HMSLogger.a.n(qVar2.d, "Extra time to log all stats end");
                }
                numberJ = j(qVar2, "packetsLost", entry2, null, 4, null);
                if (numberJ == null) {
                    jLongValue += numberJ.longValue();
                }
            }
            gVarG = qVar2.g(map);
            if (gVarG != null) {
                linkedHashMap.put(g.j.b(), gVarG);
            }
            for (c cVar : arrayList) {
                if (cVar instanceof c.a) {
                    linkedHashMap.put(c.a.f.b(), cVar);
                } else if (cVar instanceof c.b) {
                    linkedHashMap.put(c.b.f.b(), cVar);
                }
            }
            HMSLogger.a.j(HMSLogger.LogFiles.STATISTICS, qVar2.d, map);
            HMSLogger.a.n(qVar2.d, "Stop");
            return new i(jLongValue, linkedHashMap, jLongValue2);
        }
        kotlin.m.b(objN);
        HMSLogger.a.n(this.d, "Start");
        live.hms.video.f.b bVar = this.a;
        aVar.a = this;
        aVar.f6120e = 1;
        objN = bVar.n(aVar);
        if (objN == objD) {
            return objD;
        }
        qVar = this;
        Map<String, m1> mapA2 = ((n1) objN).a();
        live.hms.video.f.b bVar2 = qVar.a;
        aVar.a = qVar;
        aVar.f6119b = mapA2;
        aVar.f6120e = 2;
        Object objS = bVar2.s(aVar);
        if (objS == objD) {
            return objD;
        }
        map = mapA2;
        objN = objS;
        qVar2 = qVar;
        mapA = ((n1) objN).a();
        linkedHashMap = new LinkedHashMap();
        kotlin.u.d.l.d(mapA, "allPublishStats");
        m1VarM = qVar2.m(mapA);
        kotlin.u.d.l.d(map, "allStats");
        m1VarM2 = qVar2.m(map);
        arrayList = new ArrayList();
        if (qVar2.f) {
            if (m1VarM != null) {
                arrayList.add(c.a.f.a(m1VarM));
            }
            if (m1VarM2 != null) {
                arrayList.add(c.b.f.a(m1VarM2));
            }
        }
        if (qVar2.f) {
            while (r3.hasNext()) {
                if (!kotlin.u.d.l.a(entry.getValue().d(), "outbound-rtp")) {
                    strK2 = qVar2.k(entry);
                    if (kotlin.u.d.l.a(strK2, "video")) {
                        lVarE = qVar2.f(entry, mapA, m1VarM);
                    } else if (kotlin.u.d.l.a(strK2, "audio")) {
                        lVarE = qVar2.e(entry, mapA, m1VarM);
                    } else {
                        lVarE = null;
                    }
                    if (!(lVarE instanceof l)) {
                    }
                }
            }
        }
        jLongValue = 0;
        jLongValue2 = 0;
        while (r1.hasNext()) {
            if (qVar2.f) {
                HMSLogger.a.n(qVar2.d, "Extra time to log all stats start");
                if (kotlin.u.d.l.a(entry2.getValue().d(), "inbound-rtp")) {
                    strK = qVar2.k(entry2);
                    if (kotlin.u.d.l.a(strK, "video")) {
                        lVarD = qVar2.h(entry2, map);
                    } else if (kotlin.u.d.l.a(strK, "audio")) {
                        lVarD = qVar2.d(entry2, map);
                    } else {
                        lVarD = null;
                    }
                    if (lVarD != null) {
                        linkedHashMap.put(strC, lVarD);
                    }
                }
                numberJ2 = j(qVar2, "packetsReceived", entry2, null, 4, null);
                if (numberJ2 != null) {
                    jLongValue2 += numberJ2.longValue();
                }
                HMSLogger.a.n(qVar2.d, "Extra time to log all stats end");
            }
            numberJ = j(qVar2, "packetsLost", entry2, null, 4, null);
            if (numberJ == null) {
                jLongValue += numberJ.longValue();
            }
        }
        gVarG = qVar2.g(map);
        if (gVarG != null) {
            linkedHashMap.put(g.j.b(), gVarG);
        }
        while (r1.hasNext()) {
            if (cVar instanceof c.a) {
                linkedHashMap.put(c.a.f.b(), cVar);
            } else if (cVar instanceof c.b) {
                linkedHashMap.put(c.b.f.b(), cVar);
            }
        }
        HMSLogger.a.j(HMSLogger.LogFiles.STATISTICS, qVar2.d, map);
        HMSLogger.a.n(qVar2.d, "Stop");
        return new i(jLongValue, linkedHashMap, jLongValue2);
    }

    public final void c(boolean z) {
        this.f = z;
    }

    public x<i> l() {
        return this.g;
    }

    public /* synthetic */ q(live.hms.video.f.b bVar, long j, o0 o0Var, int i, kotlin.u.d.g gVar) {
        this(bVar, (i & 2) != 0 ? 1000L : j, (i & 4) != 0 ? p0.a(d1.a()) : o0Var);
    }
}
