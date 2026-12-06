package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class x2 extends q2<Boolean> {
    public final j.a<?> c;

    public x2(j.a<?> aVar, com.google.android.gms.tasks.f<Boolean> fVar) {
        super(4, fVar);
        this.c = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.y2
    public final /* bridge */ /* synthetic */ void d(z zVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.r1
    public final boolean f(j1<?> j1Var) {
        a2 a2Var = j1Var.y().get(this.c);
        return a2Var != null && a2Var.a.f();
    }

    @Override // com.google.android.gms.common.api.internal.r1
    public final com.google.android.gms.common.d[] g(j1<?> j1Var) {
        a2 a2Var = j1Var.y().get(this.c);
        if (a2Var == null) {
            return null;
        }
        return a2Var.a.c();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v4 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    @Override // com.google.android.gms.common.api.internal.q2
    public final void h(com.google.android.gms.common.api.internal.j1<?> r4) throws android.os.RemoteException {
        /*
            r3 = this;
            java.util.Map r0 = r4.y()
            com.google.android.gms.common.api.internal.j$a<?> r1 = r3.c
            java.lang.Object r0 = r0.remove(r1)
            com.google.android.gms.common.api.internal.a2 r0 = (com.google.android.gms.common.api.internal.a2) r0
            if (r0 == 0) goto L1f
            com.google.android.gms.common.api.internal.v<com.google.android.gms.common.api.a$b, ?> r1 = r0.f3467b
            com.google.android.gms.common.api.a$f r4 = r4.v()
            com.google.android.gms.tasks.f<T> r2 = r3.f3517b
            r1.b(r4, r2)
            com.google.android.gms.common.api.internal.n<com.google.android.gms.common.api.a$b, ?> r4 = r0.a
            r4.a()
            return
        L1f:
            com.google.android.gms.tasks.f<T> r4 = r3.f3517b
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.e(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.x2.h(com.google.android.gms.common.api.internal.j1):void");
    }
}
