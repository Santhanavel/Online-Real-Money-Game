package f2;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes4.dex */
final class b0 extends d {
    private final Socket l;

    public b0(Socket socket) {
        kotlin.u.d.l.e(socket, "socket");
        this.l = socket;
    }

    @Override // f2.d
    protected IOException t(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // f2.d
    protected void x() {
        try {
            this.l.close();
        } catch (AssertionError e2) {
            if (!q.e(e2)) {
                throw e2;
            }
            r.a.log(Level.WARNING, "Failed to close timed out socket " + this.l, (Throwable) e2);
        } catch (Exception e3) {
            r.a.log(Level.WARNING, "Failed to close timed out socket " + this.l, (Throwable) e3);
        }
    }
}
