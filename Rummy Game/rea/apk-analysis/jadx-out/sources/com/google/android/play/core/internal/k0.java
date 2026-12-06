package com.google.android.play.core.internal;

import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
final class k0 implements y {
    k0() {
    }

    @Override // com.google.android.play.core.internal.y
    public final boolean a(Object obj, File file, File file2) {
        try {
            return !((Boolean) q0.e(Class.forName("dalvik.system.DexFile"), Boolean.class, String.class, file.getPath())).booleanValue();
        } catch (ClassNotFoundException unused) {
            Log.e("SplitCompat", "Unexpected missing dalvik.system.DexFile.");
            return false;
        }
    }
}
