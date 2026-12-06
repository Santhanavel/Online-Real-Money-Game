package com.google.firebase.crashlytics.h.n;

/* JADX INFO: compiled from: MiddleOutFallbackStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements d {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d[] f4508b;
    private final b c;

    public a(int i, d... dVarArr) {
        this.a = i;
        this.f4508b = dVarArr;
        this.c = new b(i);
    }

    @Override // com.google.firebase.crashlytics.h.n.d
    public StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrA = stackTraceElementArr;
        for (d dVar : this.f4508b) {
            if (stackTraceElementArrA.length <= this.a) {
                break;
            }
            stackTraceElementArrA = dVar.a(stackTraceElementArr);
        }
        return stackTraceElementArrA.length > this.a ? this.c.a(stackTraceElementArrA) : stackTraceElementArrA;
    }
}
