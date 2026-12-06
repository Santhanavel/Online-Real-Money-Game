package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SequenceInputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes2.dex */
final class q0 {
    private static final com.google.android.play.core.internal.g f = new com.google.android.play.core.internal.g("ExtractChunkTaskHandler");
    private final byte[] a = new byte[8192];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f4346b;
    private final com.google.android.play.core.internal.c1<j3> c;
    private final com.google.android.play.core.internal.c1<u> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w0 f4347e;

    q0(a0 a0Var, com.google.android.play.core.internal.c1<j3> c1Var, com.google.android.play.core.internal.c1<u> c1Var2, w0 w0Var) {
        this.f4346b = a0Var;
        this.c = c1Var;
        this.d = c1Var2;
        this.f4347e = w0Var;
    }

    private final File b(p0 p0Var) {
        File fileV = this.f4346b.v(p0Var.f4331b, p0Var.c, p0Var.d, p0Var.f4342e);
        if (!fileV.exists()) {
            fileV.mkdirs();
        }
        return fileV;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x017a  */
    public final void a(p0 p0Var) {
        InputStream sequenceInputStream;
        r2 r2VarA;
        File fileJ;
        long length;
        int iMin;
        int iMax;
        long j;
        l2 l2Var = new l2(this.f4346b, p0Var.f4331b, p0Var.c, p0Var.d, p0Var.f4342e);
        File fileC = this.f4346b.C(p0Var.f4331b, p0Var.c, p0Var.d, p0Var.f4342e);
        if (!fileC.exists()) {
            fileC.mkdirs();
        }
        try {
            InputStream inputStream = p0Var.k;
            InputStream gZIPInputStream = p0Var.f != 1 ? inputStream : new GZIPInputStream(inputStream, 8192);
            try {
                if (p0Var.g > 0) {
                    k2 k2VarE = l2Var.e();
                    int iE = k2VarE.e();
                    int i = p0Var.g;
                    if (iE != i - 1) {
                        throw new s0(String.format("Trying to resume with chunk number %s when previously processed chunk was number %s.", Integer.valueOf(i), Integer.valueOf(k2VarE.e())), p0Var.a);
                    }
                    int iA = k2VarE.a();
                    if (iA == 1) {
                        f.a("Resuming zip entry from last chunk during file %s.", k2VarE.b());
                        File file = new File(k2VarE.b());
                        if (!file.exists()) {
                            throw new s0("Partial file specified in checkpoint does not exist. Corrupt directory.", p0Var.a);
                        }
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                        randomAccessFile.seek(k2VarE.c());
                        long jD = k2VarE.d();
                        while (true) {
                            iMin = (int) Math.min(jD, 8192L);
                            iMax = Math.max(gZIPInputStream.read(this.a, 0, iMin), 0);
                            if (iMax > 0) {
                                randomAccessFile.write(this.a, 0, iMax);
                            }
                            j = jD - ((long) iMax);
                            if (j <= 0 || iMax <= 0) {
                                break;
                                break;
                            }
                            jD = j;
                        }
                        long length2 = randomAccessFile.length();
                        randomAccessFile.close();
                        if (iMax != iMin) {
                            f.a("Chunk has ended while resuming the previous chunks file content.", new Object[0]);
                            l2Var.a(file.getCanonicalPath(), length2, j, p0Var.g);
                        } else {
                            sequenceInputStream = gZIPInputStream;
                        }
                    } else if (iA == 2) {
                        f.a("Resuming zip entry from last chunk during local file header.", new Object[0]);
                        File fileB = this.f4346b.B(p0Var.f4331b, p0Var.c, p0Var.d, p0Var.f4342e);
                        if (!fileB.exists()) {
                            throw new s0("Checkpoint extension file not found.", p0Var.a);
                        }
                        sequenceInputStream = new SequenceInputStream(new FileInputStream(fileB), gZIPInputStream);
                    } else {
                        if (iA != 3) {
                            throw new s0(String.format("Slice checkpoint file corrupt. Unexpected FileExtractionStatus %s.", Integer.valueOf(k2VarE.a())), p0Var.a);
                        }
                        f.a("Resuming central directory from last chunk.", new Object[0]);
                        l2Var.f(gZIPInputStream, k2VarE.c());
                        if (!p0Var.a()) {
                            throw new s0("Chunk has ended twice during central directory. This should not be possible with chunk sizes of 50MB.", p0Var.a);
                        }
                    }
                    sequenceInputStream = null;
                } else {
                    sequenceInputStream = gZIPInputStream;
                }
                if (sequenceInputStream != null) {
                    j0 j0Var = new j0(sequenceInputStream);
                    File fileB2 = b(p0Var);
                    do {
                        r2VarA = j0Var.a();
                        if (!r2VarA.g() && !j0Var.c()) {
                            if (!r2VarA.c() || r2VarA.b()) {
                                l2Var.h(r2VarA.i(), j0Var);
                            } else {
                                l2Var.g(r2VarA.i());
                                File file2 = new File(fileB2, r2VarA.d());
                                file2.getParentFile().mkdirs();
                                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                int i2 = j0Var.read(this.a);
                                while (i2 > 0) {
                                    fileOutputStream.write(this.a, 0, i2);
                                    i2 = j0Var.read(this.a);
                                }
                                fileOutputStream.close();
                            }
                        }
                        if (j0Var.b()) {
                            break;
                        }
                    } while (!j0Var.c());
                    if (j0Var.c()) {
                        f.a("Writing central directory metadata.", new Object[0]);
                        l2Var.h(r2VarA.i(), sequenceInputStream);
                    }
                    if (!p0Var.a()) {
                        if (r2VarA.g()) {
                            f.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                            l2Var.b(r2VarA.i(), p0Var.g);
                        } else if (j0Var.c()) {
                            f.a("Writing slice checkpoint for central directory.", new Object[0]);
                            l2Var.c(p0Var.g);
                        } else {
                            if (r2VarA.f() == 0) {
                                f.a("Writing slice checkpoint for partial file.", new Object[0]);
                                fileJ = new File(b(p0Var), r2VarA.d());
                                length = r2VarA.e() - j0Var.f();
                                if (fileJ.length() != length) {
                                    throw new s0("Partial file is of unexpected size.");
                                }
                            } else {
                                f.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                fileJ = l2Var.j();
                                length = fileJ.length();
                            }
                            l2Var.a(fileJ.getCanonicalPath(), length, j0Var.f(), p0Var.g);
                        }
                    }
                }
                gZIPInputStream.close();
                if (p0Var.a()) {
                    try {
                        l2Var.d(p0Var.g);
                    } catch (IOException e2) {
                        f.b("Writing extraction finished checkpoint failed with %s.", e2.getMessage());
                        throw new s0("Writing extraction finished checkpoint failed.", e2, p0Var.a);
                    }
                }
                f.d("Extraction finished for chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(p0Var.g), p0Var.f4342e, p0Var.f4331b, Integer.valueOf(p0Var.a));
                this.c.a().c(p0Var.a, p0Var.f4331b, p0Var.f4342e, p0Var.g);
                try {
                    p0Var.k.close();
                } catch (IOException unused) {
                    f.e("Could not close file for chunk %s of slice %s of pack %s.", Integer.valueOf(p0Var.g), p0Var.f4342e, p0Var.f4331b);
                }
                if (p0Var.j == 3) {
                    u uVarA = this.d.a();
                    String str = p0Var.f4331b;
                    long j2 = p0Var.i;
                    uVarA.f(AssetPackState.b(str, 3, 0, j2, j2, this.f4347e.c(str, p0Var), 1));
                }
            } catch (Throwable th) {
                try {
                    gZIPInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    com.google.android.play.core.internal.b1.a(th, th2);
                    throw th;
                }
            }
        } catch (IOException e3) {
            f.b("IOException during extraction %s.", e3.getMessage());
            throw new s0(String.format("Error extracting chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(p0Var.g), p0Var.f4342e, p0Var.f4331b, Integer.valueOf(p0Var.a)), e3, p0Var.a);
        }
    }
}
