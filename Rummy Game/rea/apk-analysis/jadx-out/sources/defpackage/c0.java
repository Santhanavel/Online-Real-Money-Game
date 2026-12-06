package defpackage;

import android.content.Context;
import defpackage.k0;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpRequestBase;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c0<T extends k0> extends d0<T> {
    public c0(Context context, ag agVar) {
        super(context, agVar);
    }

    @Override // defpackage.d0
    protected HttpRequestBase g(String str) {
        return new HttpGet(str);
    }

    @Override // defpackage.d0
    protected void h() throws UnsupportedEncodingException {
    }

    @Override // defpackage.d0
    protected void k() throws IOException {
    }
}
