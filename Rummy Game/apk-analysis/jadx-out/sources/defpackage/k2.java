package defpackage;

import android.content.Context;
import com.amazon.identity.auth.device.api.authorization.Region;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class k2 {
    private static Map<String, String> f = new HashMap();
    private static Map<String, Region> g = new HashMap();
    private y a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private z f5819b;
    private boolean c = false;
    private Region d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f5820e;

    static {
        h(y.AUTHORIZATION, z.DEVO, false, Region.NA, "https://na-account.integ.amazon.com");
        h(y.AUTHORIZATION, z.DEVO, false, Region.EU, "https://eu-account.integ.amazon.com");
        h(y.AUTHORIZATION, z.DEVO, false, Region.FE, "https://apac-account.integ.amazon.com");
        h(y.AUTHORIZATION, z.PRE_PROD, false, Region.NA, "https://na.account.amazon.com");
        h(y.AUTHORIZATION, z.PRE_PROD, false, Region.EU, "https://eu.account.amazon.com");
        h(y.AUTHORIZATION, z.PRE_PROD, false, Region.FE, "https://apac.account.amazon.com");
        h(y.AUTHORIZATION, z.PROD, false, Region.NA, "https://na.account.amazon.com");
        h(y.AUTHORIZATION, z.PROD, false, Region.EU, "https://eu.account.amazon.com");
        h(y.AUTHORIZATION, z.PROD, false, Region.FE, "https://apac.account.amazon.com");
        h(y.PANDA, z.DEVO, true, Region.NA, "https://api-sandbox.integ.amazon.com");
        h(y.PANDA, z.DEVO, true, Region.EU, "https://api-sandbox.integ.amazon.co.uk");
        h(y.PANDA, z.DEVO, true, Region.FE, "https://api-sandbox-jp.integ.amazon.com");
        h(y.PANDA, z.DEVO, false, Region.NA, "https://api.integ.amazon.com");
        h(y.PANDA, z.DEVO, false, Region.EU, "https://api.integ.amazon.co.uk");
        h(y.PANDA, z.DEVO, false, Region.FE, "https://api.integ.amazon.co.jp");
        h(y.PANDA, z.PRE_PROD, true, Region.NA, "https://api.sandbox.amazon.com");
        h(y.PANDA, z.PRE_PROD, true, Region.EU, "https://api.sandbox.amazon.co.uk");
        h(y.PANDA, z.PRE_PROD, true, Region.FE, "https://api-sandbox.amazon.co.jp");
        h(y.PANDA, z.PRE_PROD, false, Region.NA, "https://api-preprod.amazon.com");
        h(y.PANDA, z.PRE_PROD, false, Region.EU, "https://api-preprod.amazon.co.uk");
        h(y.PANDA, z.PRE_PROD, false, Region.FE, "https://api-preprod.amazon.co.jp");
        h(y.PANDA, z.PROD, true, Region.NA, "https://api.sandbox.amazon.com");
        h(y.PANDA, z.PROD, true, Region.EU, "https://api.sandbox.amazon.co.uk");
        h(y.PANDA, z.PROD, true, Region.FE, "https://api-sandbox.amazon.co.jp");
        h(y.PANDA, z.PROD, false, Region.NA, "https://api.amazon.com");
        h(y.PANDA, z.PROD, false, Region.EU, "https://api.amazon.co.uk");
        h(y.PANDA, z.PROD, false, Region.FE, "https://api.amazon.co.jp");
    }

    public k2(Context context, ag agVar) {
        this.f5819b = z.PROD;
        this.d = Region.NA;
        this.d = y1.b(context);
        this.f5819b = h1.b();
        if (agVar != null) {
            this.f5820e = agVar.C();
        }
    }

    private String c(String str) throws MalformedURLException {
        return "https://" + new URL(str).getHost();
    }

    private static String d(y yVar, z zVar, boolean z, Region region) {
        return String.format("%s.%s.%s.%s", yVar.toString(), zVar.toString(), Boolean.valueOf(z), region.toString());
    }

    private static void h(y yVar, z zVar, boolean z, Region region, String str) {
        f.put(d(yVar, zVar, z, region), str);
        if (Region.AUTO == region || y.PANDA != yVar) {
            return;
        }
        g.put(str, region);
    }

    public Region a() {
        Region region = Region.NA;
        try {
            return this.f5820e != null ? g.get(c(this.f5820e)) : region;
        } catch (MalformedURLException unused) {
            return region;
        }
    }

    public String b() throws MalformedURLException {
        if (Region.AUTO == this.d) {
            this.d = a();
        }
        return f.get(d(this.a, this.f5819b, this.c, this.d));
    }

    public k2 e(Region region) {
        this.d = region;
        return this;
    }

    public k2 f(y yVar) {
        this.a = yVar;
        return this;
    }

    public k2 g(boolean z) {
        this.c = z;
        return this;
    }
}
