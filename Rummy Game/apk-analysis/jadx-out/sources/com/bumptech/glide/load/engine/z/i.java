package com.bumptech.glide.load.engine.z;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: compiled from: MemorySizeCalculator.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2308b;
    private final Context c;
    private final int d;

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    public static final class a {
        static final int i;
        final Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ActivityManager f2309b;
        c c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f2310e;
        float d = 2.0f;
        float f = 0.4f;
        float g = 0.33f;
        int h = 4194304;

        static {
            i = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.f2310e = i;
            this.a = context;
            this.f2309b = (ActivityManager) context.getSystemService("activity");
            this.c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !i.e(this.f2309b)) {
                return;
            }
            this.f2310e = 0.0f;
        }

        public i a() {
            return new i(this);
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    private static final class b implements c {
        private final DisplayMetrics a;

        b(DisplayMetrics displayMetrics) {
            this.a = displayMetrics;
        }

        @Override // com.bumptech.glide.load.engine.z.i.c
        public int a() {
            return this.a.heightPixels;
        }

        @Override // com.bumptech.glide.load.engine.z.i.c
        public int b() {
            return this.a.widthPixels;
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    interface c {
        int a();

        int b();
    }

    i(a aVar) {
        this.c = aVar.a;
        this.d = e(aVar.f2309b) ? aVar.h / 2 : aVar.h;
        int iC = c(aVar.f2309b, aVar.f, aVar.g);
        float fB = aVar.c.b() * aVar.c.a() * 4;
        int iRound = Math.round(aVar.f2310e * fB);
        int iRound2 = Math.round(fB * aVar.d);
        int i = iC - this.d;
        int i2 = iRound2 + iRound;
        if (i2 <= i) {
            this.f2308b = iRound2;
            this.a = iRound;
        } else {
            float f = i;
            float f3 = aVar.f2310e;
            float f4 = aVar.d;
            float f5 = f / (f3 + f4);
            this.f2308b = Math.round(f4 * f5);
            this.a = Math.round(f5 * aVar.f2310e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(f(this.f2308b));
            sb.append(", pool size: ");
            sb.append(f(this.a));
            sb.append(", byte array size: ");
            sb.append(f(this.d));
            sb.append(", memory class limited? ");
            sb.append(i2 > iC);
            sb.append(", max size: ");
            sb.append(f(iC));
            sb.append(", memoryClass: ");
            sb.append(aVar.f2309b.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(e(aVar.f2309b));
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }

    private static int c(ActivityManager activityManager, float f, float f3) {
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (e(activityManager)) {
            f = f3;
        }
        return Math.round(memoryClass * f);
    }

    @TargetApi(19)
    static boolean e(ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return true;
    }

    private String f(int i) {
        return Formatter.formatFileSize(this.c, i);
    }

    public int a() {
        return this.d;
    }

    public int b() {
        return this.a;
    }

    public int d() {
        return this.f2308b;
    }
}
