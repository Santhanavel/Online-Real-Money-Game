package com.google.firebase.encoders.json;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.f;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: JsonValueObjectEncoderContext.java */
/* JADX INFO: loaded from: classes2.dex */
final class e implements com.google.firebase.encoders.d, f {
    private e a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4680b = true;
    private final JsonWriter c;
    private final Map<Class<?>, com.google.firebase.encoders.c<?>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.e<?>> f4681e;
    private final com.google.firebase.encoders.c<Object> f;
    private final boolean g;

    e(Writer writer, Map<Class<?>, com.google.firebase.encoders.c<?>> map, Map<Class<?>, com.google.firebase.encoders.e<?>> map2, com.google.firebase.encoders.c<Object> cVar, boolean z) {
        this.c = new JsonWriter(writer);
        this.d = map;
        this.f4681e = map2;
        this.f = cVar;
        this.g = z;
    }

    private boolean q(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private e t(String str, Object obj) throws EncodingException, IOException {
        v();
        this.c.name(str);
        if (obj != null) {
            return i(obj, false);
        }
        this.c.nullValue();
        return this;
    }

    private e u(String str, Object obj) throws EncodingException, IOException {
        if (obj == null) {
            return this;
        }
        v();
        this.c.name(str);
        return i(obj, false);
    }

    private void v() throws IOException {
        if (!this.f4680b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        e eVar = this.a;
        if (eVar != null) {
            eVar.v();
            this.a.f4680b = false;
            this.a = null;
            this.c.endObject();
        }
    }

    @Override // com.google.firebase.encoders.d
    public com.google.firebase.encoders.d a(com.google.firebase.encoders.b bVar, boolean z) throws IOException {
        n(bVar.b(), z);
        return this;
    }

    @Override // com.google.firebase.encoders.d
    public com.google.firebase.encoders.d b(com.google.firebase.encoders.b bVar, long j) throws IOException {
        l(bVar.b(), j);
        return this;
    }

    @Override // com.google.firebase.encoders.d
    public com.google.firebase.encoders.d c(com.google.firebase.encoders.b bVar, int i) throws IOException {
        k(bVar.b(), i);
        return this;
    }

    @Override // com.google.firebase.encoders.f
    public /* bridge */ /* synthetic */ f d(String str) throws IOException {
        j(str);
        return this;
    }

    @Override // com.google.firebase.encoders.f
    public /* bridge */ /* synthetic */ f e(boolean z) throws IOException {
        o(z);
        return this;
    }

    @Override // com.google.firebase.encoders.d
    public com.google.firebase.encoders.d f(com.google.firebase.encoders.b bVar, Object obj) throws IOException {
        return m(bVar.b(), obj);
    }

    public e g(int i) throws IOException {
        v();
        this.c.value(i);
        return this;
    }

    public e h(long j) throws IOException {
        v();
        this.c.value(j);
        return this;
    }

    e i(Object obj, boolean z) throws IOException {
        int i = 0;
        if (z && q(obj)) {
            Object[] objArr = new Object[1];
            objArr[0] = obj == null ? null : obj.getClass();
            throw new EncodingException(String.format("%s cannot be encoded inline", objArr));
        }
        if (obj == null) {
            this.c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.c.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(it.next(), false);
                }
                this.c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m((String) key, entry.getValue());
                    } catch (ClassCastException e2) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e2);
                    }
                }
                this.c.endObject();
                return this;
            }
            com.google.firebase.encoders.c<?> cVar = this.d.get(obj.getClass());
            if (cVar != null) {
                s(cVar, obj, z);
                return this;
            }
            com.google.firebase.encoders.e<?> eVar = this.f4681e.get(obj.getClass());
            if (eVar != null) {
                eVar.a(obj, this);
                return this;
            }
            if (obj instanceof Enum) {
                j(((Enum) obj).name());
                return this;
            }
            s(this.f, obj, z);
            return this;
        }
        if (obj instanceof byte[]) {
            p((byte[]) obj);
            return this;
        }
        this.c.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i < length) {
                this.c.value(iArr[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                h(jArr[i]);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                this.c.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                this.c.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                i(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                i(obj2, false);
            }
        }
        this.c.endArray();
        return this;
    }

    public e j(String str) throws IOException {
        v();
        this.c.value(str);
        return this;
    }

    public e k(String str, int i) throws IOException {
        v();
        this.c.name(str);
        g(i);
        return this;
    }

    public e l(String str, long j) throws IOException {
        v();
        this.c.name(str);
        h(j);
        return this;
    }

    public e m(String str, Object obj) throws IOException {
        return this.g ? u(str, obj) : t(str, obj);
    }

    public e n(String str, boolean z) throws IOException {
        v();
        this.c.name(str);
        o(z);
        return this;
    }

    public e o(boolean z) throws IOException {
        v();
        this.c.value(z);
        return this;
    }

    public e p(byte[] bArr) throws IOException {
        v();
        if (bArr == null) {
            this.c.nullValue();
        } else {
            this.c.value(Base64.encodeToString(bArr, 2));
        }
        return this;
    }

    void r() throws IOException {
        v();
        this.c.flush();
    }

    e s(com.google.firebase.encoders.c<Object> cVar, Object obj, boolean z) throws IOException {
        if (!z) {
            this.c.beginObject();
        }
        cVar.a(obj, this);
        if (!z) {
            this.c.endObject();
        }
        return this;
    }
}
