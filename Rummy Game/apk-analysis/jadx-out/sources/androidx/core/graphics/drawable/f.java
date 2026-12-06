package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: compiled from: WrappedDrawableState.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends Drawable.ConstantState {
    int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Drawable.ConstantState f1247b;
    ColorStateList c;
    PorterDuff.Mode d;

    f(f fVar) {
        this.c = null;
        this.d = d.g;
        if (fVar != null) {
            this.a = fVar.a;
            this.f1247b = fVar.f1247b;
            this.c = fVar.c;
            this.d = fVar.d;
        }
    }

    boolean a() {
        return this.f1247b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i = this.a;
        Drawable.ConstantState constantState = this.f1247b;
        return i | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return Build.VERSION.SDK_INT >= 21 ? new e(this, resources) : new d(this, resources);
    }
}
