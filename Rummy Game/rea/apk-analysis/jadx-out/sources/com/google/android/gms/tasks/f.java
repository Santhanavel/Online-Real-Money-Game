package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class f<TResult> {
    private final g0<TResult> a = new g0<>();

    public Task<TResult> a() {
        return this.a;
    }

    public void b(Exception exc) {
        this.a.u(exc);
    }

    public void c(TResult tresult) {
        this.a.v(tresult);
    }

    public boolean d(Exception exc) {
        return this.a.x(exc);
    }

    public boolean e(TResult tresult) {
        return this.a.y(tresult);
    }
}
