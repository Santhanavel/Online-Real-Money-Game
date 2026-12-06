package com.clevertap.android.sdk;

import android.app.Activity;
import android.location.Location;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: compiled from: CoreMetaData.java */
/* JADX INFO: loaded from: classes.dex */
public class s extends o {
    private static boolean w = false;
    private static WeakReference<Activity> x;
    private static int y;
    private static int z;
    private boolean m;
    private boolean p;
    private long a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2634b = false;
    private final Object c = new Object();
    private String d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2635e = 0;
    private boolean f = false;
    private boolean g = false;
    private boolean h = false;
    private int i = 0;
    private boolean j = false;
    private boolean k = false;
    private boolean l = false;
    private int n = 0;
    private Location o = null;
    private final Object q = new Object();
    private long r = 0;
    private String s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f2636t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f2637u = null;
    private JSONObject v = null;

    public static void F(int i) {
        y = i;
    }

    public static void G(boolean z2) {
        w = z2;
    }

    public static void L(Activity activity) {
        if (activity == null) {
            x = null;
        } else {
            if (activity.getLocalClassName().contains("InAppNotificationActivity")) {
                return;
            }
            x = new WeakReference<>(activity);
        }
    }

    static void S(int i) {
        z = i;
    }

    public static int e() {
        return y;
    }

    public static Activity h() {
        WeakReference<Activity> weakReference = x;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public static String i() {
        Activity activityH = h();
        if (activityH != null) {
            return activityH.getLocalClassName();
        }
        return null;
    }

    static int l() {
        return z;
    }

    static void u() {
        y++;
    }

    public static boolean v() {
        return w;
    }

    public boolean A() {
        return this.h;
    }

    public boolean B() {
        return this.j;
    }

    public boolean C() {
        return this.l;
    }

    public boolean D() {
        return this.p;
    }

    public boolean E() {
        return this.m;
    }

    public void H(long j) {
        this.a = j;
    }

    void I(boolean z2) {
        synchronized (this.c) {
            this.f2634b = z2;
        }
    }

    public void J(boolean z2) {
        this.k = z2;
    }

    synchronized void K(String str) {
        if (this.f2637u == null) {
            this.f2637u = str;
        }
    }

    public void M(String str) {
        this.d = str;
    }

    void N(int i) {
        this.f2635e = i;
    }

    public void O(boolean z2) {
        synchronized (this.q) {
            this.f = z2;
        }
    }

    public void P(boolean z2) {
        this.g = z2;
    }

    void Q(boolean z2) {
        this.h = z2;
    }

    public void R(int i) {
        this.i = i;
    }

    void T(boolean z2) {
        this.j = z2;
    }

    void U(int i) {
        this.n = i;
    }

    public void V(boolean z2) {
        this.l = z2;
    }

    public void W(Location location) {
        this.o = location;
    }

    synchronized void X(String str) {
        if (this.f2636t == null) {
            this.f2636t = str;
        }
    }

    void Y(boolean z2) {
        this.p = z2;
    }

    public void Z(boolean z2) {
        this.m = z2;
    }

    synchronized void a() {
        this.f2637u = null;
    }

    void a0(long j) {
        this.r = j;
    }

    synchronized void b() {
        this.f2636t = null;
    }

    synchronized void b0(String str) {
        if (this.s == null) {
            this.s = str;
        }
    }

    synchronized void c() {
        this.s = null;
    }

    public synchronized void c0(JSONObject jSONObject) {
        if (this.v == null) {
            this.v = jSONObject;
        }
    }

    synchronized void d() {
        this.v = null;
    }

    public long f() {
        return this.a;
    }

    public synchronized String g() {
        return this.f2637u;
    }

    public int j() {
        return this.f2635e;
    }

    public int k() {
        return this.i;
    }

    public int m() {
        return this.n;
    }

    public Location n() {
        return this.o;
    }

    public synchronized String o() {
        return this.f2636t;
    }

    public long p() {
        return this.r;
    }

    public String q() {
        return this.d;
    }

    public synchronized String r() {
        return this.s;
    }

    public synchronized JSONObject s() {
        return this.v;
    }

    public boolean t() {
        return this.f2635e > 0;
    }

    public boolean w() {
        boolean z2;
        synchronized (this.c) {
            z2 = this.f2634b;
        }
        return z2;
    }

    public boolean x() {
        return this.k;
    }

    public boolean y() {
        boolean z2;
        synchronized (this.q) {
            z2 = this.f;
        }
        return z2;
    }

    public boolean z() {
        return this.g;
    }
}
