package defpackage;

import android.content.Context;
import android.os.RemoteException;
import com.amazon.identity.auth.device.AuthError;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j1<Result> {
    private static final String a = "j1";

    public final Result a(Context context, k kVar) throws AuthError {
        Result resultB = null;
        RemoteException e2 = null;
        int i = 0;
        while (i <= 3) {
            try {
                a2 a2VarE = kVar.e(context, i == 3);
                if (a2VarE != null) {
                    resultB = b(context, a2VarE);
                    k.f(context);
                    return resultB;
                }
                continue;
            } catch (RemoteException e3) {
                e2 = e3;
                q1.e(a, "RemoteException", e2);
                k.f(context);
            }
            i++;
        }
        if (resultB != null || e2 == null) {
            return resultB;
        }
        throw new AuthError("Service Failure", e2, AuthError.ERROR_TYPE.ERROR_THREAD);
    }

    protected abstract Result b(Context context, a2 a2Var) throws AuthError, RemoteException;
}
