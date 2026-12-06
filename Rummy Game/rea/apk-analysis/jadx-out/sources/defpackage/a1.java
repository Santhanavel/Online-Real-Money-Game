package defpackage;

import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;

/* JADX INFO: loaded from: classes2.dex */
public class a1 extends bz implements n {
    private static final String g = a1.class.getName();
    private Bundle f;

    class a implements n {
        final /* synthetic */ com.amazon.identity.auth.device.c.a a;

        a(com.amazon.identity.auth.device.c.a aVar) {
            this.a = aVar;
        }

        @Override // defpackage.n
        public void a(Bundle bundle) {
            q1.j(a1.g, "onCancel called in for APIListener");
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: c */
        public void b(AuthError authError) {
            com.amazon.identity.auth.device.c.a aVar = this.a;
            if (aVar != null) {
                aVar.b(authError);
            }
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: d */
        public void onSuccess(Bundle bundle) {
            com.amazon.identity.auth.device.c.a aVar = this.a;
            if (aVar != null) {
                aVar.onSuccess(bundle);
            }
        }
    }

    public a1() {
        this((n) null);
    }

    public a1(com.amazon.identity.auth.device.c.a aVar) {
        super(new a(aVar));
    }

    public a1(n nVar) {
        super(nVar);
    }

    @Override // defpackage.n
    public void a(Bundle bundle) {
        this.f = bundle;
        bundle.putSerializable(ch$b.FUTURE.f19a, bz.a.CANCEL);
        this.f1922b.countDown();
        this.a.a(this.f);
    }

    @Override // defpackage.bz
    protected Bundle g() {
        Bundle bundle = this.f;
        return bundle != null ? bundle : super.g();
    }
}
