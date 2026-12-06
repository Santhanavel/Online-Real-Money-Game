package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.producers.w;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: compiled from: NetworkFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public interface j0<FETCH_STATE extends w> {

    /* JADX INFO: compiled from: NetworkFetcher.java */
    public interface a {
        void a();

        void b(InputStream inputStream, int i) throws IOException;

        void onFailure(Throwable th);
    }

    void a(FETCH_STATE fetch_state, int i);

    boolean b(FETCH_STATE fetch_state);

    Map<String, String> c(FETCH_STATE fetch_state, int i);

    void d(FETCH_STATE fetch_state, a aVar);

    FETCH_STATE e(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var);
}
