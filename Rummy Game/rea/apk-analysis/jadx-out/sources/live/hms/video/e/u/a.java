package live.hms.video.e.u;

import java.util.Set;
import kotlin.u.d.l;

/* JADX INFO: compiled from: FeatureFlags.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    private final Set<String> a;

    public a(Set<String> set) {
        l.e(set, "flags");
        this.a = set;
    }

    public final boolean a(b bVar) {
        l.e(bVar, "feat");
        return this.a.contains(bVar.a());
    }
}
