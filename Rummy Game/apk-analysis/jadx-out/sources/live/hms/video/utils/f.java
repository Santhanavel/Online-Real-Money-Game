package live.hms.video.utils;

import kotlinx.coroutines.j0;

/* JADX INFO: compiled from: CoroutineExceptionTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    public static final class a extends kotlin.t.a implements j0 {
        final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(j0.a aVar, String str) {
            super(aVar);
            this.a = str;
        }

        @Override // kotlinx.coroutines.j0
        public void handleException(kotlin.t.g gVar, Throwable th) throws Throwable {
            HMSLogger.b(this.a, "Got coroutine exception " + th + " in context: " + gVar);
            throw th;
        }
    }

    public static final j0 a(String str) {
        kotlin.u.d.l.e(str, "tag");
        return new a(j0.P, str);
    }
}
