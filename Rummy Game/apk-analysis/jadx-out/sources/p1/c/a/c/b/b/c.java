package p1.c.a.c.b.b;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.api.internal.t;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-api-phone@@17.5.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends com.google.android.gms.auth.api.d.b {
    public c(Activity activity) {
        super(activity);
    }

    @Override // com.google.android.gms.auth.api.d.b
    public final Task<Void> u() {
        t.a aVarA = t.a();
        aVarA.b(new p() { // from class: p1.c.a.c.b.b.k
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void a(Object obj, Object obj2) throws RemoteException {
                ((g) ((j) obj).H()).m(new m(this.a, (com.google.android.gms.tasks.f) obj2));
            }
        });
        aVarA.d(d.c);
        aVarA.e(1567);
        return k(aVarA.a());
    }

    @Override // com.google.android.gms.auth.api.d.b
    public final Task<Void> v(final String str) {
        t.a aVarA = t.a();
        aVarA.b(new p() { // from class: p1.c.a.c.b.b.l
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void a(Object obj, Object obj2) throws RemoteException {
                c cVar = this.a;
                ((g) ((j) obj).H()).x(str, new b(cVar, (com.google.android.gms.tasks.f) obj2));
            }
        });
        aVarA.d(d.d);
        aVarA.e(1568);
        return k(aVarA.a());
    }

    public c(Context context) {
        super(context);
    }
}
