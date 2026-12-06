package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.w;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: LottieAnimationView.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends AppCompatImageView {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f1998u = d.class.getSimpleName();
    private static final i<Throwable> v = new a();
    private final i<com.airbnb.lottie.e> c;
    private final i<Throwable> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i<Throwable> f1999e;
    private int f;
    private final g g;
    private boolean h;
    private String i;
    private int j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private RenderMode p;
    private Set<k> q;
    private int r;
    private n<com.airbnb.lottie.e> s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.airbnb.lottie.e f2000t;

    /* JADX INFO: compiled from: LottieAnimationView.java */
    class a implements i<Throwable> {
        a() {
        }

        @Override // com.airbnb.lottie.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            if (!com.airbnb.lottie.u.h.k(th)) {
                throw new IllegalStateException("Unable to parse composition", th);
            }
            com.airbnb.lottie.u.d.d("Unable to load composition.", th);
        }
    }

    /* JADX INFO: compiled from: LottieAnimationView.java */
    class b implements i<com.airbnb.lottie.e> {
        b() {
        }

        @Override // com.airbnb.lottie.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(com.airbnb.lottie.e eVar) {
            d.this.setComposition(eVar);
        }
    }

    /* JADX INFO: compiled from: LottieAnimationView.java */
    class c implements i<Throwable> {
        c() {
        }

        @Override // com.airbnb.lottie.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            if (d.this.f != 0) {
                d dVar = d.this;
                dVar.setImageResource(dVar.f);
            }
            (d.this.f1999e == null ? d.v : d.this.f1999e).onResult(th);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LottieAnimationView.java */
    static /* synthetic */ class C0105d {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RenderMode.values().length];
            a = iArr;
            try {
                iArr[RenderMode.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RenderMode.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RenderMode.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: LottieAnimationView.java */
    private static class e extends View.BaseSavedState {
        public static final Parcelable.Creator<e> CREATOR = new a();
        String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2001b;
        float c;
        boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f2002e;
        int f;
        int g;

        /* JADX INFO: compiled from: LottieAnimationView.java */
        class a implements Parcelable.Creator<e> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i) {
                return new e[i];
            }
        }

        /* synthetic */ e(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a);
            parcel.writeFloat(this.c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeString(this.f2002e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
        }

        e(Parcelable parcelable) {
            super(parcelable);
        }

        private e(Parcel parcel) {
            super(parcel);
            this.a = parcel.readString();
            this.c = parcel.readFloat();
            this.d = parcel.readInt() == 1;
            this.f2002e = parcel.readString();
            this.f = parcel.readInt();
            this.g = parcel.readInt();
        }
    }

    public d(Context context) {
        super(context);
        this.c = new b();
        this.d = new c();
        this.f = 0;
        this.g = new g();
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = true;
        this.p = RenderMode.AUTOMATIC;
        this.q = new HashSet();
        this.r = 0;
        m(null);
    }

    private void i() {
        n<com.airbnb.lottie.e> nVar = this.s;
        if (nVar != null) {
            nVar.k(this.c);
            this.s.j(this.d);
        }
    }

    private void j() {
        this.f2000t = null;
        this.g.g();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private void l() {
        com.airbnb.lottie.e eVar;
        int i = C0105d.a[this.p.ordinal()];
        int i2 = 2;
        if (i != 1) {
            if (i == 2 || i != 3) {
                i2 = 1;
            } else {
                com.airbnb.lottie.e eVar2 = this.f2000t;
                boolean z = false;
                if ((eVar2 == null || !eVar2.p() || Build.VERSION.SDK_INT >= 28) && (((eVar = this.f2000t) == null || eVar.l() <= 4) && Build.VERSION.SDK_INT >= 21)) {
                    z = true;
                }
                if (!z) {
                    i2 = 1;
                }
            }
        }
        if (i2 != getLayerType()) {
            setLayerType(i2, null);
        }
    }

    private void m(AttributeSet attributeSet) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView);
        if (!isInEditMode()) {
            this.o = typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_cacheComposition, true);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_rawRes);
            boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_fileName);
            boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_url);
            if (zHasValue && zHasValue2) {
                throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            }
            if (zHasValue) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_rawRes, 0);
                if (resourceId != 0) {
                    setAnimation(resourceId);
                }
            } else if (zHasValue2) {
                String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_fileName);
                if (string2 != null) {
                    setAnimation(string2);
                }
            } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_url)) != null) {
                setAnimationFromUrl(string);
            }
            setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_fallbackRes, 0));
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.m = true;
            this.n = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_loop, false)) {
            this.g.d0(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatMode)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatMode, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatCount)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatCount, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_speed)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_speed, 1.0f));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_imageAssetsFolder));
        setProgress(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_progress, 0.0f));
        k(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_colorFilter)) {
            g(new com.airbnb.lottie.model.d("**"), l.C, new com.airbnb.lottie.v.c(new p(typedArrayObtainStyledAttributes.getColor(R$styleable.LottieAnimationView_lottie_colorFilter, 0))));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_scale)) {
            this.g.g0(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_scale, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_renderMode)) {
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_renderMode, RenderMode.AUTOMATIC.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = RenderMode.AUTOMATIC.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        if (getScaleType() != null) {
            this.g.h0(getScaleType());
        }
        typedArrayObtainStyledAttributes.recycle();
        this.g.j0(Boolean.valueOf(com.airbnb.lottie.u.h.f(getContext()) != 0.0f));
        l();
        this.h = true;
    }

    private void setCompositionTask(n<com.airbnb.lottie.e> nVar) {
        j();
        i();
        nVar.f(this.c);
        nVar.e(this.d);
        this.s = nVar;
    }

    @Override // android.view.View
    public void buildDrawingCache(boolean z) {
        com.airbnb.lottie.c.a("buildDrawingCache");
        this.r++;
        super.buildDrawingCache(z);
        if (this.r == 1 && getWidth() > 0 && getHeight() > 0 && getLayerType() == 1 && getDrawingCache(z) == null) {
            setRenderMode(RenderMode.HARDWARE);
        }
        this.r--;
        com.airbnb.lottie.c.b("buildDrawingCache");
    }

    public void f(Animator.AnimatorListener animatorListener) {
        this.g.c(animatorListener);
    }

    public <T> void g(com.airbnb.lottie.model.d dVar, T t2, com.airbnb.lottie.v.c<T> cVar) {
        this.g.d(dVar, t2, cVar);
    }

    public com.airbnb.lottie.e getComposition() {
        return this.f2000t;
    }

    public long getDuration() {
        com.airbnb.lottie.e eVar = this.f2000t;
        if (eVar != null) {
            return (long) eVar.d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.g.q();
    }

    public String getImageAssetsFolder() {
        return this.g.t();
    }

    public float getMaxFrame() {
        return this.g.u();
    }

    public float getMinFrame() {
        return this.g.w();
    }

    public o getPerformanceTracker() {
        return this.g.x();
    }

    public float getProgress() {
        return this.g.y();
    }

    public int getRepeatCount() {
        return this.g.z();
    }

    public int getRepeatMode() {
        return this.g.A();
    }

    public float getScale() {
        return this.g.B();
    }

    public float getSpeed() {
        return this.g.C();
    }

    public void h() {
        this.m = false;
        this.l = false;
        this.k = false;
        this.g.f();
        l();
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        g gVar = this.g;
        if (drawable2 == gVar) {
            super.invalidateDrawable(gVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public void k(boolean z) {
        this.g.k(z);
    }

    public boolean n() {
        return this.g.F();
    }

    public void o() {
        this.n = false;
        this.m = false;
        this.l = false;
        this.k = false;
        this.g.H();
        l();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.n || this.m) {
            p();
            this.n = false;
            this.m = false;
        }
        if (Build.VERSION.SDK_INT < 23) {
            onVisibilityChanged(this, getVisibility());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        if (n()) {
            h();
            this.m = true;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.getSuperState());
        String str = eVar.a;
        this.i = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.i);
        }
        int i = eVar.f2001b;
        this.j = i;
        if (i != 0) {
            setAnimation(i);
        }
        setProgress(eVar.c);
        if (eVar.d) {
            p();
        }
        this.g.R(eVar.f2002e);
        setRepeatMode(eVar.f);
        setRepeatCount(eVar.g);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        e eVar = new e(super.onSaveInstanceState());
        eVar.a = this.i;
        eVar.f2001b = this.j;
        eVar.c = this.g.y();
        eVar.d = this.g.F() || (!w.T(this) && this.m);
        eVar.f2002e = this.g.t();
        eVar.f = this.g.A();
        eVar.g = this.g.z();
        return eVar;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        if (this.h) {
            if (!isShown()) {
                if (n()) {
                    o();
                    this.l = true;
                    return;
                }
                return;
            }
            if (this.l) {
                q();
            } else if (this.k) {
                p();
            }
            this.l = false;
            this.k = false;
        }
    }

    public void p() {
        if (!isShown()) {
            this.k = true;
        } else {
            this.g.I();
            l();
        }
    }

    public void q() {
        if (isShown()) {
            this.g.K();
            l();
        } else {
            this.k = false;
            this.l = true;
        }
    }

    public void r() {
        this.g.L();
    }

    public void s(InputStream inputStream, String str) {
        setCompositionTask(f.g(inputStream, str));
    }

    public void setAnimation(int i) {
        this.j = i;
        this.i = null;
        setCompositionTask(this.o ? f.l(getContext(), i) : f.m(getContext(), i, null));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        t(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.o ? f.p(getContext(), str) : f.q(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.g.M(z);
    }

    public void setCacheComposition(boolean z) {
        this.o = z;
    }

    public void setComposition(com.airbnb.lottie.e eVar) {
        if (com.airbnb.lottie.c.a) {
            Log.v(f1998u, "Set Composition \n" + eVar);
        }
        this.g.setCallback(this);
        this.f2000t = eVar;
        boolean zN = this.g.N(eVar);
        l();
        if (getDrawable() != this.g || zN) {
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<k> it = this.q.iterator();
            while (it.hasNext()) {
                it.next().a(eVar);
            }
        }
    }

    public void setFailureListener(i<Throwable> iVar) {
        this.f1999e = iVar;
    }

    public void setFallbackResource(int i) {
        this.f = i;
    }

    public void setFontAssetDelegate(com.airbnb.lottie.a aVar) {
        this.g.O(aVar);
    }

    public void setFrame(int i) {
        this.g.P(i);
    }

    public void setImageAssetDelegate(com.airbnb.lottie.b bVar) {
        this.g.Q(bVar);
    }

    public void setImageAssetsFolder(String str) {
        this.g.R(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        i();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        i();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        i();
        super.setImageResource(i);
    }

    public void setMaxFrame(int i) {
        this.g.S(i);
    }

    public void setMaxProgress(float f) {
        this.g.U(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.g.W(str);
    }

    public void setMinFrame(int i) {
        this.g.Y(i);
    }

    public void setMinProgress(float f) {
        this.g.a0(f);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.g.b0(z);
    }

    public void setProgress(float f) {
        this.g.c0(f);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.p = renderMode;
        l();
    }

    public void setRepeatCount(int i) {
        this.g.d0(i);
    }

    public void setRepeatMode(int i) {
        this.g.e0(i);
    }

    public void setSafeMode(boolean z) {
        this.g.f0(z);
    }

    public void setScale(float f) {
        this.g.g0(f);
        if (getDrawable() == this.g) {
            setImageDrawable(null);
            setImageDrawable(this.g);
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        super.setScaleType(scaleType);
        g gVar = this.g;
        if (gVar != null) {
            gVar.h0(scaleType);
        }
    }

    public void setSpeed(float f) {
        this.g.i0(f);
    }

    public void setTextDelegate(q qVar) {
        this.g.k0(qVar);
    }

    public void t(String str, String str2) {
        s(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void u(int i, int i2) {
        this.g.V(i, i2);
    }

    public void v(float f, float f3) {
        this.g.X(f, f3);
    }

    public void setMaxFrame(String str) {
        this.g.T(str);
    }

    public void setMinFrame(String str) {
        this.g.Z(str);
    }

    public void setAnimation(String str) {
        this.i = str;
        this.j = 0;
        setCompositionTask(this.o ? f.d(getContext(), str) : f.e(getContext(), str, null));
    }
}
