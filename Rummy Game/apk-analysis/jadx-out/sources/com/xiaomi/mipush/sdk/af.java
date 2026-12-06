package com.xiaomi.mipush.sdk;

import com.xiaomi.push.dk;

/* JADX INFO: loaded from: classes3.dex */
/* synthetic */ class af {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[dk.values().length];
        a = iArr;
        try {
            iArr[dk.SendMessage.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[dk.Registration.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[dk.UnRegistration.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[dk.Subscription.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[dk.UnSubscription.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[dk.Command.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[dk.Notification.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
