package com.nimbusds.jose.crypto;

/* JADX INFO: loaded from: classes2.dex */
enum AESEncrypter$AlgFamily {
    AESKW,
    AESGCMKW;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static AESEncrypter$AlgFamily[] valuesCustom() {
        AESEncrypter$AlgFamily[] aESEncrypter$AlgFamilyArrValuesCustom = values();
        int length = aESEncrypter$AlgFamilyArrValuesCustom.length;
        AESEncrypter$AlgFamily[] aESEncrypter$AlgFamilyArr = new AESEncrypter$AlgFamily[length];
        System.arraycopy(aESEncrypter$AlgFamilyArrValuesCustom, 0, aESEncrypter$AlgFamilyArr, 0, length);
        return aESEncrypter$AlgFamilyArr;
    }
}
