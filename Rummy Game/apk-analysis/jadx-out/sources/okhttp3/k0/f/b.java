package okhttp3.k0.f;

import com.google.logging.type.LogSeverity;
import com.reactnativecommunity.webview.RNCWebViewManager;
import java.util.Arrays;
import java.util.logging.Logger;
import kotlin.u.d.a0;
import kotlin.u.d.l;

/* JADX INFO: compiled from: TaskLogger.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final String b(long j) {
        String str;
        if (j <= -999500000) {
            str = ((j - ((long) 500000000)) / ((long) 1000000000)) + " s ";
        } else if (j <= -999500) {
            str = ((j - ((long) 500000)) / ((long) 1000000)) + " ms";
        } else if (j <= 0) {
            str = ((j - ((long) LogSeverity.ERROR_VALUE)) / ((long) RNCWebViewManager.COMMAND_CLEAR_FORM_DATA)) + " µs";
        } else if (j < 999500) {
            str = ((j + ((long) LogSeverity.ERROR_VALUE)) / ((long) RNCWebViewManager.COMMAND_CLEAR_FORM_DATA)) + " µs";
        } else if (j < 999500000) {
            str = ((j + ((long) 500000)) / ((long) 1000000)) + " ms";
        } else {
            str = ((j + ((long) 500000000)) / ((long) 1000000000)) + " s ";
        }
        a0 a0Var = a0.a;
        String str2 = String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
        l.d(str2, "java.lang.String.format(format, *args)");
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(a aVar, d dVar, String str) {
        Logger loggerA = e.j.a();
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.f());
        sb.append(' ');
        a0 a0Var = a0.a;
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        l.d(str2, "java.lang.String.format(format, *args)");
        sb.append(str2);
        sb.append(": ");
        sb.append(aVar.b());
        loggerA.fine(sb.toString());
    }
}
