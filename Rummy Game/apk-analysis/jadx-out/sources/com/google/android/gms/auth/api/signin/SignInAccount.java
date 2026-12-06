package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.r;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public class SignInAccount extends com.google.android.gms.common.internal.safeparcel.a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new h();

    @Deprecated
    String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GoogleSignInAccount f3428b;

    @Deprecated
    String c;

    SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f3428b = googleSignInAccount;
        r.h(str, "8.3 and 8.4 SDKs require non-null email");
        this.a = str;
        r.h(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.c = str2;
    }

    public final GoogleSignInAccount G() {
        return this.f3428b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 4, this.a, false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 7, this.f3428b, i, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 8, this.c, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
