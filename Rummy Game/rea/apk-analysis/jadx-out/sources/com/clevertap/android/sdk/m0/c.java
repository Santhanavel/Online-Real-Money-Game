package com.clevertap.android.sdk.m0;

import android.content.Context;
import com.clevertap.android.sdk.n;
import com.clevertap.android.sdk.u;

/* JADX INFO: compiled from: IdentityRepoFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static b a(Context context, n nVar, u uVar, com.clevertap.android.sdk.validation.d dVar) {
        b eVar = new g(context, nVar, uVar).h() ? new e(nVar) : new a(context, nVar, uVar, dVar);
        nVar.y("ON_USER_LOGIN", "Repo provider: " + eVar.getClass().getSimpleName());
        return eVar;
    }
}
