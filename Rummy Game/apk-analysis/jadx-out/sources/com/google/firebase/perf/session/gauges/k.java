package com.google.firebase.perf.session.gauges;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.google.firebase.perf.util.StorageUnit;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: GaugeMetadataManager.java */
/* JADX INFO: loaded from: classes2.dex */
class k {
    private static final com.google.firebase.perf.g.a f = com.google.firebase.perf.g.a.e();
    private final Runtime a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ActivityManager f4869b;
    private final ActivityManager.MemoryInfo c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f4870e;

    k(Context context) {
        this(Runtime.getRuntime(), context);
    }

    private String a() {
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = this.f4869b.getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return this.f4870e.getPackageName();
    }

    public int b() {
        return Build.VERSION.SDK_INT >= 16 ? com.google.firebase.perf.util.i.c(StorageUnit.BYTES.toKilobytes(this.c.totalMem)) : f("/proc/meminfo");
    }

    public int c() {
        return com.google.firebase.perf.util.i.c(StorageUnit.BYTES.toKilobytes(this.a.maxMemory()));
    }

    public int d() {
        return com.google.firebase.perf.util.i.c(StorageUnit.MEGABYTES.toKilobytes(this.f4869b.getMemoryClass()));
    }

    public String e() {
        return this.d;
    }

    int f(String str) {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
            do {
                try {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return 0;
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } while (!line.startsWith("MemTotal"));
            Matcher matcher = Pattern.compile("\\d+").matcher(line);
            int i = matcher.find() ? Integer.parseInt(matcher.group()) : 0;
            bufferedReader.close();
            return i;
        } catch (IOException e2) {
            f.j("Unable to read '" + str + "' file: " + e2.getMessage());
        } catch (NumberFormatException e3) {
            f.j("Unable to parse '" + str + "' file: " + e3.getMessage());
        }
    }

    k(Runtime runtime, Context context) {
        this.a = runtime;
        this.f4870e = context;
        this.f4869b = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.c = memoryInfo;
        this.f4869b.getMemoryInfo(memoryInfo);
        this.d = a();
    }
}
