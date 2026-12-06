package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Channels.kt */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class i {

    /* JADX INFO: compiled from: Channels.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", l = {51, 62}, m = "emitAllImpl$FlowKt__ChannelsKt")
    static final class a<T> extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f5914b;
        boolean c;
        /* synthetic */ Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f5915e;

        a(kotlin.t.d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f5915e |= RecyclerView.UNDEFINED_DURATION;
            return i.c(null, null, false, this);
        }
    }

    public static final <T> Object b(f<? super T> fVar, kotlinx.coroutines.channels.s<? extends T> sVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        Object objC = c(fVar, sVar, true, dVar);
        return objC == kotlin.coroutines.intrinsics.c.d() ? objC : kotlin.q.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #0 {all -> 0x0055, blocks: (B:13:0x0032, B:28:0x0070, B:30:0x0076, B:36:0x0084, B:37:0x0085, B:18:0x004b), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[Catch: all -> 0x0055, TRY_ENTER, TryCatch #0 {all -> 0x0055, blocks: (B:13:0x0032, B:28:0x0070, B:30:0x0076, B:36:0x0084, B:37:0x0085, B:18:0x004b), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0085 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #0 {all -> 0x0055, blocks: (B:13:0x0032, B:28:0x0070, B:30:0x0076, B:36:0x0084, B:37:0x0085, B:18:0x004b), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlinx.coroutines.flow.f, kotlinx.coroutines.flow.f<? super T>] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, kotlinx.coroutines.flow.f] */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0094 -> B:14:0x0035). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final <T> java.lang.Object c(kotlinx.coroutines.flow.f<? super T> r7, kotlinx.coroutines.channels.s<? extends T> r8, boolean r9, kotlin.t.d<? super kotlin.q> r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof kotlinx.coroutines.flow.i.a
            if (r0 == 0) goto L13
            r0 = r10
            kotlinx.coroutines.flow.i$a r0 = (kotlinx.coroutines.flow.i.a) r0
            int r1 = r0.f5915e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5915e = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.i$a r0 = new kotlinx.coroutines.flow.i$a
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.d
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.f5915e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L57
            if (r2 == r4) goto L41
            if (r2 != r3) goto L39
            boolean r7 = r0.c
            java.lang.Object r8 = r0.f5914b
            kotlinx.coroutines.channels.s r8 = (kotlinx.coroutines.channels.s) r8
            java.lang.Object r9 = r0.a
            kotlinx.coroutines.flow.f r9 = (kotlinx.coroutines.flow.f) r9
            kotlin.m.b(r10)     // Catch: java.lang.Throwable -> L55
        L35:
            r6 = r9
            r9 = r7
            r7 = r6
            goto L5d
        L39:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L41:
            boolean r7 = r0.c
            java.lang.Object r8 = r0.f5914b
            kotlinx.coroutines.channels.s r8 = (kotlinx.coroutines.channels.s) r8
            java.lang.Object r9 = r0.a
            kotlinx.coroutines.flow.f r9 = (kotlinx.coroutines.flow.f) r9
            kotlin.m.b(r10)     // Catch: java.lang.Throwable -> L55
            kotlinx.coroutines.channels.h r10 = (kotlinx.coroutines.channels.h) r10     // Catch: java.lang.Throwable -> L55
            java.lang.Object r10 = r10.k()     // Catch: java.lang.Throwable -> L55
            goto L6f
        L55:
            r9 = move-exception
            goto L9b
        L57:
            kotlin.m.b(r10)
            kotlinx.coroutines.flow.g.k(r7)
        L5d:
            r0.a = r7     // Catch: java.lang.Throwable -> L97
            r0.f5914b = r8     // Catch: java.lang.Throwable -> L97
            r0.c = r9     // Catch: java.lang.Throwable -> L97
            r0.f5915e = r4     // Catch: java.lang.Throwable -> L97
            java.lang.Object r10 = r8.g(r0)     // Catch: java.lang.Throwable -> L97
            if (r10 != r1) goto L6c
            return r1
        L6c:
            r6 = r9
            r9 = r7
            r7 = r6
        L6f:
            r2 = 0
            boolean r5 = kotlinx.coroutines.channels.h.i(r10)     // Catch: java.lang.Throwable -> L55
            if (r5 == 0) goto L85
            java.lang.Throwable r9 = kotlinx.coroutines.channels.h.e(r10)     // Catch: java.lang.Throwable -> L55
            if (r9 != 0) goto L84
            if (r7 == 0) goto L81
            kotlinx.coroutines.channels.i.a(r8, r2)
        L81:
            kotlin.q r7 = kotlin.q.a
            return r7
        L84:
            throw r9     // Catch: java.lang.Throwable -> L55
        L85:
            kotlinx.coroutines.channels.h.g(r10)     // Catch: java.lang.Throwable -> L55
            r0.a = r9     // Catch: java.lang.Throwable -> L55
            r0.f5914b = r8     // Catch: java.lang.Throwable -> L55
            r0.c = r7     // Catch: java.lang.Throwable -> L55
            r0.f5915e = r3     // Catch: java.lang.Throwable -> L55
            java.lang.Object r10 = r9.b(r10, r0)     // Catch: java.lang.Throwable -> L55
            if (r10 != r1) goto L35
            return r1
        L97:
            r7 = move-exception
            r6 = r9
            r9 = r7
            r7 = r6
        L9b:
            throw r9     // Catch: java.lang.Throwable -> L9c
        L9c:
            r10 = move-exception
            if (r7 == 0) goto La2
            kotlinx.coroutines.channels.i.a(r8, r9)
        La2:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.i.c(kotlinx.coroutines.flow.f, kotlinx.coroutines.channels.s, boolean, kotlin.t.d):java.lang.Object");
    }
}
