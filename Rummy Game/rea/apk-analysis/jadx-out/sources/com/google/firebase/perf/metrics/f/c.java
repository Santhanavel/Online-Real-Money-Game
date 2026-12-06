package com.google.firebase.perf.metrics.f;

import android.content.Context;
import com.google.firebase.perf.util.g;
import com.google.firebase.perf.v1.NetworkRequestMetric;
import java.net.URI;

/* JADX INFO: compiled from: FirebasePerfNetworkValidator.java */
/* JADX INFO: loaded from: classes2.dex */
final class c extends e {
    private static final com.google.firebase.perf.g.a c = com.google.firebase.perf.g.a.e();
    private final NetworkRequestMetric a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f4849b;

    c(NetworkRequestMetric networkRequestMetric, Context context) {
        this.f4849b = context;
        this.a = networkRequestMetric;
    }

    private URI g(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URI.create(str);
        } catch (IllegalArgumentException | IllegalStateException e2) {
            c.k("getResultUrl throws exception %s", e2.getMessage());
            return null;
        }
    }

    private boolean h(URI uri, Context context) {
        if (uri == null) {
            return false;
        }
        return g.a(uri, context);
    }

    private boolean i(String str) {
        if (str == null) {
            return true;
        }
        return str.trim().isEmpty();
    }

    private boolean j(String str) {
        return i(str);
    }

    private boolean k(String str) {
        return (str == null || i(str) || str.length() > 255) ? false : true;
    }

    private boolean m(int i) {
        return i > 0;
    }

    private boolean n(long j) {
        return j >= 0;
    }

    private boolean o(int i) {
        return i == -1 || i > 0;
    }

    private boolean p(String str) {
        if (str == null) {
            return false;
        }
        return "http".equalsIgnoreCase(str) || "https".equalsIgnoreCase(str);
    }

    private boolean q(long j) {
        return j >= 0;
    }

    private boolean r(String str) {
        return str == null;
    }

    @Override // com.google.firebase.perf.metrics.f.e
    public boolean c() {
        if (j(this.a.t0())) {
            c.j("URL is missing:" + this.a.t0());
            return false;
        }
        URI uriG = g(this.a.t0());
        if (uriG == null) {
            c.j("URL cannot be parsed");
            return false;
        }
        if (!h(uriG, this.f4849b)) {
            c.j("URL fails allowlist rule: " + uriG);
            return false;
        }
        if (!k(uriG.getHost())) {
            c.j("URL host is null or invalid");
            return false;
        }
        if (!p(uriG.getScheme())) {
            c.j("URL scheme is null or invalid");
            return false;
        }
        if (!r(uriG.getUserInfo())) {
            c.j("URL user info is null");
            return false;
        }
        if (!o(uriG.getPort())) {
            c.j("URL port is less than or equal to 0");
            return false;
        }
        if (!l(this.a.v0() ? this.a.i0() : null)) {
            c.j("HTTP Method is null or invalid: " + this.a.i0());
            return false;
        }
        if (this.a.w0() && !m(this.a.k0())) {
            c.j("HTTP ResponseCode is a negative value:" + this.a.k0());
            return false;
        }
        if (this.a.x0() && !n(this.a.n0())) {
            c.j("Request Payload is a negative value:" + this.a.n0());
            return false;
        }
        if (this.a.y0() && !n(this.a.p0())) {
            c.j("Response Payload is a negative value:" + this.a.p0());
            return false;
        }
        if (!this.a.u0() || this.a.g0() <= 0) {
            c.j("Start time of the request is null, or zero, or a negative value:" + this.a.g0());
            return false;
        }
        if (this.a.z0() && !q(this.a.q0())) {
            c.j("Time to complete the request is a negative value:" + this.a.q0());
            return false;
        }
        if (this.a.B0() && !q(this.a.s0())) {
            c.j("Time from the start of the request to the start of the response is null or a negative value:" + this.a.s0());
            return false;
        }
        if (this.a.A0() && this.a.r0() > 0) {
            if (this.a.w0()) {
                return true;
            }
            c.j("Did not receive a HTTP Response Code");
            return false;
        }
        c.j("Time from the start of the request to the end of the response is null, negative or zero:" + this.a.r0());
        return false;
    }

    boolean l(NetworkRequestMetric.HttpMethod httpMethod) {
        return (httpMethod == null || httpMethod == NetworkRequestMetric.HttpMethod.HTTP_METHOD_UNKNOWN) ? false : true;
    }
}
