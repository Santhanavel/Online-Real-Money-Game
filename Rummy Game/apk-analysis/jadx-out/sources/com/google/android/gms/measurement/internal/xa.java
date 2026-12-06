package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class xa extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<xa> CREATOR = new ya();
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4042b;
    public final long c;
    public final Long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4043e;
    public final String f;
    public final Double g;

    xa(int i, String str, long j, Long l, Float f, String str2, String str3, Double d) {
        this.a = i;
        this.f4042b = str;
        this.c = j;
        this.d = l;
        if (i == 1) {
            this.g = f != null ? Double.valueOf(f.doubleValue()) : null;
        } else {
            this.g = d;
        }
        this.f4043e = str2;
        this.f = str3;
    }

    public final Object G() {
        Long l = this.d;
        if (l != null) {
            return l;
        }
        Double d = this.g;
        if (d != null) {
            return d;
        }
        String str = this.f4043e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ya.a(this, parcel, i);
    }

    xa(za zaVar) {
        this(zaVar.c, zaVar.d, zaVar.f4055e, zaVar.f4054b);
    }

    xa(String str, long j, Object obj, String str2) {
        com.google.android.gms.common.internal.r.g(str);
        this.a = 2;
        this.f4042b = str;
        this.c = j;
        this.f = str2;
        if (obj == null) {
            this.d = null;
            this.g = null;
            this.f4043e = null;
            return;
        }
        if (obj instanceof Long) {
            this.d = (Long) obj;
            this.g = null;
            this.f4043e = null;
        } else if (obj instanceof String) {
            this.d = null;
            this.g = null;
            this.f4043e = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.d = null;
                this.g = (Double) obj;
                this.f4043e = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
