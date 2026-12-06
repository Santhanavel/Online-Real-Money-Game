package com.facebook.imagepipeline.c;

import com.facebook.common.references.SharedReference;
import java.io.Closeable;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: compiled from: CloseableReferenceFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private final com.facebook.common.references.a.c a;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CloseableReferenceFactory.java */
    class C0171a implements com.facebook.common.references.a.c {
        final /* synthetic */ com.facebook.imagepipeline.e.a a;

        C0171a(a aVar, com.facebook.imagepipeline.e.a aVar2) {
            this.a = aVar2;
        }

        @Override // com.facebook.common.references.a.c
        public void a(SharedReference<Object> sharedReference, Throwable th) {
            this.a.b(sharedReference, th);
            Object objF = sharedReference.f();
            p1.b.d.d.a.H("Fresco", "Finalized without closing: %x %x (type = %s).\nStack:\n%s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(sharedReference)), objF != null ? objF.getClass().getName() : "<value is null>", a.d(th));
        }

        @Override // com.facebook.common.references.a.c
        public boolean b() {
            return this.a.a();
        }
    }

    public a(com.facebook.imagepipeline.e.a aVar) {
        this.a = new C0171a(this, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public <U extends Closeable> com.facebook.common.references.a<U> b(U u2) {
        return com.facebook.common.references.a.y(u2, this.a);
    }

    public <T> com.facebook.common.references.a<T> c(T t2, com.facebook.common.references.h<T> hVar) {
        return com.facebook.common.references.a.D(t2, hVar, this.a);
    }
}
