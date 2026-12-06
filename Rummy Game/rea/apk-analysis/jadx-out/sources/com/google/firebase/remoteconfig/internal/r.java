package com.google.firebase.remoteconfig.internal;

/* JADX INFO: compiled from: FirebaseRemoteConfigValueImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class r implements com.google.firebase.remoteconfig.r {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4902b;

    r(String str, int i) {
        this.a = str;
        this.f4902b = i;
    }

    private String c() {
        return asString().trim();
    }

    private void d() {
        if (this.a == null) {
            throw new IllegalArgumentException("Value is null, and cannot be converted to the desired type.");
        }
    }

    @Override // com.google.firebase.remoteconfig.r
    public long a() {
        if (this.f4902b == 0) {
            return 0L;
        }
        String strC = c();
        try {
            return Long.valueOf(strC).longValue();
        } catch (NumberFormatException e2) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strC, "long"), e2);
        }
    }

    @Override // com.google.firebase.remoteconfig.r
    public boolean asBoolean() throws IllegalArgumentException {
        if (this.f4902b == 0) {
            return false;
        }
        String strC = c();
        if (m.f4894e.matcher(strC).matches()) {
            return true;
        }
        if (m.f.matcher(strC).matches()) {
            return false;
        }
        throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strC, "boolean"));
    }

    @Override // com.google.firebase.remoteconfig.r
    public double asDouble() {
        if (this.f4902b == 0) {
            return 0.0d;
        }
        String strC = c();
        try {
            return Double.valueOf(strC).doubleValue();
        } catch (NumberFormatException e2) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strC, "double"), e2);
        }
    }

    @Override // com.google.firebase.remoteconfig.r
    public String asString() {
        if (this.f4902b == 0) {
            return "";
        }
        d();
        return this.a;
    }

    @Override // com.google.firebase.remoteconfig.r
    public int b() {
        return this.f4902b;
    }
}
