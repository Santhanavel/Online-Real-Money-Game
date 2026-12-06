package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class hb extends ib {
    hb(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.ib
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(k(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.ib
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(j(obj, j));
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.jb.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.jb.o(java.lang.Object, long, boolean):void */
    /* JADX WARN: Method inline failed with exception
    java.lang.ArrayIndexOutOfBoundsException: Index -1 out of bounds for length 2
    	at java.base/java.util.ArrayList.shiftTailOverGap(ArrayList.java:748)
    	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1691)
    	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1660)
    	at jadx.core.dex.instructions.args.SSAVar.removeUse(SSAVar.java:139)
    	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:172)
    	at jadx.core.dex.nodes.InsnNode.replaceArg(InsnNode.java:137)
    	at jadx.core.dex.regions.conditions.IfCondition.replaceArg(IfCondition.java:270)
    	at jadx.core.dex.instructions.mods.TernaryInsn.replaceArg(TernaryInsn.java:67)
    	at jadx.core.dex.nodes.InsnNode.replaceArg(InsnNode.java:141)
    	at jadx.core.dex.visitors.InlineMethods.replaceRegs(InlineMethods.java:127)
    	at jadx.core.dex.visitors.InlineMethods.inlineMethod(InlineMethods.java:86)
    	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:78)
    	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:50)
     */
    /* JADX WARN: Unknown register number '(r5v0 'z' boolean)' in method call: com.google.android.gms.internal.measurement.jb.o(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.measurement.ib
    public final void c(Object obj, long j, boolean z) {
        if (jb.h) {
            jb.n(obj, j, z);
        } else {
            jb.o(obj, j, z);
        }
    }

    @Override // com.google.android.gms.internal.measurement.ib
    public final void d(Object obj, long j, byte b2) {
        if (jb.h) {
            jb.d(obj, j, b2);
        } else {
            jb.e(obj, j, b2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.ib
    public final void e(Object obj, long j, double d) {
        o(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.measurement.ib
    public final void f(Object obj, long j, float f) {
        n(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.measurement.ib
    public final boolean g(Object obj, long j) {
        return jb.h ? jb.y(obj, j) : jb.z(obj, j);
    }
}
