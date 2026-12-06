package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.r8;
import com.google.android.gms.internal.measurement.v8;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class r8<MessageType extends v8<MessageType, BuilderType>, BuilderType extends r8<MessageType, BuilderType>> extends h7<MessageType, BuilderType> {
    private final v8 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected v8 f3761b;
    protected boolean c = false;

    protected r8(MessageType messagetype) {
        this.a = messagetype;
        this.f3761b = (v8) messagetype.v(4, null, null);
    }

    private static final void j(v8 v8Var, v8 v8Var2) {
        fa.a().b(v8Var.getClass()).g(v8Var, v8Var2);
    }

    @Override // com.google.android.gms.internal.measurement.y9
    public final /* synthetic */ x9 a() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.h7
    protected final /* synthetic */ h7 g(i7 i7Var) {
        l((v8) i7Var);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.h7
    public final /* bridge */ /* synthetic */ h7 h(byte[] bArr, int i, int i2) throws zzkm {
        m(bArr, 0, i2, i8.a());
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.h7
    public final /* bridge */ /* synthetic */ h7 i(byte[] bArr, int i, int i2, i8 i8Var) throws zzkm {
        m(bArr, 0, i2, i8Var);
        return this;
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final r8 clone() {
        r8 r8Var = (r8) this.a.v(5, null, null);
        r8Var.l(y0());
        return r8Var;
    }

    public final r8 l(v8 v8Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        j(this.f3761b, v8Var);
        return this;
    }

    public final r8 m(byte[] bArr, int i, int i2, i8 i8Var) throws zzkm {
        if (this.c) {
            p();
            this.c = false;
        }
        try {
            fa.a().b(this.f3761b.getClass()).b(this.f3761b, bArr, 0, i2, new l7(i8Var));
            return this;
        } catch (zzkm e2) {
            throw e2;
        } catch (IOException e3) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e3);
        } catch (IndexOutOfBoundsException unused) {
            throw zzkm.f();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (r3 != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final MessageType n() {
        /*
            r5 = this;
            com.google.android.gms.internal.measurement.v8 r0 = r5.y0()
            r1 = 1
            r2 = 0
            java.lang.Object r3 = r0.v(r1, r2, r2)
            java.lang.Byte r3 = (java.lang.Byte) r3
            byte r3 = r3.byteValue()
            if (r3 != r1) goto L13
            goto L30
        L13:
            if (r3 == 0) goto L31
            com.google.android.gms.internal.measurement.fa r3 = com.google.android.gms.internal.measurement.fa.a()
            java.lang.Class r4 = r0.getClass()
            com.google.android.gms.internal.measurement.ia r3 = r3.b(r4)
            boolean r3 = r3.c(r0)
            if (r1 == r3) goto L29
            r1 = r2
            goto L2a
        L29:
            r1 = r0
        L2a:
            r4 = 2
            r0.v(r4, r1, r2)
            if (r3 == 0) goto L31
        L30:
            return r0
        L31:
            com.google.android.gms.internal.measurement.zzmk r1 = new com.google.android.gms.internal.measurement.zzmk
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.r8.n():com.google.android.gms.internal.measurement.v8");
    }

    @Override // com.google.android.gms.internal.measurement.w9
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public MessageType y0() {
        if (this.c) {
            return (MessageType) this.f3761b;
        }
        v8 v8Var = this.f3761b;
        fa.a().b(v8Var.getClass()).a(v8Var);
        this.c = true;
        return (MessageType) this.f3761b;
    }

    protected void p() {
        v8 v8Var = (v8) this.f3761b.v(4, null, null);
        j(v8Var, this.f3761b);
        this.f3761b = v8Var;
    }
}
