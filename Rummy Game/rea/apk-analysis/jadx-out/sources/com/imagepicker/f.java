package com.imagepicker;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.util.Log;
import com.reactnativecommunity.webview.RNCWebViewManager;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: VideoMetadata.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends c {
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5020e;

    public f(Uri uri, Context context) throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(context, uri);
        Bitmap bitmapB = b(uri, context, mediaMetadataRetriever);
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(20);
        String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(5);
        if (strExtractMetadata != null) {
            this.d = Math.round(Float.parseFloat(strExtractMetadata)) / RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
        }
        if (strExtractMetadata2 != null) {
            this.f5020e = Integer.parseInt(strExtractMetadata2);
        }
        if (strExtractMetadata3 != null) {
            this.a = a(strExtractMetadata3.substring(0, strExtractMetadata3.indexOf(".")).replace("T", " "), "yyyyMMdd HHmmss");
        }
        if (bitmapB != null) {
            this.c = bitmapB.getWidth();
            this.f5015b = bitmapB.getHeight();
        }
        mediaMetadataRetriever.release();
    }

    private Bitmap b(Uri uri, Context context, MediaMetadataRetriever mediaMetadataRetriever) {
        try {
            mediaMetadataRetriever.setDataSource(new FileInputStream(context.getContentResolver().openFileDescriptor(uri, "r").getFileDescriptor()).getFD());
            return mediaMetadataRetriever.getFrameAtTime();
        } catch (IOException | RuntimeException e2) {
            Log.e("RNIP", "Could not retrieve width and height from video: " + e2.getMessage());
            return null;
        }
    }

    public int c() {
        return this.f5020e;
    }

    public String d() {
        return this.a;
    }

    public int e() {
        return this.d;
    }

    public int f() {
        return this.f5015b;
    }

    public int g() {
        return this.c;
    }
}
