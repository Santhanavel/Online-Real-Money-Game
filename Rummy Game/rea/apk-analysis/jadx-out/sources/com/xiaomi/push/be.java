package com.xiaomi.push;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.xiaomi.channel.commonutils.logger.LoggerInterface;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class be implements LoggerInterface {
    private static volatile be a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f131a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5363b;
    private String c = "";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final SimpleDateFormat f129a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aaa");

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static String f128a = "/MiPushLog";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static List<Pair<String, Throwable>> f130a = Collections.synchronizedList(new ArrayList());

    private be(Context context) {
        this.f131a = context;
        if (context.getApplicationContext() != null) {
            this.f131a = context.getApplicationContext();
        }
        this.f5363b = this.f131a.getPackageName() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Process.myPid();
        HandlerThread handlerThread = new HandlerThread("Log2FileHandlerThread");
        handlerThread.start();
        this.f132a = new Handler(handlerThread.getLooper());
    }

    public static be a(Context context) {
        if (a == null) {
            synchronized (be.class) {
                if (a == null) {
                    a = new be(context);
                }
            }
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m133a() throws Throwable {
        RandomAccessFile randomAccessFile;
        FileLock fileLockLock;
        File externalFilesDir;
        BufferedWriter bufferedWriter = null;
        try {
            try {
                try {
                    if (TextUtils.isEmpty(this.c) && (externalFilesDir = this.f131a.getExternalFilesDir(null)) != null) {
                        this.c = externalFilesDir.getAbsolutePath() + "";
                    }
                    File file = new File(this.c + f128a);
                    if ((!file.exists() || !file.isDirectory()) && !file.mkdirs()) {
                        Log.w(this.f5363b, "Create mipushlog directory fail.");
                        return;
                    }
                    File file2 = new File(file, "log.lock");
                    if (!file2.exists() || file2.isDirectory()) {
                        file2.createNewFile();
                    }
                    randomAccessFile = new RandomAccessFile(file2, "rw");
                    try {
                        fileLockLock = randomAccessFile.getChannel().lock();
                        try {
                            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(new File(file, "log1.txt"), true)));
                            while (!f130a.isEmpty()) {
                                try {
                                    Pair<String, Throwable> pairRemove = f130a.remove(0);
                                    String str = (String) pairRemove.first;
                                    if (pairRemove.second != null) {
                                        str = (str + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE) + Log.getStackTraceString((Throwable) pairRemove.second);
                                    }
                                    bufferedWriter2.write(str + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                                } catch (Exception e2) {
                                    e = e2;
                                    bufferedWriter = bufferedWriter2;
                                    Log.e(this.f5363b, "", e);
                                    if (bufferedWriter != null) {
                                        try {
                                            bufferedWriter.close();
                                        } catch (IOException e3) {
                                            Log.e(this.f5363b, "", e3);
                                        }
                                    }
                                    if (fileLockLock != null && fileLockLock.isValid()) {
                                        try {
                                            fileLockLock.release();
                                        } catch (IOException e4) {
                                            Log.e(this.f5363b, "", e4);
                                        }
                                    }
                                    if (randomAccessFile == null) {
                                        return;
                                    } else {
                                        randomAccessFile.close();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedWriter = bufferedWriter2;
                                    if (bufferedWriter != null) {
                                        try {
                                            bufferedWriter.close();
                                        } catch (IOException e5) {
                                            Log.e(this.f5363b, "", e5);
                                        }
                                    }
                                    if (fileLockLock != null && fileLockLock.isValid()) {
                                        try {
                                            fileLockLock.release();
                                        } catch (IOException e6) {
                                            Log.e(this.f5363b, "", e6);
                                        }
                                    }
                                    if (randomAccessFile == null) {
                                        throw th;
                                    }
                                    try {
                                        randomAccessFile.close();
                                        throw th;
                                    } catch (IOException e7) {
                                        Log.e(this.f5363b, "", e7);
                                        throw th;
                                    }
                                }
                            }
                            bufferedWriter2.flush();
                            bufferedWriter2.close();
                            File file3 = new File(file, "log1.txt");
                            if (file3.length() >= Config.DEFAULT_MAX_FILE_LENGTH) {
                                File file4 = new File(file, "log0.txt");
                                if (file4.exists() && file4.isFile()) {
                                    file4.delete();
                                }
                                file3.renameTo(file4);
                            }
                            if (0 != 0) {
                                try {
                                    bufferedWriter.close();
                                } catch (IOException e8) {
                                    Log.e(this.f5363b, "", e8);
                                }
                            }
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException e9) {
                                    Log.e(this.f5363b, "", e9);
                                }
                            }
                            randomAccessFile.close();
                        } catch (Exception e10) {
                            e = e10;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        fileLockLock = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileLockLock = null;
                    }
                } catch (IOException e12) {
                    Log.e(this.f5363b, "", e12);
                }
            } catch (Exception e13) {
                e = e13;
                fileLockLock = null;
                randomAccessFile = null;
            } catch (Throwable th3) {
                th = th3;
                fileLockLock = null;
                randomAccessFile = null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public final void log(String str) {
        log(str, null);
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public final void log(String str, Throwable th) {
        this.f132a.post(new bf(this, str, th));
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public final void setTag(String str) {
        this.f5363b = str;
    }
}
