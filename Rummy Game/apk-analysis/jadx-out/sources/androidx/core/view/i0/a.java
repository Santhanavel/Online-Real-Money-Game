package androidx.core.view.i0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: AccessibilityClickableSpanCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f1278b;
    private final int c;

    public a(int i, c cVar, int i2) {
        this.a = i;
        this.f1278b = cVar;
        this.c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.a);
        this.f1278b.Q(this.c, bundle);
    }
}
