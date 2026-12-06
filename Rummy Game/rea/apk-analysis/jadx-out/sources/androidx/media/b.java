package androidx.media;

import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.MediaSessionCompat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MediaBrowserServiceCompatApi21.java */
/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: compiled from: MediaBrowserServiceCompatApi21.java */
    static class a {
        final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Bundle f1470b;

        a(String str, Bundle bundle) {
            this.a = str;
            this.f1470b = bundle;
        }
    }

    /* JADX INFO: renamed from: androidx.media.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaBrowserServiceCompatApi21.java */
    static class C0065b extends MediaBrowserService {
        final d a;

        C0065b(Context context, d dVar) {
            attachBaseContext(context);
            this.a = dVar;
        }

        @Override // android.service.media.MediaBrowserService
        public MediaBrowserService.BrowserRoot onGetRoot(String str, int i, Bundle bundle) {
            MediaSessionCompat.a(bundle);
            a aVarF = this.a.f(str, i, bundle == null ? null : new Bundle(bundle));
            if (aVarF == null) {
                return null;
            }
            return new MediaBrowserService.BrowserRoot(aVarF.a, aVarF.f1470b);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
            this.a.c(str, new c<>(result));
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompatApi21.java */
    static class c<T> {
        MediaBrowserService.Result a;

        c(MediaBrowserService.Result result) {
            this.a = result;
        }

        List<MediaBrowser.MediaItem> a(List<Parcel> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcel parcel : list) {
                parcel.setDataPosition(0);
                arrayList.add(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void b(T t2) {
            if (t2 instanceof List) {
                this.a.sendResult(a((List) t2));
                return;
            }
            if (!(t2 instanceof Parcel)) {
                this.a.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) t2;
            parcel.setDataPosition(0);
            this.a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompatApi21.java */
    public interface d {
        void c(String str, c<List<Parcel>> cVar);

        a f(String str, int i, Bundle bundle);
    }

    public static Object a(Context context, d dVar) {
        return new C0065b(context, dVar);
    }

    public static IBinder b(Object obj, Intent intent) {
        return ((MediaBrowserService) obj).onBind(intent);
    }

    public static void c(Object obj) {
        ((MediaBrowserService) obj).onCreate();
    }
}
