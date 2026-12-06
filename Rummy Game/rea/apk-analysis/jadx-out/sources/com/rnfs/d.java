package com.rnfs;

/* JADX INFO: compiled from: IORejectionException.java */
/* JADX INFO: loaded from: classes3.dex */
class d extends Exception {
    private String a;

    public d(String str, String str2) {
        super(str2);
        this.a = str;
    }

    public String a() {
        return this.a;
    }
}
