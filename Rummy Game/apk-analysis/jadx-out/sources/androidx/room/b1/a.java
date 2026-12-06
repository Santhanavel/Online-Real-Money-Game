package androidx.room.b1;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: CopyLock.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, Lock> f1572e = new HashMap();
    private final File a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lock f1573b;
    private final boolean c;
    private FileChannel d;

    public a(String str, File file, boolean z) {
        File file2 = new File(file, str + ".lck");
        this.a = file2;
        this.f1573b = a(file2.getAbsolutePath());
        this.c = z;
    }

    private static Lock a(String str) {
        Lock reentrantLock;
        synchronized (f1572e) {
            reentrantLock = f1572e.get(str);
            if (reentrantLock == null) {
                reentrantLock = new ReentrantLock();
                f1572e.put(str, reentrantLock);
            }
        }
        return reentrantLock;
    }

    public void b() {
        this.f1573b.lock();
        if (this.c) {
            try {
                FileChannel channel = new FileOutputStream(this.a).getChannel();
                this.d = channel;
                channel.lock();
            } catch (IOException e2) {
                throw new IllegalStateException("Unable to grab copy lock.", e2);
            }
        }
    }

    public void c() {
        FileChannel fileChannel = this.d;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.f1573b.unlock();
    }
}
