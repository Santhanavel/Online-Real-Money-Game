package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class m2 implements FilenameFilter {
    static final FilenameFilter a = new m2();

    private m2() {
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return n2.a.matcher(str).matches();
    }
}
