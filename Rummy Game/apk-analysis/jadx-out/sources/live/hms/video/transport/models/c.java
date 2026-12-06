package live.hms.video.transport.models;

import in.juspay.hypersdk.core.PaymentConstants;
import java.util.HashMap;
import kotlin.u.d.g;
import kotlin.u.d.l;
import kotlinx.coroutines.w;
import live.hms.video.error.HMSAction;

/* JADX INFO: compiled from: TransportCallbackTriple.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    private final w<Boolean> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HMSAction f6524b;
    private final HashMap<String, Object> c;

    public c(w<Boolean> wVar, HMSAction hMSAction, HashMap<String, Object> map) {
        l.e(wVar, "deferred");
        l.e(hMSAction, PaymentConstants.LogCategory.ACTION);
        l.e(map, "extra");
        this.a = wVar;
        this.f6524b = hMSAction;
        this.c = map;
    }

    public final w<Boolean> a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return l.a(this.a, cVar.a) && this.f6524b == cVar.f6524b && l.a(this.c, cVar.c);
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.f6524b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "TransportCallbackTriple(deferred=" + this.a + ", action=" + this.f6524b + ", extra=" + this.c + ')';
    }

    public /* synthetic */ c(w wVar, HMSAction hMSAction, HashMap map, int i, g gVar) {
        this(wVar, hMSAction, (i & 4) != 0 ? new HashMap() : map);
    }
}
