package com.google.android.gms.measurement.internal;

import android.util.Log;
import com.google.android.gms.internal.measurement.wc;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class ob extends pb {
    private final com.google.android.gms.internal.measurement.f3 g;
    final /* synthetic */ b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ob(b bVar, String str, int i, com.google.android.gms.internal.measurement.f3 f3Var) {
        super(str, i);
        this.h = bVar;
        this.g = f3Var;
    }

    @Override // com.google.android.gms.measurement.internal.pb
    final int a() {
        return this.g.y();
    }

    @Override // com.google.android.gms.measurement.internal.pb
    final boolean b() {
        return this.g.K();
    }

    @Override // com.google.android.gms.measurement.internal.pb
    final boolean c() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:106:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:108:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:109:0x030e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0314  */
    /* JADX WARN: Code duplicated, block: B:113:0x031c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0328  */
    /* JADX WARN: Code duplicated, block: B:122:0x0389 A[EDGE_INSN: B:122:0x0389->B:125:0x03e1 BREAK  A[LOOP:0: B:41:0x0122->B:46:0x0157]] */
    /* JADX WARN: Code duplicated, block: B:123:0x03b5 A[EDGE_INSN: B:123:0x03b5->B:125:0x03e1 BREAK  A[LOOP:0: B:41:0x0122->B:46:0x0157]] */
    /* JADX WARN: Code duplicated, block: B:158:0x015f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x01ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x03df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x02a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x03e1 A[EDGE_INSN: B:176:0x03e1->B:125:0x03e1 BREAK  A[LOOP:0: B:41:0x0122->B:46:0x0157], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x029c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x02aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x03e1 A[EDGE_INSN: B:179:0x03e1->B:125:0x03e1 BREAK  A[LOOP:0: B:41:0x0122->B:46:0x0157], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0253 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x02f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0387 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x035d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x0332 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x03e1 A[EDGE_INSN: B:187:0x03e1->B:125:0x03e1 BREAK  A[LOOP:0: B:41:0x0122->B:46:0x0157], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x032e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0115  */
    /* JADX WARN: Code duplicated, block: B:43:0x0128  */
    /* JADX WARN: Code duplicated, block: B:46:0x0157 A[LOOP:0: B:41:0x0122->B:46:0x0157, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x0172  */
    /* JADX WARN: Code duplicated, block: B:56:0x0192  */
    /* JADX WARN: Code duplicated, block: B:57:0x019b  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x020d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0221  */
    /* JADX WARN: Code duplicated, block: B:82:0x024b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0284  */
    /* JADX WARN: Code duplicated, block: B:90:0x0296  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d5  */
    final boolean k(Long l, Long l2, com.google.android.gms.internal.measurement.n4 n4Var, long j, s sVar, boolean z) {
        HashSet hashSet;
        Iterator it;
        u.b.a aVar;
        Iterator it2;
        Iterator it3;
        com.google.android.gms.internal.measurement.h3 h3Var;
        boolean z2;
        String strB;
        Object obj;
        Boolean boolH;
        Boolean boolG;
        String str;
        Boolean boolI;
        com.google.android.gms.internal.measurement.r4 r4Var;
        Long lValueOf;
        Double dValueOf;
        com.google.android.gms.internal.measurement.h3 h3Var2;
        wc.b();
        boolean zB = this.h.a.z().B(this.a, r3.Y);
        long j2 = this.g.J() ? sVar.f4001e : j;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        Boolean bool = null;
        if (Log.isLoggable(this.h.a.b().C(), 2)) {
            this.h.a.b().v().d("Evaluating filter. audience, filter, event", Integer.valueOf(this.f3971b), this.g.L() ? Integer.valueOf(this.g.y()) : null, this.h.a.D().d(this.g.D()));
            this.h.a.b().v().b("Filter definition", this.h.f3901b.e0().E(this.g));
        }
        if (!this.g.L() || this.g.y() > 256) {
            this.h.a.b().w().c("Invalid event filter ID. appId, id", f4.z(this.a), String.valueOf(this.g.L() ? Integer.valueOf(this.g.y()) : null));
            return false;
        }
        boolean z3 = this.g.H() || this.g.I() || this.g.J();
        if (z && !z3) {
            this.h.a.b().v().c("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f3971b), this.g.L() ? Integer.valueOf(this.g.y()) : null);
            return true;
        }
        com.google.android.gms.internal.measurement.f3 f3Var = this.g;
        String strE = n4Var.E();
        if (!f3Var.K()) {
            hashSet = new HashSet();
            it = f3Var.E().iterator();
            while (true) {
                if (it.hasNext()) {
                    aVar = new u.b.a();
                    it2 = n4Var.F().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = f3Var.E().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                h3Var = (com.google.android.gms.internal.measurement.h3) it3.next();
                                if (h3Var.E() || !h3Var.D()) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                strB = h3Var.B();
                                if (strB.isEmpty()) {
                                    obj = aVar.get(strB);
                                    if (obj instanceof Long) {
                                        if (obj instanceof Double) {
                                            if (obj instanceof String) {
                                                if (obj == null) {
                                                    this.h.a.b().w().c("Unknown param type. event, param", this.h.a.D().d(strE), this.h.a.D().e(strB));
                                                    break;
                                                }
                                                this.h.a.b().v().c("Missing param for filter. event, param", this.h.a.D().d(strE), this.h.a.D().e(strB));
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            if (h3Var.H()) {
                                                if (h3Var.F()) {
                                                    this.h.a.b().w().c("No filter for String param. event, param", this.h.a.D().d(strE), this.h.a.D().e(strB));
                                                    break;
                                                }
                                                str = (String) obj;
                                                if (wa.N(str)) {
                                                    this.h.a.b().w().c("Invalid param value for number filter. event, param", this.h.a.D().d(strE), this.h.a.D().e(strB));
                                                    break;
                                                }
                                                boolI = pb.i(str, h3Var.z());
                                            } else {
                                                boolI = pb.f((String) obj, h3Var.A(), this.h.a.b());
                                            }
                                            if (boolI != null) {
                                                break;
                                            }
                                            if (boolI.booleanValue() == z2) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                        } else {
                                            if (h3Var.F()) {
                                                this.h.a.b().w().c("No number filter for double param. event, param", this.h.a.D().d(strE), this.h.a.D().e(strB));
                                                break;
                                            }
                                            boolG = pb.g(((Double) obj).doubleValue(), h3Var.z());
                                            if (boolG != null) {
                                                break;
                                            }
                                            if (boolG.booleanValue() == z2) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                        }
                                    } else {
                                        if (h3Var.F()) {
                                            this.h.a.b().w().c("No number filter for long param. event, param", this.h.a.D().d(strE), this.h.a.D().e(strB));
                                            break;
                                        }
                                        boolH = pb.h(((Long) obj).longValue(), h3Var.z());
                                        if (boolH != null) {
                                            break;
                                        }
                                        if (boolH.booleanValue() == z2) {
                                            bool = Boolean.FALSE;
                                            break;
                                        }
                                    }
                                } else {
                                    this.h.a.b().w().b("Event has empty param name. event", this.h.a.D().d(strE));
                                    break;
                                }
                            }
                        } else {
                            r4Var = (com.google.android.gms.internal.measurement.r4) it2.next();
                            if (!hashSet.contains(r4Var.D())) {
                                if (r4Var.S()) {
                                    if (r4Var.Q()) {
                                        if (r4Var.V()) {
                                            this.h.a.b().w().c("Unknown value for param. event, param", this.h.a.D().d(strE), this.h.a.D().e(r4Var.D()));
                                            break;
                                        }
                                        aVar.put(r4Var.D(), r4Var.E());
                                    } else {
                                        String strD = r4Var.D();
                                        if (r4Var.Q()) {
                                            dValueOf = Double.valueOf(r4Var.x());
                                        } else {
                                            dValueOf = null;
                                        }
                                        aVar.put(strD, dValueOf);
                                    }
                                } else {
                                    String strD2 = r4Var.D();
                                    if (r4Var.S()) {
                                        lValueOf = Long.valueOf(r4Var.A());
                                    } else {
                                        lValueOf = null;
                                    }
                                    aVar.put(strD2, lValueOf);
                                }
                            }
                        }
                    }
                } else {
                    h3Var2 = (com.google.android.gms.internal.measurement.h3) it.next();
                    if (h3Var2.B().isEmpty()) {
                        this.h.a.b().w().b("null or empty param name in filter. event", this.h.a.D().d(strE));
                        break;
                    }
                    hashSet.add(h3Var2.B());
                }
            }
        } else {
            Boolean boolH2 = pb.h(j2, f3Var.C());
            if (boolH2 != null) {
                if (boolH2.booleanValue()) {
                    hashSet = new HashSet();
                    it = f3Var.E().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            aVar = new u.b.a();
                            it2 = n4Var.F().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    it3 = f3Var.E().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            bool = Boolean.TRUE;
                                            break;
                                        }
                                        h3Var = (com.google.android.gms.internal.measurement.h3) it3.next();
                                        if (h3Var.E()) {
                                            z2 = false;
                                        } else {
                                            z2 = false;
                                        }
                                        strB = h3Var.B();
                                        if (strB.isEmpty()) {
                                            obj = aVar.get(strB);
                                            if (obj instanceof Long) {
                                                if (obj instanceof Double) {
                                                    if (obj instanceof String) {
                                                        if (obj == null) {
                                                            this.h.a.b().w().c("Unknown param type. event, param", this.h.a.D().d(strE), this.h.a.D().e(strB));
                                                            break;
                                                        }
                                                        this.h.a.b().v().c("Missing param for filter. event, param", this.h.a.D().d(strE), this.h.a.D().e(strB));
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                    if (h3Var.H()) {
                                                        if (h3Var.F()) {
                                                            this.h.a.b().w().c("No filter for String param. event, param", this.h.a.D().d(strE), this.h.a.D().e(strB));
                                                            break;
                                                        }
                                                        str = (String) obj;
                                                        if (wa.N(str)) {
                                                            this.h.a.b().w().c("Invalid param value for number filter. event, param", this.h.a.D().d(strE), this.h.a.D().e(strB));
                                                            break;
                                                        }
                                                        boolI = pb.i(str, h3Var.z());
                                                    } else {
                                                        boolI = pb.f((String) obj, h3Var.A(), this.h.a.b());
                                                    }
                                                    if (boolI != null) {
                                                        break;
                                                        break;
                                                    }
                                                    if (boolI.booleanValue() == z2) {
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                } else if (h3Var.F()) {
                                                    boolG = pb.g(((Double) obj).doubleValue(), h3Var.z());
                                                    if (boolG != null) {
                                                        break;
                                                        break;
                                                    }
                                                    if (boolG.booleanValue() == z2) {
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                } else {
                                                    this.h.a.b().w().c("No number filter for double param. event, param", this.h.a.D().d(strE), this.h.a.D().e(strB));
                                                    break;
                                                }
                                            } else if (h3Var.F()) {
                                                boolH = pb.h(((Long) obj).longValue(), h3Var.z());
                                                if (boolH != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolH.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                            } else {
                                                this.h.a.b().w().c("No number filter for long param. event, param", this.h.a.D().d(strE), this.h.a.D().e(strB));
                                                break;
                                            }
                                        } else {
                                            this.h.a.b().w().b("Event has empty param name. event", this.h.a.D().d(strE));
                                            break;
                                        }
                                    }
                                } else {
                                    r4Var = (com.google.android.gms.internal.measurement.r4) it2.next();
                                    if (!hashSet.contains(r4Var.D())) {
                                        if (r4Var.S()) {
                                            if (r4Var.Q()) {
                                                if (r4Var.V()) {
                                                    this.h.a.b().w().c("Unknown value for param. event, param", this.h.a.D().d(strE), this.h.a.D().e(r4Var.D()));
                                                    break;
                                                }
                                                aVar.put(r4Var.D(), r4Var.E());
                                            } else {
                                                String strD3 = r4Var.D();
                                                if (r4Var.Q()) {
                                                    dValueOf = Double.valueOf(r4Var.x());
                                                } else {
                                                    dValueOf = null;
                                                }
                                                aVar.put(strD3, dValueOf);
                                            }
                                        } else {
                                            String strD4 = r4Var.D();
                                            if (r4Var.S()) {
                                                lValueOf = Long.valueOf(r4Var.A());
                                            } else {
                                                lValueOf = null;
                                            }
                                            aVar.put(strD4, lValueOf);
                                        }
                                    }
                                }
                            }
                        } else {
                            h3Var2 = (com.google.android.gms.internal.measurement.h3) it.next();
                            if (h3Var2.B().isEmpty()) {
                                this.h.a.b().w().b("null or empty param name in filter. event", this.h.a.D().d(strE));
                                break;
                            }
                            hashSet.add(h3Var2.B());
                        }
                    }
                } else {
                    bool = Boolean.FALSE;
                }
            }
        }
        this.h.a.b().v().b("Event filter result", bool == null ? "null" : bool);
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.c = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.d = bool2;
        if (z3 && n4Var.Q()) {
            Long lValueOf2 = Long.valueOf(n4Var.A());
            if (this.g.I()) {
                if (zB && this.g.K()) {
                    lValueOf2 = l;
                }
                this.f = lValueOf2;
            } else {
                if (zB && this.g.K()) {
                    lValueOf2 = l2;
                }
                this.f3972e = lValueOf2;
            }
        }
        return true;
    }
}
