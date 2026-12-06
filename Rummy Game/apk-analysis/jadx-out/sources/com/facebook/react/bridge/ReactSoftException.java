package com.facebook.react.bridge;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p1.b.i.a.a;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
@a
public class ReactSoftException {
    private static final List<ReactSoftExceptionListener> sListeners = new CopyOnWriteArrayList();

    public interface ReactSoftExceptionListener {
        void logSoftException(String str, Throwable th);
    }

    @a
    public static void addListener(ReactSoftExceptionListener reactSoftExceptionListener) {
        if (sListeners.contains(reactSoftExceptionListener)) {
            return;
        }
        sListeners.add(reactSoftExceptionListener);
    }

    @a
    public static void clearListeners() {
        sListeners.clear();
    }

    @a
    public static void logSoftException(String str, Throwable th) {
        if (sListeners.size() <= 0) {
            p1.b.d.d.a.j(str, "Unhandled SoftException", th);
            return;
        }
        Iterator<ReactSoftExceptionListener> it = sListeners.iterator();
        while (it.hasNext()) {
            it.next().logSoftException(str, th);
        }
    }

    @a
    public static void removeListener(ReactSoftExceptionListener reactSoftExceptionListener) {
        sListeners.remove(reactSoftExceptionListener);
    }
}
