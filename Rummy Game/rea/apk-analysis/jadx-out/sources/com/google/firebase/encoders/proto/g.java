package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ProtobufEncoder.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {
    private final Map<Class<?>, com.google.firebase.encoders.c<?>> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.e<?>> f4686b;
    private final com.google.firebase.encoders.c<Object> c;

    /* JADX INFO: compiled from: ProtobufEncoder.java */
    public static final class a implements com.google.firebase.encoders.g.b<a> {
        private static final com.google.firebase.encoders.c<Object> d = new com.google.firebase.encoders.c() { // from class: com.google.firebase.encoders.proto.b
            @Override // com.google.firebase.encoders.c
            public final void a(Object obj, Object obj2) throws IOException {
                g.a.d(obj, (com.google.firebase.encoders.d) obj2);
            }
        };
        private final Map<Class<?>, com.google.firebase.encoders.c<?>> a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<Class<?>, com.google.firebase.encoders.e<?>> f4687b = new HashMap();
        private com.google.firebase.encoders.c<Object> c = d;

        static /* synthetic */ void d(Object obj, com.google.firebase.encoders.d dVar) throws IOException {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        @Override // com.google.firebase.encoders.g.b
        public /* bridge */ /* synthetic */ com.google.firebase.encoders.g.b a(Class cls, com.google.firebase.encoders.c cVar) {
            e(cls, cVar);
            return this;
        }

        public g b() {
            return new g(new HashMap(this.a), new HashMap(this.f4687b), this.c);
        }

        public a c(com.google.firebase.encoders.g.a aVar) {
            aVar.a(this);
            return this;
        }

        public <U> a e(Class<U> cls, com.google.firebase.encoders.c<? super U> cVar) {
            this.a.put(cls, cVar);
            this.f4687b.remove(cls);
            return this;
        }
    }

    g(Map<Class<?>, com.google.firebase.encoders.c<?>> map, Map<Class<?>, com.google.firebase.encoders.e<?>> map2, com.google.firebase.encoders.c<Object> cVar) {
        this.a = map;
        this.f4686b = map2;
        this.c = cVar;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) throws IOException {
        new f(outputStream, this.a, this.f4686b, this.c).r(obj);
    }

    public byte[] c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
