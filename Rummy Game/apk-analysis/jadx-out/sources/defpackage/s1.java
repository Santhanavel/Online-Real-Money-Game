package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.security.InvalidParameterException;

/* JADX INFO: loaded from: classes3.dex */
public final class s1 implements Parcelable {
    private final int[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f6999b = s1.class.getName();
    public static final s1 c = new s1("0.0.0");
    public static final Parcelable.Creator<s1> CREATOR = new a();

    static class a implements Parcelable.Creator<s1> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public s1 createFromParcel(Parcel parcel) {
            return new s1(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public s1[] newArray(int i) {
            return new s1[i];
        }
    }

    public s1(Parcel parcel) {
        int[] iArr = new int[parcel.readInt()];
        this.a = iArr;
        parcel.readIntArray(iArr);
        q1.i(f6999b, "MAPVersion Created from PARCEL: " + toString());
    }

    public s1(String str) {
        q1.i(f6999b, "MAPVersion from String : " + str);
        if (str == null) {
            throw new InvalidParameterException("version must not be null");
        }
        String[] strArrSplit = TextUtils.split(str, "\\.");
        this.a = new int[strArrSplit.length];
        int i = 0;
        for (String str2 : strArrSplit) {
            try {
                this.a[i] = Integer.parseInt(str2);
            } catch (NumberFormatException unused) {
                this.a[i] = 0;
            }
            i++;
        }
    }

    public int a(s1 s1Var) {
        try {
            int[] iArrB = s1Var.b();
            int iMin = Math.min(this.a.length, s1Var.b().length) - 1;
            int i = 0;
            while (i < iMin && this.a[i] == iArrB[i]) {
                i++;
            }
            Integer numValueOf = Integer.valueOf(this.a[i]);
            Integer numValueOf2 = Integer.valueOf(iArrB[i]);
            if (i == this.a.length && this.a.length == s1Var.b().length) {
                return 0;
            }
            return (iArrB.length == this.a.length || !numValueOf.equals(numValueOf2)) ? numValueOf.compareTo(numValueOf2) : Integer.valueOf(this.a.length).compareTo(Integer.valueOf(iArrB.length));
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw new ArrayIndexOutOfBoundsException("1=" + toString() + " vs 2=" + s1Var.toString() + " " + e2.getMessage());
        }
    }

    public int[] b() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return l1.a(this.a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        q1.i(f6999b, "MAPVersion writing " + this.a.length + " ints to parcel");
        parcel.writeInt(this.a.length);
        parcel.writeIntArray(this.a);
    }
}
