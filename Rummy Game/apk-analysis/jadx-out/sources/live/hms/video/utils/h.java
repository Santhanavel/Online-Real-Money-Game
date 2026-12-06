package live.hms.video.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* JADX INFO: compiled from: GsonUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static final h a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Gson f6530b;

    static {
        Gson gsonCreate = new GsonBuilder().create();
        kotlin.u.d.l.d(gsonCreate, "GsonBuilder().create()");
        f6530b = gsonCreate;
    }

    private h() {
    }

    public final Gson a() {
        return f6530b;
    }
}
