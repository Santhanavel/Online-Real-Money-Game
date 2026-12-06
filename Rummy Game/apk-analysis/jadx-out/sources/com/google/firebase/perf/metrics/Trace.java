package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.firebase.perf.h.k;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.util.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class Trace extends com.google.firebase.perf.e.b implements Parcelable, com.google.firebase.perf.session.c {

    @Keep
    public static final Parcelable.Creator<Trace> CREATOR;
    private static final com.google.firebase.perf.g.a m = com.google.firebase.perf.g.a.e();
    private final WeakReference<com.google.firebase.perf.session.c> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Trace f4842b;
    private final GaugeManager c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, b> f4843e;
    private final Map<String, String> f;
    private final List<com.google.firebase.perf.session.b> g;
    private final List<Trace> h;
    private final k i;
    private final com.google.firebase.perf.util.a j;
    private f k;
    private f l;

    class a implements Parcelable.Creator<Trace> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, false, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Trace[] newArray(int i) {
            return new Trace[i];
        }
    }

    static {
        new ConcurrentHashMap();
        CREATOR = new a();
    }

    /* synthetic */ Trace(Parcel parcel, boolean z, a aVar) {
        this(parcel, z);
    }

    private void b(String str, String str2) {
        if (k()) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Trace '%s' has been stopped", this.d));
        }
        if (!this.f.containsKey(str) && this.f.size() >= 5) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Exceeds max limit of number of attributes - %d", 5));
        }
        com.google.firebase.perf.metrics.f.e.d(str, str2);
    }

    private b l(String str) {
        b bVar = this.f4843e.get(str);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(str);
        this.f4843e.put(str, bVar2);
        return bVar2;
    }

    private void m(f fVar) {
        if (this.h.isEmpty()) {
            return;
        }
        Trace trace = this.h.get(this.h.size() - 1);
        if (trace.l == null) {
            trace.l = fVar;
        }
    }

    @Override // com.google.firebase.perf.session.c
    public void a(com.google.firebase.perf.session.b bVar) {
        if (bVar == null) {
            m.j("Unable to add new SessionId to the Trace. Continuing without it.");
        } else {
            if (!i() || k()) {
                return;
            }
            this.g.add(bVar);
        }
    }

    Map<String, b> c() {
        return this.f4843e;
    }

    f d() {
        return this.l;
    }

    @Override // android.os.Parcelable
    @Keep
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.d;
    }

    List<com.google.firebase.perf.session.b> f() {
        List<com.google.firebase.perf.session.b> listUnmodifiableList;
        synchronized (this.g) {
            ArrayList arrayList = new ArrayList();
            for (com.google.firebase.perf.session.b bVar : this.g) {
                if (bVar != null) {
                    arrayList.add(bVar);
                }
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return listUnmodifiableList;
    }

    protected void finalize() throws Throwable {
        try {
            if (j()) {
                m.k("Trace '%s' is started but not stopped when it is destructed!", this.d);
                incrementTsnsCount(1);
            }
        } finally {
            super.finalize();
        }
    }

    f g() {
        return this.k;
    }

    @Keep
    public String getAttribute(String str) {
        return this.f.get(str);
    }

    @Keep
    public Map<String, String> getAttributes() {
        return new HashMap(this.f);
    }

    @Keep
    public long getLongMetric(String str) {
        b bVar = str != null ? this.f4843e.get(str.trim()) : null;
        if (bVar == null) {
            return 0L;
        }
        return bVar.a();
    }

    List<Trace> h() {
        return this.h;
    }

    boolean i() {
        return this.k != null;
    }

    @Keep
    public void incrementMetric(String str, long j) {
        String strE = com.google.firebase.perf.metrics.f.e.e(str);
        if (strE != null) {
            m.d("Cannot increment metric '%s'. Metric name is invalid.(%s)", str, strE);
            return;
        }
        if (!i()) {
            m.k("Cannot increment metric '%s' for trace '%s' because it's not started", str, this.d);
        } else {
            if (k()) {
                m.k("Cannot increment metric '%s' for trace '%s' because it's been stopped", str, this.d);
                return;
            }
            b bVarL = l(str.trim());
            bVarL.c(j);
            m.b("Incrementing metric '%s' to %d on trace '%s'", str, Long.valueOf(bVarL.a()), this.d);
        }
    }

    boolean j() {
        return i() && !k();
    }

    boolean k() {
        return this.l != null;
    }

    @Keep
    public void putAttribute(String str, String str2) {
        boolean z = false;
        try {
            str = str.trim();
            str2 = str2.trim();
            b(str, str2);
            m.b("Setting attribute '%s' to '%s' on trace '%s'", str, str2, this.d);
            z = true;
        } catch (Exception e2) {
            m.d("Can not set attribute '%s' with value '%s' (%s)", str, str2, e2.getMessage());
        }
        if (z) {
            this.f.put(str, str2);
        }
    }

    @Keep
    public void putMetric(String str, long j) {
        String strE = com.google.firebase.perf.metrics.f.e.e(str);
        if (strE != null) {
            m.d("Cannot set value for metric '%s'. Metric name is invalid.(%s)", str, strE);
            return;
        }
        if (!i()) {
            m.k("Cannot set value for metric '%s' for trace '%s' because it's not started", str, this.d);
        } else if (k()) {
            m.k("Cannot set value for metric '%s' for trace '%s' because it's been stopped", str, this.d);
        } else {
            l(str.trim()).d(j);
            m.b("Setting metric '%s' to '%s' on trace '%s'", str, Long.valueOf(j), this.d);
        }
    }

    @Keep
    public void removeAttribute(String str) {
        if (k()) {
            m.c("Can't remove a attribute from a Trace that's stopped.");
        } else {
            this.f.remove(str);
        }
    }

    @Keep
    public void start() {
        if (!com.google.firebase.perf.config.d.g().J()) {
            m.a("Trace feature is disabled.");
            return;
        }
        String strF = com.google.firebase.perf.metrics.f.e.f(this.d);
        if (strF != null) {
            m.d("Cannot start trace '%s'. Trace name is invalid.(%s)", this.d, strF);
            return;
        }
        if (this.k != null) {
            m.d("Trace '%s' has already started, should not start again!", this.d);
            return;
        }
        this.k = this.j.a();
        registerForAppState();
        com.google.firebase.perf.session.b bVarPerfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.a);
        a(bVarPerfSession);
        if (bVarPerfSession.f()) {
            this.c.collectGaugeMetricOnce(bVarPerfSession.d());
        }
    }

    @Keep
    public void stop() {
        if (!i()) {
            m.d("Trace '%s' has not been started so unable to stop!", this.d);
            return;
        }
        if (k()) {
            m.d("Trace '%s' has already stopped, should not stop again!", this.d);
            return;
        }
        SessionManager.getInstance().unregisterForSessionUpdates(this.a);
        unregisterForAppState();
        f fVarA = this.j.a();
        this.l = fVarA;
        if (this.f4842b == null) {
            m(fVarA);
            if (this.d.isEmpty()) {
                m.c("Trace name is empty, no log is sent to server");
                return;
            }
            this.i.x(new e(this).a(), getAppState());
            if (SessionManager.getInstance().perfSession().f()) {
                this.c.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().d());
            }
        }
    }

    @Override // android.os.Parcelable
    @Keep
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f4842b, 0);
        parcel.writeString(this.d);
        parcel.writeList(this.h);
        parcel.writeMap(this.f4843e);
        parcel.writeParcelable(this.k, 0);
        parcel.writeParcelable(this.l, 0);
        synchronized (this.g) {
            parcel.writeList(this.g);
        }
    }

    public Trace(String str, k kVar, com.google.firebase.perf.util.a aVar, com.google.firebase.perf.e.a aVar2) {
        this(str, kVar, aVar, aVar2, GaugeManager.getInstance());
    }

    public Trace(String str, k kVar, com.google.firebase.perf.util.a aVar, com.google.firebase.perf.e.a aVar2, GaugeManager gaugeManager) {
        super(aVar2);
        this.a = new WeakReference<>(this);
        this.f4842b = null;
        this.d = str.trim();
        this.h = new ArrayList();
        this.f4843e = new ConcurrentHashMap();
        this.f = new ConcurrentHashMap();
        this.j = aVar;
        this.i = kVar;
        this.g = Collections.synchronizedList(new ArrayList());
        this.c = gaugeManager;
    }

    private Trace(Parcel parcel, boolean z) {
        super(z ? null : com.google.firebase.perf.e.a.b());
        this.a = new WeakReference<>(this);
        this.f4842b = (Trace) parcel.readParcelable(Trace.class.getClassLoader());
        this.d = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        parcel.readList(arrayList, Trace.class.getClassLoader());
        this.f4843e = new ConcurrentHashMap();
        this.f = new ConcurrentHashMap();
        parcel.readMap(this.f4843e, b.class.getClassLoader());
        this.k = (f) parcel.readParcelable(f.class.getClassLoader());
        this.l = (f) parcel.readParcelable(f.class.getClassLoader());
        List<com.google.firebase.perf.session.b> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        this.g = listSynchronizedList;
        parcel.readList(listSynchronizedList, com.google.firebase.perf.session.b.class.getClassLoader());
        if (z) {
            this.i = null;
            this.j = null;
            this.c = null;
        } else {
            this.i = k.e();
            this.j = new com.google.firebase.perf.util.a();
            this.c = GaugeManager.getInstance();
        }
    }
}
