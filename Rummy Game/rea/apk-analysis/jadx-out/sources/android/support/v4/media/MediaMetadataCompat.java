package android.support.v4.media;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: loaded from: classes.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;
    static final u.b.a<String, Integer> c;
    final Bundle a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f856b;

    static class a implements Parcelable.Creator<MediaMetadataCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaMetadataCompat createFromParcel(Parcel parcel) {
            return new MediaMetadataCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaMetadataCompat[] newArray(int i) {
            return new MediaMetadataCompat[i];
        }
    }

    static {
        u.b.a<String, Integer> aVar = new u.b.a<>();
        c = aVar;
        aVar.put("android.media.metadata.TITLE", 1);
        c.put("android.media.metadata.ARTIST", 1);
        c.put("android.media.metadata.DURATION", 0);
        c.put("android.media.metadata.ALBUM", 1);
        c.put("android.media.metadata.AUTHOR", 1);
        c.put("android.media.metadata.WRITER", 1);
        c.put("android.media.metadata.COMPOSER", 1);
        c.put("android.media.metadata.COMPILATION", 1);
        c.put("android.media.metadata.DATE", 1);
        c.put("android.media.metadata.YEAR", 0);
        c.put("android.media.metadata.GENRE", 1);
        c.put("android.media.metadata.TRACK_NUMBER", 0);
        c.put("android.media.metadata.NUM_TRACKS", 0);
        c.put("android.media.metadata.DISC_NUMBER", 0);
        c.put("android.media.metadata.ALBUM_ARTIST", 1);
        c.put("android.media.metadata.ART", 2);
        c.put("android.media.metadata.ART_URI", 1);
        c.put("android.media.metadata.ALBUM_ART", 2);
        c.put("android.media.metadata.ALBUM_ART_URI", 1);
        c.put("android.media.metadata.USER_RATING", 3);
        c.put("android.media.metadata.RATING", 3);
        c.put("android.media.metadata.DISPLAY_TITLE", 1);
        c.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        c.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        c.put("android.media.metadata.DISPLAY_ICON", 2);
        c.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        c.put("android.media.metadata.MEDIA_ID", 1);
        c.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        c.put("android.media.metadata.MEDIA_URI", 1);
        c.put("android.media.metadata.ADVERTISEMENT", 0);
        c.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        CREATOR = new a();
    }

    MediaMetadataCompat(Parcel parcel) {
        this.a = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
    }

    public static MediaMetadataCompat a(Object obj) {
        if (obj == null || Build.VERSION.SDK_INT < 21) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        e.a(obj, parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel = CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        mediaMetadataCompatCreateFromParcel.f856b = obj;
        return mediaMetadataCompatCreateFromParcel;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }
}
