package live.hms.video.utils;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: HmsUtilities.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n {
    public static final a a = new a(null);

    /* JADX INFO: compiled from: HmsUtilities.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final ArrayList<live.hms.video.media.tracks.a> a(live.hms.video.sdk.models.q qVar) {
            kotlin.u.d.l.e(qVar, "room");
            ArrayList<live.hms.video.media.tracks.a> arrayList = new ArrayList<>();
            live.hms.video.sdk.models.l[] lVarArrG = qVar.g();
            int length = lVarArrG.length;
            int i = 0;
            while (i < length) {
                live.hms.video.sdk.models.l lVar = lVarArrG[i];
                i++;
                live.hms.video.media.tracks.a aVarB = lVar.b();
                if (aVarB != null) {
                    arrayList.add(aVarB);
                }
                for (live.hms.video.media.tracks.i iVar : lVar.c()) {
                    if (iVar instanceof live.hms.video.media.tracks.a) {
                        arrayList.add(iVar);
                    }
                }
            }
            return arrayList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final ArrayList<live.hms.video.media.tracks.k> b(live.hms.video.sdk.models.q qVar) {
            kotlin.u.d.l.e(qVar, "room");
            ArrayList<live.hms.video.media.tracks.k> arrayList = new ArrayList<>();
            live.hms.video.sdk.models.l[] lVarArrG = qVar.g();
            int length = lVarArrG.length;
            int i = 0;
            while (i < length) {
                live.hms.video.sdk.models.l lVar = lVarArrG[i];
                i++;
                live.hms.video.media.tracks.k kVarK = lVar.k();
                if (kVarK != null) {
                    arrayList.add(kVarK);
                }
                for (live.hms.video.media.tracks.i iVar : lVar.c()) {
                    if (iVar instanceof live.hms.video.media.tracks.k) {
                        arrayList.add(iVar);
                    }
                }
            }
            return arrayList;
        }

        public final live.hms.video.media.tracks.a c(String str, live.hms.video.sdk.models.q qVar) {
            Object next;
            kotlin.u.d.l.e(str, "trackId");
            kotlin.u.d.l.e(qVar, "room");
            Iterator<T> it = a(qVar).iterator();
            while (it.hasNext()) {
                next = it.next();
                if (kotlin.u.d.l.a(((live.hms.video.media.tracks.a) next).e(), str)) {
                    return (live.hms.video.media.tracks.a) next;
                }
            }
            next = null;
            return (live.hms.video.media.tracks.a) next;
        }

        public final live.hms.video.sdk.models.l d(String str, live.hms.video.sdk.models.q qVar) {
            kotlin.u.d.l.e(str, "peerId");
            kotlin.u.d.l.e(qVar, "room");
            live.hms.video.sdk.models.l[] lVarArrG = qVar.g();
            int length = lVarArrG.length;
            int i = 0;
            while (i < length) {
                live.hms.video.sdk.models.l lVar = lVarArrG[i];
                i++;
                if (kotlin.u.d.l.a(lVar.i(), str)) {
                    return lVar;
                }
            }
            return null;
        }

        public final live.hms.video.media.tracks.i e(String str, live.hms.video.sdk.models.q qVar) {
            kotlin.u.d.l.e(str, "trackId");
            kotlin.u.d.l.e(qVar, "room");
            live.hms.video.media.tracks.a aVarC = c(str, qVar);
            if (aVarC != null) {
                return aVarC;
            }
            live.hms.video.media.tracks.k kVarF = f(str, qVar);
            if (kVarF == null) {
                return null;
            }
            return kVarF;
        }

        public final live.hms.video.media.tracks.k f(String str, live.hms.video.sdk.models.q qVar) {
            Object next;
            kotlin.u.d.l.e(str, "trackId");
            kotlin.u.d.l.e(qVar, "room");
            Iterator<T> it = b(qVar).iterator();
            while (it.hasNext()) {
                next = it.next();
                if (kotlin.u.d.l.a(((live.hms.video.media.tracks.k) next).e(), str)) {
                    return (live.hms.video.media.tracks.k) next;
                }
            }
            next = null;
            return (live.hms.video.media.tracks.k) next;
        }
    }
}
