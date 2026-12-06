package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: CreationContext.java */
/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class g {
    public static g a(Context context, com.google.android.datatransport.runtime.a0.a aVar, com.google.android.datatransport.runtime.a0.a aVar2, String str) {
        return new c(context, aVar, aVar2, str);
    }

    public abstract Context b();

    public abstract String c();

    public abstract com.google.android.datatransport.runtime.a0.a d();

    public abstract com.google.android.datatransport.runtime.a0.a e();
}
