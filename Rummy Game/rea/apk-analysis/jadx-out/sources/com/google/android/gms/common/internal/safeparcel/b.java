package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static int a(Parcel parcel) {
        return u(parcel, 20293);
    }

    public static void b(Parcel parcel, int i) {
        v(parcel, i);
    }

    public static void c(Parcel parcel, int i, boolean z) {
        w(parcel, i, 4);
        parcel.writeInt(z ? 1 : 0);
    }

    public static void d(Parcel parcel, int i, Boolean bool, boolean z) {
        if (bool != null) {
            w(parcel, i, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z) {
            w(parcel, i, 0);
        }
    }

    public static void e(Parcel parcel, int i, Bundle bundle, boolean z) {
        if (bundle == null) {
            if (z) {
                w(parcel, i, 0);
            }
        } else {
            int iU = u(parcel, i);
            parcel.writeBundle(bundle);
            v(parcel, iU);
        }
    }

    public static void f(Parcel parcel, int i, byte[] bArr, boolean z) {
        if (bArr == null) {
            if (z) {
                w(parcel, i, 0);
            }
        } else {
            int iU = u(parcel, i);
            parcel.writeByteArray(bArr);
            v(parcel, iU);
        }
    }

    public static void g(Parcel parcel, int i, Double d, boolean z) {
        if (d != null) {
            w(parcel, i, 8);
            parcel.writeDouble(d.doubleValue());
        } else if (z) {
            w(parcel, i, 0);
        }
    }

    public static void h(Parcel parcel, int i, float f) {
        w(parcel, i, 4);
        parcel.writeFloat(f);
    }

    public static void i(Parcel parcel, int i, Float f, boolean z) {
        if (f != null) {
            w(parcel, i, 4);
            parcel.writeFloat(f.floatValue());
        } else if (z) {
            w(parcel, i, 0);
        }
    }

    public static void j(Parcel parcel, int i, IBinder iBinder, boolean z) {
        if (iBinder == null) {
            if (z) {
                w(parcel, i, 0);
            }
        } else {
            int iU = u(parcel, i);
            parcel.writeStrongBinder(iBinder);
            v(parcel, iU);
        }
    }

    public static void k(Parcel parcel, int i, int i2) {
        w(parcel, i, 4);
        parcel.writeInt(i2);
    }

    public static void l(Parcel parcel, int i, int[] iArr, boolean z) {
        if (iArr == null) {
            if (z) {
                w(parcel, i, 0);
            }
        } else {
            int iU = u(parcel, i);
            parcel.writeIntArray(iArr);
            v(parcel, iU);
        }
    }

    public static void m(Parcel parcel, int i, long j) {
        w(parcel, i, 8);
        parcel.writeLong(j);
    }

    public static void n(Parcel parcel, int i, Long l, boolean z) {
        if (l != null) {
            w(parcel, i, 8);
            parcel.writeLong(l.longValue());
        } else if (z) {
            w(parcel, i, 0);
        }
    }

    public static void o(Parcel parcel, int i, Parcelable parcelable, int i2, boolean z) {
        if (parcelable == null) {
            if (z) {
                w(parcel, i, 0);
            }
        } else {
            int iU = u(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            v(parcel, iU);
        }
    }

    public static void p(Parcel parcel, int i, String str, boolean z) {
        if (str == null) {
            if (z) {
                w(parcel, i, 0);
            }
        } else {
            int iU = u(parcel, i);
            parcel.writeString(str);
            v(parcel, iU);
        }
    }

    public static void q(Parcel parcel, int i, String[] strArr, boolean z) {
        if (strArr == null) {
            if (z) {
                w(parcel, i, 0);
            }
        } else {
            int iU = u(parcel, i);
            parcel.writeStringArray(strArr);
            v(parcel, iU);
        }
    }

    public static void r(Parcel parcel, int i, List<String> list, boolean z) {
        if (list == null) {
            if (z) {
                w(parcel, i, 0);
            }
        } else {
            int iU = u(parcel, i);
            parcel.writeStringList(list);
            v(parcel, iU);
        }
    }

    public static <T extends Parcelable> void s(Parcel parcel, int i, T[] tArr, int i2, boolean z) {
        if (tArr == null) {
            if (z) {
                w(parcel, i, 0);
                return;
            }
            return;
        }
        int iU = u(parcel, i);
        parcel.writeInt(tArr.length);
        for (T t2 : tArr) {
            if (t2 == null) {
                parcel.writeInt(0);
            } else {
                x(parcel, t2, i2);
            }
        }
        v(parcel, iU);
    }

    public static <T extends Parcelable> void t(Parcel parcel, int i, List<T> list, boolean z) {
        if (list == null) {
            if (z) {
                w(parcel, i, 0);
                return;
            }
            return;
        }
        int iU = u(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            T t2 = list.get(i2);
            if (t2 == null) {
                parcel.writeInt(0);
            } else {
                x(parcel, t2, 0);
            }
        }
        v(parcel, iU);
    }

    private static int u(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void v(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    private static void w(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    private static <T extends Parcelable> void x(Parcel parcel, T t2, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        t2.writeToParcel(parcel, i);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }
}
