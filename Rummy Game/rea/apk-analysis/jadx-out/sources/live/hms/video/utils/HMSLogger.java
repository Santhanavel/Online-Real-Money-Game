package live.hms.video.utils;

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.webrtc.Logging;
import org.webrtc.m1;

/* JADX INFO: compiled from: HMSLogger.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class HMSLogger {
    public static final HMSLogger a = new HMSLogger();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f6525b = {kotlin.u.d.l.l("Android SDK: ", Integer.valueOf(Build.VERSION.SDK_INT)), kotlin.u.d.l.l("Release: ", Build.VERSION.RELEASE), kotlin.u.d.l.l("Brand: ", Build.BRAND), kotlin.u.d.l.l("Device: ", Build.DEVICE), kotlin.u.d.l.l("Id: ", Build.ID), kotlin.u.d.l.l("Hardware: ", Build.HARDWARE), kotlin.u.d.l.l("Manufacturer: ", Build.MANUFACTURER), kotlin.u.d.l.l("Model: ", Build.MODEL), kotlin.u.d.l.l("Product: ", Build.PRODUCT)};
    private static LogLevel c = LogLevel.DEBUG;
    private static LogLevel d = LogLevel.ERROR;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static a f6526e;

    /* JADX INFO: compiled from: HMSLogger.kt */
    public enum LogFiles {
        STATISTICS
    }

    /* JADX INFO: compiled from: HMSLogger.kt */
    public enum LogLevel {
        VERBOSE,
        DEBUG,
        INFO,
        WARN,
        ERROR,
        OFF
    }

    /* JADX INFO: compiled from: HMSLogger.kt */
    public interface a {

        /* JADX INFO: renamed from: live.hms.video.utils.HMSLogger$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HMSLogger.kt */
        public static final class C0396a {
            public static void a(a aVar, LogFiles logFiles, String str, Map<String, m1> map) {
                kotlin.u.d.l.e(aVar, "this");
                kotlin.u.d.l.e(logFiles, "fileName");
                kotlin.u.d.l.e(str, "tag");
                kotlin.u.d.l.e(map, "message");
            }
        }

        void a(LogFiles logFiles, String str, Map<String, m1> map);

        void b(LogLevel logLevel, String str, String str2, boolean z);
    }

    /* JADX INFO: compiled from: HMSLogger.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f6527b;

        static {
            int[] iArr = new int[Logging.Severity.values().length];
            iArr[Logging.Severity.LS_VERBOSE.ordinal()] = 1;
            iArr[Logging.Severity.LS_INFO.ordinal()] = 2;
            iArr[Logging.Severity.LS_WARNING.ordinal()] = 3;
            iArr[Logging.Severity.LS_ERROR.ordinal()] = 4;
            a = iArr;
            int[] iArr2 = new int[LogLevel.values().length];
            iArr2[LogLevel.OFF.ordinal()] = 1;
            iArr2[LogLevel.VERBOSE.ordinal()] = 2;
            iArr2[LogLevel.DEBUG.ordinal()] = 3;
            iArr2[LogLevel.INFO.ordinal()] = 4;
            iArr2[LogLevel.WARN.ordinal()] = 5;
            iArr2[LogLevel.ERROR.ordinal()] = 6;
            f6527b = iArr2;
        }
    }

    private HMSLogger() {
    }

    public static final void a(String str, String str2) {
        kotlin.u.d.l.e(str, "tag");
        kotlin.u.d.l.e(str2, "message");
        h(a, LogLevel.DEBUG, str, str2, null, false, 24, null);
    }

    public static final void b(String str, String str2) {
        kotlin.u.d.l.e(str, "tag");
        kotlin.u.d.l.e(str2, "message");
        h(a, LogLevel.ERROR, str, str2, null, false, 24, null);
    }

    private final void g(LogLevel logLevel, String str, String str2, Throwable th, boolean z) {
        if (!z || d.ordinal() <= logLevel.ordinal()) {
            if (z || c.ordinal() <= logLevel.ordinal()) {
                a aVar = f6526e;
                if (aVar != null) {
                    aVar.b(logLevel, str, str2, z);
                }
                int i = b.f6527b[logLevel.ordinal()];
                if (i == 2) {
                    Log.v(str, str2);
                    return;
                }
                if (i == 3) {
                    Log.d(str, str2);
                    return;
                }
                if (i == 4) {
                    Log.i(str, str2);
                } else if (i == 5) {
                    Log.w(str, str2, th);
                } else {
                    if (i != 6) {
                        return;
                    }
                    Log.e(str, str2, th);
                }
            }
        }
    }

    static /* synthetic */ void h(HMSLogger hMSLogger, LogLevel logLevel, String str, String str2, Throwable th, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            th = null;
        }
        hMSLogger.g(logLevel, str, str2, th, (i & 16) != 0 ? false : z);
    }

    public static final void i(String str) {
        kotlin.u.d.l.e(str, "tag");
        h(a, LogLevel.VERBOSE, str, kotlin.collections.j.B(f6525b, ", ", null, null, 0, null, null, 62, null), null, false, 24, null);
    }

    public final void c(String str, String str2, Throwable th) {
        kotlin.u.d.l.e(str, "tag");
        kotlin.u.d.l.e(str2, "message");
        kotlin.u.d.l.e(th, "tr");
        h(this, LogLevel.ERROR, str, str2, th, false, 16, null);
    }

    public final LogLevel d() {
        return d;
    }

    public final void e(String str, String str2) {
        kotlin.u.d.l.e(str, "tag");
        kotlin.u.d.l.e(str2, "message");
        h(this, LogLevel.INFO, str, str2, null, false, 24, null);
    }

    public final void f(a aVar) {
        kotlin.u.d.l.e(aVar, "loggable");
        f6526e = aVar;
    }

    public final void j(LogFiles logFiles, String str, Map<String, m1> map) {
        kotlin.u.d.l.e(logFiles, "fileName");
        kotlin.u.d.l.e(str, "tag");
        kotlin.u.d.l.e(map, "message");
        a aVar = f6526e;
        if (aVar == null) {
            return;
        }
        aVar.a(logFiles, str, map);
    }

    public final void k() {
        f6526e = null;
    }

    public final void l(LogLevel logLevel) {
        kotlin.u.d.l.e(logLevel, "<set-?>");
        c = logLevel;
    }

    public final void m(LogLevel logLevel) {
        kotlin.u.d.l.e(logLevel, "<set-?>");
        d = logLevel;
    }

    public final void n(String str, String str2) {
        kotlin.u.d.l.e(str, "tag");
        kotlin.u.d.l.e(str2, "message");
        h(this, LogLevel.VERBOSE, str, str2, null, false, 24, null);
    }

    public final void o(String str, String str2) {
        kotlin.u.d.l.e(str, "tag");
        kotlin.u.d.l.e(str2, "message");
        h(this, LogLevel.WARN, str, str2, null, false, 24, null);
    }

    public final void p(String str, String str2, Throwable th) {
        kotlin.u.d.l.e(str, "tag");
        kotlin.u.d.l.e(str2, "message");
        kotlin.u.d.l.e(th, "tr");
        h(this, LogLevel.WARN, str, str2, th, false, 16, null);
    }

    public final void q(Logging.Severity severity, String str, String str2) {
        LogLevel logLevel;
        kotlin.u.d.l.e(severity, "severity");
        kotlin.u.d.l.e(str, "tag");
        kotlin.u.d.l.e(str2, "message");
        int i = b.a[severity.ordinal()];
        if (i == 1) {
            logLevel = LogLevel.VERBOSE;
        } else if (i == 2) {
            logLevel = LogLevel.INFO;
        } else if (i != 3) {
            logLevel = i != 4 ? LogLevel.OFF : LogLevel.ERROR;
        } else {
            logLevel = LogLevel.WARN;
        }
        h(this, logLevel, str, str2, null, true, 8, null);
    }
}
