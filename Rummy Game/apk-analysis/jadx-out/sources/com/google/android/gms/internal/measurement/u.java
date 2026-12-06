package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class u implements Iterable, q {
    private final String a;

    public u(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.a = str;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final q F() {
        return new u(this.a);
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Boolean b() {
        return Boolean.valueOf(!this.a.isEmpty());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            return this.a.equals(((u) obj).a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Double g() {
        if (this.a.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(this.a);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final String h() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Iterator i() {
        return new s(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new t(this);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0187  */
    /* JADX WARN: Code duplicated, block: B:104:0x0191  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:106:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:108:0x01de  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:110:0x0209  */
    /* JADX WARN: Code duplicated, block: B:112:0x021a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0234  */
    /* JADX WARN: Code duplicated, block: B:116:0x023e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0256  */
    /* JADX WARN: Code duplicated, block: B:119:0x0286  */
    /* JADX WARN: Code duplicated, block: B:121:0x0298  */
    /* JADX WARN: Code duplicated, block: B:122:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:124:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:127:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:128:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:131:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:138:0x031d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0324  */
    /* JADX WARN: Code duplicated, block: B:143:0x0328 A[LOOP:0: B:142:0x0326->B:143:0x0328, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x033c  */
    /* JADX WARN: Code duplicated, block: B:147:0x034e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0362  */
    /* JADX WARN: Code duplicated, block: B:151:0x036e  */
    /* JADX WARN: Code duplicated, block: B:152:0x0379  */
    /* JADX WARN: Code duplicated, block: B:155:0x038a  */
    /* JADX WARN: Code duplicated, block: B:156:0x039d  */
    /* JADX WARN: Code duplicated, block: B:159:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:160:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:162:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:164:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:167:0x0402  */
    /* JADX WARN: Code duplicated, block: B:168:0x0412  */
    /* JADX WARN: Code duplicated, block: B:169:0x041f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0431  */
    /* JADX WARN: Code duplicated, block: B:173:0x0447  */
    /* JADX WARN: Code duplicated, block: B:176:0x045b  */
    /* JADX WARN: Code duplicated, block: B:178:0x045f  */
    /* JADX WARN: Code duplicated, block: B:180:0x04af  */
    /* JADX WARN: Code duplicated, block: B:182:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:183:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:186:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:187:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:188:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:191:0x0513  */
    /* JADX WARN: Code duplicated, block: B:194:0x0529  */
    /* JADX WARN: Code duplicated, block: B:195:0x052c  */
    /* JADX WARN: Code duplicated, block: B:198:0x0545  */
    /* JADX WARN: Code duplicated, block: B:199:0x0548  */
    /* JADX WARN: Code duplicated, block: B:201:0x055c  */
    /* JADX WARN: Code duplicated, block: B:204:0x0571  */
    /* JADX WARN: Code duplicated, block: B:207:0x0588  */
    /* JADX WARN: Code duplicated, block: B:208:0x058a  */
    /* JADX WARN: Code duplicated, block: B:211:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:213:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:214:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:222:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:224:0x0609  */
    /* JADX WARN: Code duplicated, block: B:227:0x0617 A[LOOP:1: B:225:0x0611->B:227:0x0617, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:230:0x0638  */
    /* JADX WARN: Code duplicated, block: B:232:0x064a  */
    /* JADX WARN: Code duplicated, block: B:233:0x0663  */
    /* JADX WARN: Code duplicated, block: B:245:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c0 A[PHI: r4
  0x00c0: PHI (r4v79 java.lang.String) = 
  (r4v5 java.lang.String)
  (r4v6 java.lang.String)
  (r4v7 java.lang.String)
  (r4v9 java.lang.String)
  (r4v10 java.lang.String)
  (r4v11 java.lang.String)
  (r4v12 java.lang.String)
  (r4v13 java.lang.String)
  (r4v15 java.lang.String)
  (r4v16 java.lang.String)
  (r4v17 java.lang.String)
  (r4v18 java.lang.String)
  (r4v19 java.lang.String)
  (r4v20 java.lang.String)
  (r4v23 java.lang.String)
  (r4v80 java.lang.String)
 binds: [B:89:0x0154, B:86:0x0146, B:257:?, B:256:?, B:255:?, B:254:?, B:253:?, B:252:?, B:251:?, B:250:?, B:249:?, B:248:?, B:247:?, B:246:?, B:245:?, B:43:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:65:0x0102  */
    /* JADX WARN: Code duplicated, block: B:66:0x0105  */
    /* JADX WARN: Code duplicated, block: B:68:0x010b  */
    /* JADX WARN: Code duplicated, block: B:69:0x010e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0114  */
    /* JADX WARN: Code duplicated, block: B:72:0x0116  */
    /* JADX WARN: Code duplicated, block: B:74:0x011c  */
    /* JADX WARN: Code duplicated, block: B:75:0x011f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0125  */
    /* JADX WARN: Code duplicated, block: B:78:0x0127  */
    /* JADX WARN: Code duplicated, block: B:80:0x012d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0132  */
    /* JADX WARN: Code duplicated, block: B:84:0x0138  */
    /* JADX WARN: Code duplicated, block: B:85:0x0140  */
    /* JADX WARN: Code duplicated, block: B:87:0x0148  */
    /* JADX WARN: Code duplicated, block: B:88:0x014e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0156  */
    /* JADX WARN: Code duplicated, block: B:92:0x015d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0167  */
    /* JADX WARN: Code duplicated, block: B:95:0x016c  */
    /* JADX WARN: Code duplicated, block: B:96:0x016f  */
    /* JADX WARN: Code duplicated, block: B:98:0x017b  */
    /* JADX WARN: Code duplicated, block: B:99:0x017d A[PHI: r3 r4 r6
  0x017d: PHI (r3v58 java.lang.String) = (r3v2 java.lang.String), (r3v3 java.lang.String), (r3v59 java.lang.String) binds: [B:97:0x0179, B:95:0x016c, B:44:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r4v78 java.lang.String) = (r4v3 java.lang.String), (r4v4 java.lang.String), (r4v79 java.lang.String) binds: [B:97:0x0179, B:95:0x016c, B:44:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r6v29 java.lang.String) = (r6v1 java.lang.String), (r6v2 java.lang.String), (r6v30 java.lang.String) binds: [B:97:0x0179, B:95:0x016c, B:44:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.q
    public final q j(String str, v4 v4Var, List list) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        byte b2;
        String strH;
        String str7;
        String str8;
        int iA;
        u uVar;
        StringBuilder sb;
        int i;
        String str9;
        q qVarB;
        int i2;
        double dDoubleValue;
        q iVar;
        double dDoubleValue2;
        double dA;
        String strH2;
        q qVarC;
        String str10;
        String str11;
        int iIndexOf;
        String str12;
        double dDoubleValue3;
        double dA2;
        double dMin;
        double length;
        double dA3;
        double dMin2;
        String str13;
        ArrayList arrayList;
        String strH3;
        long jD;
        String[] strArrSplit;
        int length2;
        int i3;
        int i4;
        String str14;
        v4 v4Var2;
        int iA2;
        int length3;
        if (!"charAt".equals(str) && !"concat".equals(str) && !"hasOwnProperty".equals(str) && !"indexOf".equals(str) && !"lastIndexOf".equals(str) && !"match".equals(str) && !"replace".equals(str) && !"search".equals(str) && !"slice".equals(str) && !"split".equals(str) && !"substring".equals(str) && !"toLowerCase".equals(str) && !"toLocaleLowerCase".equals(str) && !"toString".equals(str)) {
            str3 = "toUpperCase";
            str2 = "toLocaleUpperCase";
            if (!str3.equals(str) && !str2.equals(str)) {
                if (!"trim".equals(str)) {
                    throw new IllegalArgumentException(String.format("%s is not a String function", str));
                }
            }
            switch (str.hashCode()) {
                case -1789698943:
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    if (str.equals(str5)) {
                        b2 = 2;
                    } else {
                        b2 = -1;
                    }
                    break;
                case -1776922004:
                    str4 = "charAt";
                    str6 = "toString";
                    if (str.equals(str6)) {
                        b2 = 14;
                        str5 = r4;
                    } else {
                        str5 = r4;
                        b2 = -1;
                    }
                    break;
                case -1464939364:
                    str4 = "charAt";
                    if (str.equals("toLocaleLowerCase")) {
                        b2 = 12;
                        str5 = r4;
                        str6 = "toString";
                    }
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                    break;
                case -1361633751:
                    str4 = "charAt";
                    if (str.equals(str4)) {
                        str5 = r4;
                        str6 = "toString";
                        b2 = 0;
                    } else {
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b2 = -1;
                    }
                    break;
                case -1354795244:
                    if (str.equals("concat")) {
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                        b2 = 1;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b2 = -1;
                    }
                    break;
                case -1137582698:
                    if (str.equals("toLowerCase")) {
                        b2 = 13;
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b2 = -1;
                    }
                    break;
                case -906336856:
                    if (str.equals("search")) {
                        b2 = 7;
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b2 = -1;
                    }
                    break;
                case -726908483:
                    if (str.equals(str2)) {
                        b2 = 11;
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b2 = -1;
                    }
                    break;
                case -467511597:
                    if (str.equals("lastIndexOf")) {
                        b2 = 4;
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b2 = -1;
                    }
                    break;
                case -399551817:
                    if (str.equals(str3)) {
                        b2 = 15;
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b2 = -1;
                    }
                    break;
                case 3568674:
                    if (str.equals("trim")) {
                        b2 = 16;
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b2 = -1;
                    }
                    break;
                case 103668165:
                    if (str.equals("match")) {
                        b2 = 5;
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b2 = -1;
                    }
                    break;
                case 109526418:
                    if (str.equals("slice")) {
                        b2 = 8;
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b2 = -1;
                    }
                    break;
                case 109648666:
                    if (str.equals("split")) {
                        b2 = 9;
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b2 = -1;
                    }
                    break;
                case 530542161:
                    if (str.equals("substring")) {
                        b2 = 10;
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b2 = -1;
                    }
                    break;
                case 1094496948:
                    if (str.equals("replace")) {
                        b2 = 6;
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b2 = -1;
                    }
                    break;
                case 1943291465:
                    if (str.equals("indexOf")) {
                        b2 = 3;
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                        b2 = -1;
                    }
                    break;
                default:
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                    break;
            }
            strH = "undefined";
            str7 = str5;
            str8 = str4;
            switch (b2) {
                case 0:
                    v5.j(str8, 1, list);
                    if (list.isEmpty()) {
                        iA = 0;
                    } else {
                        iA = (int) v5.a(v4Var.b((q) list.get(0)).g().doubleValue());
                    }
                    String str15 = this.a;
                    return (iA >= 0 || iA >= str15.length()) ? q.N : new u(String.valueOf(str15.charAt(iA)));
                case 1:
                    uVar = this;
                    if (!list.isEmpty()) {
                        sb = new StringBuilder(uVar.a);
                        for (i = 0; i < list.size(); i++) {
                            sb.append(v4Var.b((q) list.get(i)).h());
                        }
                        return new u(sb.toString());
                    }
                    return uVar;
                case 2:
                    v5.h(str7, 1, list);
                    str9 = this.a;
                    qVarB = v4Var.b((q) list.get(0));
                    if ("length".equals(qVarB.h())) {
                        return q.L;
                    }
                    double dDoubleValue4 = qVarB.g().doubleValue();
                    return (dDoubleValue4 == Math.floor(dDoubleValue4) || (i2 = (int) dDoubleValue4) < 0 || i2 >= str9.length()) ? q.M : q.L;
                case 3:
                    v5.j("indexOf", 2, list);
                    String str16 = this.a;
                    String strH4 = list.size() > 0 ? v4Var.b((q) list.get(0)).h() : "undefined";
                    if (list.size() < 2) {
                        dDoubleValue = 0.0d;
                    } else {
                        dDoubleValue = v4Var.b((q) list.get(1)).g().doubleValue();
                    }
                    iVar = new i(Double.valueOf(str16.indexOf(strH4, (int) v5.a(dDoubleValue))));
                    return iVar;
                case 4:
                    v5.j("lastIndexOf", 2, list);
                    String str17 = this.a;
                    String strH5 = list.size() > 0 ? v4Var.b((q) list.get(0)).h() : "undefined";
                    if (list.size() < 2) {
                        dDoubleValue2 = Double.NaN;
                    } else {
                        dDoubleValue2 = v4Var.b((q) list.get(1)).g().doubleValue();
                    }
                    if (Double.isNaN(dDoubleValue2)) {
                        dA = Double.POSITIVE_INFINITY;
                    } else {
                        dA = v5.a(dDoubleValue2);
                    }
                    iVar = new i(Double.valueOf(str17.lastIndexOf(strH5, (int) dA)));
                    return iVar;
                case 5:
                    v5.j("match", 1, list);
                    String str18 = this.a;
                    if (list.size() <= 0) {
                        strH2 = "";
                    } else {
                        strH2 = v4Var.b((q) list.get(0)).h();
                    }
                    Matcher matcher = Pattern.compile(strH2).matcher(str18);
                    return matcher.find() ? new f(Arrays.asList(new u(matcher.group()))) : q.H;
                case 6:
                    uVar = this;
                    v5.j("replace", 2, list);
                    qVarC = q.G;
                    if (!list.isEmpty()) {
                        strH = v4Var.b((q) list.get(0)).h();
                        if (list.size() > 1) {
                            qVarC = v4Var.b((q) list.get(1));
                        }
                    }
                    str10 = strH;
                    str11 = uVar.a;
                    iIndexOf = str11.indexOf(str10);
                    if (iIndexOf >= 0) {
                        if (qVarC instanceof j) {
                            qVarC = ((j) qVarC).c(v4Var, Arrays.asList(new u(str10), new i(Double.valueOf(iIndexOf)), uVar));
                        }
                        iVar = new u(str11.substring(0, iIndexOf) + qVarC.h() + str11.substring(iIndexOf + str10.length()));
                        return iVar;
                    }
                    return uVar;
                case 7:
                    v5.j("search", 1, list);
                    Matcher matcher2 = Pattern.compile(list.isEmpty() ? "undefined" : v4Var.b((q) list.get(0)).h()).matcher(this.a);
                    return matcher2.find() ? new i(Double.valueOf(matcher2.start())) : new i(Double.valueOf(-1.0d));
                case 8:
                    v5.j("slice", 2, list);
                    str12 = this.a;
                    if (list.isEmpty()) {
                        dDoubleValue3 = 0.0d;
                    } else {
                        dDoubleValue3 = v4Var.b((q) list.get(0)).g().doubleValue();
                    }
                    dA2 = v5.a(dDoubleValue3);
                    if (dA2 < 0.0d) {
                        dMin = Math.max(((double) str12.length()) + dA2, 0.0d);
                    } else {
                        dMin = Math.min(dA2, str12.length());
                    }
                    int i5 = (int) dMin;
                    if (list.size() > 1) {
                        length = v4Var.b((q) list.get(1)).g().doubleValue();
                    } else {
                        length = str12.length();
                    }
                    dA3 = v5.a(length);
                    if (dA3 < 0.0d) {
                        dMin2 = Math.max(((double) str12.length()) + dA3, 0.0d);
                    } else {
                        dMin2 = Math.min(dA3, str12.length());
                    }
                    iVar = new u(str12.substring(i5, Math.max(0, ((int) dMin2) - i5) + i5));
                    return iVar;
                case 9:
                    v5.j("split", 2, list);
                    str13 = this.a;
                    if (str13.length() == 0) {
                        return new f(Arrays.asList(this));
                    }
                    arrayList = new ArrayList();
                    if (list.isEmpty()) {
                        arrayList.add(this);
                    } else {
                        strH3 = v4Var.b((q) list.get(0)).h();
                        if (list.size() > 1) {
                            jD = v5.d(v4Var.b((q) list.get(1)).g().doubleValue());
                        } else {
                            jD = 2147483647L;
                        }
                        if (jD == 0) {
                            return new f();
                        }
                        strArrSplit = str13.split(Pattern.quote(strH3), ((int) jD) + 1);
                        length2 = strArrSplit.length;
                        if (strH3.isEmpty() || length2 <= 0) {
                            i3 = length2;
                            i4 = 0;
                        } else {
                            boolean zIsEmpty = strArrSplit[0].isEmpty();
                            i3 = length2 - 1;
                            i4 = zIsEmpty;
                            if (!strArrSplit[i3].isEmpty()) {
                                i3 = length2;
                                i4 = zIsEmpty;
                            }
                        }
                        if (length2 > jD) {
                            i3--;
                        }
                        while (i4 < i3) {
                            arrayList.add(new u(strArrSplit[i4]));
                            i4++;
                        }
                    }
                    return new f(arrayList);
                case 10:
                    v5.j("substring", 2, list);
                    str14 = this.a;
                    if (list.isEmpty()) {
                        v4Var2 = v4Var;
                        iA2 = 0;
                    } else {
                        v4Var2 = v4Var;
                        iA2 = (int) v5.a(v4Var2.b((q) list.get(0)).g().doubleValue());
                    }
                    if (list.size() > 1) {
                        length3 = (int) v5.a(v4Var2.b((q) list.get(1)).g().doubleValue());
                    } else {
                        length3 = str14.length();
                    }
                    int iMin = Math.min(Math.max(iA2, 0), str14.length());
                    int iMin2 = Math.min(Math.max(length3, 0), str14.length());
                    iVar = new u(str14.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                    return iVar;
                case 11:
                    v5.h(str2, 0, list);
                    return new u(this.a.toUpperCase());
                case 12:
                    v5.h("toLocaleLowerCase", 0, list);
                    return new u(this.a.toLowerCase());
                case 13:
                    v5.h("toLowerCase", 0, list);
                    return new u(this.a.toLowerCase(Locale.ENGLISH));
                case 14:
                    uVar = this;
                    v5.h(str6, 0, list);
                    return uVar;
                case 15:
                    v5.h(str3, 0, list);
                    return new u(this.a.toUpperCase(Locale.ENGLISH));
                case 16:
                    v5.h(str3, 0, list);
                    return new u(this.a.trim());
                default:
                    throw new IllegalArgumentException("Command not supported");
            }
        }
        str2 = "toLocaleUpperCase";
        str3 = "toUpperCase";
        switch (str.hashCode()) {
            case -1789698943:
                str4 = "charAt";
                str5 = r4;
                str6 = "toString";
                if (str.equals(str5)) {
                    b2 = 2;
                } else {
                    b2 = -1;
                }
                break;
            case -1776922004:
                str4 = "charAt";
                str6 = "toString";
                if (str.equals(str6)) {
                    b2 = 14;
                    str5 = r4;
                } else {
                    str5 = r4;
                    b2 = -1;
                }
                break;
            case -1464939364:
                str4 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    b2 = 12;
                    str5 = r4;
                    str6 = "toString";
                }
                str5 = "hasOwnProperty";
                str6 = "toString";
                b2 = -1;
                break;
            case -1361633751:
                str4 = "charAt";
                if (str.equals(str4)) {
                    str5 = r4;
                    str6 = "toString";
                    b2 = 0;
                } else {
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    b2 = 1;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                }
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    b2 = 13;
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                }
                break;
            case -906336856:
                if (str.equals("search")) {
                    b2 = 7;
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                }
                break;
            case -726908483:
                if (str.equals(str2)) {
                    b2 = 11;
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b2 = 4;
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                }
                break;
            case -399551817:
                if (str.equals(str3)) {
                    b2 = 15;
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                }
                break;
            case 3568674:
                if (str.equals("trim")) {
                    b2 = 16;
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                }
                break;
            case 103668165:
                if (str.equals("match")) {
                    b2 = 5;
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b2 = 8;
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                }
                break;
            case 109648666:
                if (str.equals("split")) {
                    b2 = 9;
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                }
                break;
            case 530542161:
                if (str.equals("substring")) {
                    b2 = 10;
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                }
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    b2 = 6;
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    b2 = 3;
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    b2 = -1;
                }
                break;
            default:
                str4 = "charAt";
                str5 = "hasOwnProperty";
                str6 = "toString";
                b2 = -1;
                break;
        }
        strH = "undefined";
        str7 = str5;
        str8 = str4;
        switch (b2) {
            case 0:
                v5.j(str8, 1, list);
                if (list.isEmpty()) {
                    iA = (int) v5.a(v4Var.b((q) list.get(0)).g().doubleValue());
                } else {
                    iA = 0;
                }
                String str19 = this.a;
                if (iA >= 0) {
                }
                break;
            case 1:
                uVar = this;
                if (!list.isEmpty()) {
                    sb = new StringBuilder(uVar.a);
                    while (i < list.size()) {
                        sb.append(v4Var.b((q) list.get(i)).h());
                    }
                    return new u(sb.toString());
                }
                return uVar;
            case 2:
                v5.h(str7, 1, list);
                str9 = this.a;
                qVarB = v4Var.b((q) list.get(0));
                if ("length".equals(qVarB.h())) {
                    return q.L;
                }
                double dDoubleValue5 = qVarB.g().doubleValue();
                if (dDoubleValue5 == Math.floor(dDoubleValue5)) {
                }
                break;
            case 3:
                v5.j("indexOf", 2, list);
                String str110 = this.a;
                String strH6 = list.size() > 0 ? v4Var.b((q) list.get(0)).h() : "undefined";
                if (list.size() < 2) {
                    dDoubleValue = 0.0d;
                } else {
                    dDoubleValue = v4Var.b((q) list.get(1)).g().doubleValue();
                }
                iVar = new i(Double.valueOf(str110.indexOf(strH6, (int) v5.a(dDoubleValue))));
                return iVar;
            case 4:
                v5.j("lastIndexOf", 2, list);
                String str111 = this.a;
                String strH7 = list.size() > 0 ? v4Var.b((q) list.get(0)).h() : "undefined";
                if (list.size() < 2) {
                    dDoubleValue2 = Double.NaN;
                } else {
                    dDoubleValue2 = v4Var.b((q) list.get(1)).g().doubleValue();
                }
                if (Double.isNaN(dDoubleValue2)) {
                    dA = Double.POSITIVE_INFINITY;
                } else {
                    dA = v5.a(dDoubleValue2);
                }
                iVar = new i(Double.valueOf(str111.lastIndexOf(strH7, (int) dA)));
                return iVar;
            case 5:
                v5.j("match", 1, list);
                String str112 = this.a;
                if (list.size() <= 0) {
                    strH2 = "";
                } else {
                    strH2 = v4Var.b((q) list.get(0)).h();
                }
                Matcher matcher3 = Pattern.compile(strH2).matcher(str112);
                if (matcher3.find()) {
                }
            case 6:
                uVar = this;
                v5.j("replace", 2, list);
                qVarC = q.G;
                if (!list.isEmpty()) {
                    strH = v4Var.b((q) list.get(0)).h();
                    if (list.size() > 1) {
                        qVarC = v4Var.b((q) list.get(1));
                    }
                }
                str10 = strH;
                str11 = uVar.a;
                iIndexOf = str11.indexOf(str10);
                if (iIndexOf >= 0) {
                    if (qVarC instanceof j) {
                        qVarC = ((j) qVarC).c(v4Var, Arrays.asList(new u(str10), new i(Double.valueOf(iIndexOf)), uVar));
                    }
                    iVar = new u(str11.substring(0, iIndexOf) + qVarC.h() + str11.substring(iIndexOf + str10.length()));
                    return iVar;
                }
                return uVar;
            case 7:
                v5.j("search", 1, list);
                Matcher matcher4 = Pattern.compile(list.isEmpty() ? "undefined" : v4Var.b((q) list.get(0)).h()).matcher(this.a);
                if (matcher4.find()) {
                }
            case 8:
                v5.j("slice", 2, list);
                str12 = this.a;
                if (list.isEmpty()) {
                    dDoubleValue3 = v4Var.b((q) list.get(0)).g().doubleValue();
                } else {
                    dDoubleValue3 = 0.0d;
                }
                dA2 = v5.a(dDoubleValue3);
                if (dA2 < 0.0d) {
                    dMin = Math.max(((double) str12.length()) + dA2, 0.0d);
                } else {
                    dMin = Math.min(dA2, str12.length());
                }
                int i6 = (int) dMin;
                if (list.size() > 1) {
                    length = v4Var.b((q) list.get(1)).g().doubleValue();
                } else {
                    length = str12.length();
                }
                dA3 = v5.a(length);
                if (dA3 < 0.0d) {
                    dMin2 = Math.max(((double) str12.length()) + dA3, 0.0d);
                } else {
                    dMin2 = Math.min(dA3, str12.length());
                }
                iVar = new u(str12.substring(i6, Math.max(0, ((int) dMin2) - i6) + i6));
                return iVar;
            case 9:
                v5.j("split", 2, list);
                str13 = this.a;
                if (str13.length() == 0) {
                    return new f(Arrays.asList(this));
                }
                arrayList = new ArrayList();
                if (list.isEmpty()) {
                    arrayList.add(this);
                } else {
                    strH3 = v4Var.b((q) list.get(0)).h();
                    if (list.size() > 1) {
                        jD = v5.d(v4Var.b((q) list.get(1)).g().doubleValue());
                    } else {
                        jD = 2147483647L;
                    }
                    if (jD == 0) {
                        return new f();
                    }
                    strArrSplit = str13.split(Pattern.quote(strH3), ((int) jD) + 1);
                    length2 = strArrSplit.length;
                    if (strH3.isEmpty()) {
                        i3 = length2;
                        i4 = 0;
                    } else {
                        i3 = length2;
                        i4 = 0;
                    }
                    if (length2 > jD) {
                        i3--;
                    }
                    while (i4 < i3) {
                        arrayList.add(new u(strArrSplit[i4]));
                        i4++;
                    }
                }
                return new f(arrayList);
            case 10:
                v5.j("substring", 2, list);
                str14 = this.a;
                if (list.isEmpty()) {
                    v4Var2 = v4Var;
                    iA2 = (int) v5.a(v4Var2.b((q) list.get(0)).g().doubleValue());
                } else {
                    v4Var2 = v4Var;
                    iA2 = 0;
                }
                if (list.size() > 1) {
                    length3 = (int) v5.a(v4Var2.b((q) list.get(1)).g().doubleValue());
                } else {
                    length3 = str14.length();
                }
                int iMin3 = Math.min(Math.max(iA2, 0), str14.length());
                int iMin4 = Math.min(Math.max(length3, 0), str14.length());
                iVar = new u(str14.substring(Math.min(iMin3, iMin4), Math.max(iMin3, iMin4)));
                return iVar;
            case 11:
                v5.h(str2, 0, list);
                return new u(this.a.toUpperCase());
            case 12:
                v5.h("toLocaleLowerCase", 0, list);
                return new u(this.a.toLowerCase());
            case 13:
                v5.h("toLowerCase", 0, list);
                return new u(this.a.toLowerCase(Locale.ENGLISH));
            case 14:
                uVar = this;
                v5.h(str6, 0, list);
                return uVar;
            case 15:
                v5.h(str3, 0, list);
                return new u(this.a.toUpperCase(Locale.ENGLISH));
            case 16:
                v5.h(str3, 0, list);
                return new u(this.a.trim());
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    public final String toString() {
        return "\"" + this.a + "\"";
    }
}
