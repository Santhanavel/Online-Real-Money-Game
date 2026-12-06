package okhttp3.k0.g;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.text.p;
import kotlin.u.d.l;
import okhttp3.Protocol;

/* JADX INFO: compiled from: StatusLine.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public static final a d = new a(null);
    public final Protocol a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6708b;
    public final String c;

    /* JADX INFO: compiled from: StatusLine.kt */
    public static final class a {
        private a() {
        }

        public final k a(String str) throws IOException {
            Protocol protocol;
            String strSubstring;
            l.e(str, "statusLine");
            int i = 9;
            if (p.B(str, "HTTP/1.", false, 2, null)) {
                if (str.length() < 9 || str.charAt(8) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                int iCharAt = str.charAt(7) - '0';
                if (iCharAt == 0) {
                    protocol = Protocol.HTTP_1_0;
                } else {
                    if (iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: " + str);
                    }
                    protocol = Protocol.HTTP_1_1;
                }
            } else {
                if (!p.B(str, "ICY ", false, 2, null)) {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                protocol = Protocol.HTTP_1_0;
                i = 4;
            }
            int i2 = i + 3;
            if (str.length() < i2) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            try {
                String strSubstring2 = str.substring(i, i2);
                l.d(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                int i3 = Integer.parseInt(strSubstring2);
                if (str.length() <= i2) {
                    strSubstring = "";
                } else {
                    if (str.charAt(i2) != ' ') {
                        throw new ProtocolException("Unexpected status line: " + str);
                    }
                    strSubstring = str.substring(i + 4);
                    l.d(strSubstring, "(this as java.lang.String).substring(startIndex)");
                }
                return new k(protocol, i3, strSubstring);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    public k(Protocol protocol, int i, String str) {
        l.e(protocol, "protocol");
        l.e(str, "message");
        this.a = protocol;
        this.f6708b = i;
        this.c = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.a == Protocol.HTTP_1_0) {
            sb.append("HTTP/1.0");
        } else {
            sb.append("HTTP/1.1");
        }
        sb.append(' ');
        sb.append(this.f6708b);
        sb.append(' ');
        sb.append(this.c);
        String string = sb.toString();
        l.d(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
