package p1.b.h;

/* JADX INFO: compiled from: DefaultImageFormats.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final c a = new c("JPEG", "jpeg");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f6939b = new c("PNG", "png");
    public static final c c = new c("GIF", "gif");
    public static final c d = new c("BMP", "bmp");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f6940e = new c("ICO", "ico");
    public static final c f = new c("WEBP_SIMPLE", "webp");
    public static final c g = new c("WEBP_LOSSLESS", "webp");
    public static final c h = new c("WEBP_EXTENDED", "webp");
    public static final c i = new c("WEBP_EXTENDED_WITH_ALPHA", "webp");
    public static final c j = new c("WEBP_ANIMATED", "webp");
    public static final c k = new c("HEIF", "heif");
    public static final c l = new c("DNG", "dng");

    public static boolean a(c cVar) {
        return cVar == f || cVar == g || cVar == h || cVar == i;
    }

    public static boolean b(c cVar) {
        return a(cVar) || cVar == j;
    }
}
