package com.facebook.imagepipeline.decoder;

import com.facebook.imagepipeline.image.g;
import com.facebook.imagepipeline.image.h;
import java.util.Collections;
import java.util.List;
import p1.b.d.c.k;

/* JADX INFO: compiled from: SimpleProgressiveJpegConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements d {
    private final c a;

    /* JADX INFO: compiled from: SimpleProgressiveJpegConfig.java */
    private static class b implements c {
        private b() {
        }

        @Override // com.facebook.imagepipeline.decoder.f.c
        public List<Integer> a() {
            return Collections.EMPTY_LIST;
        }

        @Override // com.facebook.imagepipeline.decoder.f.c
        public int b() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: SimpleProgressiveJpegConfig.java */
    public interface c {
        List<Integer> a();

        int b();
    }

    public f() {
        this(new b());
    }

    @Override // com.facebook.imagepipeline.decoder.d
    public h a(int i) {
        return g.d(i, i >= this.a.b(), false);
    }

    @Override // com.facebook.imagepipeline.decoder.d
    public int b(int i) {
        List<Integer> listA = this.a.a();
        if (listA == null || listA.isEmpty()) {
            return i + 1;
        }
        for (int i2 = 0; i2 < listA.size(); i2++) {
            if (listA.get(i2).intValue() > i) {
                return listA.get(i2).intValue();
            }
        }
        return Integer.MAX_VALUE;
    }

    public f(c cVar) {
        k.g(cVar);
        this.a = cVar;
    }
}
