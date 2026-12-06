package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: compiled from: LogWriter.java */
/* JADX INFO: loaded from: classes.dex */
final class b0 extends Writer {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f1339b = new StringBuilder(128);

    b0(String str) {
        this.a = str;
    }

    private void a() {
        if (this.f1339b.length() > 0) {
            Log.d(this.a, this.f1339b.toString());
            StringBuilder sb = this.f1339b;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                a();
            } else {
                this.f1339b.append(c);
            }
        }
    }
}
