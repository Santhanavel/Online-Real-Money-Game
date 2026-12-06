package live.hms.video.sdk.managers;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.w;
import live.hms.video.sdk.models.enums.HMSMessageRecipientType;
import live.hms.video.sdk.models.x;
import live.hms.video.utils.HMSLogger;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$i>] */
/* JADX INFO: compiled from: BroadcastManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    private final live.hms.video.e.p a;

    public b(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    public final live.hms.video.sdk.models.z.b a(String str) {
        Object next;
        kotlin.u.d.l.e(str, "name");
        Iterator it = w.a0(b().w().values()).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (kotlin.u.d.l.a(((live.hms.video.sdk.models.z.b) next).a(), str)) {
                return (live.hms.video.sdk.models.z.b) next;
            }
        }
        next = null;
        return (live.hms.video.sdk.models.z.b) next;
    }

    public live.hms.video.e.p b() {
        return this.a;
    }

    public List<x> c(live.hms.video.sdk.models.k.i iVar) {
        Boolean boolValueOf;
        kotlin.u.d.l.e(iVar, "params");
        ArrayList arrayList = new ArrayList();
        live.hms.video.sdk.models.l lVarQ = b().q(iVar.b().a());
        if (lVarQ == null) {
            boolValueOf = null;
        } else {
            live.hms.video.sdk.models.j jVar = new live.hms.video.sdk.models.j(null, null, null, 7, null);
            if (iVar.c()) {
                jVar.f(HMSMessageRecipientType.PEER);
                jVar.d(b().n());
            }
            ArrayList<String> arrayListD = iVar.d();
            if (arrayListD != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = arrayListD.iterator();
                while (it.hasNext()) {
                    live.hms.video.sdk.models.z.b bVarA = a((String) it.next());
                    if (bVarA != null) {
                        arrayList2.add(bVarA);
                    }
                }
                jVar.f(HMSMessageRecipientType.ROLES);
                jVar.e(arrayList2);
            }
            boolValueOf = Boolean.valueOf(arrayList.add(new x.a(new live.hms.video.sdk.models.i(iVar.a().a(), iVar.a().b(), jVar, iVar.e(), lVarQ))));
        }
        if (boolValueOf == null) {
            HMSLogger.b("BroadcastManager", "Cannot find peer for " + iVar + ", store=" + b());
        }
        return arrayList;
    }
}
