package p1.b.b.a;

import android.os.Environment;
import com.facebook.cache.common.CacheErrorLogger;
import com.facebook.common.file.FileUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p1.b.d.c.k;

/* JADX INFO: compiled from: DefaultDiskStorage.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements p1.b.b.a.d {
    private static final Class<?> f = a.class;
    static final long g = TimeUnit.MINUTES.toMillis(30);
    private final File a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6908b;
    private final File c;
    private final CacheErrorLogger d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.facebook.common.time.a f6909e;

    /* JADX INFO: compiled from: DefaultDiskStorage.java */
    private class b implements com.facebook.common.file.b {
        private final List<p1.b.b.a.d.a> a;

        private b() {
            this.a = new ArrayList();
        }

        @Override // com.facebook.common.file.b
        public void a(File file) {
            d dVarW = a.this.w(file);
            if (dVarW == null || dVarW.a != ".cnt") {
                return;
            }
            this.a.add(new c(dVarW.f6912b, file));
        }

        @Override // com.facebook.common.file.b
        public void b(File file) {
        }

        @Override // com.facebook.common.file.b
        public void c(File file) {
        }

        public List<p1.b.b.a.d.a> d() {
            return Collections.unmodifiableList(this.a);
        }
    }

    /* JADX INFO: compiled from: DefaultDiskStorage.java */
    static class c implements p1.b.b.a.d.a {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p1.b.a.b f6911b;
        private long c;
        private long d;

        @Override // p1.b.b.a.d.a
        public String a() {
            return this.a;
        }

        @Override // p1.b.b.a.d.a
        public long b() {
            if (this.c < 0) {
                this.c = this.f6911b.size();
            }
            return this.c;
        }

        @Override // p1.b.b.a.d.a
        public long c() {
            if (this.d < 0) {
                this.d = this.f6911b.d().lastModified();
            }
            return this.d;
        }

        public p1.b.a.b d() {
            return this.f6911b;
        }

        private c(String str, File file) {
            k.g(file);
            k.g(str);
            this.a = str;
            this.f6911b = p1.b.a.b.b(file);
            this.c = -1L;
            this.d = -1L;
        }
    }

    /* JADX INFO: compiled from: DefaultDiskStorage.java */
    private static class d {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f6912b;

        public static d b(File file) {
            String strU;
            String name = file.getName();
            int iLastIndexOf = name.lastIndexOf(46);
            if (iLastIndexOf <= 0 || (strU = a.u(name.substring(iLastIndexOf))) == null) {
                return null;
            }
            String strSubstring = name.substring(0, iLastIndexOf);
            if (strU.equals(".tmp")) {
                int iLastIndexOf2 = strSubstring.lastIndexOf(46);
                if (iLastIndexOf2 <= 0) {
                    return null;
                }
                strSubstring = strSubstring.substring(0, iLastIndexOf2);
            }
            return new d(strU, strSubstring);
        }

        public File a(File file) throws IOException {
            return File.createTempFile(this.f6912b + ".", ".tmp", file);
        }

        public String c(String str) {
            return str + File.separator + this.f6912b + this.a;
        }

        public String toString() {
            return this.a + "(" + this.f6912b + ")";
        }

        private d(String str, String str2) {
            this.a = str;
            this.f6912b = str2;
        }
    }

    /* JADX INFO: compiled from: DefaultDiskStorage.java */
    private static class e extends IOException {
        public e(long j, long j2) {
            super("File was not written completely. Expected: " + j + ", found: " + j2);
        }
    }

    /* JADX INFO: compiled from: DefaultDiskStorage.java */
    class f implements p1.b.b.a.d.b {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final File f6913b;

        public f(String str, File file) {
            this.a = str;
            this.f6913b = file;
        }

        public p1.b.a.a a(Object obj, long j) throws IOException {
            CacheErrorLogger.CacheErrorCategory cacheErrorCategory;
            File fileS = a.this.s(this.a);
            try {
                FileUtils.b(this.f6913b, fileS);
                if (fileS.exists()) {
                    fileS.setLastModified(j);
                }
                return p1.b.a.b.b(fileS);
            } catch (FileUtils.RenameException e2) {
                Throwable cause = e2.getCause();
                if (cause == null) {
                    cacheErrorCategory = CacheErrorLogger.CacheErrorCategory.WRITE_RENAME_FILE_OTHER;
                } else if (cause instanceof FileUtils.ParentDirNotFoundException) {
                    cacheErrorCategory = CacheErrorLogger.CacheErrorCategory.WRITE_RENAME_FILE_TEMPFILE_PARENT_NOT_FOUND;
                } else {
                    cacheErrorCategory = cause instanceof FileNotFoundException ? CacheErrorLogger.CacheErrorCategory.WRITE_RENAME_FILE_TEMPFILE_NOT_FOUND : CacheErrorLogger.CacheErrorCategory.WRITE_RENAME_FILE_OTHER;
                }
                a.this.d.a(cacheErrorCategory, a.f, "commit", e2);
                throw e2;
            }
        }

        @Override // p1.b.b.a.d.b
        public boolean h() {
            return !this.f6913b.exists() || this.f6913b.delete();
        }

        @Override // p1.b.b.a.d.b
        public void i(com.facebook.cache.common.h hVar, Object obj) throws IOException {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(this.f6913b);
                try {
                    p1.b.d.c.c cVar = new p1.b.d.c.c(fileOutputStream);
                    hVar.a(cVar);
                    cVar.flush();
                    long jA = cVar.a();
                    fileOutputStream.close();
                    if (this.f6913b.length() != jA) {
                        throw new e(jA, this.f6913b.length());
                    }
                } catch (Throwable th) {
                    fileOutputStream.close();
                    throw th;
                }
            } catch (FileNotFoundException e2) {
                a.this.d.a(CacheErrorLogger.CacheErrorCategory.WRITE_UPDATE_FILE_NOT_FOUND, a.f, "updateResource", e2);
                throw e2;
            }
        }

        @Override // p1.b.b.a.d.b
        public p1.b.a.a j(Object obj) throws IOException {
            return a(obj, a.this.f6909e.now());
        }
    }

    /* JADX INFO: compiled from: DefaultDiskStorage.java */
    private class g implements com.facebook.common.file.b {
        private boolean a;

        private g() {
        }

        private boolean d(File file) {
            d dVarW = a.this.w(file);
            if (dVarW == null) {
                return false;
            }
            String str = dVarW.a;
            if (str == ".tmp") {
                return e(file);
            }
            k.i(str == ".cnt");
            return true;
        }

        private boolean e(File file) {
            return file.lastModified() > a.this.f6909e.now() - a.g;
        }

        @Override // com.facebook.common.file.b
        public void a(File file) {
            if (this.a && d(file)) {
                return;
            }
            file.delete();
        }

        @Override // com.facebook.common.file.b
        public void b(File file) {
            if (this.a || !file.equals(a.this.c)) {
                return;
            }
            this.a = true;
        }

        @Override // com.facebook.common.file.b
        public void c(File file) {
            if (!a.this.a.equals(file) && !this.a) {
                file.delete();
            }
            if (this.a && file.equals(a.this.c)) {
                this.a = false;
            }
        }
    }

    public a(File file, int i, CacheErrorLogger cacheErrorLogger) {
        k.g(file);
        this.a = file;
        this.f6908b = A(file, cacheErrorLogger);
        this.c = new File(this.a, z(i));
        this.d = cacheErrorLogger;
        D();
        this.f6909e = com.facebook.common.time.c.a();
    }

    private static boolean A(File file, CacheErrorLogger cacheErrorLogger) {
        String canonicalPath;
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory == null) {
                return false;
            }
            String string = externalStorageDirectory.toString();
            try {
                canonicalPath = file.getCanonicalPath();
                try {
                    return canonicalPath.contains(string);
                } catch (IOException e2) {
                    e = e2;
                    cacheErrorLogger.a(CacheErrorLogger.CacheErrorCategory.OTHER, f, "failed to read folder to check if external: " + canonicalPath, e);
                    return false;
                }
            } catch (IOException e3) {
                e = e3;
                canonicalPath = null;
            }
        } catch (Exception e4) {
            cacheErrorLogger.a(CacheErrorLogger.CacheErrorCategory.OTHER, f, "failed to get the external storage directory!", e4);
            return false;
        }
    }

    private void B(File file, String str) throws IOException {
        try {
            FileUtils.a(file);
        } catch (FileUtils.CreateDirectoryException e2) {
            this.d.a(CacheErrorLogger.CacheErrorCategory.WRITE_CREATE_DIR, f, str, e2);
            throw e2;
        }
    }

    private boolean C(String str, boolean z) {
        File fileS = s(str);
        boolean zExists = fileS.exists();
        if (z && zExists) {
            fileS.setLastModified(this.f6909e.now());
        }
        return zExists;
    }

    private void D() {
        boolean z = true;
        if (this.a.exists()) {
            if (this.c.exists()) {
                z = false;
            } else {
                com.facebook.common.file.a.b(this.a);
            }
        }
        if (z) {
            try {
                FileUtils.a(this.c);
            } catch (FileUtils.CreateDirectoryException unused) {
                this.d.a(CacheErrorLogger.CacheErrorCategory.WRITE_CREATE_DIR, f, "version directory could not be created: " + this.c, null);
            }
        }
    }

    private long r(File file) {
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.delete()) {
            return length;
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String u(String str) {
        if (".cnt".equals(str)) {
            return ".cnt";
        }
        if (".tmp".equals(str)) {
            return ".tmp";
        }
        return null;
    }

    private String v(String str) {
        d dVar = new d(".cnt", str);
        return dVar.c(y(dVar.f6912b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d w(File file) {
        d dVarB = d.b(file);
        if (dVarB != null && x(dVarB.f6912b).equals(file.getParentFile())) {
            return dVarB;
        }
        return null;
    }

    private File x(String str) {
        return new File(y(str));
    }

    private String y(String str) {
        return this.c + File.separator + String.valueOf(Math.abs(str.hashCode() % 100));
    }

    static String z(int i) {
        return String.format(null, "%s.ols%d.%d", "v2", 100, Integer.valueOf(i));
    }

    @Override // p1.b.b.a.d
    public void a() {
        com.facebook.common.file.a.a(this.a);
    }

    @Override // p1.b.b.a.d
    public boolean b() {
        return this.f6908b;
    }

    @Override // p1.b.b.a.d
    public void c() {
        com.facebook.common.file.a.c(this.a, new g());
    }

    @Override // p1.b.b.a.d
    public p1.b.b.a.d.b d(String str, Object obj) throws IOException {
        d dVar = new d(".tmp", str);
        File fileX = x(dVar.f6912b);
        if (!fileX.exists()) {
            B(fileX, "insert");
        }
        try {
            return new f(str, dVar.a(fileX));
        } catch (IOException e2) {
            this.d.a(CacheErrorLogger.CacheErrorCategory.WRITE_CREATE_TEMPFILE, f, "insert", e2);
            throw e2;
        }
    }

    @Override // p1.b.b.a.d
    public boolean e(String str, Object obj) {
        return C(str, true);
    }

    @Override // p1.b.b.a.d
    public boolean f(String str, Object obj) {
        return C(str, false);
    }

    @Override // p1.b.b.a.d
    public p1.b.a.a g(String str, Object obj) {
        File fileS = s(str);
        if (!fileS.exists()) {
            return null;
        }
        fileS.setLastModified(this.f6909e.now());
        return p1.b.a.b.c(fileS);
    }

    @Override // p1.b.b.a.d
    public long i(String str) {
        return r(s(str));
    }

    @Override // p1.b.b.a.d
    public long j(p1.b.b.a.d.a aVar) {
        return r(((c) aVar).d().d());
    }

    File s(String str) {
        return new File(v(str));
    }

    @Override // p1.b.b.a.d
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public List<p1.b.b.a.d.a> h() throws IOException {
        b bVar = new b();
        com.facebook.common.file.a.c(this.c, bVar);
        return bVar.d();
    }
}
