package com.google.android.gms.auth.api.credentials;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class Credential extends com.google.android.gms.common.internal.safeparcel.a implements ReflectedParcelable {
    public static final Parcelable.Creator<Credential> CREATOR = new b();
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3413b;
    private final Uri c;
    private final List d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f3414e;
    private final String f;
    private final String g;
    private final String h;

    Credential(String str, String str2, Uri uri, List list, String str3, String str4, String str5, String str6) {
        Boolean boolValueOf;
        r.l(str, "credential identifier cannot be null");
        String strTrim = str.trim();
        r.h(strTrim, "credential identifier cannot be empty");
        if (str3 != null && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Password must not be empty if set");
        }
        if (str4 != null) {
            if (TextUtils.isEmpty(str4)) {
                boolValueOf = Boolean.FALSE;
            } else {
                Uri uri2 = Uri.parse(str4);
                if (!uri2.isAbsolute() || !uri2.isHierarchical() || TextUtils.isEmpty(uri2.getScheme()) || TextUtils.isEmpty(uri2.getAuthority())) {
                    boolValueOf = Boolean.FALSE;
                } else {
                    boolean z = true;
                    if (!"http".equalsIgnoreCase(uri2.getScheme()) && !"https".equalsIgnoreCase(uri2.getScheme())) {
                        z = false;
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
            }
            if (!boolValueOf.booleanValue()) {
                throw new IllegalArgumentException("Account type must be a valid Http/Https URI");
            }
        }
        if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Password and AccountType are mutually exclusive");
        }
        if (str2 != null && TextUtils.isEmpty(str2.trim())) {
            str2 = null;
        }
        this.f3413b = str2;
        this.c = uri;
        this.d = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.a = strTrim;
        this.f3414e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
    }

    public String G() {
        return this.f;
    }

    public String H() {
        return this.h;
    }

    public String L() {
        return this.g;
    }

    public String T() {
        return this.a;
    }

    public List<IdToken> a0() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Credential)) {
            return false;
        }
        Credential credential = (Credential) obj;
        return TextUtils.equals(this.a, credential.a) && TextUtils.equals(this.f3413b, credential.f3413b) && p.b(this.c, credential.c) && TextUtils.equals(this.f3414e, credential.f3414e) && TextUtils.equals(this.f, credential.f);
    }

    public int hashCode() {
        return p.c(this.a, this.f3413b, this.c, this.f3414e, this.f);
    }

    public String i0() {
        return this.f3413b;
    }

    public String j0() {
        return this.f3414e;
    }

    public Uri m0() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 1, T(), false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 2, i0(), false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 3, m0(), i, false);
        com.google.android.gms.common.internal.safeparcel.b.t(parcel, 4, a0(), false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 5, j0(), false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 6, G(), false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 9, L(), false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 10, H(), false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
