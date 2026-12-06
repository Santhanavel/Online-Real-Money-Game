package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: FileBackedNativeSessionFile.java */
/* JADX INFO: loaded from: classes2.dex */
class x implements b0 {
    private final File a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4547b;
    private final String c;

    x(String str, String str2, File file) {
        this.f4547b = str;
        this.c = str2;
        this.a = file;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private byte[] d() {
        byte[] bArr = new byte[8192];
        try {
            InputStream inputStreamB = b();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    if (inputStreamB == null) {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        if (inputStreamB != null) {
                            inputStreamB.close();
                        }
                        return null;
                    }
                    while (true) {
                        try {
                            int i = inputStreamB.read(bArr);
                            if (i <= 0) {
                                break;
                            }
                            gZIPOutputStream.write(bArr, 0, i);
                        } catch (Throwable th) {
                            try {
                                gZIPOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th;
                    }
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    if (inputStreamB != null) {
                        inputStreamB.close();
                    }
                    return byteArray;
                } catch (Throwable th4) {
                    byteArrayOutputStream.close();
                    throw th4;
                }
            } catch (Throwable th5) {
                if (inputStreamB != null) {
                    try {
                        inputStreamB.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                }
                throw th5;
            }
            if (inputStreamB != null) {
                inputStreamB.close();
            }
            throw th5;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.common.b0
    public String a() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.b0
    public InputStream b() {
        if (this.a.exists() && this.a.isFile()) {
            try {
                return new FileInputStream(this.a);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.common.b0
    public CrashlyticsReport.d.b c() {
        byte[] bArrD = d();
        if (bArrD == null) {
            return null;
        }
        CrashlyticsReport.d.b.a aVarA = CrashlyticsReport.d.b.a();
        aVarA.b(bArrD);
        aVarA.c(this.f4547b);
        return aVarA.a();
    }
}
