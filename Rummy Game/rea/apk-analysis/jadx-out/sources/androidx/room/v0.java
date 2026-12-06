package androidx.room;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: SQLiteCopyOpenHelper.java */
/* JADX INFO: loaded from: classes.dex */
class v0 implements u.g.a.c, e0 {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1611b;
    private final File c;
    private final Callable<InputStream> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1612e;
    private final u.g.a.c f;
    private d0 g;
    private boolean h;

    /* JADX INFO: compiled from: SQLiteCopyOpenHelper.java */
    class a extends u.g.a.c.a {
        a(v0 v0Var, int i) {
            super(i);
        }

        @Override // u.g.a.c.a
        public void d(u.g.a.b bVar) {
        }

        @Override // u.g.a.c.a
        public void g(u.g.a.b bVar, int i, int i2) {
        }
    }

    v0(Context context, String str, File file, Callable<InputStream> callable, int i, u.g.a.c cVar) {
        this.a = context;
        this.f1611b = str;
        this.c = file;
        this.d = callable;
        this.f1612e = i;
        this.f = cVar;
    }

    private void b(File file, boolean z) throws IOException {
        ReadableByteChannel readableByteChannelNewChannel;
        if (this.f1611b != null) {
            readableByteChannelNewChannel = Channels.newChannel(this.a.getAssets().open(this.f1611b));
        } else if (this.c != null) {
            readableByteChannelNewChannel = new FileInputStream(this.c).getChannel();
        } else {
            Callable<InputStream> callable = this.d;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                readableByteChannelNewChannel = Channels.newChannel(callable.call());
            } catch (Exception e2) {
                throw new IOException("inputStreamCallable exception on call", e2);
            }
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.a.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        androidx.room.b1.d.a(readableByteChannelNewChannel, new FileOutputStream(fileCreateTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        f(fileCreateTempFile, z);
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private u.g.a.c c(File file) {
        String name = file.getName();
        try {
            int iD = androidx.room.b1.c.d(file);
            u.g.a.g.c cVar = new u.g.a.g.c();
            u.g.a.c.b.a aVarA = u.g.a.c.b.a(this.a);
            aVarA.c(name);
            aVarA.b(new a(this, iD));
            return cVar.a(aVarA.a());
        } catch (IOException e2) {
            throw new RuntimeException("Malformed database file, unable to read version.", e2);
        }
    }

    private void f(File file, boolean z) {
        d0 d0Var = this.g;
        if (d0Var == null || d0Var.f == null) {
            return;
        }
        u.g.a.c cVarC = c(file);
        try {
            this.g.f.a(z ? cVarC.Z() : cVarC.V());
            cVarC.close();
        } catch (Throwable th) {
            cVarC.close();
            throw th;
        }
    }

    private void l(boolean z) {
        String databaseName = getDatabaseName();
        File databasePath = this.a.getDatabasePath(databaseName);
        d0 d0Var = this.g;
        androidx.room.b1.a aVar = new androidx.room.b1.a(databaseName, this.a.getFilesDir(), d0Var == null || d0Var.l);
        try {
            aVar.b();
            if (!databasePath.exists()) {
                try {
                    b(databasePath, z);
                    aVar.c();
                    return;
                } catch (IOException e2) {
                    throw new RuntimeException("Unable to copy database file.", e2);
                }
            }
            if (this.g == null) {
                aVar.c();
                return;
            }
            try {
                int iD = androidx.room.b1.c.d(databasePath);
                if (iD == this.f1612e) {
                    aVar.c();
                    return;
                }
                if (this.g.a(iD, this.f1612e)) {
                    aVar.c();
                    return;
                }
                if (this.a.deleteDatabase(databaseName)) {
                    try {
                        b(databasePath, z);
                    } catch (IOException e3) {
                        Log.w("ROOM", "Unable to copy database file.", e3);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                aVar.c();
                return;
            } catch (IOException e4) {
                Log.w("ROOM", "Unable to read database version.", e4);
                aVar.c();
                return;
            }
        } catch (Throwable th) {
            aVar.c();
            throw th;
        }
        aVar.c();
        throw th;
    }

    @Override // u.g.a.c
    public synchronized u.g.a.b V() {
        if (!this.h) {
            l(false);
            this.h = true;
        }
        return this.f.V();
    }

    @Override // u.g.a.c
    public synchronized u.g.a.b Z() {
        if (!this.h) {
            l(true);
            this.h = true;
        }
        return this.f.Z();
    }

    @Override // androidx.room.e0
    public u.g.a.c a() {
        return this.f;
    }

    @Override // u.g.a.c, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f.close();
        this.h = false;
    }

    void g(d0 d0Var) {
        this.g = d0Var;
    }

    @Override // u.g.a.c
    public String getDatabaseName() {
        return this.f.getDatabaseName();
    }

    @Override // u.g.a.c
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.f.setWriteAheadLoggingEnabled(z);
    }
}
