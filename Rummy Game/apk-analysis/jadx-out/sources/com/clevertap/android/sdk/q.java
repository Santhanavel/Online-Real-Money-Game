package com.clevertap.android.sdk;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: compiled from: Constants.java */
/* JADX INFO: loaded from: classes.dex */
public interface q {
    public static final String[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet<String> f2631b;
    public static final HashSet<String> c;
    public static final String[] d;

    static {
        new SimpleDateFormat("MM/dd/yyyy", Locale.US);
        a = new String[]{"Notification Clicked", "Notification Viewed", "Geocluster Entered", "Geocluster Exited"};
        f2631b = new HashSet<>(Arrays.asList("Identity", "Email"));
        c = new HashSet<>(Arrays.asList("Identity", "Email", "Phone"));
        d = new String[0];
    }
}
