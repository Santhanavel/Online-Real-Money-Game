package com.xiaomi.push;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.service.XMPushService;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ck extends ce {
    protected Exception a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Socket f268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected XMPushService f5396b;
    private int c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    String f269c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected volatile long f5397e;
    protected volatile long f;
    protected volatile long g;
    private long h;

    public ck(XMPushService xMPushService, cf cfVar) {
        super(xMPushService, cfVar);
        this.a = null;
        this.f269c = null;
        this.f5397e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.h = 0L;
        this.f5396b = xMPushService;
    }

    private void a(cf cfVar) throws Throwable {
        a(cfVar.c(), cfVar.m261a());
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x026a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x022d  */
    /* JADX WARN: Code duplicated, block: B:58:0x022f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0243  */
    /* JADX WARN: Code duplicated, block: B:61:0x025b  */
    /* JADX WARN: Code duplicated, block: B:70:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:72:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:86:0x030b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0324 A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x022f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x02b0, please report this as an issue */
    private void a(String str, int i) throws Throwable {
        long j;
        boolean z;
        String str2;
        String str3;
        String str4;
        this.a = null;
        ArrayList<String> arrayList = new ArrayList<>();
        int iIntValue = com.xiaomi.channel.commonutils.logger.b.a("get bucket for host : " + str).intValue();
        at atVarA = a(str);
        com.xiaomi.channel.commonutils.logger.b.a(Integer.valueOf(iIntValue));
        if (atVarA != null) {
            arrayList = atVarA.a(true);
        }
        at atVarD = ax.a().d(str);
        if (atVarD != null) {
            for (String str5 : atVarD.a(true)) {
                if (arrayList.indexOf(str5) == -1) {
                    arrayList.add(str5);
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(str);
        }
        long j2 = 0;
        this.g = 0L;
        SystemClock.elapsedRealtime();
        String strM91a = al.m91a((Context) this.f5396b);
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = arrayList.iterator();
        String str6 = "";
        while (true) {
            if (it.hasNext()) {
                String next = it.next();
                long jCurrentTimeMillis = System.currentTimeMillis();
                ((ce) this).f249a++;
                try {
                    StringBuilder sb2 = new StringBuilder();
                    try {
                        sb2.append("begin to connect to ");
                        sb2.append(next);
                        com.xiaomi.channel.commonutils.logger.b.m28a(sb2.toString());
                        this.f268a = a();
                        this.f268a.connect(av.m106a(next, i), 8000);
                        com.xiaomi.channel.commonutils.logger.b.m28a("tcp connected");
                        this.f268a.setTcpNoDelay(true);
                        this.d = next;
                        mo266a();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        ((ce) this).f250a = jCurrentTimeMillis2;
                        ((ce) this).f259b = strM91a;
                        if (atVarA != null) {
                            it = it;
                            sb = sb;
                            str2 = strM91a;
                            j = 0;
                            atVarA = atVarA;
                            try {
                                atVarA.b(next, jCurrentTimeMillis2, 0L);
                            } catch (Exception e2) {
                                e = e2;
                                str3 = str2;
                                try {
                                    this.a = e;
                                    com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                                    sb.append("SMACK: Could not connect to ");
                                    sb.append(next);
                                    sb.append(" port:");
                                    sb.append(i);
                                    sb.append(" err:");
                                    sb.append(this.a.getClass().getSimpleName());
                                    sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                                    if (TextUtils.isEmpty(str6)) {
                                        str4 = next;
                                    } else {
                                        str4 = str6 + "|" + next;
                                    }
                                    if (atVarA != null) {
                                        atVarA.b(next, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.a);
                                    }
                                    if (!TextUtils.equals(str3, al.m91a((Context) this.f5396b))) {
                                        z = false;
                                        break;
                                    }
                                    str6 = str4;
                                    sb = sb;
                                    strM91a = str3;
                                    it = it;
                                    j2 = j;
                                    atVarA = atVarA;
                                } catch (Throwable th) {
                                    th = th;
                                    com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                                    sb.append("SMACK: Could not connect to ");
                                    sb.append(next);
                                    sb.append(" port:");
                                    sb.append(i);
                                    sb.append(" err:");
                                    sb.append(this.a.getClass().getSimpleName());
                                    sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                                    if (!TextUtils.isEmpty(str6)) {
                                        String str7 = str6 + "|" + next;
                                    }
                                    if (atVarA != null) {
                                        atVarA.b(next, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.a);
                                    }
                                    if (TextUtils.equals(str3, al.m91a((Context) this.f5396b))) {
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    this.a = new Exception("abnormal exception", th);
                                    com.xiaomi.channel.commonutils.logger.b.a(th);
                                    com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                                    sb.append("SMACK: Could not connect to ");
                                    sb.append(next);
                                    sb.append(" port:");
                                    sb.append(i);
                                    sb.append(" err:");
                                    sb.append(this.a.getClass().getSimpleName());
                                    sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                                    str4 = TextUtils.isEmpty(str6) ? next : str6 + "|" + next;
                                    if (atVarA != null) {
                                        atVarA.b(next, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.a);
                                    }
                                    String str8 = str2;
                                    if (!TextUtils.equals(str8, al.m91a((Context) this.f5396b))) {
                                        z = false;
                                        break;
                                    }
                                    str3 = str8;
                                    str6 = str4;
                                    sb = sb;
                                    strM91a = str3;
                                    it = it;
                                    j2 = j;
                                    atVarA = atVarA;
                                } catch (Throwable th3) {
                                    th = th3;
                                    str6 = str6;
                                    str3 = str2;
                                    com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                                    sb.append("SMACK: Could not connect to ");
                                    sb.append(next);
                                    sb.append(" port:");
                                    sb.append(i);
                                    sb.append(" err:");
                                    sb.append(this.a.getClass().getSimpleName());
                                    sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                                    if (!TextUtils.isEmpty(str6)) {
                                        String str9 = str6 + "|" + next;
                                    }
                                    if (atVarA != null) {
                                        atVarA.b(next, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.a);
                                    }
                                    if (TextUtils.equals(str3, al.m91a((Context) this.f5396b))) {
                                        throw th;
                                    }
                                }
                            }
                        } else {
                            it = it;
                            sb = sb;
                            str2 = strM91a;
                            atVarA = atVarA;
                            j = 0;
                        }
                        this.g = SystemClock.elapsedRealtime();
                        com.xiaomi.channel.commonutils.logger.b.m28a("connected to " + next + " in " + ((ce) this).f250a);
                        z = true;
                        break;
                    } catch (Exception e3) {
                        e = e3;
                        j = 0;
                        str3 = strM91a;
                        this.a = e;
                        com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                        sb.append("SMACK: Could not connect to ");
                        sb.append(next);
                        sb.append(" port:");
                        sb.append(i);
                        sb.append(" err:");
                        sb.append(this.a.getClass().getSimpleName());
                        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                        if (TextUtils.isEmpty(str6)) {
                            str4 = next;
                        } else {
                            str4 = str6 + "|" + next;
                        }
                        if (atVarA != null) {
                            atVarA.b(next, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.a);
                        }
                        if (!TextUtils.equals(str3, al.m91a((Context) this.f5396b))) {
                            z = false;
                            ax.a().m116c();
                            SystemClock.elapsedRealtime();
                            if (z) {
                            }
                            if (this.h != j) {
                                this.h = SystemClock.elapsedRealtime();
                                al.b(this.f5396b.getApplicationContext());
                            } else {
                                this.h = SystemClock.elapsedRealtime();
                                al.b(this.f5396b.getApplicationContext());
                            }
                            throw new co(sb.toString());
                        }
                        str6 = str4;
                        sb = sb;
                        strM91a = str3;
                        it = it;
                        j2 = j;
                        atVarA = atVarA;
                    } catch (Throwable th4) {
                        th = th4;
                        it = it;
                        sb = sb;
                        str2 = strM91a;
                        atVarA = atVarA;
                        j = 0;
                    }
                } catch (Exception e4) {
                    e = e4;
                    j = j2;
                } catch (Throwable th5) {
                    th = th5;
                    it = it;
                    sb = sb;
                    str2 = strM91a;
                    j = j2;
                    atVarA = atVarA;
                }
            } else {
                sb = sb;
                j = j2;
            }
            z = false;
            str6 = str4;
            sb = sb;
            strM91a = str3;
            it = it;
            j2 = j;
            atVarA = atVarA;
        }
        ax.a().m116c();
        SystemClock.elapsedRealtime();
        if (z) {
            if (this.h != j || SystemClock.elapsedRealtime() - this.h > 480000) {
                this.h = SystemClock.elapsedRealtime();
                al.b(this.f5396b.getApplicationContext());
            }
            throw new co(sb.toString());
        }
    }

    at a(String str) {
        at atVarA = ax.a().a(str, false);
        if (!atVarA.b()) {
            dg.a(new cn(this, str));
        }
        return atVarA;
    }

    @Override // com.xiaomi.push.ce
    /* JADX INFO: renamed from: a */
    public String mo256a() {
        return this.d;
    }

    public Socket a() {
        return new Socket();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected synchronized void mo266a() {
    }

    protected synchronized void a(int i, Exception exc) {
        if (a() == 2) {
            return;
        }
        a(2, i, exc);
        ((ce) this).f254a = "";
        try {
            this.f268a.close();
        } catch (Throwable unused) {
        }
        this.f5397e = 0L;
        this.f = 0L;
    }

    protected void a(Exception exc) {
        if (SystemClock.elapsedRealtime() - this.g < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            if (!al.m94a((Context) this.f5396b)) {
                return;
            }
            int i = this.c + 1;
            this.c = i;
            if (i < 2) {
                return;
            }
            String strMo256a = mo256a();
            com.xiaomi.channel.commonutils.logger.b.m28a("max short conn time reached, sink down current host:" + strMo256a);
            a(strMo256a, 0L, exc);
        }
        this.c = 0;
    }

    protected void a(String str, long j, Exception exc) {
        at atVarA = ax.a().a(cf.a(), false);
        if (atVarA != null) {
            atVarA.b(str, j, 0L, exc);
            ax.a().m116c();
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo248a(boolean z);

    @Override // com.xiaomi.push.ce
    public void a(bt[] btVarArr) throws co {
        throw new co("Don't support send Blob");
    }

    @Override // com.xiaomi.push.ce
    public void b(int i, Exception exc) {
        a(i, exc);
        if ((exc != null || i == 18) && this.g != 0) {
            a(exc);
        }
    }

    @Override // com.xiaomi.push.ce
    public void b(boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        mo248a(z);
        com.xiaomi.push.service.n.a(this.f5396b).m542c();
        if (z) {
            return;
        }
        this.f5396b.a(new cl(this, 13, jElapsedRealtime, jCurrentTimeMillis), 10000L);
    }

    public String c() {
        return ((ce) this).f254a;
    }

    public void c(int i, Exception exc) {
        this.f5396b.a(new cm(this, 2, i, exc));
    }

    public synchronized void e() {
        try {
            if (!m260c() && !m259b()) {
                a(0, 0, (Exception) null);
                a(((ce) this).f251a);
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m28a("WARNING: current xmpp has connected");
        } catch (IOException e2) {
            throw new co(e2);
        }
    }

    public void f() {
        this.f5397e = SystemClock.elapsedRealtime();
    }

    public void g() {
        this.f = SystemClock.elapsedRealtime();
    }
}
