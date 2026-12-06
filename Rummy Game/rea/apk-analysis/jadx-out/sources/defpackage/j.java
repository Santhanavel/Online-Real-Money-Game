package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public class j extends m2<a2> {
    private static final String d = j.class.getName();

    public j() {
        q1.i(d, "ThirdPartyAuthorizationServiceInterface created");
    }

    @Override // defpackage.m2
    public IInterface a(IBinder iBinder) {
        return a2.a.k(iBinder);
    }

    @Override // defpackage.m2
    public Class<a2> b() {
        return a2.class;
    }
}
