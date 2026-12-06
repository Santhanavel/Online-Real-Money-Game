package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public class w {
    private static int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final String f810a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final boolean f811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f5535b;
    public static final boolean c;
    public static final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f5536e;
    public static final boolean f;
    public static final boolean g;

    static {
        int i;
        String str = y.f812a ? "ONEBOX" : "@SHIP.TO.2A2FE0D7@";
        f810a = str;
        boolean zContains = str.contains("2A2FE0D7");
        f811a = zContains;
        boolean z = false;
        f5535b = zContains || "DEBUG".equalsIgnoreCase(f810a);
        c = "LOGABLE".equalsIgnoreCase(f810a);
        d = f810a.contains("YY");
        f5536e = f810a.equalsIgnoreCase("TEST");
        f = "BETA".equalsIgnoreCase(f810a);
        String str2 = f810a;
        if (str2 != null && str2.startsWith("RC")) {
            z = true;
        }
        g = z;
        a = 1;
        if (f810a.equalsIgnoreCase("SANDBOX")) {
            i = 2;
        } else {
            if (!f810a.equalsIgnoreCase("ONEBOX")) {
                a = 1;
                return;
            }
            i = 3;
        }
        a = i;
    }

    public static int a() {
        return a;
    }

    public static void a(int i) {
        a = i;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m563a() {
        return a == 2;
    }

    public static boolean b() {
        return a == 3;
    }
}
