package com.facebook.react.modules.fresco;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.imagepipeline.producers.j0;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.w;

/* JADX INFO: compiled from: ReactOkHttpNetworkFetcher.java */
/* JADX INFO: loaded from: classes2.dex */
class b extends com.facebook.imagepipeline.backends.okhttp3.b {
    private final c0 d;

    public b(c0 c0Var) {
        super(c0Var);
        this.d = c0Var;
        c0Var.n().d();
    }

    private Map<String, String> n(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        HashMap map = new HashMap();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            map.put(strNextKey, readableMap.getString(strNextKey));
        }
        return map;
    }

    @Override // com.facebook.imagepipeline.backends.okhttp3.b, com.facebook.imagepipeline.producers.j0
    /* JADX INFO: renamed from: i */
    public void d(com.facebook.imagepipeline.backends.okhttp3.b.c cVar, j0.a aVar) {
        cVar.f = SystemClock.elapsedRealtime();
        Uri uriG = cVar.g();
        Map<String, String> mapN = cVar.b().e() instanceof a ? n(((a) cVar.b().e()).y()) : null;
        if (mapN == null) {
            mapN = Collections.emptyMap();
        }
        d0.a aVar2 = new d0.a();
        e.a aVar3 = new e.a();
        aVar3.e();
        aVar2.c(aVar3.a());
        aVar2.l(uriG.toString());
        aVar2.f(w.e(mapN));
        aVar2.d();
        j(cVar, aVar, aVar2.b());
    }
}
