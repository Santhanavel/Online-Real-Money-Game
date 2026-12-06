package com.nimbusds.jose.crypto;

/* JADX INFO: loaded from: classes2.dex */
public enum ECDH$AlgorithmMode {
    DIRECT,
    KW;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static ECDH$AlgorithmMode[] valuesCustom() {
        ECDH$AlgorithmMode[] eCDH$AlgorithmModeArrValuesCustom = values();
        int length = eCDH$AlgorithmModeArrValuesCustom.length;
        ECDH$AlgorithmMode[] eCDH$AlgorithmModeArr = new ECDH$AlgorithmMode[length];
        System.arraycopy(eCDH$AlgorithmModeArrValuesCustom, 0, eCDH$AlgorithmModeArr, 0, length);
        return eCDH$AlgorithmModeArr;
    }
}
