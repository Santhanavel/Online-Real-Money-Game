package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.zip.ZipEntry;

/* JADX INFO: compiled from: ApkSoSource.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends f {
    private final int h;

    /* JADX INFO: renamed from: com.facebook.soloader.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApkSoSource.java */
    protected class C0203a extends f.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private File f3221e;
        private final int f;

        C0203a(f fVar) throws IOException {
            super(fVar);
            this.f3221e = new File(a.this.c.getApplicationInfo().nativeLibraryDir);
            this.f = a.this.h;
        }

        @Override // com.facebook.soloader.f.c
        protected boolean l(ZipEntry zipEntry, String str) {
            String str2;
            String name = zipEntry.getName();
            boolean z = false;
            if (str.equals(a.this.d)) {
                a.this.d = null;
                str2 = String.format("allowing consideration of corrupted lib %s", str);
            } else if ((this.f & 1) == 0) {
                str2 = "allowing consideration of " + name + ": self-extraction preferred";
            } else {
                File file = new File(this.f3221e, str);
                if (file.isFile()) {
                    long length = file.length();
                    long size = zipEntry.getSize();
                    if (length != size) {
                        str2 = String.format("allowing consideration of %s: sysdir file length is %s, but the file is %s bytes long in the APK", file, Long.valueOf(length), Long.valueOf(size));
                    } else {
                        str2 = "not allowing consideration of " + name + ": deferring to libdir";
                    }
                    Log.d("ApkSoSource", str2);
                    return z;
                }
                str2 = String.format("allowing considering of %s: %s not in system lib dir", name, str);
            }
            z = true;
            Log.d("ApkSoSource", str2);
            return z;
        }
    }

    public a(Context context, File file, String str, int i) {
        super(context, str, file, "^lib/([^/]+)/([^/]+\\.so)$");
        this.h = i;
    }

    @Override // com.facebook.soloader.m
    protected byte[] k() throws IOException {
        File canonicalFile = this.f.getCanonicalFile();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeByte((byte) 2);
            parcelObtain.writeString(canonicalFile.getPath());
            parcelObtain.writeLong(canonicalFile.lastModified());
            parcelObtain.writeInt(SysUtil.g(this.c));
            if ((this.h & 1) == 0) {
                parcelObtain.writeByte((byte) 0);
                return parcelObtain.marshall();
            }
            String str = this.c.getApplicationInfo().nativeLibraryDir;
            if (str == null) {
                parcelObtain.writeByte((byte) 1);
                return parcelObtain.marshall();
            }
            File canonicalFile2 = new File(str).getCanonicalFile();
            if (!canonicalFile2.exists()) {
                parcelObtain.writeByte((byte) 1);
                return parcelObtain.marshall();
            }
            parcelObtain.writeByte((byte) 2);
            parcelObtain.writeString(canonicalFile2.getPath());
            parcelObtain.writeLong(canonicalFile2.lastModified());
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.facebook.soloader.m
    protected m.f n() throws IOException {
        return new C0203a(this);
    }
}
