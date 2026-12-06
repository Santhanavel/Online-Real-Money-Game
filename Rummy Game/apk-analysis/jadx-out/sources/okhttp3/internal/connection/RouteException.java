package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.u.d.l;

/* JADX INFO: compiled from: RouteException.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class RouteException extends RuntimeException {
    private IOException a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IOException f6604b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RouteException(IOException iOException) {
        super(iOException);
        l.e(iOException, "firstConnectException");
        this.f6604b = iOException;
        this.a = iOException;
    }

    public final void a(IOException iOException) {
        l.e(iOException, "e");
        kotlin.b.a(this.f6604b, iOException);
        this.a = iOException;
    }

    public final IOException b() {
        return this.f6604b;
    }

    public final IOException c() {
        return this.a;
    }
}
