package okhttp3.k0.i;

import f2.a0;
import f2.c0;
import f2.q;
import f2.r;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.u.d.l;

/* JADX INFO: compiled from: FileSystem.kt */
/* JADX INFO: loaded from: classes4.dex */
final class a implements b {
    @Override // okhttp3.k0.i.b
    public c0 a(File file) throws FileNotFoundException {
        l.e(file, "file");
        return q.j(file);
    }

    @Override // okhttp3.k0.i.b
    public a0 b(File file) throws FileNotFoundException {
        l.e(file, "file");
        try {
            return r.g(file, false, 1, null);
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            return r.g(file, false, 1, null);
        }
    }

    @Override // okhttp3.k0.i.b
    public void c(File file) throws IOException {
        l.e(file, "directory");
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("not a readable directory: " + file);
        }
        for (File file2 : fileArrListFiles) {
            l.d(file2, "file");
            if (file2.isDirectory()) {
                c(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete " + file2);
            }
        }
    }

    @Override // okhttp3.k0.i.b
    public boolean d(File file) {
        l.e(file, "file");
        return file.exists();
    }

    @Override // okhttp3.k0.i.b
    public void e(File file, File file2) throws IOException {
        l.e(file, "from");
        l.e(file2, "to");
        f(file2);
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException("failed to rename " + file + " to " + file2);
    }

    @Override // okhttp3.k0.i.b
    public void f(File file) throws IOException {
        l.e(file, "file");
        if (file.delete() || !file.exists()) {
            return;
        }
        throw new IOException("failed to delete " + file);
    }

    @Override // okhttp3.k0.i.b
    public a0 g(File file) throws FileNotFoundException {
        l.e(file, "file");
        try {
            return q.a(file);
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            return q.a(file);
        }
    }

    @Override // okhttp3.k0.i.b
    public long h(File file) {
        l.e(file, "file");
        return file.length();
    }

    public String toString() {
        return "FileSystem.SYSTEM";
    }
}
