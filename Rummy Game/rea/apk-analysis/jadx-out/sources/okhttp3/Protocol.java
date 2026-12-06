package okhttp3;

import java.io.IOException;

/* JADX INFO: compiled from: Protocol.kt */
/* JADX INFO: loaded from: classes4.dex */
public enum Protocol {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");

    public static final a Companion = new a(null);
    private final String protocol;

    /* JADX INFO: compiled from: Protocol.kt */
    public static final class a {
        private a() {
        }

        public final Protocol a(String str) throws IOException {
            kotlin.u.d.l.e(str, "protocol");
            if (kotlin.u.d.l.a(str, Protocol.HTTP_1_0.protocol)) {
                return Protocol.HTTP_1_0;
            }
            if (kotlin.u.d.l.a(str, Protocol.HTTP_1_1.protocol)) {
                return Protocol.HTTP_1_1;
            }
            if (kotlin.u.d.l.a(str, Protocol.H2_PRIOR_KNOWLEDGE.protocol)) {
                return Protocol.H2_PRIOR_KNOWLEDGE;
            }
            if (kotlin.u.d.l.a(str, Protocol.HTTP_2.protocol)) {
                return Protocol.HTTP_2;
            }
            if (kotlin.u.d.l.a(str, Protocol.SPDY_3.protocol)) {
                return Protocol.SPDY_3;
            }
            if (kotlin.u.d.l.a(str, Protocol.QUIC.protocol)) {
                return Protocol.QUIC;
            }
            throw new IOException("Unexpected protocol: " + str);
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    Protocol(String str) {
        this.protocol = str;
    }

    public static final Protocol get(String str) throws IOException {
        return Companion.a(str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.protocol;
    }
}
