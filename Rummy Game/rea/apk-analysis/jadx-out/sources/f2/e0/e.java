package f2.e0;

import f2.z;
import kotlin.u.d.l;

/* JADX INFO: compiled from: SegmentedByteString.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static final int a(int[] iArr, int i, int i2, int i3) {
        l.e(iArr, "$this$binarySearch");
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i) {
                i2 = i5 + 1;
            } else {
                if (i6 <= i) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return (-i2) - 1;
    }

    public static final int b(z zVar, int i) {
        l.e(zVar, "$this$segment");
        int iA = a(zVar.B(), i + 1, 0, zVar.C().length);
        return iA >= 0 ? iA : ~iA;
    }
}
