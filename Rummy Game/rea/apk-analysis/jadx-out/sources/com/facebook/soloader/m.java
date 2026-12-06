package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import android.os.StrictMode;
import android.util.Log;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: UnpackingSoSource.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m extends com.facebook.soloader.c {
    protected final Context c;
    protected String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, Object> f3228e;

    /* JADX INFO: compiled from: UnpackingSoSource.java */
    class a implements Runnable {
        final /* synthetic */ File a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f3229b;
        final /* synthetic */ c c;
        final /* synthetic */ File d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g f3230e;

        a(File file, byte[] bArr, c cVar, File file2, g gVar) {
            this.a = file;
            this.f3229b = bArr;
            this.c = cVar;
            this.d = file2;
            this.f3230e = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    Log.v("fb-UnpackingSoSource", "starting syncer worker");
                    RandomAccessFile randomAccessFile = new RandomAccessFile(this.a, "rw");
                    try {
                        randomAccessFile.write(this.f3229b);
                        randomAccessFile.setLength(randomAccessFile.getFilePointer());
                        randomAccessFile.close();
                        RandomAccessFile randomAccessFile2 = new RandomAccessFile(new File(m.this.a, "dso_manifest"), "rw");
                        try {
                            this.c.b(randomAccessFile2);
                            randomAccessFile2.close();
                            SysUtil.f(m.this.a);
                            m.s(this.d, (byte) 1);
                            Log.v("fb-UnpackingSoSource", "releasing dso store lock for " + m.this.a + " (from syncer thread)");
                            this.f3230e.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                try {
                                    randomAccessFile2.close();
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            try {
                                randomAccessFile.close();
                            } catch (Throwable th6) {
                                th4.addSuppressed(th6);
                            }
                            throw th5;
                        }
                    }
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (Throwable th7) {
                Log.v("fb-UnpackingSoSource", "releasing dso store lock for " + m.this.a + " (from syncer thread)");
                this.f3230e.close();
                throw th7;
            }
        }
    }

    /* JADX INFO: compiled from: UnpackingSoSource.java */
    public static class b {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3231b;

        public b(String str, String str2) {
            this.a = str;
            this.f3231b = str2;
        }
    }

    /* JADX INFO: compiled from: UnpackingSoSource.java */
    public static final class c {
        public final b[] a;

        public c(b[] bVarArr) {
            this.a = bVarArr;
        }

        static final c a(DataInput dataInput) throws IOException {
            if (dataInput.readByte() != 1) {
                throw new RuntimeException("wrong dso manifest version");
            }
            int i = dataInput.readInt();
            if (i < 0) {
                throw new RuntimeException("illegal number of shared libraries");
            }
            b[] bVarArr = new b[i];
            for (int i2 = 0; i2 < i; i2++) {
                bVarArr[i2] = new b(dataInput.readUTF(), dataInput.readUTF());
            }
            return new c(bVarArr);
        }

        public final void b(DataOutput dataOutput) throws IOException {
            dataOutput.writeByte(1);
            dataOutput.writeInt(this.a.length);
            int i = 0;
            while (true) {
                b[] bVarArr = this.a;
                if (i >= bVarArr.length) {
                    return;
                }
                dataOutput.writeUTF(bVarArr[i].a);
                dataOutput.writeUTF(this.a[i].f3231b);
                i++;
            }
        }
    }

    /* JADX INFO: compiled from: UnpackingSoSource.java */
    protected static final class d implements Closeable {
        public final b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InputStream f3232b;

        public d(b bVar, InputStream inputStream) {
            this.a = bVar;
            this.f3232b = inputStream;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f3232b.close();
        }
    }

    /* JADX INFO: compiled from: UnpackingSoSource.java */
    protected static abstract class e implements Closeable {
        protected e() {
        }

        public abstract boolean a();

        public abstract d b() throws IOException;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }

    /* JADX INFO: compiled from: UnpackingSoSource.java */
    protected static abstract class f implements Closeable {
        protected f() {
        }

        protected abstract c a() throws IOException;

        protected abstract e b() throws IOException;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }

    protected m(Context context, String str) {
        super(m(context, str), 1);
        this.f3228e = new HashMap();
        this.c = context;
    }

    private void h(b[] bVarArr) throws IOException {
        String[] list = this.a.list();
        if (list == null) {
            throw new IOException("unable to list directory " + this.a);
        }
        for (String str : list) {
            if (!str.equals("dso_state") && !str.equals("dso_lock") && !str.equals("dso_deps") && !str.equals("dso_manifest")) {
                boolean z = false;
                for (int i = 0; !z && i < bVarArr.length; i++) {
                    if (bVarArr[i].a.equals(str)) {
                        z = true;
                    }
                }
                if (!z) {
                    File file = new File(this.a, str);
                    Log.v("fb-UnpackingSoSource", "deleting unaccounted-for file " + file);
                    SysUtil.c(file);
                }
            }
        }
    }

    private void i(d dVar, byte[] bArr) throws IOException {
        Log.i("fb-UnpackingSoSource", "extracting DSO " + dVar.a.a);
        try {
            if (!this.a.setWritable(true)) {
                throw new IOException("cannot make directory writable for us: " + this.a);
            }
            j(dVar, bArr);
            if (this.a.setWritable(false)) {
                return;
            }
            Log.w("fb-UnpackingSoSource", "error removing " + this.a.getCanonicalPath() + " write permission");
        } catch (Throwable th) {
            if (!this.a.setWritable(false)) {
                Log.w("fb-UnpackingSoSource", "error removing " + this.a.getCanonicalPath() + " write permission");
            }
            throw th;
        }
    }

    private void j(d dVar, byte[] bArr) throws IOException {
        RandomAccessFile randomAccessFile;
        File file = new File(this.a, dVar.a.a);
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                if (file.exists() && !file.setWritable(true)) {
                    Log.w("fb-UnpackingSoSource", "error adding write permission to: " + file);
                }
                try {
                    randomAccessFile = new RandomAccessFile(file, "rw");
                } catch (IOException e2) {
                    Log.w("fb-UnpackingSoSource", "error overwriting " + file + " trying to delete and start over", e2);
                    SysUtil.c(file);
                    randomAccessFile = new RandomAccessFile(file, "rw");
                }
                randomAccessFile2 = randomAccessFile;
                int iAvailable = dVar.f3232b.available();
                if (iAvailable > 1) {
                    SysUtil.d(randomAccessFile2.getFD(), iAvailable);
                }
                SysUtil.a(randomAccessFile2, dVar.f3232b, Integer.MAX_VALUE, bArr);
                randomAccessFile2.setLength(randomAccessFile2.getFilePointer());
                if (!file.setExecutable(true, false)) {
                    throw new IOException("cannot make file executable: " + file);
                }
                if (!file.setWritable(false)) {
                    Log.w("fb-UnpackingSoSource", "error removing " + file + " write permission");
                }
                randomAccessFile2.close();
            } catch (Throwable th) {
                if (!file.setWritable(false)) {
                    Log.w("fb-UnpackingSoSource", "error removing " + file + " write permission");
                }
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                }
                throw th;
            }
        } catch (IOException e3) {
            SysUtil.c(file);
            throw e3;
        }
    }

    private Object l(String str) {
        Object obj;
        synchronized (this.f3228e) {
            obj = this.f3228e.get(str);
            if (obj == null) {
                obj = new Object();
                this.f3228e.put(str, obj);
            }
        }
        return obj;
    }

    public static File m(Context context, String str) {
        return new File(context.getApplicationInfo().dataDir + "/" + str);
    }

    private boolean p(g gVar, int i, byte[] bArr) throws IOException {
        byte b2;
        File file = new File(this.a, "dso_state");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            b2 = randomAccessFile.readByte();
            if (b2 != 1) {
                Log.v("fb-UnpackingSoSource", "dso store " + this.a + " regeneration interrupted: wiping clean");
                b2 = 0;
            }
        } catch (EOFException unused) {
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
        randomAccessFile.close();
        File file2 = new File(this.a, "dso_deps");
        c cVarA = null;
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
        try {
            int length = (int) randomAccessFile2.length();
            byte[] bArr2 = new byte[length];
            if (randomAccessFile2.read(bArr2) != length) {
                Log.v("fb-UnpackingSoSource", "short read of so store deps file: marking unclean");
                b2 = 0;
            }
            if (!Arrays.equals(bArr2, bArr)) {
                Log.v("fb-UnpackingSoSource", "deps mismatch on deps store: regenerating");
                b2 = 0;
            }
            if (b2 == 0 || (i & 2) != 0) {
                Log.v("fb-UnpackingSoSource", "so store dirty: regenerating");
                s(file, (byte) 0);
                f fVarN = n();
                try {
                    cVarA = fVarN.a();
                    e eVarB = fVarN.b();
                    try {
                        q(b2, cVarA, eVarB);
                        if (eVarB != null) {
                            eVarB.close();
                        }
                        if (fVarN != null) {
                            fVarN.close();
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            if (eVarB != null) {
                                try {
                                    eVarB.close();
                                } catch (Throwable th6) {
                                    th4.addSuppressed(th6);
                                }
                            }
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        throw th7;
                    } catch (Throwable th8) {
                        if (fVarN != null) {
                            try {
                                fVarN.close();
                            } catch (Throwable th9) {
                                th7.addSuppressed(th9);
                            }
                        }
                        throw th8;
                    }
                }
            }
            c cVar = cVarA;
            randomAccessFile2.close();
            if (cVar == null) {
                return false;
            }
            a aVar = new a(file2, bArr, cVar, file, gVar);
            if ((i & 1) != 0) {
                new Thread(aVar, "SoSync:" + this.a.getName()).start();
            } else {
                aVar.run();
            }
            return true;
        } catch (Throwable th10) {
            try {
                throw th10;
            } catch (Throwable th11) {
                try {
                    randomAccessFile2.close();
                } catch (Throwable th12) {
                    th10.addSuppressed(th12);
                }
                throw th11;
            }
        }
    }

    private void q(byte b2, c cVar, e eVar) throws IOException {
        c cVarA;
        Log.v("fb-UnpackingSoSource", "regenerating DSO store " + getClass().getName());
        RandomAccessFile randomAccessFile = new RandomAccessFile(new File(this.a, "dso_manifest"), "rw");
        try {
            if (b2 == 1) {
                try {
                    cVarA = c.a(randomAccessFile);
                } catch (Exception e2) {
                    Log.i("fb-UnpackingSoSource", "error reading existing DSO manifest", e2);
                    cVarA = null;
                }
            } else {
                cVarA = null;
            }
            if (cVarA == null) {
                cVarA = new c(new b[0]);
            }
            h(cVar.a);
            byte[] bArr = new byte[32768];
            while (eVar.a()) {
                d dVarB = eVar.b();
                boolean z = true;
                int i = 0;
                while (z) {
                    try {
                        if (i >= cVarA.a.length) {
                            break;
                        }
                        if (cVarA.a[i].a.equals(dVarB.a.a) && cVarA.a[i].f3231b.equals(dVarB.a.f3231b)) {
                            z = false;
                        }
                        i++;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            if (dVarB != null) {
                                try {
                                    dVarB.close();
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                }
                            }
                            throw th2;
                        }
                    }
                }
                if (z) {
                    i(dVarB, bArr);
                }
                if (dVarB != null) {
                    dVarB.close();
                }
            }
            randomAccessFile.close();
            Log.v("fb-UnpackingSoSource", "Finished regenerating DSO store " + getClass().getName());
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th6) {
                    th4.addSuppressed(th6);
                }
                throw th5;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void s(File file, byte b2) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            randomAccessFile.seek(0L);
            randomAccessFile.write(b2);
            randomAccessFile.setLength(randomAccessFile.getFilePointer());
            randomAccessFile.getFD().sync();
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    @Override // com.facebook.soloader.c, com.facebook.soloader.k
    public int a(String str, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        int iF;
        synchronized (l(str)) {
            iF = f(str, i, this.a, threadPolicy);
        }
        return iF;
    }

    @Override // com.facebook.soloader.k
    protected void b(int i) throws IOException {
        SysUtil.j(this.a);
        g gVarA = g.a(new File(this.a, "dso_lock"));
        try {
            Log.v("fb-UnpackingSoSource", "locked dso store " + this.a);
            if (p(gVarA, i, k())) {
                gVarA = null;
            } else {
                Log.i("fb-UnpackingSoSource", "dso store is up-to-date: " + this.a);
            }
        } finally {
            if (gVarA != null) {
                Log.v("fb-UnpackingSoSource", "releasing dso store lock for " + this.a);
                gVarA.close();
            } else {
                Log.v("fb-UnpackingSoSource", "not releasing dso store lock for " + this.a + " (syncer thread started)");
            }
        }
    }

    protected byte[] k() throws IOException {
        Parcel parcelObtain = Parcel.obtain();
        f fVarN = n();
        try {
            b[] bVarArr = fVarN.a().a;
            parcelObtain.writeByte((byte) 1);
            parcelObtain.writeInt(bVarArr.length);
            for (int i = 0; i < bVarArr.length; i++) {
                parcelObtain.writeString(bVarArr[i].a);
                parcelObtain.writeString(bVarArr[i].f3231b);
            }
            if (fVarN != null) {
                fVarN.close();
            }
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            return bArrMarshall;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (fVarN != null) {
                    try {
                        fVarN.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    protected abstract f n() throws IOException;

    protected synchronized void o(String str) throws IOException {
        synchronized (l(str)) {
            this.d = str;
            b(2);
        }
    }

    public void r(String[] strArr) {
    }
}
