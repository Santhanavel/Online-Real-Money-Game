package p1.c.a.c.b.j;

import android.os.RemoteException;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
final class k extends j.b {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final /* synthetic */ byte[] f6972u;
    private final /* synthetic */ String v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    k(com.google.android.gms.common.api.d dVar, byte[] bArr, String str) {
        super(dVar);
        this.f6972u = bArr;
        this.v = str;
    }

    @Override // com.google.android.gms.common.api.internal.d
    protected final /* synthetic */ void q(com.google.android.gms.common.api.a.b bVar) throws RemoteException {
        m mVar = (m) bVar;
        f fVar = this.f6971t;
        byte[] bArr = this.f6972u;
        String strQ0 = this.v;
        if (TextUtils.isEmpty(strQ0)) {
            strQ0 = mVar.q0("com.google.android.safetynet.ATTEST_API_KEY");
        }
        ((h) mVar.H()).X(fVar, bArr, strQ0);
    }
}
