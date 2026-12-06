package defpackage;

import android.content.Context;
import android.net.Uri;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.b.c;
import com.amazon.identity.auth.device.b.d;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    protected final c<?, ?, ?, ?> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final String f5604b = UUID.randomUUID().toString();
    private int c = 0;

    public f(c<?, ?, ?, ?> cVar) {
        this.a = cVar;
    }

    public int a() {
        return 1;
    }

    public c<?, ?, ?, ?> b() {
        return this.a;
    }

    public d c() {
        return new d(this.f5604b, this.a.l());
    }

    public String d() {
        return this.f5604b;
    }

    public abstract String e(Context context) throws AuthError;

    public void f() {
        this.c++;
    }

    public boolean g() {
        return this.c < a();
    }

    public abstract boolean h(Uri uri, Context context);

    public void i() {
        c<?, ?, ?, ?> cVar = this.a;
        if (cVar != null) {
            cVar.k().m(c());
        }
    }
}
