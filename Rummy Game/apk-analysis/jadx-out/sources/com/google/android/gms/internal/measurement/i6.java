package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class i6 implements f6 {
    private static i6 c;
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentObserver f3712b;

    private i6() {
        this.a = null;
        this.f3712b = null;
    }

    private i6(Context context) {
        this.a = context;
        this.f3712b = new h6(this, null);
        context.getContentResolver().registerContentObserver(u5.a, true, this.f3712b);
    }

    static i6 a(Context context) {
        i6 i6Var;
        synchronized (i6.class) {
            if (c == null) {
                c = androidx.core.content.d.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new i6(context) : new i6();
            }
            i6Var = c;
        }
        return i6Var;
    }

    static synchronized void e() {
        Context context;
        i6 i6Var = c;
        if (i6Var != null && (context = i6Var.a) != null && i6Var.f3712b != null) {
            context.getContentResolver().unregisterContentObserver(c.f3712b);
        }
        c = null;
    }

    @Override // com.google.android.gms.internal.measurement.f6
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String d(final String str) {
        if (this.a == null) {
            return null;
        }
        try {
            return (String) d6.a(new e6() { // from class: com.google.android.gms.internal.measurement.g6
                @Override // com.google.android.gms.internal.measurement.e6
                public final Object zza() {
                    return this.a.c(str);
                }
            });
        } catch (IllegalStateException | NullPointerException | SecurityException e2) {
            Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e2);
            return null;
        }
    }

    final /* synthetic */ String c(String str) {
        return u5.a(this.a.getContentResolver(), str, null);
    }
}
