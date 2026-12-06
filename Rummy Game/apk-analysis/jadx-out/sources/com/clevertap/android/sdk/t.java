package com.clevertap.android.sdk;

import android.content.Context;
import com.clevertap.android.sdk.inapp.InAppController;
import com.clevertap.android.sdk.product_config.CTProductConfigController;

/* JADX INFO: compiled from: CoreState.java */
/* JADX INFO: loaded from: classes.dex */
public class t extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f2638b;
    private n c;
    private s d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u f2639e;
    private b0 f;
    private a g;
    private AnalyticsManager h;
    private com.clevertap.android.sdk.events.a i;
    private j j;
    private d k;
    private r l;
    private InAppController m;
    private com.clevertap.android.sdk.m0.f n;
    private f0 o;
    private com.clevertap.android.sdk.pushnotification.k p;

    t(Context context) {
        super(context);
    }

    private void q() {
        if (f().o()) {
            f().m().f(f().d(), "Product Config is not enabled for this instance");
            return;
        }
        if (g().f() == null) {
            f().m().s(this.c.d() + ":async_deviceID", "Initializing Product Config with device Id = " + j().z());
            g().n(com.clevertap.android.sdk.product_config.b.a(this.a, j(), f(), this.h, this.d, this.k));
        }
    }

    public void A(u uVar) {
        this.f2639e = uVar;
    }

    public void B(com.clevertap.android.sdk.events.c cVar) {
    }

    public void C(InAppController inAppController) {
        this.m = inAppController;
    }

    public void D(b0 b0Var) {
        this.f = b0Var;
    }

    void E(e eVar) {
        this.f2638b = eVar;
    }

    public void F(com.clevertap.android.sdk.m0.f fVar) {
        this.n = fVar;
    }

    public void G(com.clevertap.android.sdk.task.e eVar) {
    }

    void H(com.clevertap.android.sdk.n0.a aVar) {
    }

    public void I(com.clevertap.android.sdk.pushnotification.k kVar) {
        this.p = kVar;
    }

    public void J(f0 f0Var) {
        this.o = f0Var;
    }

    public void K(com.clevertap.android.sdk.validation.d dVar) {
    }

    public a a() {
        return this.g;
    }

    public AnalyticsManager b() {
        return this.h;
    }

    public com.clevertap.android.sdk.events.a c() {
        return this.i;
    }

    public j d() {
        return this.j;
    }

    public d e() {
        return this.k;
    }

    public n f() {
        return this.c;
    }

    public r g() {
        return this.l;
    }

    public s h() {
        return this.d;
    }

    public CTProductConfigController i() {
        q();
        return g().f();
    }

    public u j() {
        return this.f2639e;
    }

    public InAppController k() {
        return this.m;
    }

    public b0 l() {
        return this.f;
    }

    e m() {
        return this.f2638b;
    }

    public com.clevertap.android.sdk.m0.f n() {
        return this.n;
    }

    public com.clevertap.android.sdk.pushnotification.k o() {
        return this.p;
    }

    public f0 p() {
        return this.o;
    }

    public void r(a aVar) {
        this.g = aVar;
    }

    public void s(AnalyticsManager analyticsManager) {
        this.h = analyticsManager;
    }

    void t(com.clevertap.android.sdk.events.a aVar) {
        this.i = aVar;
    }

    public void u(j jVar) {
        this.j = jVar;
    }

    void v(d dVar) {
        this.k = dVar;
    }

    public void w(n nVar) {
        this.c = nVar;
    }

    public void x(r rVar) {
        this.l = rVar;
    }

    void y(s sVar) {
        this.d = sVar;
    }

    void z(com.clevertap.android.sdk.db.a aVar) {
    }
}
