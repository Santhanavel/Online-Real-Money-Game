package com.google.android.gms.common.api;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class UnsupportedApiCallException extends UnsupportedOperationException {
    private final com.google.android.gms.common.d a;

    public UnsupportedApiCallException(com.google.android.gms.common.d dVar) {
        this.a = dVar;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String strValueOf = String.valueOf(this.a);
        String.valueOf(strValueOf).length();
        return "Missing ".concat(String.valueOf(strValueOf));
    }
}
