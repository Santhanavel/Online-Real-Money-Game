package com.facebook.react.modules.fresco;

import android.util.Pair;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.systrace.Systrace;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: SystraceRequestListener.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends com.facebook.imagepipeline.h.a {
    int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Map<String, Pair<Integer, String>> f3073b = new HashMap();
    Map<String, Pair<Integer, String>> c = new HashMap();

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.h.e
    public void a(ImageRequest imageRequest, Object obj, String str, boolean z) {
        if (Systrace.h(0L)) {
            Pair<Integer, String> pairCreate = Pair.create(Integer.valueOf(this.a), "FRESCO_REQUEST_" + imageRequest.r().toString().replace(':', '_'));
            Systrace.a(0L, (String) pairCreate.second, this.a);
            this.c.put(str, pairCreate);
            this.a = this.a + 1;
        }
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.producers.r0
    public void b(String str, String str2) {
        if (Systrace.h(0L)) {
            Pair<Integer, String> pairCreate = Pair.create(Integer.valueOf(this.a), "FRESCO_PRODUCER_" + str2.replace(':', '_'));
            Systrace.a(0L, (String) pairCreate.second, this.a);
            this.f3073b.put(str, pairCreate);
            this.a = this.a + 1;
        }
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.h.e
    public void c(ImageRequest imageRequest, String str, boolean z) {
        if (Systrace.h(0L) && this.c.containsKey(str)) {
            Pair<Integer, String> pair = this.c.get(str);
            Systrace.e(0L, (String) pair.second, ((Integer) pair.first).intValue());
            this.c.remove(str);
        }
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.producers.r0
    public void d(String str, String str2, Map<String, String> map) {
        if (Systrace.h(0L) && this.f3073b.containsKey(str)) {
            Pair<Integer, String> pair = this.f3073b.get(str);
            Systrace.e(0L, (String) pair.second, ((Integer) pair.first).intValue());
            this.f3073b.remove(str);
        }
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.producers.r0
    public boolean f(String str) {
        return false;
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.h.e
    public void g(ImageRequest imageRequest, String str, Throwable th, boolean z) {
        if (Systrace.h(0L) && this.c.containsKey(str)) {
            Pair<Integer, String> pair = this.c.get(str);
            Systrace.e(0L, (String) pair.second, ((Integer) pair.first).intValue());
            this.c.remove(str);
        }
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.producers.r0
    public void h(String str, String str2, String str3) {
        if (Systrace.h(0L)) {
            Systrace.l(0L, "FRESCO_PRODUCER_EVENT_" + str.replace(':', '_') + "_" + str2.replace(':', '_') + "_" + str3.replace(':', '_'), Systrace.EventScope.THREAD);
        }
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.producers.r0
    public void i(String str, String str2, Map<String, String> map) {
        if (Systrace.h(0L) && this.f3073b.containsKey(str)) {
            Pair<Integer, String> pair = this.f3073b.get(str);
            Systrace.e(0L, (String) pair.second, ((Integer) pair.first).intValue());
            this.f3073b.remove(str);
        }
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.producers.r0
    public void j(String str, String str2, Throwable th, Map<String, String> map) {
        if (Systrace.h(0L) && this.f3073b.containsKey(str)) {
            Pair<Integer, String> pair = this.f3073b.get(str);
            Systrace.e(0L, (String) pair.second, ((Integer) pair.first).intValue());
            this.f3073b.remove(str);
        }
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.h.e
    public void k(String str) {
        if (Systrace.h(0L) && this.c.containsKey(str)) {
            Pair<Integer, String> pair = this.c.get(str);
            Systrace.e(0L, (String) pair.second, ((Integer) pair.first).intValue());
            this.c.remove(str);
        }
    }
}
