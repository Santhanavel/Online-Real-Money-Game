package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import com.reactnativecommunity.webview.RNCWebViewManager;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ah extends o implements r1 {
    private static final String i = "ah";
    public static final String[] j = {"Id", "AppId", "Token", "CreationTime", "ExpirationTime", "MiscData", "type", "directedId"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f821b;
    protected String c;
    protected Date d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Date f822e;
    protected byte[] f;
    protected a g;
    private String h;

    public enum a {
        ACCESS("com.amazon.identity.token.accessToken"),
        REFRESH("com.amazon.identity.token.refreshToken");


        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final String f3a;

        a(String str) {
            this.f3a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f3a;
        }
    }

    public enum b {
        ID(0),
        APP_FAMILY_ID(1),
        TOKEN(2),
        CREATION_TIME(3),
        EXPIRATION_TIME(4),
        MISC_DATA(5),
        TYPE(6),
        DIRECTED_ID(7);


        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final int f5a;

        b(int i) {
            this.f5a = i;
        }
    }

    public ah() {
    }

    public ah(String str, String str2, String str3, Date date, Date date2, byte[] bArr, a aVar) {
        this.f821b = str;
        this.c = str3;
        this.d = v.c(date);
        this.f822e = v.c(date2);
        this.f = bArr;
        this.g = aVar;
        this.h = str2;
    }

    @Override // defpackage.o
    public ContentValues d() {
        ContentValues contentValues = new ContentValues();
        SimpleDateFormat simpleDateFormatA = v.a();
        contentValues.put(j[b.APP_FAMILY_ID.f5a], this.f821b);
        contentValues.put(j[b.TOKEN.f5a], this.c);
        contentValues.put(j[b.CREATION_TIME.f5a], simpleDateFormatA.format(this.d));
        contentValues.put(j[b.EXPIRATION_TIME.f5a], simpleDateFormatA.format(this.f822e));
        contentValues.put(j[b.MISC_DATA.f5a], this.f);
        contentValues.put(j[b.TYPE.f5a], Integer.valueOf(this.g.ordinal()));
        contentValues.put(j[b.DIRECTED_ID.f5a], this.h);
        return contentValues;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ah)) {
            try {
                ah ahVar = (ah) obj;
                return TextUtils.equals(this.f821b, ahVar.k()) && TextUtils.equals(this.c, ahVar.q()) && g(this.d, ahVar.l()) && g(this.f822e, ahVar.r()) && TextUtils.equals(v(), ahVar.v()) && TextUtils.equals(this.h, ahVar.y());
            } catch (NullPointerException e2) {
                q1.h(i, "" + e2.toString());
            }
        }
        return false;
    }

    @Override // defpackage.o
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public s c(Context context) {
        return s.t(context);
    }

    public String k() {
        return this.f821b;
    }

    public Date l() {
        return this.d;
    }

    public void m(String str) {
        this.f821b = str;
    }

    public void n(Date date) {
        this.d = v.c(date);
    }

    public void o(byte[] bArr) {
        this.f = bArr;
    }

    public boolean p(int i2) {
        return this.f822e.getTime() - Calendar.getInstance().getTimeInMillis() >= ((long) (i2 * RNCWebViewManager.COMMAND_CLEAR_FORM_DATA));
    }

    public String q() {
        return this.c;
    }

    public Date r() {
        return this.f822e;
    }

    public void s(long j2) {
        e(j2);
    }

    public void t(String str) {
        this.c = str;
    }

    public String toString() {
        return this.c;
    }

    public void u(Date date) {
        this.f822e = v.c(date);
    }

    public String v() {
        return this.g.toString();
    }

    public void w(String str) {
        this.h = str;
    }

    public String y() {
        return this.h;
    }
}
