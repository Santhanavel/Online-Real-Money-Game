package e;

import android.app.Activity;
import androidx.work.d;
import androidx.work.n;
import c1.b;
import com.amazon.apay.hardened.worker.RecordPublishWorker;
import java.io.PrintWriter;
import java.io.StringWriter;
import timber.log.Timber;

/* JADX INFO: loaded from: classes.dex */
public class a implements Thread.UncaughtExceptionHandler {
    public final Activity a;

    public a(Activity activity) {
        this.a = activity;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (th != null && th.toString().contains("com.amazon.apay.hardened")) {
            Timber.e(th, "ExceptionHandler:uncaughtException invoked", new Object[0]);
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            b.a = true;
            n.a aVar = new n.a(RecordPublishWorker.class);
            d.a aVar2 = new d.a();
            aVar2.g("STACK_TRACE", stringWriter.toString());
            b.c.e(aVar.g(aVar2.a()).b());
        }
        this.a.finish();
    }
}
