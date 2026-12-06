package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final class dp {
    public static int AFInAppEventType;
    public static int AFKeystoreWrapper;
    public static final Object valueOf = new Object();
    public static int values;

    public static void valueOf(int[] iArr) {
        for (int i = 0; i < iArr.length / 2; i++) {
            int i2 = iArr[i];
            iArr[i] = iArr[(iArr.length - i) - 1];
            iArr[(iArr.length - i) - 1] = i2;
        }
    }

    public static int valueOf(int i) {
        int[][] iArr = dm.AFKeystoreWrapper.AFInAppEventType;
        return ((iArr[0][i >>> 24] + iArr[1][(i >>> 16) & 255]) ^ iArr[2][(i >>> 8) & 255]) + iArr[3][i & 255];
    }
}
