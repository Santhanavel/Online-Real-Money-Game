package com.nimbusds.jose;

/* JADX INFO: loaded from: classes2.dex */
public enum JWEObject$State {
    UNENCRYPTED,
    ENCRYPTED,
    DECRYPTED;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static JWEObject$State[] valuesCustom() {
        JWEObject$State[] jWEObject$StateArrValuesCustom = values();
        int length = jWEObject$StateArrValuesCustom.length;
        JWEObject$State[] jWEObject$StateArr = new JWEObject$State[length];
        System.arraycopy(jWEObject$StateArrValuesCustom, 0, jWEObject$StateArr, 0, length);
        return jWEObject$StateArr;
    }
}
