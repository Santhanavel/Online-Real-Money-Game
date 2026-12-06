package p1.c.a.c.b.j;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public class j implements p1.c.a.c.c.d {

    static class a implements p1.c.a.c.c.d.b {
        private final Status a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p1.c.a.c.c.f f6970b;

        public a(Status status, p1.c.a.c.c.f fVar) {
            this.a = status;
            this.f6970b = fVar;
        }

        @Override // p1.c.a.c.c.d.b
        public final String F() {
            p1.c.a.c.c.f fVar = this.f6970b;
            if (fVar == null) {
                return null;
            }
            return fVar.F();
        }

        @Override // com.google.android.gms.common.api.i
        public final Status getStatus() {
            return this.a;
        }
    }

    static abstract class b extends e<p1.c.a.c.c.d.b> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        protected f f6971t;

        public b(com.google.android.gms.common.api.d dVar) {
            super(dVar);
            this.f6971t = new l(this);
        }

        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        protected /* synthetic */ com.google.android.gms.common.api.i e(Status status) {
            return new a(status, null);
        }
    }

    public static com.google.android.gms.common.api.e<p1.c.a.c.c.d.b> a(com.google.android.gms.common.api.d dVar, byte[] bArr, String str) {
        return dVar.g(new k(dVar, bArr, str));
    }
}
