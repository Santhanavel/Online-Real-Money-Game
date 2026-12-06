package com.microsoft.appcenter.http;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class HttpException extends IOException {
    private final a a;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || HttpException.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((HttpException) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
