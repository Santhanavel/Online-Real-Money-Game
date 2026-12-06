package live.hms.video.utils;

/* JADX INFO: compiled from: ThreadUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class s {
    public static final String a() {
        Thread threadCurrentThread = Thread.currentThread();
        return "@[name=" + ((Object) threadCurrentThread.getName()) + ", id=" + threadCurrentThread.getId() + ']';
    }
}
