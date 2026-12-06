package com.google.firebase.encoders.json;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.f;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements com.google.firebase.encoders.g.b<d> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.firebase.encoders.c<Object> f4678e = new com.google.firebase.encoders.c() { // from class: com.google.firebase.encoders.json.b
        @Override // com.google.firebase.encoders.c
        public final void a(Object obj, Object obj2) throws IOException {
            d.i(obj, (com.google.firebase.encoders.d) obj2);
            throw null;
        }
    };
    private static final com.google.firebase.encoders.e<String> f = new com.google.firebase.encoders.e() { // from class: com.google.firebase.encoders.json.a
        @Override // com.google.firebase.encoders.e
        public final void a(Object obj, Object obj2) throws IOException {
            ((f) obj2).d((String) obj);
        }
    };
    private static final com.google.firebase.encoders.e<Boolean> g = new com.google.firebase.encoders.e() { // from class: com.google.firebase.encoders.json.c
        @Override // com.google.firebase.encoders.e
        public final void a(Object obj, Object obj2) throws IOException {
            ((f) obj2).e(((Boolean) obj).booleanValue());
        }
    };
    private static final b h = new b(null);
    private final Map<Class<?>, com.google.firebase.encoders.c<?>> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.e<?>> f4679b = new HashMap();
    private com.google.firebase.encoders.c<Object> c = f4678e;
    private boolean d = false;

    /* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
    class a implements com.google.firebase.encoders.a {
        a() {
        }

        @Override // com.google.firebase.encoders.a
        public void a(Object obj, Writer writer) throws IOException {
            e eVar = new e(writer, d.this.a, d.this.f4679b, d.this.c, d.this.d);
            eVar.i(obj, false);
            eVar.r();
        }

        @Override // com.google.firebase.encoders.a
        public String b(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    /* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
    private static final class b implements com.google.firebase.encoders.e<Date> {
        private static final DateFormat a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // com.google.firebase.encoders.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, f fVar) throws IOException {
            fVar.d(a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public d() {
        m(String.class, f);
        m(Boolean.class, g);
        m(Date.class, h);
    }

    static /* synthetic */ void i(Object obj, com.google.firebase.encoders.d dVar) throws IOException {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    @Override // com.google.firebase.encoders.g.b
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.g.b a(Class cls, com.google.firebase.encoders.c cVar) {
        l(cls, cVar);
        return this;
    }

    public com.google.firebase.encoders.a f() {
        return new a();
    }

    public d g(com.google.firebase.encoders.g.a aVar) {
        aVar.a(this);
        return this;
    }

    public d h(boolean z) {
        this.d = z;
        return this;
    }

    public <T> d l(Class<T> cls, com.google.firebase.encoders.c<? super T> cVar) {
        this.a.put(cls, cVar);
        this.f4679b.remove(cls);
        return this;
    }

    public <T> d m(Class<T> cls, com.google.firebase.encoders.e<? super T> eVar) {
        this.f4679b.put(cls, eVar);
        this.a.remove(cls);
        return this;
    }
}
