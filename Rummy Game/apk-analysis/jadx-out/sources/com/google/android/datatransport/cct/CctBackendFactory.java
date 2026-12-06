package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import com.google.android.datatransport.runtime.backends.g;
import com.google.android.datatransport.runtime.backends.l;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class CctBackendFactory implements com.google.android.datatransport.runtime.backends.d {
    @Override // com.google.android.datatransport.runtime.backends.d
    public l create(g gVar) {
        return new d(gVar.b(), gVar.e(), gVar.d());
    }
}
