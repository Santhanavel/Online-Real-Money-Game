package com.gameskraft.fraudsdk.StoreLoader;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import kotlin.u.d.g;
import kotlin.u.d.l;

/* JADX INFO: compiled from: Store.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class Store extends ContextWrapper {
    public static final Companion Companion = new Companion(null);
    private Context context;

    /* JADX INFO: compiled from: Store.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    static {
        System.loadLibrary("fraudsdk");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Store(Context context) {
        super(context);
        l.e(context, "appContext");
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    public final PackageManager getPackgeManager() {
        return getPackageManager();
    }

    public final String getPackgeName() {
        return getPackageName();
    }

    public final void setContext(Context context) {
        l.e(context, "<set-?>");
        this.context = context;
    }

    public final native Object startAPKvalidation(String str, String str2, String str3, String str4, String str5, String str6);

    public final native Object startSDKvalidation(String str, String str2, String str3, String str4, String str5, String str6);
}
