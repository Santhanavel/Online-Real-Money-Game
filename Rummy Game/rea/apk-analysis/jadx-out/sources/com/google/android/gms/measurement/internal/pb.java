package com.google.android.gms.measurement.internal;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class pb {
    final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f3971b;
    Boolean c;
    Boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Long f3972e;
    Long f;

    pb(String str, int i) {
        this.a = str;
        this.f3971b = i;
    }

    private static Boolean d(String str, int i, boolean z, String str2, List list, String str3, f4 f4Var) {
        if (i == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z && i != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i - 1) {
            case 1:
                if (str3 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str3, true != z ? 66 : 0).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (f4Var != null) {
                        f4Var.w().b("Invalid regular expression in REGEXP audience filter. expression", str3);
                    }
                    return null;
                }
            case 2:
                return Boolean.valueOf(str.startsWith(str2));
            case 3:
                return Boolean.valueOf(str.endsWith(str2));
            case 4:
                return Boolean.valueOf(str.contains(str2));
            case 5:
                return Boolean.valueOf(str.equals(str2));
            case 6:
                if (list == null) {
                    return null;
                }
                return Boolean.valueOf(list.contains(str));
            default:
                return null;
        }
    }

    static Boolean e(BigDecimal bigDecimal, com.google.android.gms.internal.measurement.l3 l3Var, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        com.google.android.gms.common.internal.r.k(l3Var);
        if (l3Var.D()) {
            if (l3Var.I() != 1) {
                if (l3Var.I() == 5) {
                    if (!l3Var.H() || !l3Var.G()) {
                        return null;
                    }
                } else if (!l3Var.E()) {
                    return null;
                }
                int I = l3Var.I();
                if (l3Var.I() == 5) {
                    if (wa.N(l3Var.B()) && wa.N(l3Var.A())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(l3Var.B());
                            bigDecimal4 = new BigDecimal(l3Var.A());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!wa.N(l3Var.z())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(l3Var.z());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (I == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i = I - 1;
                if (i == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i != 3) {
                    if (i == 4 && bigDecimal3 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                    }
                    return null;
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (d != 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0);
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
            }
        }
        return null;
    }

    static Boolean f(String str, com.google.android.gms.internal.measurement.r3 r3Var, f4 f4Var) {
        List list;
        com.google.android.gms.common.internal.r.k(r3Var);
        if (str == null || !r3Var.F() || r3Var.G() == 1) {
            return null;
        }
        if (r3Var.G() == 7) {
            if (r3Var.x() == 0) {
                return null;
            }
        } else if (!r3Var.E()) {
            return null;
        }
        int iG = r3Var.G();
        boolean zC = r3Var.C();
        String strA = (zC || iG == 2 || iG == 7) ? r3Var.A() : r3Var.A().toUpperCase(Locale.ENGLISH);
        if (r3Var.x() == 0) {
            list = null;
        } else {
            List listB = r3Var.B();
            if (!zC) {
                ArrayList arrayList = new ArrayList(listB.size());
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                listB = Collections.unmodifiableList(arrayList);
            }
            list = listB;
        }
        return d(str, iG, zC, strA, list, iG == 2 ? strA : null, f4Var);
    }

    static Boolean g(double d, com.google.android.gms.internal.measurement.l3 l3Var) {
        try {
            return e(new BigDecimal(d), l3Var, Math.ulp(d));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean h(long j, com.google.android.gms.internal.measurement.l3 l3Var) {
        try {
            return e(new BigDecimal(j), l3Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean i(String str, com.google.android.gms.internal.measurement.l3 l3Var) {
        if (!wa.N(str)) {
            return null;
        }
        try {
            return e(new BigDecimal(str), l3Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean j(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    abstract int a();

    abstract boolean b();

    abstract boolean c();
}
