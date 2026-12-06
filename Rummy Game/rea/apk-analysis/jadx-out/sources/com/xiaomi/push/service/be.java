package com.xiaomi.push.service;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.df;
import io.sentry.protocol.OperatingSystem;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class be extends bn.a implements com.xiaomi.push.ax.a {
    private long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f742a;

    static class a implements com.xiaomi.push.ax.b {
        a() {
        }

        @Override // com.xiaomi.push.ax.b
        public String a(String str) throws IOException {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter("sdkver", String.valueOf(48));
            builderBuildUpon.appendQueryParameter("osver", String.valueOf(Build.VERSION.SDK_INT));
            builderBuildUpon.appendQueryParameter(OperatingSystem.TYPE, df.a(Build.MODEL + Constants.COLON_SEPARATOR + Build.VERSION.INCREMENTAL));
            builderBuildUpon.appendQueryParameter("mi", String.valueOf(com.xiaomi.push.r.a()));
            String string = builderBuildUpon.toString();
            com.xiaomi.channel.commonutils.logger.b.c("fetch bucket from : " + string);
            URL url = new URL(string);
            if (url.getPort() != -1) {
                url.getPort();
            }
            try {
                System.currentTimeMillis();
                String strA = com.xiaomi.push.al.a(com.xiaomi.push.r.m444a(), url);
                System.currentTimeMillis();
                return strA;
            } catch (IOException e2) {
                throw e2;
            }
        }
    }

    static class b extends com.xiaomi.push.ax {
        protected b(Context context, com.xiaomi.push.aw awVar, com.xiaomi.push.ax.b bVar, String str) {
            super(context, awVar, bVar, str);
        }

        @Override // com.xiaomi.push.ax
        protected String a(ArrayList<String> arrayList, String str, String str2, boolean z) throws IOException {
            try {
                return super.a(arrayList, str, str2, z);
            } catch (IOException e2) {
                com.xiaomi.push.al.b(com.xiaomi.push.ax.a);
                throw e2;
            }
        }
    }

    be(XMPushService xMPushService) {
        this.f742a = xMPushService;
    }

    public static void a(XMPushService xMPushService) {
        be beVar = new be(xMPushService);
        bn.a().a(beVar);
        synchronized (com.xiaomi.push.ax.class) {
            com.xiaomi.push.ax.a(beVar);
            com.xiaomi.push.ax.a(xMPushService, null, new a(), "0", "push", "2.2");
        }
    }

    @Override // com.xiaomi.push.ax.a
    public com.xiaomi.push.ax a(Context context, com.xiaomi.push.aw awVar, com.xiaomi.push.ax.b bVar, String str) {
        return new b(context, awVar, bVar, str);
    }

    @Override // com.xiaomi.push.service.bn.a
    public void a(com.xiaomi.push.bg.a aVar) {
    }

    @Override // com.xiaomi.push.service.bn.a
    public void a(com.xiaomi.push.bh.b bVar) {
        com.xiaomi.push.at atVarB;
        if (bVar.m155b() && bVar.m154a() && System.currentTimeMillis() - this.a > 3600000) {
            com.xiaomi.channel.commonutils.logger.b.m28a("fetch bucket :" + bVar.m154a());
            this.a = System.currentTimeMillis();
            com.xiaomi.push.ax axVarA = com.xiaomi.push.ax.a();
            axVarA.m111a();
            axVarA.m114b();
            com.xiaomi.push.ce ceVarM468a = this.f742a.m468a();
            if (ceVarM468a == null || (atVarB = axVarA.b(ceVarM468a.m255a().c())) == null) {
                return;
            }
            ArrayList<String> arrayListM99a = atVarB.m99a();
            boolean z = true;
            Iterator<String> it = arrayListM99a.iterator();
            while (it.hasNext()) {
                if (it.next().equals(ceVarM468a.mo256a())) {
                    z = false;
                    break;
                }
            }
            if (!z || arrayListM99a.isEmpty()) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m28a("bucket changed, force reconnect");
            this.f742a.a(0, (Exception) null);
            this.f742a.a(false);
        }
    }
}
