package live.hms.video.signal.c;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.IOException;
import kotlin.text.q;
import kotlin.u.d.l;
import kotlinx.coroutines.w;
import kotlinx.coroutines.y;
import live.hms.video.error.ErrorFactory;
import live.hms.video.error.HMSException;
import live.hms.video.utils.HMSLogger;
import live.hms.video.utils.h;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.g0;

/* JADX INFO: compiled from: InitService.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final c a = new c();

    /* JADX INFO: compiled from: InitService.kt */
    public static final class a implements okhttp3.g {
        final /* synthetic */ w<b> a;

        a(w<b> wVar) {
            this.a = wVar;
        }

        @Override // okhttp3.g
        public void c(okhttp3.f fVar, f0 f0Var) {
            String strP;
            l.e(fVar, "call");
            l.e(f0Var, "response");
            HMSLogger.a("InitService", l.l("fetchInitConfig: response=", f0Var));
            if (f0Var.g() != 200) {
                this.a.D(ErrorFactory.b.d(ErrorFactory.b.a, f0Var.g(), ErrorFactory.Action.INIT, l.l("Received ", f0Var.z()), null, null, 24, null));
                return;
            }
            g0 g0VarA = f0Var.a();
            String str = (g0VarA == null || (strP = g0VarA.p()) == null) ? "" : strP;
            try {
                b bVar = (b) h.a.a().fromJson(str, b.class);
                HMSLogger.a("InitService", l.l("fetchInitConfig: config=", bVar));
                w<b> wVar = this.a;
                l.d(bVar, PaymentConstants.Category.CONFIG);
                wVar.E(bVar);
            } catch (Exception e2) {
                ErrorFactory.a aVar = ErrorFactory.a.a;
                ErrorFactory.Action action = ErrorFactory.Action.INIT;
                String message = e2.getMessage();
                HMSException hMSExceptionD = ErrorFactory.a.d(aVar, action, str, message == null ? "" : message, e2, null, 16, null);
                HMSLogger.a.c("InitService", l.l("fetchInitConfig: ", hMSExceptionD.getMessage()), hMSExceptionD);
                this.a.D(hMSExceptionD);
            }
        }

        @Override // okhttp3.g
        public void d(okhttp3.f fVar, IOException iOException) {
            l.e(fVar, "call");
            l.e(iOException, "e");
            HMSLogger.a.c("InitService", l.l("fetchInitConfig: ", iOException.getMessage()), iOException);
            ErrorFactory.b bVar = ErrorFactory.b.a;
            ErrorFactory.Action action = ErrorFactory.Action.INIT;
            String message = iOException.getMessage();
            if (message == null) {
                message = "";
            }
            this.a.D(ErrorFactory.b.b(bVar, action, message, iOException, null, 8, null));
        }
    }

    private c() {
    }

    public static /* synthetic */ Object b(c cVar, String str, String str2, String str3, kotlin.t.d dVar, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "https://prod-init.100ms.live/init";
        }
        return cVar.a(str, str2, str3, dVar);
    }

    private final d0 c(String str, String str2, String str3) {
        String str4 = str + "?user_agent=" + live.hms.video.utils.l.a.b();
        if (q.E0(str3).toString().length() > 0) {
            str4 = str4 + "&region=" + q.E0(str3).toString();
        }
        d0.a aVar = new d0.a();
        aVar.l(str4);
        aVar.a("Authorization", l.l("Bearer ", str2));
        aVar.a("Accept-Type", "application/json");
        d0 d0VarB = aVar.b();
        HMSLogger.a("InitService", l.l("makeInitRequest: request=", d0VarB));
        return d0VarB;
    }

    public final Object a(String str, String str2, String str3, kotlin.t.d<? super b> dVar) {
        d0 d0VarC = c(str3, str, str2);
        w wVarB = y.b(null, 1, null);
        FirebasePerfOkHttpClient.enqueue(live.hms.video.c.h.a.a().a(d0VarC), new a(wVarB));
        return wVarB.s(dVar);
    }
}
