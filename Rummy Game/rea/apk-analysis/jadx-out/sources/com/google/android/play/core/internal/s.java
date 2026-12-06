package com.google.android.play.core.internal;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements com.google.android.play.core.splitinstall.f {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.splitcompat.d f4394b;
    private final t c;
    private final Executor d;

    public s(Context context, Executor executor, t tVar, com.google.android.play.core.splitcompat.d dVar, com.google.android.play.core.splitcompat.q qVar) {
        this.a = context;
        this.f4394b = dVar;
        this.c = tVar;
        this.d = executor;
    }

    static /* synthetic */ void c(s sVar, com.google.android.play.core.splitinstall.d dVar) {
        try {
            if (com.google.android.play.core.splitcompat.a.a(com.google.android.play.core.splitcompat.q.c(sVar.a))) {
                Log.i("SplitCompat", "Splits installed.");
                dVar.a();
            } else {
                Log.e("SplitCompat", "Emulating splits failed.");
                dVar.a(-12);
            }
        } catch (Exception e2) {
            Log.e("SplitCompat", "Error emulating splits.", e2);
            dVar.a(-12);
        }
    }

    static /* synthetic */ void d(s sVar, List list, com.google.android.play.core.splitinstall.d dVar) {
        Integer numE = sVar.e(list);
        if (numE == null) {
            return;
        }
        if (numE.intValue() == 0) {
            dVar.b();
        } else {
            dVar.a(numE.intValue());
        }
    }

    private final Integer e(List<Intent> list) {
        FileLock fileLockTryLock;
        try {
            FileChannel channel = new RandomAccessFile(this.f4394b.f(), "rw").getChannel();
            Integer numValueOf = null;
            try {
                try {
                    fileLockTryLock = channel.tryLock();
                } catch (OverlappingFileLockException unused) {
                    fileLockTryLock = null;
                }
                if (fileLockTryLock != null) {
                    int i = 0;
                    try {
                        Log.i("SplitCompat", "Copying splits.");
                        for (Intent intent : list) {
                            String stringExtra = intent.getStringExtra("split_id");
                            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.a.getContentResolver().openAssetFileDescriptor(intent.getData(), "r");
                            File fileB = this.f4394b.b(stringExtra);
                            if ((fileB.exists() && fileB.length() != assetFileDescriptorOpenAssetFileDescriptor.getLength()) || !fileB.exists()) {
                                if (this.f4394b.c(stringExtra).exists()) {
                                    continue;
                                } else {
                                    BufferedInputStream bufferedInputStream = new BufferedInputStream(assetFileDescriptorOpenAssetFileDescriptor.createInputStream());
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(fileB);
                                        try {
                                            byte[] bArr = new byte[4096];
                                            while (true) {
                                                int i2 = bufferedInputStream.read(bArr);
                                                if (i2 <= 0) {
                                                    break;
                                                }
                                                fileOutputStream.write(bArr, 0, i2);
                                                try {
                                                    bufferedInputStream.close();
                                                } catch (Throwable th) {
                                                    b1.a(th, th);
                                                }
                                                throw th;
                                            }
                                            fileOutputStream.close();
                                            bufferedInputStream.close();
                                        } catch (Throwable th2) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (Throwable th3) {
                                                b1.a(th2, th3);
                                            }
                                            throw th2;
                                        }
                                    } catch (Throwable th4) {
                                        bufferedInputStream.close();
                                        throw th4;
                                    }
                                }
                            }
                        }
                        Log.i("SplitCompat", "Splits copied.");
                        try {
                            if (this.c.a()) {
                                Log.i("SplitCompat", "Splits verified.");
                            } else {
                                Log.e("SplitCompat", "Split verification failed.");
                                i = -11;
                            }
                        } catch (Exception e2) {
                            Log.e("SplitCompat", "Error verifying splits.", e2);
                        }
                    } catch (Exception e3) {
                        Log.e("SplitCompat", "Error copying splits.", e3);
                        i = -13;
                    }
                    numValueOf = Integer.valueOf(i);
                    fileLockTryLock.release();
                }
                if (channel != null) {
                    channel.close();
                }
                return numValueOf;
            } catch (Throwable th5) {
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (Throwable th6) {
                        b1.a(th5, th6);
                    }
                }
                throw th5;
            }
        } catch (Exception e4) {
            Log.e("SplitCompat", "Error locking files.", e4);
            return -13;
        }
    }

    @Override // com.google.android.play.core.splitinstall.f
    public final void a(List<Intent> list, com.google.android.play.core.splitinstall.d dVar) {
        if (!com.google.android.play.core.splitcompat.a.b()) {
            throw new IllegalStateException("Ingestion should only be called in SplitCompat mode.");
        }
        this.d.execute(new r(this, list, dVar));
    }
}
