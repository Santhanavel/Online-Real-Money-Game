package com.nimbusds.jose;

/* JADX INFO: loaded from: classes2.dex */
public enum Requirement {
    REQUIRED,
    RECOMMENDED,
    OPTIONAL;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static Requirement[] valuesCustom() {
        Requirement[] requirementArrValuesCustom = values();
        int length = requirementArrValuesCustom.length;
        Requirement[] requirementArr = new Requirement[length];
        System.arraycopy(requirementArrValuesCustom, 0, requirementArr, 0, length);
        return requirementArr;
    }
}
