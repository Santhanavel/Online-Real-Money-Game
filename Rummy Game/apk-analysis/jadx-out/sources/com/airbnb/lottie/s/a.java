package com.airbnb.lottie.s;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.airbnb.lottie.model.h;
import com.airbnb.lottie.u.d;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FontAssetManager.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private final AssetManager d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.airbnb.lottie.a f2120e;
    private final h<String> a = new h<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<h<String>, Typeface> f2119b = new HashMap();
    private final Map<String, Typeface> c = new HashMap();
    private String f = ".ttf";

    public a(Drawable.Callback callback, com.airbnb.lottie.a aVar) {
        this.f2120e = aVar;
        if (callback instanceof View) {
            this.d = ((View) callback).getContext().getAssets();
        } else {
            d.c("LottieDrawable must be inside of a view for images to work.");
            this.d = null;
        }
    }

    private Typeface a(String str) {
        String strB;
        Typeface typeface = this.c.get(str);
        if (typeface != null) {
            return typeface;
        }
        com.airbnb.lottie.a aVar = this.f2120e;
        Typeface typefaceA = aVar != null ? aVar.a(str) : null;
        com.airbnb.lottie.a aVar2 = this.f2120e;
        if (aVar2 != null && typefaceA == null && (strB = aVar2.b(str)) != null) {
            typefaceA = Typeface.createFromAsset(this.d, strB);
        }
        if (typefaceA == null) {
            typefaceA = Typeface.createFromAsset(this.d, "fonts/" + str + this.f);
        }
        this.c.put(str, typefaceA);
        return typefaceA;
    }

    private Typeface d(Typeface typeface, String str) {
        int i;
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        if (zContains && zContains2) {
            i = 3;
        } else if (zContains) {
            i = 2;
        } else {
            i = zContains2 ? 1 : 0;
        }
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }

    public Typeface b(String str, String str2) {
        this.a.b(str, str2);
        Typeface typeface = this.f2119b.get(this.a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceD = d(a(str), str2);
        this.f2119b.put(this.a, typefaceD);
        return typefaceD;
    }

    public void c(com.airbnb.lottie.a aVar) {
        this.f2120e = aVar;
    }
}
