package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;

/* JADX INFO: loaded from: classes3.dex */
public class e2 extends f {
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f5603e;
    private final Bundle f;
    private final ag g;
    private final n h;

    public e2(AuthorizeRequest authorizeRequest, String str, String[] strArr, Bundle bundle, ag agVar, n nVar) {
        super(authorizeRequest);
        this.d = str;
        this.f5603e = strArr;
        this.f = bundle;
        this.g = agVar;
        this.h = nVar;
        if (authorizeRequest != null) {
            bundle.putString("InteractiveRequestType", authorizeRequest.e());
        }
    }

    @Override // defpackage.f
    public String e(Context context) throws AuthError {
        return c2.d(context, context.getPackageName(), this.d, this.f5603e, this.f5604b, true, false, this.f, this.g);
    }

    @Override // defpackage.f
    public boolean h(Uri uri, Context context) {
        i2.b(context, uri, this.f5603e, this.a != null, this.h);
        return true;
    }
}
