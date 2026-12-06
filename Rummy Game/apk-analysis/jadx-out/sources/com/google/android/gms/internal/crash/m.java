package com.google.android.gms.internal.crash;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static m f3650b;
    private Context a;

    private m() {
    }

    public static synchronized m b() {
        if (f3650b == null) {
            f3650b = new m();
        }
        return f3650b;
    }

    public final void a(Context context) {
        this.a = context;
    }

    public final k c() throws zzp {
        try {
            DynamiteModule dynamiteModuleE = DynamiteModule.e(this.a, DynamiteModule.f3628b, "com.google.android.gms.crash");
            r.k(dynamiteModuleE);
            IBinder iBinderD = dynamiteModuleE.d("com.google.firebase.crash.internal.api.FirebaseCrashApiImpl");
            if (iBinderD == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderD.queryLocalInterface("com.google.firebase.crash.internal.IFirebaseCrashApi");
            return iInterfaceQueryLocalInterface instanceof k ? (k) iInterfaceQueryLocalInterface : new l(iBinderD);
        } catch (DynamiteModule.LoadingException e2) {
            com.google.android.gms.common.util.h.a(this.a, e2);
            throw new zzp(e2);
        }
    }
}
