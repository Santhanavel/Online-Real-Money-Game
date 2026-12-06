package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.EncodedImageOrigin;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.Map;

/* JADX INFO: compiled from: ProducerContext.java */
/* JADX INFO: loaded from: classes.dex */
public interface o0 {
    String a();

    Object b();

    Priority c();

    <E> void d(String str, E e2);

    ImageRequest e();

    void f(p0 p0Var);

    com.facebook.imagepipeline.c.j g();

    Map<String, Object> getExtras();

    void h(EncodedImageOrigin encodedImageOrigin);

    void i(String str, String str2);

    void j(Map<String, ?> map);

    boolean k();

    <E> E l(String str);

    String m();

    void n(String str);

    q0 o();

    boolean p();

    ImageRequest.RequestLevel q();
}
