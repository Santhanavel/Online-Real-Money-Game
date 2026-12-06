package p1.c.a.c.c;

import android.app.Activity;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
public class e extends com.google.android.gms.common.api.c<com.google.android.gms.common.api.a.d.c> {
    e(Activity activity) {
        super(activity, (com.google.android.gms.common.api.a<com.google.android.gms.common.api.a.d>) c.c, (com.google.android.gms.common.api.a.d) null, (com.google.android.gms.common.api.internal.r) new com.google.android.gms.common.api.internal.a());
    }

    public Task<d.a> u(byte[] bArr, String str) {
        return com.google.android.gms.common.internal.q.a(p1.c.a.c.b.j.j.a(b(), bArr, str), new d.a());
    }

    public Task<Void> v() {
        return f(new q(this));
    }

    public Task<Void> w() {
        return f(new s(this));
    }
}
