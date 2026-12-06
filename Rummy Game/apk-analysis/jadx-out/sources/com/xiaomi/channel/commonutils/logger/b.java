package com.xiaomi.channel.commonutils.logger;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.xiaomi.push.l;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    private static int a = 2;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Context f29a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static boolean f35a = false;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static boolean f36b = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f32a = "XMPush-" + Process.myPid();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static LoggerInterface f30a = new a();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final HashMap<Integer, Long> f33a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap<Integer, String> f5340b = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Integer f31a = -1;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static AtomicInteger f34a = new AtomicInteger(1);

    static class a implements LoggerInterface {
        private String a = b.f32a;

        a() {
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str) {
            Log.v(this.a, str);
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str, Throwable th) {
            Log.v(this.a, str, th);
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void setTag(String str) {
            this.a = str;
        }
    }

    public static int a() {
        return a;
    }

    public static Integer a(String str) {
        if (a > 1) {
            return f31a;
        }
        Integer numValueOf = Integer.valueOf(f34a.incrementAndGet());
        f33a.put(numValueOf, Long.valueOf(System.currentTimeMillis()));
        f5340b.put(numValueOf, str);
        f30a.log(str + " starts");
        return numValueOf;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m27a(String str) {
        return b() + str;
    }

    public static String a(String str, String str2) {
        return "[" + str + "] " + str2;
    }

    public static void a(int i) {
        if (i < 0 || i > 5) {
            a(2, "set log level as " + i);
        }
        a = i;
    }

    public static void a(int i, String str) {
        if (i >= a) {
            f30a.log(str);
        }
    }

    public static void a(int i, String str, Throwable th) {
        if (i >= a) {
            f30a.log(str, th);
        }
    }

    public static void a(int i, Throwable th) {
        if (i >= a) {
            f30a.log("", th);
        }
    }

    public static void a(Context context) {
        f29a = context;
        if (l.m439a(context)) {
            f35a = true;
        }
        if (l.m438a()) {
            f36b = true;
        }
    }

    public static void a(LoggerInterface loggerInterface) {
        f30a = loggerInterface;
    }

    public static void a(Integer num) {
        if (a > 1 || !f33a.containsKey(num)) {
            return;
        }
        long jLongValue = f33a.remove(num).longValue();
        String strRemove = f5340b.remove(num);
        long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
        f30a.log(strRemove + " ends in " + jCurrentTimeMillis + " ms");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m28a(String str) {
        a(2, m27a(str));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m29a(String str, String str2) {
        a(2, b(str, str2));
    }

    public static void a(String str, Throwable th) {
        a(4, m27a(str), th);
    }

    public static void a(Throwable th) {
        a(4, th);
    }

    private static String b() {
        return "[Tid:" + Thread.currentThread().getId() + "] ";
    }

    private static String b(String str, String str2) {
        return b() + a(str, str2);
    }

    public static void b(String str) {
        a(0, m27a(str));
    }

    public static void c(String str) {
        a(1, m27a(str));
    }

    public static void d(String str) {
        a(4, m27a(str));
    }

    public static void e(String str) {
        if (!f35a) {
            Log.w(f32a, m27a(str));
            if (f36b) {
                return;
            }
        }
        m28a(str);
    }
}
