package kotlinx.coroutines.internal;

import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: compiled from: StackTraceRecovery.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 {
    private static final String a;

    static {
        Object objA;
        Object objA2;
        try {
            kotlin.l.a aVar = kotlin.l.a;
            objA = Class.forName("kotlin.t.j.a.a").getCanonicalName();
            kotlin.l.a(objA);
        } catch (Throwable th) {
            kotlin.l.a aVar2 = kotlin.l.a;
            objA = kotlin.m.a(th);
            kotlin.l.a(objA);
        }
        if (kotlin.l.b(objA) != null) {
            objA = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        a = (String) objA;
        try {
            kotlin.l.a aVar3 = kotlin.l.a;
            objA2 = Class.forName("kotlinx.coroutines.internal.d0").getCanonicalName();
            kotlin.l.a(objA2);
        } catch (Throwable th2) {
            kotlin.l.a aVar4 = kotlin.l.a;
            objA2 = kotlin.m.a(th2);
            kotlin.l.a(objA2);
        }
        if (kotlin.l.b(objA2) != null) {
            objA2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }

    public static final StackTraceElement b(String str) {
        return new StackTraceElement(kotlin.u.d.l.l("\b\b\b(", str), "\b", "\b", -1);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    private static final <E extends Throwable> kotlin.k<E, StackTraceElement[]> c(E e2) {
        boolean z;
        Throwable cause = e2.getCause();
        if (cause == null || !kotlin.u.d.l.a(cause.getClass(), e2.getClass())) {
            return kotlin.o.a(e2, new StackTraceElement[0]);
        }
        StackTraceElement[] stackTrace = e2.getStackTrace();
        int length = stackTrace.length;
        int i = 0;
        while (i < length) {
            StackTraceElement stackTraceElement = stackTrace[i];
            i++;
            if (h(stackTraceElement)) {
                z = true;
                return z ? kotlin.o.a(cause, stackTrace) : kotlin.o.a(e2, new StackTraceElement[0]);
            }
        }
        z = false;
        if (z) {
        }
    }

    private static final <E extends Throwable> E d(E e2, E e3, ArrayDeque<StackTraceElement> arrayDeque) {
        arrayDeque.addFirst(b("Coroutine boundary"));
        StackTraceElement[] stackTrace = e2.getStackTrace();
        int iG = g(stackTrace, a);
        int i = 0;
        if (iG == -1) {
            Object[] array = arrayDeque.toArray(new StackTraceElement[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            e3.setStackTrace((StackTraceElement[]) array);
            return e3;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[arrayDeque.size() + iG];
        for (int i2 = 0; i2 < iG; i2++) {
            stackTraceElementArr[i2] = stackTrace[i2];
        }
        Iterator<StackTraceElement> it = arrayDeque.iterator();
        while (it.hasNext()) {
            int i3 = i + 1;
            stackTraceElementArr[i + iG] = it.next();
            i = i3;
        }
        e3.setStackTrace(stackTraceElementArr);
        return e3;
    }

    private static final ArrayDeque<StackTraceElement> e(kotlin.t.j.a.e eVar) {
        ArrayDeque<StackTraceElement> arrayDeque = new ArrayDeque<>();
        StackTraceElement stackTraceElement = eVar.getStackTraceElement();
        if (stackTraceElement != null) {
            arrayDeque.add(stackTraceElement);
        }
        while (true) {
            if (!(eVar instanceof kotlin.t.j.a.e)) {
                eVar = null;
            }
            eVar = eVar == null ? null : eVar.getCallerFrame();
            if (eVar == null) {
                return arrayDeque;
            }
            StackTraceElement stackTraceElement2 = eVar.getStackTraceElement();
            if (stackTraceElement2 != null) {
                arrayDeque.add(stackTraceElement2);
            }
        }
    }

    private static final boolean f(StackTraceElement stackTraceElement, StackTraceElement stackTraceElement2) {
        return stackTraceElement.getLineNumber() == stackTraceElement2.getLineNumber() && kotlin.u.d.l.a(stackTraceElement.getMethodName(), stackTraceElement2.getMethodName()) && kotlin.u.d.l.a(stackTraceElement.getFileName(), stackTraceElement2.getFileName()) && kotlin.u.d.l.a(stackTraceElement.getClassName(), stackTraceElement2.getClassName());
    }

    private static final int g(StackTraceElement[] stackTraceElementArr, String str) {
        int length = stackTraceElementArr.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            if (kotlin.u.d.l.a(str, stackTraceElementArr[i].getClassName())) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    public static final boolean h(StackTraceElement stackTraceElement) {
        return kotlin.text.p.B(stackTraceElement.getClassName(), "\b\b\b", false, 2, null);
    }

    private static final void i(StackTraceElement[] stackTraceElementArr, ArrayDeque<StackTraceElement> arrayDeque) {
        int length = stackTraceElementArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            int i2 = i + 1;
            if (h(stackTraceElementArr[i])) {
                break;
            } else {
                i = i2;
            }
        }
        int i3 = i + 1;
        int length2 = stackTraceElementArr.length - 1;
        if (i3 > length2) {
            return;
        }
        while (true) {
            int i4 = length2 - 1;
            if (f(stackTraceElementArr[length2], arrayDeque.getLast())) {
                arrayDeque.removeLast();
            }
            arrayDeque.addFirst(stackTraceElementArr[length2]);
            if (length2 == i3) {
                return;
            } else {
                length2 = i4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E extends Throwable> E j(E e2, kotlin.t.j.a.e eVar) {
        kotlin.k kVarC = c(e2);
        Throwable th = (Throwable) kVarC.a();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) kVarC.b();
        E e3 = (E) k(th);
        if (e3 == null) {
            return e2;
        }
        ArrayDeque<StackTraceElement> arrayDequeE = e(eVar);
        if (arrayDequeE.isEmpty()) {
            return e2;
        }
        if (th != e2) {
            i(stackTraceElementArr, arrayDequeE);
        }
        d(th, e3, arrayDequeE);
        return e3;
    }

    private static final <E extends Throwable> E k(E e2) {
        E e3 = (E) k.g(e2);
        if (e3 == null) {
            return null;
        }
        if ((e2 instanceof kotlinx.coroutines.g0) || kotlin.u.d.l.a(e3.getMessage(), e2.getMessage())) {
            return e3;
        }
        return null;
    }

    public static final <E extends Throwable> E l(E e2) {
        E e3 = (E) e2.getCause();
        if (e3 != null && kotlin.u.d.l.a(e3.getClass(), e2.getClass())) {
            StackTraceElement[] stackTrace = e2.getStackTrace();
            int length = stackTrace.length;
            boolean z = false;
            int i = 0;
            while (i < length) {
                StackTraceElement stackTraceElement = stackTrace[i];
                i++;
                if (h(stackTraceElement)) {
                    z = true;
                    break;
                }
            }
            if (z) {
                return e3;
            }
        }
        return e2;
    }
}
