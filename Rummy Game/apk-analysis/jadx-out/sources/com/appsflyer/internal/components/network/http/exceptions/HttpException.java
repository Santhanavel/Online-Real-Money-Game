package com.appsflyer.internal.components.network.http.exceptions;

import com.appsflyer.internal.be;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class HttpException extends IOException {
    private final be AFInAppEventParameterName;

    public HttpException(Throwable th, be beVar) {
        super(th.getMessage(), th);
        this.AFInAppEventParameterName = beVar;
    }

    public be getMetrics() {
        return this.AFInAppEventParameterName;
    }
}
