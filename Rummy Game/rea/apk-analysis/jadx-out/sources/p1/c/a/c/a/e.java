package p1.c.a.c.a;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.flags.ModuleDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    private boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f6946b = null;

    public final void a(Context context) {
        synchronized (this) {
            if (this.a) {
                return;
            }
            try {
                f fVarAsInterface = g.asInterface(DynamiteModule.e(context, DynamiteModule.c, ModuleDescriptor.MODULE_ID).d("com.google.android.gms.flags.impl.FlagProviderImpl"));
                this.f6946b = fVarAsInterface;
                fVarAsInterface.init(com.google.android.gms.dynamic.b.x(context));
                this.a = true;
            } catch (RemoteException | DynamiteModule.LoadingException e2) {
                Log.w("FlagValueProvider", "Failed to initialize flags module.", e2);
            }
        }
    }

    public final <T> T b(a<T> aVar) {
        synchronized (this) {
            if (this.a) {
                return aVar.h(this.f6946b);
            }
            return aVar.i();
        }
    }
}
