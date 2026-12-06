package com.google.android.gms.internal.measurement;

import in.juspay.hypersdk.core.PaymentConstants;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class y4 extends v8 implements y9 {
    public static final /* synthetic */ int zza = 0;
    private static final y4 zze;
    private boolean zzA;
    private long zzC;
    private int zzD;
    private boolean zzG;
    private int zzJ;
    private int zzK;
    private int zzL;
    private long zzN;
    private long zzO;
    private int zzR;
    private b5 zzT;
    private long zzV;
    private long zzW;
    private int zzZ;
    private boolean zzaa;
    private boolean zzac;
    private t4 zzad;
    private int zzf;
    private int zzg;
    private int zzh;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private int zzt;
    private long zzx;
    private long zzy;
    private a9 zzi = v8.q();
    private a9 zzj = v8.q();
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";
    private String zzs = "";
    private String zzu = "";
    private String zzv = "";
    private String zzw = "";
    private String zzz = "";
    private String zzB = "";
    private String zzE = "";
    private String zzF = "";
    private a9 zzH = v8.q();
    private String zzI = "";
    private String zzM = "";
    private String zzP = "";
    private String zzQ = "";
    private String zzS = "";
    private y8 zzU = v8.n();
    private String zzX = "";
    private String zzY = "";
    private String zzab = "";
    private String zzae = "";
    private a9 zzaf = v8.q();
    private String zzag = "";

    static {
        y4 y4Var = new y4();
        zze = y4Var;
        v8.u(y4.class, y4Var);
    }

    private y4() {
    }

    static /* synthetic */ void A0(y4 y4Var, String str) {
        y4Var.zzg |= 128;
        y4Var.zzY = str;
    }

    static /* synthetic */ void B0(y4 y4Var, Iterable iterable) {
        y4Var.a1();
        i7.h(iterable, y4Var.zzi);
    }

    static /* synthetic */ void C0(y4 y4Var, String str) {
        str.getClass();
        y4Var.zzg |= 8192;
        y4Var.zzae = str;
    }

    static /* synthetic */ void D0(y4 y4Var) {
        y4Var.zzg &= -8193;
        y4Var.zzae = zze.zzae;
    }

    static /* synthetic */ void E0(y4 y4Var, Iterable iterable) {
        a9 a9Var = y4Var.zzaf;
        if (!a9Var.E()) {
            y4Var.zzaf = v8.r(a9Var);
        }
        i7.h(iterable, y4Var.zzaf);
    }

    static /* synthetic */ void G0(y4 y4Var, String str) {
        str.getClass();
        y4Var.zzg |= 16384;
        y4Var.zzag = str;
    }

    static /* synthetic */ void H0(y4 y4Var, int i) {
        y4Var.a1();
        y4Var.zzi.remove(i);
    }

    static /* synthetic */ void I0(y4 y4Var, int i, h5 h5Var) {
        h5Var.getClass();
        y4Var.b1();
        y4Var.zzj.set(i, h5Var);
    }

    static /* synthetic */ void J0(y4 y4Var, h5 h5Var) {
        h5Var.getClass();
        y4Var.b1();
        y4Var.zzj.add(h5Var);
    }

    static /* synthetic */ void K0(y4 y4Var, int i) {
        y4Var.b1();
        y4Var.zzj.remove(i);
    }

    static /* synthetic */ void L0(y4 y4Var, long j) {
        y4Var.zzf |= 2;
        y4Var.zzk = j;
    }

    static /* synthetic */ void M0(y4 y4Var, long j) {
        y4Var.zzf |= 4;
        y4Var.zzl = j;
    }

    static /* synthetic */ void N(y4 y4Var, long j) {
        y4Var.zzf |= 1073741824;
        y4Var.zzO = j;
    }

    static /* synthetic */ void N0(y4 y4Var, long j) {
        y4Var.zzf |= 8;
        y4Var.zzm = j;
    }

    public static x4 N1() {
        return (x4) zze.k();
    }

    static /* synthetic */ void O(y4 y4Var) {
        y4Var.zzf &= Integer.MAX_VALUE;
        y4Var.zzP = zze.zzP;
    }

    static /* synthetic */ void O0(y4 y4Var, long j) {
        y4Var.zzf |= 16;
        y4Var.zzn = j;
    }

    static /* synthetic */ void P(y4 y4Var, int i) {
        y4Var.zzg |= 2;
        y4Var.zzR = i;
    }

    static /* synthetic */ void P0(y4 y4Var) {
        y4Var.zzf &= -17;
        y4Var.zzn = 0L;
    }

    static /* synthetic */ void Q(y4 y4Var, int i, n4 n4Var) {
        n4Var.getClass();
        y4Var.a1();
        y4Var.zzi.set(i, n4Var);
    }

    static /* synthetic */ void Q0(y4 y4Var, long j) {
        y4Var.zzf |= 32;
        y4Var.zzo = j;
    }

    static /* synthetic */ void R(y4 y4Var, String str) {
        str.getClass();
        y4Var.zzg |= 4;
        y4Var.zzS = str;
    }

    static /* synthetic */ void R0(y4 y4Var) {
        y4Var.zzf &= -33;
        y4Var.zzo = 0L;
    }

    static /* synthetic */ void S(y4 y4Var, Iterable iterable) {
        y8 y8Var = y4Var.zzU;
        if (!y8Var.E()) {
            int size = y8Var.size();
            y4Var.zzU = y8Var.m(size == 0 ? 10 : size + size);
        }
        i7.h(iterable, y4Var.zzU);
    }

    static /* synthetic */ void S0(y4 y4Var, String str) {
        y4Var.zzf |= 64;
        y4Var.zzp = PaymentConstants.SubCategory.LifeCycle.ANDROID;
    }

    static /* synthetic */ void T0(y4 y4Var, String str) {
        str.getClass();
        y4Var.zzf |= 128;
        y4Var.zzq = str;
    }

    static /* synthetic */ void U(y4 y4Var, n4 n4Var) {
        n4Var.getClass();
        y4Var.a1();
        y4Var.zzi.add(n4Var);
    }

    static /* synthetic */ void U0(y4 y4Var) {
        y4Var.zzf &= -129;
        y4Var.zzq = zze.zzq;
    }

    static /* synthetic */ void V(y4 y4Var, long j) {
        y4Var.zzg |= 16;
        y4Var.zzV = j;
    }

    static /* synthetic */ void V0(y4 y4Var, String str) {
        str.getClass();
        y4Var.zzf |= 256;
        y4Var.zzr = str;
    }

    static /* synthetic */ void W(y4 y4Var, long j) {
        y4Var.zzg |= 32;
        y4Var.zzW = j;
    }

    static /* synthetic */ void W0(y4 y4Var) {
        y4Var.zzf &= -257;
        y4Var.zzr = zze.zzr;
    }

    static /* synthetic */ void X0(y4 y4Var, String str) {
        str.getClass();
        y4Var.zzf |= 512;
        y4Var.zzs = str;
    }

    static /* synthetic */ void Y(y4 y4Var, String str) {
        str.getClass();
        y4Var.zzf |= 2048;
        y4Var.zzu = str;
    }

    static /* synthetic */ void Y0(y4 y4Var, int i) {
        y4Var.zzf |= 1024;
        y4Var.zzt = i;
    }

    static /* synthetic */ void Z(y4 y4Var, String str) {
        str.getClass();
        y4Var.zzf |= 4096;
        y4Var.zzv = str;
    }

    static /* synthetic */ void a0(y4 y4Var, String str) {
        str.getClass();
        y4Var.zzf |= 8192;
        y4Var.zzw = str;
    }

    private final void a1() {
        a9 a9Var = this.zzi;
        if (a9Var.E()) {
            return;
        }
        this.zzi = v8.r(a9Var);
    }

    static /* synthetic */ void b0(y4 y4Var, long j) {
        y4Var.zzf |= 16384;
        y4Var.zzx = j;
    }

    private final void b1() {
        a9 a9Var = this.zzj;
        if (a9Var.E()) {
            return;
        }
        this.zzj = v8.r(a9Var);
    }

    static /* synthetic */ void c0(y4 y4Var, long j) {
        y4Var.zzf |= 32768;
        y4Var.zzy = 64000L;
    }

    static /* synthetic */ void d0(y4 y4Var, String str) {
        str.getClass();
        y4Var.zzf |= 65536;
        y4Var.zzz = str;
    }

    static /* synthetic */ void e0(y4 y4Var) {
        y4Var.zzf &= -65537;
        y4Var.zzz = zze.zzz;
    }

    static /* synthetic */ void f0(y4 y4Var, boolean z) {
        y4Var.zzf |= 131072;
        y4Var.zzA = z;
    }

    static /* synthetic */ void g0(y4 y4Var) {
        y4Var.zzf &= -131073;
        y4Var.zzA = false;
    }

    static /* synthetic */ void h0(y4 y4Var, String str) {
        str.getClass();
        y4Var.zzf |= 262144;
        y4Var.zzB = str;
    }

    static /* synthetic */ void j0(y4 y4Var) {
        y4Var.zzf &= -262145;
        y4Var.zzB = zze.zzB;
    }

    static /* synthetic */ void k0(y4 y4Var, long j) {
        y4Var.zzf |= 524288;
        y4Var.zzC = j;
    }

    static /* synthetic */ void l0(y4 y4Var, int i) {
        y4Var.zzf |= 1048576;
        y4Var.zzD = i;
    }

    static /* synthetic */ void m0(y4 y4Var, String str) {
        y4Var.zzf |= 2097152;
        y4Var.zzE = str;
    }

    static /* synthetic */ void n0(y4 y4Var) {
        y4Var.zzf &= -2097153;
        y4Var.zzE = zze.zzE;
    }

    static /* synthetic */ void o0(y4 y4Var, String str) {
        str.getClass();
        y4Var.zzf |= 4194304;
        y4Var.zzF = str;
    }

    static /* synthetic */ void p0(y4 y4Var, boolean z) {
        y4Var.zzf |= 8388608;
        y4Var.zzG = z;
    }

    static /* synthetic */ void q0(y4 y4Var, Iterable iterable) {
        a9 a9Var = y4Var.zzH;
        if (!a9Var.E()) {
            y4Var.zzH = v8.r(a9Var);
        }
        i7.h(iterable, y4Var.zzH);
    }

    static /* synthetic */ void s0(y4 y4Var, String str) {
        str.getClass();
        y4Var.zzf |= 16777216;
        y4Var.zzI = str;
    }

    static /* synthetic */ void t0(y4 y4Var, int i) {
        y4Var.zzf |= 33554432;
        y4Var.zzJ = i;
    }

    static /* synthetic */ void u0(y4 y4Var, int i) {
        y4Var.zzf |= 1;
        y4Var.zzh = 1;
    }

    static /* synthetic */ void v0(y4 y4Var) {
        y4Var.zzf &= -268435457;
        y4Var.zzM = zze.zzM;
    }

    static /* synthetic */ void w0(y4 y4Var, long j) {
        y4Var.zzf |= 536870912;
        y4Var.zzN = j;
    }

    public final String A() {
        return this.zzr;
    }

    public final int A1() {
        return this.zzj.size();
    }

    public final String B() {
        return this.zzP;
    }

    public final long B1() {
        return this.zzO;
    }

    public final String C() {
        return this.zzI;
    }

    public final long C1() {
        return this.zzN;
    }

    public final String D() {
        return this.zzF;
    }

    public final long D1() {
        return this.zzC;
    }

    public final String E() {
        return this.zzE;
    }

    public final long E1() {
        return this.zzV;
    }

    public final String F() {
        return this.zzq;
    }

    public final long F1() {
        return this.zzm;
    }

    public final String G() {
        return this.zzp;
    }

    public final long G1() {
        return this.zzx;
    }

    public final String H() {
        return this.zzz;
    }

    public final long H1() {
        return this.zzo;
    }

    public final String I() {
        return this.zzae;
    }

    public final long I1() {
        return this.zzn;
    }

    public final String J() {
        return this.zzs;
    }

    public final long J1() {
        return this.zzl;
    }

    public final List K() {
        return this.zzH;
    }

    public final long K1() {
        return this.zzk;
    }

    public final List L() {
        return this.zzi;
    }

    public final long L1() {
        return this.zzy;
    }

    public final List M() {
        return this.zzj;
    }

    public final n4 M1(int i) {
        return (n4) this.zzi.get(i);
    }

    public final h5 P1(int i) {
        return (h5) this.zzj.get(i);
    }

    public final String Q1() {
        return this.zzS;
    }

    public final String R1() {
        return this.zzv;
    }

    public final String S1() {
        return this.zzB;
    }

    public final int X() {
        return this.zzJ;
    }

    public final int Z0() {
        return this.zzD;
    }

    public final boolean c1() {
        return (this.zzf & 1073741824) != 0;
    }

    public final boolean d1() {
        return (this.zzf & 33554432) != 0;
    }

    public final boolean e1() {
        return (this.zzf & 1048576) != 0;
    }

    public final boolean f1() {
        return (this.zzf & 536870912) != 0;
    }

    public final boolean g1() {
        return (this.zzg & 128) != 0;
    }

    public final boolean h1() {
        return (this.zzf & 524288) != 0;
    }

    public final boolean i1() {
        return (this.zzg & 16) != 0;
    }

    public final boolean j1() {
        return (this.zzf & 8) != 0;
    }

    public final boolean k1() {
        return (this.zzf & 16384) != 0;
    }

    public final boolean l1() {
        return (this.zzf & 131072) != 0;
    }

    public final boolean m1() {
        return (this.zzf & 32) != 0;
    }

    public final boolean n1() {
        return (this.zzf & 16) != 0;
    }

    public final boolean o1() {
        return (this.zzf & 1) != 0;
    }

    public final boolean p1() {
        return (this.zzg & 2) != 0;
    }

    public final boolean q1() {
        return (this.zzf & 8388608) != 0;
    }

    public final boolean r1() {
        return (this.zzg & 8192) != 0;
    }

    public final boolean s1() {
        return (this.zzf & 4) != 0;
    }

    public final boolean t1() {
        return (this.zzf & 1024) != 0;
    }

    public final boolean u1() {
        return (this.zzf & 2) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zze, "\u00014\u0000\u0002\u0001A4\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5ဌ(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.", new Object[]{"zzf", "zzg", "zzh", "zzi", n4.class, "zzj", h5.class, "zzk", "zzl", "zzm", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzn", "zzG", "zzH", j4.class, "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", "zzY", "zzZ", f4.a, "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag"});
        }
        if (i2 == 3) {
            return new y4();
        }
        e4 e4Var = null;
        if (i2 == 4) {
            return new x4(e4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }

    public final boolean v1() {
        return (this.zzf & 32768) != 0;
    }

    public final int w1() {
        return this.zzi.size();
    }

    public final String x() {
        return this.zzu;
    }

    public final boolean x0() {
        return this.zzA;
    }

    public final int x1() {
        return this.zzh;
    }

    public final String y() {
        return this.zzw;
    }

    public final int y1() {
        return this.zzR;
    }

    public final String z() {
        return this.zzY;
    }

    public final boolean z0() {
        return this.zzG;
    }

    public final int z1() {
        return this.zzt;
    }
}
