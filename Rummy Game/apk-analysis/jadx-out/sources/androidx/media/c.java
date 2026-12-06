package androidx.media;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Parcel;
import android.service.media.MediaBrowserService;

/* JADX INFO: compiled from: MediaBrowserServiceCompatApi23.java */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: compiled from: MediaBrowserServiceCompatApi23.java */
    static class a extends androidx.media.b.C0065b {
        a(Context context, b bVar) {
            super(context, bVar);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
            ((b) this.a).b(str, new androidx.media.b.c<>(result));
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompatApi23.java */
    public interface b extends androidx.media.b.d {
        void b(String str, androidx.media.b.c<Parcel> cVar);
    }

    public static Object a(Context context, b bVar) {
        return new a(context, bVar);
    }
}
