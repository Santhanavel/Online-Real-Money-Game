package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.R$string;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class u {
    private final Resources a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3601b;

    public u(Context context) {
        r.k(context);
        Resources resources = context.getResources();
        this.a = resources;
        this.f3601b = resources.getResourcePackageName(R$string.common_google_play_services_unknown_issue);
    }

    public String a(String str) {
        int identifier = this.a.getIdentifier(str, "string", this.f3601b);
        if (identifier == 0) {
            return null;
        }
        return this.a.getString(identifier);
    }
}
