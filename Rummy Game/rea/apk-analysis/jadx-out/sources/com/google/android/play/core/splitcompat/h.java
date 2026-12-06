package com.google.android.play.core.splitcompat;

import android.util.Log;
import com.google.android.play.core.internal.b1;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
final class h implements j {
    final /* synthetic */ Set a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ r f4409b;
    final /* synthetic */ ZipFile c;

    h(Set set, r rVar, ZipFile zipFile) {
        this.a = set;
        this.f4409b = rVar;
        this.c = zipFile;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.play.core.splitcompat.j
    public final void a(k kVar, File file, boolean z) throws IOException {
        this.a.add(file);
        if (z) {
            return;
        }
        Log.i("SplitCompat", String.format("NativeLibraryExtractor: split '%s' has native library '%s' that does not exist; extracting from '%s!%s' to '%s'", this.f4409b.b(), kVar.a, this.f4409b.a().getAbsolutePath(), kVar.f4410b.getName(), file.getAbsolutePath()));
        ZipFile zipFile = this.c;
        ZipEntry zipEntry = kVar.f4410b;
        int i = l.c;
        byte[] bArr = new byte[4096];
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            while (true) {
                try {
                    int i2 = inputStream.read(bArr);
                    if (i2 <= 0) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i2);
                    }
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        b1.a(th, th2);
                    }
                    throw th;
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th3) {
                        b1.a(th, th3);
                    }
                }
                throw th;
            }
            fileOutputStream.close();
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Throwable th4) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th4;
        }
    }
}
