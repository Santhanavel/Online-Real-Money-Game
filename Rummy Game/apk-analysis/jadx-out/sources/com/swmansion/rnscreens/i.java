package com.swmansion.rnscreens;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i {
    public static final /* synthetic */ int[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f5311b;

    static {
        int[] iArr = new int[Screen.StackAnimation.values().length];
        a = iArr;
        iArr[Screen.StackAnimation.DEFAULT.ordinal()] = 1;
        a[Screen.StackAnimation.NONE.ordinal()] = 2;
        a[Screen.StackAnimation.FADE.ordinal()] = 3;
        a[Screen.StackAnimation.SLIDE_FROM_RIGHT.ordinal()] = 4;
        a[Screen.StackAnimation.SLIDE_FROM_LEFT.ordinal()] = 5;
        a[Screen.StackAnimation.SLIDE_FROM_BOTTOM.ordinal()] = 6;
        a[Screen.StackAnimation.FADE_FROM_BOTTOM.ordinal()] = 7;
        int[] iArr2 = new int[Screen.StackAnimation.values().length];
        f5311b = iArr2;
        iArr2[Screen.StackAnimation.DEFAULT.ordinal()] = 1;
        f5311b[Screen.StackAnimation.NONE.ordinal()] = 2;
        f5311b[Screen.StackAnimation.FADE.ordinal()] = 3;
        f5311b[Screen.StackAnimation.SLIDE_FROM_RIGHT.ordinal()] = 4;
        f5311b[Screen.StackAnimation.SLIDE_FROM_LEFT.ordinal()] = 5;
        f5311b[Screen.StackAnimation.SLIDE_FROM_BOTTOM.ordinal()] = 6;
        f5311b[Screen.StackAnimation.FADE_FROM_BOTTOM.ordinal()] = 7;
    }
}
