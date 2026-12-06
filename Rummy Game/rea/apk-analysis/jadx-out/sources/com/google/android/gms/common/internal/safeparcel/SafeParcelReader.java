package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class SafeParcelReader {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    public static class ParseException extends RuntimeException {
        public ParseException(String str, Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int iDataSize = parcel.dataSize();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 41);
            sb.append(str);
            sb.append(" Parcel: pos=");
            sb.append(iDataPosition);
            sb.append(" size=");
            sb.append(iDataSize);
            super(sb.toString());
        }
    }

    public static Bundle a(Parcel parcel, int i) {
        int iV = v(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iV);
        return bundle;
    }

    public static byte[] b(Parcel parcel, int i) {
        int iV = v(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iV);
        return bArrCreateByteArray;
    }

    public static int[] c(Parcel parcel, int i) {
        int iV = v(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iV);
        return iArrCreateIntArray;
    }

    public static <T extends Parcelable> T d(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int iV = v(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iV);
        return tCreateFromParcel;
    }

    public static String e(Parcel parcel, int i) {
        int iV = v(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iV);
        return string;
    }

    public static String[] f(Parcel parcel, int i) {
        int iV = v(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iV);
        return strArrCreateStringArray;
    }

    public static ArrayList<String> g(Parcel parcel, int i) {
        int iV = v(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iV);
        return arrayListCreateStringArrayList;
    }

    public static <T> T[] h(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int iV = v(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iV);
        return tArr;
    }

    public static <T> ArrayList<T> i(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int iV = v(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        ArrayList<T> arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iV);
        return arrayListCreateTypedArrayList;
    }

    public static void j(Parcel parcel, int i) {
        if (parcel.dataPosition() == i) {
            return;
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(i);
        throw new ParseException(sb.toString(), parcel);
    }

    public static int k(int i) {
        return (char) i;
    }

    public static boolean l(Parcel parcel, int i) {
        z(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static Boolean m(Parcel parcel, int i) {
        int iV = v(parcel, i);
        if (iV == 0) {
            return null;
        }
        y(parcel, i, iV, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    public static Double n(Parcel parcel, int i) {
        int iV = v(parcel, i);
        if (iV == 0) {
            return null;
        }
        y(parcel, i, iV, 8);
        return Double.valueOf(parcel.readDouble());
    }

    public static float o(Parcel parcel, int i) {
        z(parcel, i, 4);
        return parcel.readFloat();
    }

    public static Float p(Parcel parcel, int i) {
        int iV = v(parcel, i);
        if (iV == 0) {
            return null;
        }
        y(parcel, i, iV, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static int q(Parcel parcel) {
        return parcel.readInt();
    }

    public static IBinder r(Parcel parcel, int i) {
        int iV = v(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iV);
        return strongBinder;
    }

    public static int s(Parcel parcel, int i) {
        z(parcel, i, 4);
        return parcel.readInt();
    }

    public static long t(Parcel parcel, int i) {
        z(parcel, i, 8);
        return parcel.readLong();
    }

    public static Long u(Parcel parcel, int i) {
        int iV = v(parcel, i);
        if (iV == 0) {
            return null;
        }
        y(parcel, i, iV, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static int v(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static void w(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + v(parcel, i));
    }

    public static int x(Parcel parcel) {
        int iQ = q(parcel);
        int iV = v(parcel, iQ);
        int iDataPosition = parcel.dataPosition();
        if (k(iQ) != 20293) {
            String strValueOf = String.valueOf(Integer.toHexString(iQ));
            throw new ParseException(strValueOf.length() != 0 ? "Expected object header. Got 0x".concat(strValueOf) : new String("Expected object header. Got 0x"), parcel);
        }
        int i = iV + iDataPosition;
        if (i >= iDataPosition && i <= parcel.dataSize()) {
            return i;
        }
        StringBuilder sb = new StringBuilder(54);
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i);
        throw new ParseException(sb.toString(), parcel);
    }

    private static void y(Parcel parcel, int i, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        String hexString = Integer.toHexString(i2);
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 46);
        sb.append("Expected size ");
        sb.append(i3);
        sb.append(" got ");
        sb.append(i2);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new ParseException(sb.toString(), parcel);
    }

    private static void z(Parcel parcel, int i, int i2) {
        int iV = v(parcel, i);
        if (iV == i2) {
            return;
        }
        String hexString = Integer.toHexString(iV);
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 46);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(iV);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new ParseException(sb.toString(), parcel);
    }
}
