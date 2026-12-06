package live.hms.video.utils;

import android.util.Base64;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import live.hms.video.error.ErrorFactory;
import live.hms.video.error.HMSException;

/* JADX INFO: compiled from: AuthTokenUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final d a = new d();

    /* JADX INFO: compiled from: AuthTokenUtils.kt */
    public static final class a {

        @SerializedName("room_id")
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("user_id")
        private final String f6528b;

        @SerializedName("role")
        private final String c;

        public final String a() {
            return this.c;
        }

        public final String b() {
            return this.a;
        }

        public final String c() {
            return this.f6528b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.u.d.l.a(this.a, aVar.a) && kotlin.u.d.l.a(this.f6528b, aVar.f6528b) && kotlin.u.d.l.a(this.c, aVar.c);
        }

        public int hashCode() {
            return (((this.a.hashCode() * 31) + this.f6528b.hashCode()) * 31) + this.c.hashCode();
        }

        public String toString() {
            return "AuthToken(roomId=" + this.a + ", userId=" + this.f6528b + ", role=" + this.c + ')';
        }
    }

    private d() {
    }

    public final a a(String str) throws HMSException {
        kotlin.u.d.l.e(str, "token");
        HMSLogger.a("AuthTokenUtils", kotlin.u.d.l.l("getJWTPayload: token=", str));
        if (str.length() == 0) {
            throw ErrorFactory.b.f(ErrorFactory.b.a, ErrorFactory.Action.INIT, "Token cannot be an empty string", null, null, 12, null);
        }
        List listO0 = kotlin.text.q.o0(str, new String[]{"."}, false, 0, 6, null);
        if (listO0.size() != 3) {
            ErrorFactory.b.f(ErrorFactory.b.a, ErrorFactory.Action.INIT, "Expected 3 '.' separate fields - header, payload and signature respectively", null, null, 12, null);
        }
        try {
            byte[] bArrDecode = Base64.decode((String) listO0.get(1), 0);
            kotlin.u.d.l.d(bArrDecode, "payloadBytes");
            Charset charset = StandardCharsets.UTF_8;
            kotlin.u.d.l.d(charset, "UTF_8");
            Object objFromJson = h.a.a().fromJson(new String(bArrDecode, charset), (Class<Object>) a.class);
            kotlin.u.d.l.d(objFromJson, "GsonUtils.gson.fromJson(payloadStr, AuthToken::class.java)");
            return (a) objFromJson;
        } catch (JsonSyntaxException e2) {
            HMSLogger.a.c("AuthTokenUtils", "Error parsing json", e2);
            throw ErrorFactory.b.f(ErrorFactory.b.a, ErrorFactory.Action.INIT, "Token is missing room id", null, null, 12, null);
        } catch (Exception e3) {
            HMSLogger.a.c("AuthTokenUtils", "Error not parsing json", e3);
            ErrorFactory.b bVar = ErrorFactory.b.a;
            ErrorFactory.Action action = ErrorFactory.Action.INIT;
            String message = e3.getMessage();
            if (message == null) {
                message = "";
            }
            throw ErrorFactory.b.f(bVar, action, message, null, null, 12, null);
        }
    }
}
