package defpackage;

import android.content.Context;
import android.net.Uri;
import com.amazon.identity.auth.device.AuthError;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import p1.a.a.a.a.a;

/* JADX INFO: loaded from: classes3.dex */
public final class v1 {
    private static final String c = "v1";
    private static v1 d;
    private final Map<String, f> a = Collections.synchronizedMap(new LinkedHashMap(10));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f7057b;

    private v1(a aVar) {
        this.f7057b = aVar;
    }

    public static synchronized v1 b(Context context) {
        if (d == null) {
            d = new v1(a.a(context));
        }
        return d;
    }

    public static String c(Uri uri) throws AuthError {
        String str = new n0(uri).a().get("clientRequestId");
        if (str != null) {
            return str;
        }
        throw new AuthError(String.format("Response does not have a requestId: %s", uri.toString()), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
    }

    private void d() {
        while (this.a.size() >= 10) {
            synchronized (this.a) {
                String next = this.a.keySet().iterator().next();
                q1.a(c, "Purging active request " + next);
                this.a.remove(next);
                x1.c().b(next);
            }
        }
    }

    public static boolean f(Uri uri) throws AuthError {
        return new n0(uri).a().get("InteractiveRequestType") != null;
    }

    public com.amazon.identity.auth.device.a.b.a a(String str) throws AuthError {
        f fVar = this.a.get(str);
        if (fVar != null) {
            return fVar.b().k();
        }
        throw new AuthError(String.format("Could not find request id: %s in active requests", str), AuthError.ERROR_TYPE.ERROR_UNKNOWN);
    }

    public void e(f fVar, Context context) throws AuthError {
        q1.a(c, "Executing request " + fVar.d());
        if (!fVar.g()) {
            throw new AuthError(String.format("Reached maximum attempts for the request: %s", fVar.d()), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
        fVar.f();
        d();
        this.a.put(fVar.d(), fVar);
        d1.a(context);
        fVar.i();
        this.f7057b.b(fVar.b().k(), fVar.e(context));
    }

    public boolean g(Uri uri, Context context) throws AuthError {
        return h(uri, context, null);
    }

    public boolean h(Uri uri, Context context, com.amazon.identity.auth.device.a.b.a aVar) throws AuthError {
        String strC = c(uri);
        q1.b(c, "Handling response for request " + strC, "uri=" + uri.toString());
        f fVarRemove = this.a.remove(strC);
        if (fVarRemove == null) {
            return false;
        }
        if (aVar != null) {
            fVarRemove.b().m(aVar);
        }
        if (fVarRemove.h(uri, context)) {
            return true;
        }
        q1.a(c, "Retrying request " + strC);
        e(fVarRemove, context);
        return true;
    }
}
