package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class k<T> extends com.google.android.play.core.internal.r1 {
    final com.google.android.play.core.tasks.p<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ p f4323b;

    k(p pVar, com.google.android.play.core.tasks.p<T> pVar2) {
        this.f4323b = pVar;
        this.a = pVar2;
    }

    k(p pVar, com.google.android.play.core.tasks.p pVar2, byte[] bArr) {
        this(pVar, pVar2);
    }

    k(p pVar, com.google.android.play.core.tasks.p pVar2, char[] cArr) {
        this(pVar, pVar2);
    }

    k(p pVar, com.google.android.play.core.tasks.p pVar2, int[] iArr) {
        this(pVar, pVar2);
    }

    @Override // com.google.android.play.core.internal.s1
    public void B1(List<Bundle> list) {
        this.f4323b.c.b();
        p.f.d("onGetSessionStates", new Object[0]);
    }

    @Override // com.google.android.play.core.internal.s1
    public final void F0(int i) {
        this.f4323b.c.b();
        p.f.d("onGetSession(%d)", Integer.valueOf(i));
    }

    @Override // com.google.android.play.core.internal.s1
    public void I1(Bundle bundle, Bundle bundle2) {
        this.f4323b.c.b();
        p.f.d("onRequestDownloadInfo()", new Object[0]);
    }

    @Override // com.google.android.play.core.internal.s1
    public void K0(Bundle bundle) {
        this.f4323b.c.b();
        p.f.d("onNotifySessionFailed(%d)", Integer.valueOf(bundle.getInt("session_id")));
    }

    @Override // com.google.android.play.core.internal.s1
    public void N0(int i, Bundle bundle) {
        this.f4323b.c.b();
        p.f.d("onStartDownload(%d)", Integer.valueOf(i));
    }

    @Override // com.google.android.play.core.internal.s1
    public void P1() {
        this.f4323b.c.b();
        p.f.d("onCancelDownloads()", new Object[0]);
    }

    @Override // com.google.android.play.core.internal.s1
    public void U0() {
        this.f4323b.c.b();
        p.f.d("onRemoveModule()", new Object[0]);
    }

    @Override // com.google.android.play.core.internal.s1
    public void a0(Bundle bundle) {
        this.f4323b.c.b();
        p.f.d("onNotifyChunkTransferred(%s, %s, %d, session=%d)", bundle.getString("module_name"), bundle.getString("slice_id"), Integer.valueOf(bundle.getInt("chunk_number")), Integer.valueOf(bundle.getInt("session_id")));
    }

    @Override // com.google.android.play.core.internal.s1
    public final void b0(int i) {
        this.f4323b.c.b();
        p.f.d("onCancelDownload(%d)", Integer.valueOf(i));
    }

    @Override // com.google.android.play.core.internal.s1
    public void d1(Bundle bundle) {
        this.f4323b.c.b();
        p.f.d("onNotifyModuleCompleted(%s, sessionId=%d)", bundle.getString("module_name"), Integer.valueOf(bundle.getInt("session_id")));
    }

    @Override // com.google.android.play.core.internal.s1
    public void j1(Bundle bundle, Bundle bundle2) {
        this.f4323b.d.b();
        p.f.d("onKeepAlive(%b)", Boolean.valueOf(bundle.getBoolean("keep_alive")));
    }

    @Override // com.google.android.play.core.internal.s1
    public void x1(Bundle bundle) {
        this.f4323b.c.b();
        int i = bundle.getInt("error_code");
        p.f.b("onError(%d)", Integer.valueOf(i));
        this.a.d(new AssetPackException(i));
    }

    @Override // com.google.android.play.core.internal.s1
    public void y1(Bundle bundle, Bundle bundle2) throws RemoteException {
        this.f4323b.c.b();
        p.f.d("onGetChunkFileDescriptor", new Object[0]);
    }
}
