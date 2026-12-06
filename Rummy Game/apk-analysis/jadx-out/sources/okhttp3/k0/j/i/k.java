package okhttp3.k0.j.i;

import java.util.List;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;

/* JADX INFO: compiled from: SocketAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
public interface k {
    boolean a(SSLSocket sSLSocket);

    String b(SSLSocket sSLSocket);

    void c(SSLSocket sSLSocket, String str, List<? extends Protocol> list);

    boolean isSupported();
}
