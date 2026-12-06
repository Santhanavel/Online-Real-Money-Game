package com.yalantis.ucrop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: UCrop.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    private Intent a = new Intent();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bundle f5541b;

    /* JADX INFO: renamed from: com.yalantis.ucrop.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UCrop.java */
    public static class C0313a {
        private final Bundle a = new Bundle();

        public Bundle a() {
            return this.a;
        }

        public void b(int i) {
            this.a.putInt("com.yalantis.ucrop.UcropColorControlsWidgetActive", i);
        }

        public void c(int i, int i2, int i3) {
            this.a.putIntArray("com.yalantis.ucrop.AllowedGestures", new int[]{i, i2, i3});
        }

        public void d(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.CircleDimmedLayer", z);
        }

        public void e(Bitmap.CompressFormat compressFormat) {
            this.a.putString("com.yalantis.ucrop.CompressionFormatName", compressFormat.name());
        }

        public void f(int i) {
            this.a.putInt("com.yalantis.ucrop.CompressionQuality", i);
        }

        public void g(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.FreeStyleCrop", z);
        }

        public void h(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.HideBottomControls", z);
        }

        public void i(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.ShowCropFrame", z);
        }

        public void j(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.ShowCropGrid", z);
        }

        public void k(int i) {
            this.a.putInt("com.yalantis.ucrop.StatusBarColor", i);
        }

        public void l(int i) {
            this.a.putInt("com.yalantis.ucrop.ToolbarColor", i);
        }

        public void m(String str) {
            this.a.putString("com.yalantis.ucrop.UcropToolbarTitleText", str);
        }

        public void n(int i) {
            this.a.putInt("com.yalantis.ucrop.UcropToolbarWidgetColor", i);
        }
    }

    private a(Uri uri, Uri uri2) {
        Bundle bundle = new Bundle();
        this.f5541b = bundle;
        bundle.putParcelable("com.yalantis.ucrop.InputUri", uri);
        this.f5541b.putParcelable("com.yalantis.ucrop.OutputUri", uri2);
    }

    public static Uri b(Intent intent) {
        return (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
    }

    public static a c(Uri uri, Uri uri2) {
        return new a(uri, uri2);
    }

    public Intent a(Context context) {
        this.a.setClass(context, UCropActivity.class);
        this.a.putExtras(this.f5541b);
        return this.a;
    }

    public void d(Activity activity) {
        e(activity, 69);
    }

    public void e(Activity activity, int i) {
        activity.startActivityForResult(a(activity), i);
    }

    public a f(float f, float f3) {
        this.f5541b.putFloat("com.yalantis.ucrop.AspectRatioX", f);
        this.f5541b.putFloat("com.yalantis.ucrop.AspectRatioY", f3);
        return this;
    }

    public a g(C0313a c0313a) {
        this.f5541b.putAll(c0313a.a());
        return this;
    }
}
