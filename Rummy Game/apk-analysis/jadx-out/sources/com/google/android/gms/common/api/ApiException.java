package com.google.android.gms.common.api;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class ApiException extends Exception {

    @Deprecated
    protected final Status a;

    public ApiException(Status status) {
        int iH = status.H();
        String strL = status.L() != null ? status.L() : "";
        StringBuilder sb = new StringBuilder(String.valueOf(strL).length() + 13);
        sb.append(iH);
        sb.append(": ");
        sb.append(strL);
        super(sb.toString());
        this.a = status;
    }

    public Status a() {
        return this.a;
    }

    public int b() {
        return this.a.H();
    }
}
