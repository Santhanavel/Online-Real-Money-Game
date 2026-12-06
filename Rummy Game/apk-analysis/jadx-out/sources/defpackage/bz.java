package defpackage;

import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public class bz implements com.amazon.identity.auth.device.c.a, Future<Bundle> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f1921e = bz.class.getName();
    protected final n a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final CountDownLatch f1922b;
    protected Bundle c;
    protected AuthError d;

    public enum a {
        SUCCESS,
        ERROR,
        CANCEL
    }

    public bz() {
        this(null);
    }

    public bz(n nVar) {
        this.a = nVar == null ? new b1() : nVar;
        this.f1922b = new CountDownLatch(1);
    }

    private void i() {
        if (e1.b()) {
            q1.h(f1921e, "Cannot call get on the main thread, unless you want ANRs");
            throw new IllegalStateException("Cannot call get on the main thread, unless you want ANRs");
        }
    }

    @Override // com.amazon.identity.auth.device.a.a
    /* JADX INFO: renamed from: c */
    public void b(AuthError authError) {
        this.d = authError;
        this.f1922b.countDown();
        this.a.b(authError);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return false;
    }

    @Override // com.amazon.identity.auth.device.a.a
    /* JADX INFO: renamed from: d */
    public void onSuccess(Bundle bundle) {
        this.c = bundle;
        if (bundle == null) {
            q1.j(f1921e, "Null Response");
            this.c = new Bundle();
        }
        this.c.putSerializable(ch$b.FUTURE.f19a, a.SUCCESS);
        this.f1922b.countDown();
        this.a.onSuccess(bundle);
    }

    protected Bundle g() {
        AuthError authError = this.d;
        if (authError == null) {
            return this.c;
        }
        Bundle bundleK = AuthError.k(authError);
        bundleK.putSerializable(ch$b.FUTURE.f19a, a.ERROR);
        return bundleK;
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Bundle get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        i();
        q1.i(f1921e, "Running get on Future with timeout=" + j + "unit=" + timeUnit.name());
        this.f1922b.await(j, timeUnit);
        return g();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f1922b.getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Bundle get() throws ExecutionException, InterruptedException {
        i();
        q1.i(f1921e, "Running get on Future");
        this.f1922b.await();
        return g();
    }
}
