package com.facebook.react.animated;

import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: InterpolationAnimatedNode.java */
/* JADX INFO: loaded from: classes2.dex */
class i extends s {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Pattern f2995t = Pattern.compile("[+-]?(\\d+\\.?\\d*|\\.\\d+)([eE][+-]?\\d+)?");
    private final double[] i;
    private final double[] j;
    private String k;
    private double[][] l;
    private final boolean m;
    private final Matcher n;
    private final String o;
    private final String p;
    private s q;
    private boolean r;
    private int s;

    public i(ReadableMap readableMap) {
        this.i = o(readableMap.getArray("inputRange"));
        ReadableArray array = readableMap.getArray("outputRange");
        boolean z = array.getType(0) == ReadableType.String;
        this.m = z;
        if (z) {
            int size = array.size();
            this.j = new double[size];
            String string = array.getString(0);
            this.k = string;
            this.r = string.startsWith("rgb");
            this.n = f2995t.matcher(this.k);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < size; i++) {
                Matcher matcher = f2995t.matcher(array.getString(i));
                ArrayList arrayList2 = new ArrayList();
                arrayList.add(arrayList2);
                while (matcher.find()) {
                    arrayList2.add(Double.valueOf(Double.parseDouble(matcher.group())));
                }
                this.j[i] = ((Double) arrayList2.get(0)).doubleValue();
            }
            int size2 = ((ArrayList) arrayList.get(0)).size();
            this.s = size2;
            this.l = new double[size2][];
            for (int i2 = 0; i2 < this.s; i2++) {
                double[] dArr = new double[size];
                this.l[i2] = dArr;
                for (int i3 = 0; i3 < size; i3++) {
                    dArr[i3] = ((Double) ((ArrayList) arrayList.get(i3)).get(i2)).doubleValue();
                }
            }
        } else {
            this.j = o(array);
            this.n = null;
        }
        this.o = readableMap.getString("extrapolateLeft");
        this.p = readableMap.getString("extrapolateRight");
    }

    private static int n(double d, double[] dArr) {
        int i = 1;
        while (i < dArr.length - 1 && dArr[i] < d) {
            i++;
        }
        return i - 1;
    }

    private static double[] o(ReadableArray readableArray) {
        int size = readableArray.size();
        double[] dArr = new double[size];
        for (int i = 0; i < size; i++) {
            dArr[i] = readableArray.getDouble(i);
        }
        return dArr;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:44:0x008e  */
    private static double p(double d, double d3, double d4, double d5, double d6, String str, String str2) {
        double d7;
        byte b2;
        byte b3 = 0;
        if (d >= d3) {
            d7 = d;
        } else {
            int iHashCode = str.hashCode();
            if (iHashCode != -1289044198) {
                if (iHashCode != -135761730) {
                    if (iHashCode == 94742715 && str.equals("clamp")) {
                        b2 = 1;
                    } else {
                        b2 = -1;
                    }
                } else if (str.equals("identity")) {
                    b2 = 0;
                } else {
                    b2 = -1;
                }
            } else if (str.equals("extend")) {
                b2 = 2;
            } else {
                b2 = -1;
            }
            if (b2 == 0) {
                return d;
            }
            if (b2 != 1) {
                if (b2 != 2) {
                    throw new JSApplicationIllegalArgumentException("Invalid extrapolation type " + str + "for left extrapolation");
                }
                d7 = d;
            } else {
                d7 = d3;
            }
        }
        if (d7 > d4) {
            int iHashCode2 = str2.hashCode();
            if (iHashCode2 != -1289044198) {
                if (iHashCode2 != -135761730) {
                    if (iHashCode2 == 94742715 && str2.equals("clamp")) {
                        b3 = 1;
                    } else {
                        b3 = -1;
                    }
                } else if (!str2.equals("identity")) {
                    b3 = -1;
                }
            } else if (str2.equals("extend")) {
                b3 = 2;
            } else {
                b3 = -1;
            }
            if (b3 == 0) {
                return d7;
            }
            if (b3 == 1) {
                d7 = d4;
            } else if (b3 != 2) {
                throw new JSApplicationIllegalArgumentException("Invalid extrapolation type " + str2 + "for right extrapolation");
            }
        }
        if (d5 == d6) {
            return d5;
        }
        if (d3 == d4) {
            return d <= d3 ? d5 : d6;
        }
        return d5 + (((d6 - d5) * (d7 - d3)) / (d4 - d3));
    }

    static double q(double d, double[] dArr, double[] dArr2, String str, String str2) {
        int iN = n(d, dArr);
        int i = iN + 1;
        return p(d, dArr[iN], dArr[i], dArr2[iN], dArr2[i], str, str2);
    }

    @Override // com.facebook.react.animated.b
    public void b(b bVar) {
        if (this.q != null) {
            throw new IllegalStateException("Parent already attached");
        }
        if (!(bVar instanceof s)) {
            throw new IllegalArgumentException("Parent is of an invalid type");
        }
        this.q = (s) bVar;
    }

    @Override // com.facebook.react.animated.b
    public void c(b bVar) {
        if (bVar != this.q) {
            throw new IllegalArgumentException("Invalid parent node provided");
        }
        this.q = null;
    }

    @Override // com.facebook.react.animated.s, com.facebook.react.animated.b
    public String d() {
        return "InterpolationAnimatedNode[" + this.d + "] super: " + super.d();
    }

    @Override // com.facebook.react.animated.b
    public void g() {
        s sVar = this.q;
        if (sVar == null) {
            return;
        }
        double dK = sVar.k();
        double dQ = q(dK, this.i, this.j, this.o, this.p);
        this.f = dQ;
        if (this.m) {
            if (this.s <= 1) {
                this.f3009e = this.n.replaceFirst(String.valueOf(dQ));
                return;
            }
            StringBuffer stringBuffer = new StringBuffer(this.k.length());
            this.n.reset();
            int i = 0;
            while (this.n.find()) {
                int i2 = i + 1;
                double dQ2 = q(dK, this.i, this.l[i], this.o, this.p);
                if (this.r) {
                    boolean z = i2 == 4;
                    if (z) {
                        dQ2 *= 1000.0d;
                    }
                    int iRound = (int) Math.round(dQ2);
                    this.n.appendReplacement(stringBuffer, z ? Double.toString(((double) iRound) / 1000.0d) : Integer.toString(iRound));
                } else {
                    int i3 = (int) dQ2;
                    this.n.appendReplacement(stringBuffer, ((double) i3) != dQ2 ? Double.toString(dQ2) : Integer.toString(i3));
                }
                i = i2;
            }
            this.n.appendTail(stringBuffer);
            this.f3009e = stringBuffer.toString();
        }
    }
}
