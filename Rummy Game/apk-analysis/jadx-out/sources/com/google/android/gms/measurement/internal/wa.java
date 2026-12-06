package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.he;
import com.google.android.gms.internal.measurement.sd;
import com.google.android.gms.internal.measurement.zzkm;
import com.xiaomi.mipush.sdk.Constants;
import io.sentry.protocol.App;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class wa extends ha {
    wa(ua uaVar) {
        super(uaVar);
    }

    static com.google.android.gms.internal.measurement.w9 C(com.google.android.gms.internal.measurement.w9 w9Var, byte[] bArr) throws zzkm {
        com.google.android.gms.internal.measurement.i8 i8VarB = com.google.android.gms.internal.measurement.i8.b();
        if (i8VarB != null) {
            w9Var.i0(bArr, i8VarB);
            return w9Var;
        }
        w9Var.T(bArr);
        return w9Var;
    }

    static List H(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i * 64) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    static boolean L(List list, int i) {
        if (i < list.size() * 64) {
            return ((1 << (i % 64)) & ((Long) list.get(i / 64)).longValue()) != 0;
        }
        return false;
    }

    static boolean N(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    static final void P(com.google.android.gms.internal.measurement.m4 m4Var, String str, Object obj) {
        List listJ = m4Var.J();
        int i = 0;
        while (true) {
            if (i >= listJ.size()) {
                i = -1;
                break;
            } else if (str.equals(((com.google.android.gms.internal.measurement.r4) listJ.get(i)).D())) {
                break;
            } else {
                i++;
            }
        }
        com.google.android.gms.internal.measurement.q4 q4VarB = com.google.android.gms.internal.measurement.r4.B();
        q4VarB.A(str);
        if (obj instanceof Long) {
            q4VarB.z(((Long) obj).longValue());
        }
        if (i >= 0) {
            m4Var.A(i, q4VarB);
        } else {
            m4Var.u(q4VarB);
        }
    }

    static final boolean m(w wVar, hb hbVar) {
        com.google.android.gms.common.internal.r.k(wVar);
        com.google.android.gms.common.internal.r.k(hbVar);
        return (TextUtils.isEmpty(hbVar.f3910b) && TextUtils.isEmpty(hbVar.q)) ? false : true;
    }

    static final com.google.android.gms.internal.measurement.r4 n(com.google.android.gms.internal.measurement.n4 n4Var, String str) {
        for (com.google.android.gms.internal.measurement.r4 r4Var : n4Var.F()) {
            if (r4Var.D().equals(str)) {
                return r4Var;
            }
        }
        return null;
    }

    static final Object o(com.google.android.gms.internal.measurement.n4 n4Var, String str) {
        com.google.android.gms.internal.measurement.r4 r4VarN = n(n4Var, str);
        if (r4VarN == null) {
            return null;
        }
        if (r4VarN.V()) {
            return r4VarN.E();
        }
        if (r4VarN.S()) {
            return Long.valueOf(r4VarN.A());
        }
        if (r4VarN.Q()) {
            return Double.valueOf(r4VarN.x());
        }
        if (r4VarN.z() <= 0) {
            return null;
        }
        List<com.google.android.gms.internal.measurement.r4> listF = r4VarN.F();
        ArrayList arrayList = new ArrayList();
        for (com.google.android.gms.internal.measurement.r4 r4Var : listF) {
            if (r4Var != null) {
                Bundle bundle = new Bundle();
                for (com.google.android.gms.internal.measurement.r4 r4Var2 : r4Var.F()) {
                    if (r4Var2.V()) {
                        bundle.putString(r4Var2.D(), r4Var2.E());
                    } else if (r4Var2.S()) {
                        bundle.putLong(r4Var2.D(), r4Var2.A());
                    } else if (r4Var2.Q()) {
                        bundle.putDouble(r4Var2.D(), r4Var2.x());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    private final void p(StringBuilder sb, int i, List list) {
        if (list == null) {
            return;
        }
        int i2 = i + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.r4 r4Var = (com.google.android.gms.internal.measurement.r4) it.next();
            if (r4Var != null) {
                r(sb, i2);
                sb.append("param {\n");
                u(sb, i2, "name", r4Var.U() ? this.a.D().e(r4Var.D()) : null);
                u(sb, i2, "string_value", r4Var.V() ? r4Var.E() : null);
                u(sb, i2, "int_value", r4Var.S() ? Long.valueOf(r4Var.A()) : null);
                u(sb, i2, "double_value", r4Var.Q() ? Double.valueOf(r4Var.x()) : null);
                if (r4Var.z() > 0) {
                    p(sb, i2, r4Var.F());
                }
                r(sb, i2);
                sb.append("}\n");
            }
        }
    }

    private final void q(StringBuilder sb, int i, com.google.android.gms.internal.measurement.h3 h3Var) {
        String str;
        if (h3Var == null) {
            return;
        }
        r(sb, i);
        sb.append("filter {\n");
        if (h3Var.E()) {
            u(sb, i, "complement", Boolean.valueOf(h3Var.D()));
        }
        if (h3Var.G()) {
            u(sb, i, "param_name", this.a.D().e(h3Var.B()));
        }
        if (h3Var.H()) {
            int i2 = i + 1;
            com.google.android.gms.internal.measurement.r3 r3VarA = h3Var.A();
            if (r3VarA != null) {
                r(sb, i2);
                sb.append("string_filter {\n");
                if (r3VarA.F()) {
                    switch (r3VarA.G()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    u(sb, i2, "match_type", str);
                }
                if (r3VarA.E()) {
                    u(sb, i2, "expression", r3VarA.A());
                }
                if (r3VarA.D()) {
                    u(sb, i2, "case_sensitive", Boolean.valueOf(r3VarA.C()));
                }
                if (r3VarA.x() > 0) {
                    r(sb, i2 + 1);
                    sb.append("expression_list {\n");
                    for (String str2 : r3VarA.B()) {
                        r(sb, i2 + 2);
                        sb.append(str2);
                        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                    }
                    sb.append("}\n");
                }
                r(sb, i2);
                sb.append("}\n");
            }
        }
        if (h3Var.F()) {
            v(sb, i + 1, "number_filter", h3Var.z());
        }
        r(sb, i);
        sb.append("}\n");
    }

    private static final void r(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    private static final String s(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    private static final void t(StringBuilder sb, int i, String str, com.google.android.gms.internal.measurement.d5 d5Var) {
        if (d5Var == null) {
            return;
        }
        r(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (d5Var.y() != 0) {
            r(sb, 4);
            sb.append("results: ");
            int i2 = 0;
            for (Long l : d5Var.H()) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i2 = i3;
            }
            sb.append('\n');
        }
        if (d5Var.A() != 0) {
            r(sb, 4);
            sb.append("status: ");
            int i4 = 0;
            for (Long l2 : d5Var.J()) {
                int i5 = i4 + 1;
                if (i4 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i4 = i5;
            }
            sb.append('\n');
        }
        if (d5Var.x() != 0) {
            r(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i6 = 0;
            for (com.google.android.gms.internal.measurement.l4 l4Var : d5Var.G()) {
                int i7 = i6 + 1;
                if (i6 != 0) {
                    sb.append(", ");
                }
                sb.append(l4Var.E() ? Integer.valueOf(l4Var.x()) : null);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(l4Var.D() ? Long.valueOf(l4Var.y()) : null);
                i6 = i7;
            }
            sb.append("}\n");
        }
        if (d5Var.z() != 0) {
            r(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i8 = 0;
            for (com.google.android.gms.internal.measurement.f5 f5Var : d5Var.I()) {
                int i9 = i8 + 1;
                if (i8 != 0) {
                    sb.append(", ");
                }
                sb.append(f5Var.F() ? Integer.valueOf(f5Var.y()) : null);
                sb.append(": [");
                Iterator it = f5Var.C().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i11 = i10 + 1;
                    if (i10 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i10 = i11;
                }
                sb.append("]");
                i8 = i9;
            }
            sb.append("}\n");
        }
        r(sb, 3);
        sb.append("}\n");
    }

    private static final void u(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        r(sb, i + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    private static final void v(StringBuilder sb, int i, String str, com.google.android.gms.internal.measurement.l3 l3Var) {
        String str2;
        if (l3Var == null) {
            return;
        }
        r(sb, i);
        sb.append(str);
        sb.append(" {\n");
        if (l3Var.D()) {
            int I = l3Var.I();
            if (I == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (I == 2) {
                str2 = "LESS_THAN";
            } else if (I != 3) {
                str2 = I != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            u(sb, i, "comparison_type", str2);
        }
        if (l3Var.F()) {
            u(sb, i, "match_as_float", Boolean.valueOf(l3Var.C()));
        }
        if (l3Var.E()) {
            u(sb, i, "comparison_value", l3Var.z());
        }
        if (l3Var.H()) {
            u(sb, i, "min_comparison_value", l3Var.B());
        }
        if (l3Var.G()) {
            u(sb, i, "max_comparison_value", l3Var.A());
        }
        r(sb, i);
        sb.append("}\n");
    }

    static int w(com.google.android.gms.internal.measurement.x4 x4Var, String str) {
        if (x4Var != null) {
            for (int i = 0; i < x4Var.u0(); i++) {
                if (str.equals(x4Var.p0(i).C())) {
                    return i;
                }
            }
        }
        return -1;
    }

    final w A(com.google.android.gms.internal.measurement.b bVar) {
        Object obj;
        Bundle bundleY = y(bVar.e(), true);
        String string = (!bundleY.containsKey("_o") || (obj = bundleY.get("_o")) == null) ? App.TYPE : obj.toString();
        String strB = o6.b(bVar.d());
        if (strB == null) {
            strB = bVar.d();
        }
        return new w(strB, new u(bundleY), string, bVar.a());
    }

    final com.google.android.gms.internal.measurement.n4 B(r rVar) {
        com.google.android.gms.internal.measurement.m4 m4VarB = com.google.android.gms.internal.measurement.n4.B();
        m4VarB.C(rVar.f3988e);
        t tVar = new t(rVar.f);
        while (tVar.hasNext()) {
            String next = tVar.next();
            com.google.android.gms.internal.measurement.q4 q4VarB = com.google.android.gms.internal.measurement.r4.B();
            q4VarB.A(next);
            Object objI0 = rVar.f.i0(next);
            com.google.android.gms.common.internal.r.k(objI0);
            J(q4VarB, objI0);
            m4VarB.u(q4VarB);
        }
        return (com.google.android.gms.internal.measurement.n4) m4VarB.n();
    }

    final String D(com.google.android.gms.internal.measurement.w4 w4Var) {
        if (w4Var == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        for (com.google.android.gms.internal.measurement.y4 y4Var : w4Var.A()) {
            if (y4Var != null) {
                r(sb, 1);
                sb.append("bundle {\n");
                if (y4Var.o1()) {
                    u(sb, 1, "protocol_version", Integer.valueOf(y4Var.x1()));
                }
                he.b();
                if (this.a.z().B(null, r3.F0) && y4Var.r1()) {
                    u(sb, 1, "session_stitching_token", y4Var.I());
                }
                u(sb, 1, "platform", y4Var.G());
                if (y4Var.k1()) {
                    u(sb, 1, "gmp_version", Long.valueOf(y4Var.G1()));
                }
                if (y4Var.v1()) {
                    u(sb, 1, "uploading_gmp_version", Long.valueOf(y4Var.L1()));
                }
                if (y4Var.i1()) {
                    u(sb, 1, "dynamite_version", Long.valueOf(y4Var.E1()));
                }
                if (y4Var.f1()) {
                    u(sb, 1, "config_version", Long.valueOf(y4Var.C1()));
                }
                u(sb, 1, "gmp_app_id", y4Var.D());
                u(sb, 1, "admob_app_id", y4Var.Q1());
                u(sb, 1, Constants.APP_ID, y4Var.R1());
                u(sb, 1, Constants.EXTRA_KEY_APP_VERSION, y4Var.y());
                if (y4Var.d1()) {
                    u(sb, 1, "app_version_major", Integer.valueOf(y4Var.X()));
                }
                u(sb, 1, "firebase_instance_id", y4Var.C());
                if (y4Var.h1()) {
                    u(sb, 1, "dev_cert_hash", Long.valueOf(y4Var.D1()));
                }
                u(sb, 1, "app_store", y4Var.x());
                if (y4Var.u1()) {
                    u(sb, 1, "upload_timestamp_millis", Long.valueOf(y4Var.K1()));
                }
                if (y4Var.s1()) {
                    u(sb, 1, "start_timestamp_millis", Long.valueOf(y4Var.J1()));
                }
                if (y4Var.j1()) {
                    u(sb, 1, "end_timestamp_millis", Long.valueOf(y4Var.F1()));
                }
                if (y4Var.n1()) {
                    u(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(y4Var.I1()));
                }
                if (y4Var.m1()) {
                    u(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(y4Var.H1()));
                }
                u(sb, 1, "app_instance_id", y4Var.S1());
                u(sb, 1, "resettable_device_id", y4Var.H());
                u(sb, 1, "ds_id", y4Var.B());
                if (y4Var.l1()) {
                    u(sb, 1, "limited_ad_tracking", Boolean.valueOf(y4Var.x0()));
                }
                u(sb, 1, "os_version", y4Var.F());
                u(sb, 1, "device_model", y4Var.A());
                u(sb, 1, "user_default_language", y4Var.J());
                if (y4Var.t1()) {
                    u(sb, 1, "time_zone_offset_minutes", Integer.valueOf(y4Var.z1()));
                }
                if (y4Var.e1()) {
                    u(sb, 1, "bundle_sequential_index", Integer.valueOf(y4Var.Z0()));
                }
                if (y4Var.q1()) {
                    u(sb, 1, "service_upload", Boolean.valueOf(y4Var.z0()));
                }
                u(sb, 1, "health_monitor", y4Var.E());
                if (!this.a.z().B(null, r3.h0) && y4Var.c1() && y4Var.B1() != 0) {
                    u(sb, 1, "android_id", Long.valueOf(y4Var.B1()));
                }
                if (y4Var.p1()) {
                    u(sb, 1, "retry_counter", Integer.valueOf(y4Var.y1()));
                }
                if (y4Var.g1()) {
                    u(sb, 1, "consent_signals", y4Var.z());
                }
                List<com.google.android.gms.internal.measurement.h5> listM = y4Var.M();
                if (listM != null) {
                    for (com.google.android.gms.internal.measurement.h5 h5Var : listM) {
                        if (h5Var != null) {
                            r(sb, 2);
                            sb.append("user_property {\n");
                            u(sb, 2, "set_timestamp_millis", h5Var.O() ? Long.valueOf(h5Var.z()) : null);
                            u(sb, 2, "name", this.a.D().f(h5Var.C()));
                            u(sb, 2, "string_value", h5Var.D());
                            u(sb, 2, "int_value", h5Var.N() ? Long.valueOf(h5Var.y()) : null);
                            u(sb, 2, "double_value", h5Var.M() ? Double.valueOf(h5Var.x()) : null);
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.j4> listK = y4Var.K();
                if (listK != null) {
                    for (com.google.android.gms.internal.measurement.j4 j4Var : listK) {
                        if (j4Var != null) {
                            r(sb, 2);
                            sb.append("audience_membership {\n");
                            if (j4Var.H()) {
                                u(sb, 2, "audience_id", Integer.valueOf(j4Var.x()));
                            }
                            if (j4Var.I()) {
                                u(sb, 2, "new_audience", Boolean.valueOf(j4Var.G()));
                            }
                            t(sb, 2, "current_data", j4Var.A());
                            if (j4Var.J()) {
                                t(sb, 2, "previous_data", j4Var.B());
                            }
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.n4> listL = y4Var.L();
                if (listL != null) {
                    for (com.google.android.gms.internal.measurement.n4 n4Var : listL) {
                        if (n4Var != null) {
                            r(sb, 2);
                            sb.append("event {\n");
                            u(sb, 2, "name", this.a.D().d(n4Var.E()));
                            if (n4Var.Q()) {
                                u(sb, 2, "timestamp_millis", Long.valueOf(n4Var.A()));
                            }
                            if (n4Var.P()) {
                                u(sb, 2, "previous_timestamp_millis", Long.valueOf(n4Var.z()));
                            }
                            if (n4Var.O()) {
                                u(sb, 2, "count", Integer.valueOf(n4Var.x()));
                            }
                            if (n4Var.y() != 0) {
                                p(sb, 2, n4Var.F());
                            }
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                r(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    final String E(com.google.android.gms.internal.measurement.f3 f3Var) {
        if (f3Var == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (f3Var.L()) {
            u(sb, 0, "filter_id", Integer.valueOf(f3Var.y()));
        }
        u(sb, 0, "event_name", this.a.D().d(f3Var.D()));
        String strS = s(f3Var.H(), f3Var.I(), f3Var.J());
        if (!strS.isEmpty()) {
            u(sb, 0, "filter_type", strS);
        }
        if (f3Var.K()) {
            v(sb, 1, "event_count_filter", f3Var.C());
        }
        if (f3Var.x() > 0) {
            sb.append("  filters {\n");
            Iterator it = f3Var.E().iterator();
            while (it.hasNext()) {
                q(sb, 2, (com.google.android.gms.internal.measurement.h3) it.next());
            }
        }
        r(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    final String F(com.google.android.gms.internal.measurement.n3 n3Var) {
        if (n3Var == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (n3Var.G()) {
            u(sb, 0, "filter_id", Integer.valueOf(n3Var.x()));
        }
        u(sb, 0, "property_name", this.a.D().f(n3Var.B()));
        String strS = s(n3Var.D(), n3Var.E(), n3Var.F());
        if (!strS.isEmpty()) {
            u(sb, 0, "filter_type", strS);
        }
        q(sb, 1, n3Var.y());
        sb.append("}\n");
        return sb.toString();
    }

    final List G(List list, List list2) {
        int i;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                this.a.b().w().b("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    this.a.b().w().c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    /* JADX WARN: Code duplicated, block: B:38:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x0094  */
    /* JADX WARN: Code duplicated, block: B:42:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x004b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x000d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x000d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x005b, please report this as an issue */
    final Map I(Bundle bundle, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i;
        Object obj;
        int i2;
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj2 = bundle.get(str);
            sd.b();
            if (this.a.z().B(null, r3.k0)) {
                if ((obj2 instanceof Parcelable[]) || (obj2 instanceof ArrayList) || (obj2 instanceof Bundle)) {
                    if (z) {
                        arrayList = new ArrayList();
                        if (obj2 instanceof Parcelable[]) {
                            for (Parcelable parcelable : (Parcelable[]) obj2) {
                                if (parcelable instanceof Bundle) {
                                    arrayList.add(I((Bundle) parcelable, false));
                                }
                            }
                        } else if (obj2 instanceof ArrayList) {
                            arrayList2 = (ArrayList) obj2;
                            size = arrayList2.size();
                            for (i = 0; i < size; i++) {
                                obj = arrayList2.get(i);
                                if (obj instanceof Bundle) {
                                    arrayList.add(I((Bundle) obj, false));
                                }
                            }
                        } else if (obj2 instanceof Bundle) {
                            arrayList.add(I((Bundle) obj2, false));
                        }
                        map.put(str, arrayList);
                    }
                } else if (obj2 != null) {
                    map.put(str, obj2);
                }
            } else if ((obj2 instanceof Bundle[]) || (obj2 instanceof ArrayList) || (obj2 instanceof Bundle)) {
                if (z) {
                    arrayList = new ArrayList();
                    if (obj2 instanceof Parcelable[]) {
                        while (i2 < r5) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(I((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj2 instanceof ArrayList) {
                        arrayList2 = (ArrayList) obj2;
                        size = arrayList2.size();
                        while (i < size) {
                            obj = arrayList2.get(i);
                            if (obj instanceof Bundle) {
                                arrayList.add(I((Bundle) obj, false));
                            }
                        }
                    } else if (obj2 instanceof Bundle) {
                        arrayList.add(I((Bundle) obj2, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj2 != null) {
                map.put(str, obj2);
            }
        }
        return map;
    }

    final void J(com.google.android.gms.internal.measurement.q4 q4Var, Object obj) {
        com.google.android.gms.common.internal.r.k(obj);
        q4Var.x();
        q4Var.u();
        q4Var.t();
        q4Var.v();
        if (obj instanceof String) {
            q4Var.B((String) obj);
            return;
        }
        if (obj instanceof Long) {
            q4Var.z(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            q4Var.y(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            this.a.b().r().b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                com.google.android.gms.internal.measurement.q4 q4VarB = com.google.android.gms.internal.measurement.r4.B();
                for (String str : bundle.keySet()) {
                    com.google.android.gms.internal.measurement.q4 q4VarB2 = com.google.android.gms.internal.measurement.r4.B();
                    q4VarB2.A(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        q4VarB2.z(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        q4VarB2.B((String) obj2);
                    } else if (obj2 instanceof Double) {
                        q4VarB2.y(((Double) obj2).doubleValue());
                    }
                    q4VarB.s(q4VarB2);
                }
                if (q4VarB.q() > 0) {
                    arrayList.add((com.google.android.gms.internal.measurement.r4) q4VarB.n());
                }
            }
        }
        q4Var.r(arrayList);
    }

    final void K(com.google.android.gms.internal.measurement.g5 g5Var, Object obj) {
        com.google.android.gms.common.internal.r.k(obj);
        g5Var.s();
        g5Var.r();
        g5Var.q();
        if (obj instanceof String) {
            g5Var.y((String) obj);
            return;
        }
        if (obj instanceof Long) {
            g5Var.u(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            g5Var.t(((Double) obj).doubleValue());
        } else {
            this.a.b().r().b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    final boolean M(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(this.a.c().a() - j) > j2;
    }

    final byte[] O(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            this.a.b().r().b("Failed to gzip content", e2);
            throw e2;
        }
    }

    @Override // com.google.android.gms.measurement.internal.ha
    protected final boolean l() {
        return false;
    }

    final long x(byte[] bArr) {
        com.google.android.gms.common.internal.r.k(bArr);
        this.a.N().h();
        MessageDigest messageDigestT = cb.t();
        if (messageDigestT != null) {
            return cb.q0(messageDigestT.digest(bArr));
        }
        this.a.b().r().a("Failed to get MD5");
        return 0L;
    }

    final Bundle y(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                sd.b();
                if (this.a.z().B(null, r3.k0)) {
                    ArrayList arrayList = (ArrayList) obj;
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        arrayList2.add(y((Map) arrayList.get(i), false));
                    }
                    bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
                } else {
                    ArrayList arrayList3 = (ArrayList) obj;
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    int size2 = arrayList3.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        arrayList4.add(y((Map) arrayList3.get(i2), false));
                    }
                    bundle.putParcelableArrayList(str, arrayList4);
                }
            }
        }
        return bundle;
    }

    final Parcelable z(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (SafeParcelReader.ParseException unused) {
            this.a.b().r().a("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }
}
