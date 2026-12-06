package defpackage;

import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;

/* JADX INFO: loaded from: classes2.dex */
public class b1 implements n {
    private static final String a = "b1";

    @Override // defpackage.n
    public void a(Bundle bundle) {
        q1.i(a, "onCancel");
    }

    @Override // com.amazon.identity.auth.device.a.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void b(AuthError authError) {
        q1.i(a, "onError");
    }

    @Override // com.amazon.identity.auth.device.a.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onSuccess(Bundle bundle) {
        q1.i(a, "onSuccess");
    }
}
