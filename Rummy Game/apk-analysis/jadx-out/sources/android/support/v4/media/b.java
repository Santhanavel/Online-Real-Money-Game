package android.support.v4.media;

import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat;
import java.util.List;

/* JADX INFO: compiled from: MediaBrowserCompatApi26.java */
/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: compiled from: MediaBrowserCompatApi26.java */
    interface a extends android.support.v4.media.a.d {
        void a(String str, Bundle bundle);

        void b(String str, List<?> list, Bundle bundle);
    }

    /* JADX INFO: renamed from: android.support.v4.media.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaBrowserCompatApi26.java */
    static class C0005b<T extends a> extends android.support.v4.media.a.e<T> {
        C0005b(T t2) {
            super(t2);
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list, Bundle bundle) {
            MediaSessionCompat.a(bundle);
            ((a) this.a).b(str, list, bundle);
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onError(String str, Bundle bundle) {
            MediaSessionCompat.a(bundle);
            ((a) this.a).a(str, bundle);
        }
    }

    static Object a(a aVar) {
        return new C0005b(aVar);
    }
}
