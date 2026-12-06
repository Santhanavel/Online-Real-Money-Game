package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: PushObserver.kt */
/* JADX INFO: loaded from: classes4.dex */
public interface k {
    public static final k a = new j();

    boolean a(int i, List<a> list);

    boolean b(int i, List<a> list, boolean z);

    void c(int i, ErrorCode errorCode);

    boolean d(int i, f2.h hVar, int i2, boolean z) throws IOException;
}
