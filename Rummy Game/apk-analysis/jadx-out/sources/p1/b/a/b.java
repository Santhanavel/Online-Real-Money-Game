package p1.b.a;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import p1.b.d.c.k;

/* JADX INFO: compiled from: FileBinaryResource.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements a {
    private final File a;

    private b(File file) {
        k.g(file);
        this.a = file;
    }

    public static b b(File file) {
        return new b(file);
    }

    public static b c(File file) {
        if (file != null) {
            return new b(file);
        }
        return null;
    }

    @Override // p1.b.a.a
    public InputStream a() throws IOException {
        return new FileInputStream(this.a);
    }

    public File d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        return this.a.equals(((b) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // p1.b.a.a
    public long size() {
        return this.a.length();
    }
}
