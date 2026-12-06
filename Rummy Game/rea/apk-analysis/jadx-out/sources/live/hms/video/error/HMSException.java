package live.hms.video.error;

import com.xiaomi.mipush.sdk.PushMessageHelper;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.HashMap;
import kotlin.u.d.g;
import kotlin.u.d.l;

/* JADX INFO: compiled from: HMSException.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class HMSException extends Exception {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6273b;
    private final String c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6274e;
    private final HashMap<String, Object> f;
    private String g;

    public /* synthetic */ HMSException(int i, String str, String str2, String str3, String str4, Throwable th, boolean z, HashMap map, int i2, g gVar) {
        this(i, str, str2, str3, str4, (i2 & 32) != 0 ? null : th, (i2 & 64) != 0 ? true : z, (i2 & 128) != 0 ? new HashMap() : map);
    }

    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.g;
    }

    public final String d() {
        return this.f6273b;
    }

    public final void e(String str) {
        l.e(str, "<set-?>");
        this.g = str;
    }

    public final void f(boolean z) {
        this.f6274e = z;
    }

    public HashMap<String, Object> g() {
        this.f.put("error_code", Integer.valueOf(this.a));
        this.f.put(PushMessageHelper.ERROR_MESSAGE, getMessage());
        this.f.put("error_description", this.g);
        this.f.put(PaymentConstants.LogCategory.ACTION, this.c);
        this.f.put("is_terminal", Boolean.valueOf(this.f6274e));
        return this.f;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.d;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return this.f6273b + ": " + getMessage() + " [code=" + this.a + ", action=" + this.c + ", description=" + this.g + ", cause=" + getCause() + ']';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HMSException(int i, String str, String str2, String str3, String str4, Throwable th, boolean z, HashMap<String, Object> map) {
        super(str3, th);
        l.e(str, "name");
        l.e(str2, PaymentConstants.LogCategory.ACTION);
        l.e(str3, "message");
        l.e(str4, "description");
        l.e(map, "params");
        this.a = i;
        this.f6273b = str;
        this.c = str2;
        this.d = str3;
        this.f6274e = z;
        this.f = map;
        this.g = str4;
    }
}
