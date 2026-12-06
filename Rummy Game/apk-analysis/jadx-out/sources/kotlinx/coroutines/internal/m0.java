package kotlinx.coroutines.internal;

import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: ExceptionsConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
final class m0 extends h {
    public static final m0 a = new m0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ReentrantReadWriteLock f6013b = new ReentrantReadWriteLock();
    private static final WeakHashMap<Class<? extends Throwable>, kotlin.u.c.l<Throwable, Throwable>> c = new WeakHashMap<>();

    private m0() {
    }

    @Override // kotlinx.coroutines.internal.h
    public kotlin.u.c.l<Throwable, Throwable> a(Class<? extends Throwable> cls) {
        ReentrantReadWriteLock.ReadLock lock = f6013b.readLock();
        lock.lock();
        try {
            kotlin.u.c.l<Throwable, Throwable> lVar = c.get(cls);
            lock.unlock();
            if (lVar != null) {
                return lVar;
            }
            ReentrantReadWriteLock reentrantReadWriteLock = f6013b;
            ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
            int i = 0;
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            int i2 = 0;
            while (i2 < readHoldCount) {
                i2++;
                lock2.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                kotlin.u.c.l<Throwable, Throwable> lVar2 = c.get(cls);
                if (lVar2 != null) {
                    while (i < readHoldCount) {
                        i++;
                        lock2.lock();
                    }
                    writeLock.unlock();
                    return lVar2;
                }
                kotlin.u.c.l<Throwable, Throwable> lVarB = k.b(cls);
                c.put(cls, lVarB);
                while (i < readHoldCount) {
                    i++;
                    lock2.lock();
                }
                writeLock.unlock();
                return lVarB;
            } catch (Throwable th) {
                while (i < readHoldCount) {
                    i++;
                    lock2.lock();
                }
                writeLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }
}
