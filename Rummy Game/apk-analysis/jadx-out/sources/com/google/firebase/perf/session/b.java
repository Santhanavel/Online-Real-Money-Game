package com.google.firebase.perf.session;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.perf.config.d;
import com.google.firebase.perf.util.f;
import com.google.firebase.perf.v1.SessionVerbosity;
import com.google.firebase.perf.v1.i;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: PerfSession.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f4860b;
    private boolean c;

    /* JADX INFO: compiled from: PerfSession.java */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i) {
            return new b[i];
        }
    }

    /* synthetic */ b(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static i[] b(List<b> list) {
        if (list.isEmpty()) {
            return null;
        }
        i[] iVarArr = new i[list.size()];
        i iVarA = list.get(0).a();
        boolean z = false;
        for (int i = 1; i < list.size(); i++) {
            i iVarA2 = list.get(i).a();
            if (z || !list.get(i).g()) {
                iVarArr[i] = iVarA2;
            } else {
                iVarArr[0] = iVarA2;
                iVarArr[i] = iVarA;
                z = true;
            }
        }
        if (!z) {
            iVarArr[0] = iVarA;
        }
        return iVarArr;
    }

    public static b c() {
        b bVar = new b(UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, ""), new com.google.firebase.perf.util.a());
        bVar.i(j());
        return bVar;
    }

    public static boolean j() {
        d dVarG = d.g();
        return dVarG.J() && Math.random() < ((double) dVarG.C());
    }

    public i a() {
        i.c cVarW = i.W();
        cVarW.E(this.a);
        if (this.c) {
            cVarW.D(SessionVerbosity.GAUGES_AND_SYSTEM_EVENTS);
        }
        return cVarW.F();
    }

    public f d() {
        return this.f4860b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean e() {
        return TimeUnit.MICROSECONDS.toMinutes(this.f4860b.b()) > d.g().z();
    }

    public boolean f() {
        return this.c;
    }

    public boolean g() {
        return this.c;
    }

    public String h() {
        return this.a;
    }

    public void i(boolean z) {
        this.c = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f4860b, 0);
    }

    public b(String str, com.google.firebase.perf.util.a aVar) {
        this.c = false;
        this.a = str;
        this.f4860b = aVar.a();
    }

    private b(Parcel parcel) {
        this.c = false;
        this.a = parcel.readString();
        this.c = parcel.readByte() != 0;
        this.f4860b = (f) parcel.readParcelable(f.class.getClassLoader());
    }
}
