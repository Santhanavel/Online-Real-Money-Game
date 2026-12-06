package okhttp3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: compiled from: Dns.kt */
/* JADX INFO: loaded from: classes4.dex */
final class s implements t {
    @Override // okhttp3.t
    public List<InetAddress> a(String str) throws UnknownHostException {
        kotlin.u.d.l.e(str, "hostname");
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            kotlin.u.d.l.d(allByName, "InetAddress.getAllByName(hostname)");
            return kotlin.collections.j.G(allByName);
        } catch (NullPointerException e2) {
            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of " + str);
            unknownHostException.initCause(e2);
            throw unknownHostException;
        }
    }
}
