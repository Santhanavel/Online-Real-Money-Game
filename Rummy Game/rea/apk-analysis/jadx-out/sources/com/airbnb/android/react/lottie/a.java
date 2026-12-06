package com.airbnb.android.react.lottie;

import android.graphics.Color;
import android.widget.ImageView;
import com.airbnb.lottie.RenderMode;
import com.airbnb.lottie.d;
import com.airbnb.lottie.l;
import com.airbnb.lottie.p;
import com.airbnb.lottie.v.c;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.lang.ref.WeakReference;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: LottieAnimationViewPropertyManager.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private final WeakReference<d> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1994b;
    private Float c;
    private Boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Float f1995e;
    private boolean f;
    private String g;
    private ImageView.ScaleType h;
    private String i;
    private Boolean j;
    private ReadableArray k;
    private RenderMode l;

    public a(d dVar) {
        this.a = new WeakReference<>(dVar);
    }

    public void a() {
        d dVar = this.a.get();
        if (dVar == null) {
            return;
        }
        String str = this.f1994b;
        if (str != null) {
            dVar.t(str, Integer.toString(str.hashCode()));
            this.f1994b = null;
        }
        if (this.f) {
            dVar.setAnimation(this.g);
            this.f = false;
        }
        Float f = this.c;
        if (f != null) {
            dVar.setProgress(f.floatValue());
            this.c = null;
        }
        Boolean bool = this.d;
        if (bool != null) {
            dVar.setRepeatCount(bool.booleanValue() ? -1 : 0);
            this.d = null;
        }
        Float f3 = this.f1995e;
        if (f3 != null) {
            dVar.setSpeed(f3.floatValue());
            this.f1995e = null;
        }
        ImageView.ScaleType scaleType = this.h;
        if (scaleType != null) {
            dVar.setScaleType(scaleType);
            this.h = null;
        }
        RenderMode renderMode = this.l;
        if (renderMode != null) {
            dVar.setRenderMode(renderMode);
            this.l = null;
        }
        String str2 = this.i;
        if (str2 != null) {
            dVar.setImageAssetsFolder(str2);
            this.i = null;
        }
        Boolean bool2 = this.j;
        if (bool2 != null) {
            dVar.k(bool2.booleanValue());
            this.j = null;
        }
        ReadableArray readableArray = this.k;
        if (readableArray == null || readableArray.size() <= 0) {
            return;
        }
        for (int i = 0; i < this.k.size(); i++) {
            ReadableMap map = this.k.getMap(i);
            String string = map.getString("color");
            dVar.g(new com.airbnb.lottie.model.d((map.getString("keypath") + ".**").split(Pattern.quote("."))), l.C, new c(new p(Color.parseColor(string))));
        }
    }

    public void b(String str) {
        this.f1994b = str;
    }

    public void c(String str) {
        this.g = str;
        this.f = true;
    }

    public void d(ReadableArray readableArray) {
        this.k = readableArray;
    }

    public void e(boolean z) {
        this.j = Boolean.valueOf(z);
    }

    public void f(String str) {
        this.i = str;
    }

    public void g(boolean z) {
        this.d = Boolean.valueOf(z);
    }

    public void h(Float f) {
        this.c = f;
    }

    public void i(RenderMode renderMode) {
        this.l = renderMode;
    }

    public void j(ImageView.ScaleType scaleType) {
        this.h = scaleType;
    }

    public void k(float f) {
        this.f1995e = Float.valueOf(f);
    }
}
