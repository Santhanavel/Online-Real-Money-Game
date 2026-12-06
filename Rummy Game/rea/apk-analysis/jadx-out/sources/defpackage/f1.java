package defpackage;

import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class f1 extends ah {
    public f1() {
        this.g = ah.a.ACCESS;
    }

    public f1(String str, String str2, String str3, long j, byte[] bArr) {
        this(str, str2, str3, new Date(), j, bArr);
    }

    public f1(String str, String str2, String str3, Date date, long j, byte[] bArr) {
        this(str, str2, str3, date, new Date(date.getTime() + j), bArr);
    }

    public f1(String str, String str2, String str3, Date date, Date date2, byte[] bArr) {
        super(str, str2, str3, date, date2, bArr, ah.a.ACCESS);
    }
}
