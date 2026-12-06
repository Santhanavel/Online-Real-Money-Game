package org.webrtc;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class Logging {
    private static final Logger a = a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f6812b;
    private static y0 c;
    private static Severity d;

    public enum Severity {
        LS_VERBOSE,
        LS_INFO,
        LS_WARNING,
        LS_ERROR,
        LS_NONE
    }

    @Deprecated
    public enum TraceLevel {
        TRACE_NONE(0),
        TRACE_STATEINFO(1),
        TRACE_WARNING(2),
        TRACE_ERROR(4),
        TRACE_CRITICAL(8),
        TRACE_APICALL(16),
        TRACE_DEFAULT(255),
        TRACE_MODULECALL(32),
        TRACE_MEMORY(256),
        TRACE_TIMER(512),
        TRACE_STREAM(1024),
        TRACE_DEBUG(2048),
        TRACE_INFO(4096),
        TRACE_TERSEINFO(8192),
        TRACE_ALL(65535);

        public final int level;

        TraceLevel(int i) {
            this.level = i;
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Severity.values().length];
            a = iArr;
            try {
                iArr[Severity.LS_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Severity.LS_WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Severity.LS_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static Logger a() {
        Logger logger = Logger.getLogger("org.webrtc.Logging");
        logger.setLevel(Level.ALL);
        return logger;
    }

    public static void b(String str, String str2) {
        h(Severity.LS_INFO, str, str2);
    }

    static void c() {
        c = null;
    }

    public static void d(String str, String str2) {
        h(Severity.LS_ERROR, str, str2);
    }

    public static void e(String str, String str2, Throwable th) {
        h(Severity.LS_ERROR, str, str2);
        h(Severity.LS_ERROR, str, th.toString());
        h(Severity.LS_ERROR, str, f(th));
    }

    private static String f(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    static void g(y0 y0Var, Severity severity) {
        if (y0Var != null) {
            c = y0Var;
            d = severity;
        }
    }

    public static void h(Severity severity, String str, String str2) {
        Level level;
        if (str == null || str2 == null) {
            throw new IllegalArgumentException("Logging tag or message may not be null.");
        }
        if (c != null) {
            if (severity.ordinal() < d.ordinal()) {
                return;
            }
            c.a(str2, severity, str);
            return;
        }
        if (f6812b) {
            nativeLog(severity.ordinal(), str, str2);
            return;
        }
        int i = a.a[severity.ordinal()];
        if (i == 1) {
            level = Level.SEVERE;
        } else if (i != 2) {
            level = i != 3 ? Level.FINE : Level.INFO;
        } else {
            level = Level.WARNING;
        }
        a.log(level, str + ": " + str2);
    }

    public static void i(String str, String str2) {
        h(Severity.LS_WARNING, str, str2);
    }

    public static void j(String str, String str2, Throwable th) {
        h(Severity.LS_WARNING, str, str2);
        h(Severity.LS_WARNING, str, th.toString());
        h(Severity.LS_WARNING, str, f(th));
    }

    private static native void nativeEnableLogThreads();

    private static native void nativeEnableLogTimeStamps();

    private static native void nativeEnableLogToDebugOutput(int i);

    private static native void nativeLog(int i, String str, String str2);
}
