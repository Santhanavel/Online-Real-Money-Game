package com.swmansion.rnscreens;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[SearchBarView.SearchBarAutoCapitalize.values().length];
        a = iArr;
        iArr[SearchBarView.SearchBarAutoCapitalize.NONE.ordinal()] = 1;
        a[SearchBarView.SearchBarAutoCapitalize.WORDS.ordinal()] = 2;
        a[SearchBarView.SearchBarAutoCapitalize.SENTENCES.ordinal()] = 3;
        a[SearchBarView.SearchBarAutoCapitalize.CHARACTERS.ordinal()] = 4;
    }
}
