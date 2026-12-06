package com.google.android.play.core.assetpacks;

import android.os.ParcelFileDescriptor;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
interface j3 {
    void a();

    void b(int i);

    void c(int i, String str, String str2, int i2);

    void d(int i, String str);

    com.google.android.play.core.tasks.d<ParcelFileDescriptor> e(int i, String str, String str2, int i2);

    com.google.android.play.core.tasks.d<List<String>> f(Map<String, Long> map);

    void g(List<String> list);
}
