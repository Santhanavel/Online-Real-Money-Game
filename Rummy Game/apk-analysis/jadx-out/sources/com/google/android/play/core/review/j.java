package com.google.android.play.core.review;

import android.content.Context;
import android.content.Intent;
import com.google.android.play.core.internal.q;
import com.google.android.play.core.tasks.p;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    private static final com.google.android.play.core.internal.g c = new com.google.android.play.core.internal.g("ReviewService");
    final q<com.google.android.play.core.internal.c> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4404b;

    public j(Context context) {
        this.f4404b = context.getPackageName();
        this.a = new q<>(context, c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), f.a);
    }

    public final com.google.android.play.core.tasks.d<ReviewInfo> a() {
        c.d("requestInAppReview (%s)", this.f4404b);
        p pVar = new p();
        this.a.a(new g(this, pVar, pVar));
        return pVar.c();
    }
}
