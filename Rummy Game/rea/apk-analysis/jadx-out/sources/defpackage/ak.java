package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class ak extends o implements Parcelable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f829b;
    private String c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f830e;
    private long f;
    private static final String g = ak.class.getName();
    public static final String[] h = {"rowid", "Scope", "AppId", "DirectedId", "AtzAccessTokenId", "AtzRefreshTokenId"};
    public static final Parcelable.Creator<ak> CREATOR = new c();

    public enum a {
        ROW_ID(0),
        SCOPE(1),
        APP_FAMILY_ID(2),
        DIRECTED_ID(3),
        AUTHORIZATION_ACCESS_TOKEN_ID(4),
        AUTHORIZATION_REFRESH_TOKEN_ID(5);


        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final int f9a;

        a(int i) {
            this.f9a = i;
        }
    }

    public enum b {
        UNKNOWN(-2),
        REJECTED(-1),
        GRANTED_LOCALLY(0);


        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final long f11a;

        b(long j) {
            this.f11a = j;
        }
    }

    static class c implements Parcelable.Creator<ak> {
        c() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ak createFromParcel(Parcel parcel) {
            return new ak(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ak[] newArray(int i) {
            return new ak[i];
        }
    }

    public ak() {
        long j = b.REJECTED.f11a;
        this.f830e = j;
        this.f = j;
    }

    private ak(long j, String str, String str2, String str3, long j2, long j3) {
        this(str, str2, str3, j2, j3);
        e(j);
    }

    public ak(Parcel parcel) {
        long j = b.REJECTED.f11a;
        this.f830e = j;
        this.f = j;
        e(parcel.readLong());
        this.f829b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.f830e = parcel.readLong();
        this.f = parcel.readLong();
    }

    public ak(String str, String str2, String str3) {
        long j = b.REJECTED.f11a;
        this.f830e = j;
        this.f = j;
        this.f829b = str;
        this.c = str2;
        this.d = str3;
    }

    public ak(String str, String str2, String str3, long j, long j2) {
        this(str, str2, str3);
        this.f830e = j;
        this.f = j2;
    }

    @Override // defpackage.o
    public ContentValues d() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(h[a.SCOPE.f9a], this.f829b);
        contentValues.put(h[a.APP_FAMILY_ID.f9a], this.c);
        contentValues.put(h[a.DIRECTED_ID.f9a], this.d);
        contentValues.put(h[a.AUTHORIZATION_ACCESS_TOKEN_ID.f9a], Long.valueOf(this.f830e));
        contentValues.put(h[a.AUTHORIZATION_REFRESH_TOKEN_ID.f9a], Long.valueOf(this.f));
        return contentValues;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ak) {
            try {
                ak akVar = (ak) obj;
                return this.f829b.equals(akVar.l()) && this.c.equals(akVar.o()) && this.d.equals(akVar.s()) && this.f830e == akVar.n() && this.f == akVar.r();
            } catch (NullPointerException e2) {
                q1.h(g, "" + e2.toString());
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public ak clone() {
        return new ak(a(), this.f829b, this.c, this.d, this.f830e, this.f);
    }

    @Override // defpackage.o
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public x c(Context context) {
        return x.t(context);
    }

    public String l() {
        return this.f829b;
    }

    public void m(String str) {
        this.f829b = str;
    }

    public long n() {
        return this.f830e;
    }

    public String o() {
        return this.c;
    }

    public void p(long j) {
        this.f830e = j;
    }

    public void q(String str) {
        this.c = str;
    }

    public long r() {
        return this.f;
    }

    public String s() {
        return this.d;
    }

    public void t(long j) {
        this.f = j;
    }

    public String toString() {
        return "{ rowid=" + a() + ", scope=" + this.f829b + ", appFamilyId=" + this.c + ", directedId=<obscured>, atzAccessTokenId=" + this.f830e + ", atzRefreshTokenId=" + this.f + " }";
    }

    public void u(String str) {
        this.d = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(a());
        parcel.writeString(this.f829b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeLong(this.f830e);
        parcel.writeLong(this.f);
    }
}
