package live.hms.video.utils;

import android.content.Context;
import android.os.Build;
import android.preference.PreferenceManager;
import android.util.Log;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.u.d.x;
import org.webrtc.m1;

/* JADX INFO: compiled from: LogUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class p {
    public static final p a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f6536b = {kotlin.u.d.l.l("Android SDK: ", Integer.valueOf(Build.VERSION.SDK_INT)), kotlin.u.d.l.l("Release: ", Build.VERSION.RELEASE), kotlin.u.d.l.l("Brand: ", Build.BRAND), kotlin.u.d.l.l("Device: ", Build.DEVICE), kotlin.u.d.l.l("Id: ", Build.ID), kotlin.u.d.l.l("Hardware: ", Build.HARDWARE), kotlin.u.d.l.l("Manufacturer: ", Build.MANUFACTURER), kotlin.u.d.l.l("Model: ", Build.MODEL), kotlin.u.d.l.l("Product: ", Build.PRODUCT)};
    private static final SimpleDateFormat c = new SimpleDateFormat("yyyy.MM.dd-HH:mm:ss.SSS", Locale.ENGLISH);
    private static final SimpleDateFormat d = new SimpleDateFormat("HH:mm:ss", Locale.ENGLISH);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static File f6537e;
    private static FileWriter f;

    /* JADX INFO: compiled from: LogUtils.kt */
    public static final class a implements HMSLogger.a {
        final /* synthetic */ x<FileWriter> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f6538b;

        a(x<FileWriter> xVar, Context context) {
            this.a = xVar;
            this.f6538b = context;
        }

        @Override // live.hms.video.utils.HMSLogger.a
        public void a(HMSLogger.LogFiles logFiles, String str, Map<String, m1> map) {
            HMSLogger.a.C0396a.a(this, logFiles, str, map);
        }

        /* JADX WARN: Type inference failed for: r5v4, types: [T, java.io.FileWriter] */
        @Override // live.hms.video.utils.HMSLogger.a
        public void b(HMSLogger.LogLevel logLevel, String str, String str2, boolean z) {
            kotlin.u.d.l.e(logLevel, "level");
            kotlin.u.d.l.e(str, "tag");
            kotlin.u.d.l.e(str2, "message");
            String str3 = p.d.format(new Date());
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            sb.append(z ? "RTC" : "HMS");
            sb.append(':');
            sb.append(logLevel);
            sb.append(':');
            sb.append(str);
            sb.append(':');
            sb.append((Object) str3);
            sb.append(']');
            String string = sb.toString();
            try {
                this.a.a.write(string + "\t\t" + kotlin.text.q.F0(str2).toString() + '\n');
            } catch (IOException e2) {
                Log.e("LogUtils", kotlin.u.d.l.l("ran into an exception closing the log file :", e2));
                this.a.a.close();
                x<FileWriter> xVar = this.a;
                p pVar = p.a;
                xVar.a = pVar.g(this.f6538b, pVar.f());
            }
        }
    }

    private p() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(File file, File file2) {
        return kotlin.u.d.l.h(file2.lastModified(), file.lastModified());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FileWriter g(Context context, File file) {
        if (file == null) {
            file = i(context, "logs", "session_log");
        }
        f6537e = file;
        FileWriter fileWriter = new FileWriter(f6537e);
        f = fileWriter;
        return fileWriter;
    }

    private final File i(Context context, String str, String str2) {
        File file = new File(context.getExternalFilesDir(str), "");
        Date date = new Date();
        StringBuilder sb = new StringBuilder();
        sb.append((Object) c.format(date));
        sb.append('-');
        sb.append(date.getTime());
        return new File(file, str2 + '-' + sb.toString() + ".log");
    }

    public final void c(Context context) {
        kotlin.u.d.l.e(context, PaymentConstants.LogCategory.CONTEXT);
        long j = PreferenceManager.getDefaultSharedPreferences(context).getLong("max_dir_size", 1000000L);
        File file = new File(context.getExternalFilesDir("logs"), "");
        if (file.exists()) {
            long length = 0;
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            Arrays.sort(fileArrListFiles, new Comparator() { // from class: live.hms.video.utils.c
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return p.d((File) obj, (File) obj2);
                }
            });
            int i = 0;
            int length2 = fileArrListFiles.length;
            while (i < length2) {
                File file2 = fileArrListFiles[i];
                i++;
                length += file2.length();
                if (length > j) {
                    file2.delete();
                }
            }
        }
    }

    public final void e() {
        FileWriter fileWriter = f;
        if (fileWriter == null) {
            return;
        }
        HMSLogger.a.k();
        fileWriter.close();
        a.j(null);
        a.k(null);
    }

    public final File f() {
        return f6537e;
    }

    public final void j(File file) {
        f6537e = file;
    }

    public final void k(FileWriter fileWriter) {
        f = fileWriter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.io.FileWriter] */
    public final String l(Context context) {
        kotlin.u.d.l.e(context, PaymentConstants.LogCategory.CONTEXT);
        e();
        x xVar = new x();
        ?? G = g(context, null);
        xVar.a = G;
        ((FileWriter) G).write(kotlin.u.d.l.l("Android Agent: ", l.a.f()));
        ((FileWriter) xVar.a).write(kotlin.u.d.l.l("Device Info: ", kotlin.collections.j.B(f6536b, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, null, null, 0, null, null, 62, null)));
        HMSLogger.a.f(new a(xVar, context));
        File file = f6537e;
        if (file == null) {
            return null;
        }
        return file.getAbsolutePath();
    }
}
