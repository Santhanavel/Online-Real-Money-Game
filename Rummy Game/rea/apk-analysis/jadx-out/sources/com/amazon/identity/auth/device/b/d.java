package com.amazon.identity.auth.device.b;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new a();
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bundle f2170b;
    private Bundle c;

    static class a implements Parcelable.Creator<d> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i) {
            return new d[i];
        }
    }

    private d(Parcel parcel) {
        this.a = parcel.readString();
        this.f2170b = parcel.readBundle();
        this.c = parcel.readBundle();
    }

    /* synthetic */ d(Parcel parcel, a aVar) {
        this(parcel);
    }

    public d(String str, Bundle bundle) {
        this.a = str;
        this.f2170b = bundle;
    }

    public Bundle a() {
        return this.c;
    }

    public Bundle b() {
        return this.f2170b;
    }

    public String c() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        Bundle bundle = this.c;
        if (bundle == null) {
            if (dVar.c != null) {
                return false;
            }
        } else if (!bundle.equals(dVar.c)) {
            return false;
        }
        Bundle bundle2 = this.f2170b;
        if (bundle2 == null) {
            if (dVar.f2170b != null) {
                return false;
            }
        } else if (!bundle2.equals(dVar.f2170b)) {
            return false;
        }
        String str = this.a;
        String str2 = dVar.a;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Bundle bundle = this.c;
        int iHashCode = ((bundle == null ? 0 : bundle.hashCode()) + 31) * 31;
        Bundle bundle2 = this.f2170b;
        int iHashCode2 = (iHashCode + (bundle2 == null ? 0 : bundle2.hashCode())) * 31;
        String str = this.a;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" id=");
        sb.append(this.a);
        sb.append(" hasFragment=");
        sb.append(this.c != null);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeBundle(this.f2170b);
        parcel.writeBundle(this.c);
    }
}
