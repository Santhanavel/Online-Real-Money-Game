package c2$b.a.a.a.a.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.RingtoneManager;
import android.net.Uri;
import app.notifee.core.Logger;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.android.gms.tasks.Task;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class n {
    public static volatile Map<String, Integer> a;

    public class a extends com.facebook.imagepipeline.d.b {
        public final /* synthetic */ com.google.android.gms.tasks.f a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f1931b;

        public a(com.google.android.gms.tasks.f fVar, String str) {
            this.a = fVar;
            this.f1931b = str;
        }

        @Override // com.facebook.datasource.a
        public void e(com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> bVar) {
            Logger.e("ResourceUtils", "Failed to load an image: " + this.f1931b, bVar.b());
            this.a.c(null);
        }

        @Override // com.facebook.imagepipeline.d.b
        public void g(Bitmap bitmap) {
            this.a.c(bitmap);
        }
    }

    public static int a(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        String strReplace = str.toLowerCase().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "_");
        String str3 = strReplace + "_" + str2;
        synchronized (n.class) {
            if (c().containsKey(str3)) {
                return c().get(str3).intValue();
            }
            Context context = e.a;
            int identifier = context.getResources().getIdentifier(strReplace, str2, context.getPackageName());
            c().put(str3, Integer.valueOf(identifier));
            return identifier;
        }
    }

    public static Task<Bitmap> b(String str) {
        Uri uriD;
        String string;
        com.google.android.gms.tasks.f fVar = new com.google.android.gms.tasks.f();
        Task<Bitmap> taskA = fVar.a();
        if (str.contains("/")) {
            try {
                Uri uriD2 = Uri.parse(str);
                if (uriD2.getScheme() == null) {
                    uriD2 = d(str);
                }
                uriD = uriD2;
            } catch (Exception unused) {
                uriD = d(str);
            }
        } else {
            int iA = a(str, "mipmap");
            if (iA == 0) {
                iA = a(str, "drawable");
            }
            if (iA == 0) {
                string = null;
            } else {
                string = iA > 0 ? new Uri.Builder().scheme("res").path(String.valueOf(iA)).build().toString() : Uri.EMPTY.toString();
            }
            if (string == null) {
                fVar.c(null);
                return taskA;
            }
            try {
                uriD = Uri.parse(string);
                if (uriD.getScheme() == null) {
                    uriD = d(string);
                }
            } catch (Exception unused2) {
                uriD = d(string);
            }
        }
        ImageRequest imageRequestA = ImageRequestBuilder.s(uriD).a();
        if (!com.facebook.drawee.backends.pipeline.c.c()) {
            Logger.w("ResourceUtils", "Fresco initializing natively by Notifee");
            com.facebook.drawee.backends.pipeline.c.d(e.a);
        }
        com.facebook.drawee.backends.pipeline.c.a().d(imageRequestA, e.a).f(new a(fVar, str), p1.b.d.b.a.a());
        return taskA;
    }

    public static Map<String, Integer> c() {
        if (a == null) {
            synchronized (n.class) {
                if (a == null) {
                    a = new HashMap();
                }
            }
        }
        return a;
    }

    public static Uri d(String str) {
        int iA = a(str, "drawable");
        return iA > 0 ? new Uri.Builder().scheme("res").path(String.valueOf(iA)).build() : Uri.EMPTY;
    }

    public static Uri e(String str) {
        Context context = e.a;
        if (str == null) {
            return null;
        }
        if (str.contains("://")) {
            return Uri.parse(str);
        }
        if (str.equalsIgnoreCase("default")) {
            return RingtoneManager.getDefaultUri(2);
        }
        int iA = a(str, "raw");
        if (iA == 0 && str.contains(".")) {
            iA = a(str.substring(0, str.lastIndexOf(46)), "raw");
        }
        if (iA == 0) {
            return null;
        }
        return Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + str);
    }
}
