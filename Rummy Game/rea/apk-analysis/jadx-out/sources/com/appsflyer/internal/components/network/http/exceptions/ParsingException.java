package com.appsflyer.internal.components.network.http.exceptions;

import com.appsflyer.internal.bl;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ParsingException extends IOException {
    private final bl<String> values;

    public ParsingException(String str, Throwable th, bl<String> blVar) {
        super(str, th);
        this.values = blVar;
    }

    public bl<String> getRawResponse() {
        return this.values;
    }
}
