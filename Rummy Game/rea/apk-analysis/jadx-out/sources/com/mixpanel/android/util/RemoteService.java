package com.mixpanel.android.util;

import android.content.Context;
import java.io.IOException;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes2.dex */
public interface RemoteService {

    public static class ServiceUnavailableException extends Exception {
        private final int a;

        public ServiceUnavailableException(String str, String str2) {
            int i;
            super(str);
            try {
                i = Integer.parseInt(str2);
            } catch (NumberFormatException unused) {
                i = 0;
            }
            this.a = i;
        }

        public int a() {
            return this.a;
        }
    }

    byte[] a(String str, Map<String, Object> map, SSLSocketFactory sSLSocketFactory) throws ServiceUnavailableException, IOException;

    boolean b(Context context, d dVar);

    void c();
}
