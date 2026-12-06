package com.xiaomi.push.service;

import com.xiaomi.push.dk;

/* JADX INFO: loaded from: classes3.dex */
/* synthetic */ class bu {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[dk.values().length];
        a = iArr;
        try {
            iArr[dk.Registration.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[dk.UnRegistration.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[dk.Subscription.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[dk.UnSubscription.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[dk.SendMessage.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[dk.AckMessage.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[dk.SetConfig.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[dk.ReportFeedback.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[dk.Notification.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            a[dk.Command.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
