package com.airbnb.lottie.s;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.h;
import com.airbnb.lottie.u.d;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ImageAssetManager.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f2121e = new Object();
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2122b;
    private com.airbnb.lottie.b c;
    private final Map<String, h> d;

    public b(Drawable.Callback callback, String str, com.airbnb.lottie.b bVar, Map<String, h> map) {
        this.f2122b = str;
        if (!TextUtils.isEmpty(str)) {
            String str2 = this.f2122b;
            if (str2.charAt(str2.length() - 1) != '/') {
                this.f2122b += '/';
            }
        }
        if (callback instanceof View) {
            this.a = ((View) callback).getContext();
            this.d = map;
            d(bVar);
        } else {
            d.c("LottieDrawable must be inside of a view for images to work.");
            this.d = new HashMap();
            this.a = null;
        }
    }

    private Bitmap c(String str, Bitmap bitmap) {
        synchronized (f2121e) {
            this.d.get(str).f(bitmap);
        }
        return bitmap;
    }

    public Bitmap a(String str) {
        h hVar = this.d.get(str);
        if (hVar == null) {
            return null;
        }
        Bitmap bitmapA = hVar.a();
        if (bitmapA != null) {
            return bitmapA;
        }
        com.airbnb.lottie.b bVar = this.c;
        if (bVar != null) {
            Bitmap bitmapA2 = bVar.a(hVar);
            if (bitmapA2 != null) {
                c(str, bitmapA2);
            }
            return bitmapA2;
        }
        String strB = hVar.b();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strB.startsWith("data:") && strB.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strB.substring(strB.indexOf(44) + 1), 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                c(str, bitmapDecodeByteArray);
                return bitmapDecodeByteArray;
            } catch (IllegalArgumentException e2) {
                d.d("data URL did not have correct base64 format.", e2);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f2122b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            Bitmap bitmapL = com.airbnb.lottie.u.h.l(BitmapFactory.decodeStream(this.a.getAssets().open(this.f2122b + strB), null, options), hVar.e(), hVar.c());
            c(str, bitmapL);
            return bitmapL;
        } catch (IOException e3) {
            d.d("Unable to open asset.", e3);
            return null;
        }
    }

    public boolean b(Context context) {
        return (context == null && this.a == null) || this.a.equals(context);
    }

    public void d(com.airbnb.lottie.b bVar) {
        this.c = bVar;
    }
}
