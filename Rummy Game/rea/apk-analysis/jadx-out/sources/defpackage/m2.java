package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.amazon.identity.auth.device.AuthError;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m2<T> implements ServiceConnection {
    private static final String c = m2.class.getName();
    protected IInterface a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected b2 f6542b;

    public abstract IInterface a(IBinder iBinder);

    public abstract Class<T> b();

    public void c(b2 b2Var) {
        if (b2Var == null) {
            throw new IllegalArgumentException("listener cannot be null!");
        }
        this.f6542b = b2Var;
    }

    protected boolean d(IBinder iBinder) {
        try {
            return iBinder.getInterfaceDescriptor().equals(b().getName());
        } catch (Exception e2) {
            q1.e(c, "" + e2.getMessage(), e2);
            return false;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        q1.i(c, "onServiceConnected called");
        if (!d(iBinder)) {
            this.f6542b.b(new AuthError("Returned service's interface doesn't match authorization service", AuthError.ERROR_TYPE.ERROR_UNKNOWN));
            return;
        }
        IInterface iInterfaceA = a(iBinder);
        this.a = iInterfaceA;
        this.f6542b.a(iInterfaceA);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        q1.i(c, "onServiceDisconnected called");
        this.a = null;
    }
}
