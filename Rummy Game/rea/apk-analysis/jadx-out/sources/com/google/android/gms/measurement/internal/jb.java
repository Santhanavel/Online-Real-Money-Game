package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import io.sentry.protocol.App;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class jb {
    private final q5 a;

    public jb(q5 q5Var) {
        this.a = q5Var;
    }

    final void a(String str, Bundle bundle) {
        String string;
        this.a.a().h();
        if (this.a.o()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = ReactScrollViewHelper.AUTO;
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.a.F().f4016u.b(string);
        this.a.F().v.b(this.a.c().a());
    }

    final void b() {
        this.a.a().h();
        if (d()) {
            if (e()) {
                this.a.F().f4016u.b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                this.a.I().v(ReactScrollViewHelper.AUTO, "_cmpx", bundle);
            } else {
                String strA = this.a.F().f4016u.a();
                if (TextUtils.isEmpty(strA)) {
                    this.a.b().t().a("Cache still valid but referrer not found");
                } else {
                    long jA = ((this.a.F().v.a() / 3600000) - 1) * 3600000;
                    Uri uri = Uri.parse(strA);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", jA);
                    Object obj = pair.first;
                    this.a.I().v(obj == null ? App.TYPE : (String) obj, "_cmp", (Bundle) pair.second);
                }
                this.a.F().f4016u.b(null);
            }
            this.a.F().v.b(0L);
        }
    }

    final void c() {
        if (d() && e()) {
            this.a.F().f4016u.b(null);
        }
    }

    final boolean d() {
        return this.a.F().v.a() > 0;
    }

    final boolean e() {
        return d() && this.a.c().a() - this.a.F().v.a() > this.a.z().r(null, r3.R);
    }
}
