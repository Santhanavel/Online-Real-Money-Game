package okhttp3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: compiled from: Dns.kt */
/* JADX INFO: loaded from: classes4.dex */
public interface t {
    public static final t a = new s();

    List<InetAddress> a(String str) throws UnknownHostException;
}
