package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public interface Downloader {

    public static class ResponseException extends IOException {
        final boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f5185b;

        public ResponseException(String str, int i, int i2) {
            super(str);
            this.a = NetworkPolicy.isOfflineOnly(i);
            this.f5185b = i2;
        }
    }

    public static class a {
        final InputStream a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Bitmap f5186b;
        final boolean c;
        final long d;

        public a(InputStream inputStream, boolean z, long j) {
            if (inputStream == null) {
                throw new IllegalArgumentException("Stream may not be null.");
            }
            this.a = inputStream;
            this.f5186b = null;
            this.c = z;
            this.d = j;
        }

        @Deprecated
        public Bitmap a() {
            return this.f5186b;
        }

        public long b() {
            return this.d;
        }

        public InputStream c() {
            return this.a;
        }
    }

    a a(Uri uri, int i) throws IOException;
}
