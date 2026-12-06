package com.xiaomi.push.service;

import android.text.TextUtils;
import com.gameskraft.rummyculture.BuildConfig;
import com.xiaomi.push.cr;
import com.xiaomi.push.cs;
import com.xiaomi.push.ct;
import com.xiaomi.push.cu;
import com.xiaomi.push.di;

/* JADX INFO: loaded from: classes3.dex */
public class ax {
    private XMPushService a;

    ax(XMPushService xMPushService) {
        this.a = xMPushService;
    }

    private void a(cr crVar) {
        String strC = crVar.c();
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        String[] strArrSplit = strC.split(";");
        com.xiaomi.push.at atVarA = com.xiaomi.push.ax.a().a(com.xiaomi.push.cf.a(), false);
        if (atVarA == null || strArrSplit.length <= 0) {
            return;
        }
        atVarA.a(strArrSplit);
        this.a.a(20, (Exception) null);
        this.a.a(true);
    }

    private void b(cu cuVar) {
        az.b bVarA;
        String strL = cuVar.l();
        String strK = cuVar.k();
        if (TextUtils.isEmpty(strL) || TextUtils.isEmpty(strK) || (bVarA = az.a().a(strK, strL)) == null) {
            return;
        }
        di.a(this.a, bVarA.f731a, di.a(cuVar.mo272a()), true, true, System.currentTimeMillis());
    }

    private void c(com.xiaomi.push.bt btVar) {
        az.b bVarA;
        String strG = btVar.g();
        String string = Integer.toString(btVar.a());
        if (TextUtils.isEmpty(strG) || TextUtils.isEmpty(string) || (bVarA = az.a().a(string, strG)) == null) {
            return;
        }
        di.a(this.a, bVarA.f731a, btVar.c(), true, true, System.currentTimeMillis());
    }

    public void a(com.xiaomi.push.bt btVar) {
        if (5 != btVar.a()) {
            c(btVar);
        }
        try {
            b(btVar);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a("handle Blob chid = " + btVar.a() + " cmd = " + btVar.m216a() + " packetid = " + btVar.e() + " failure ", e2);
        }
    }

    public void a(cu cuVar) {
        if (!"5".equals(cuVar.k())) {
            b(cuVar);
        }
        String strK = cuVar.k();
        if (TextUtils.isEmpty(strK)) {
            strK = BuildConfig.DISABLE_CONSOLE;
            cuVar.l(BuildConfig.DISABLE_CONSOLE);
        }
        if (strK.equals("0")) {
            com.xiaomi.channel.commonutils.logger.b.m28a("Received wrong packet with chid = 0 : " + cuVar.mo272a());
        }
        if (cuVar instanceof cs) {
            cr crVarA = cuVar.a("kick");
            if (crVarA != null) {
                String strL = cuVar.l();
                String strA = crVarA.a("type");
                String strA2 = crVarA.a("reason");
                com.xiaomi.channel.commonutils.logger.b.m28a("kicked by server, chid=" + strK + " res=" + az.b.a(strL) + " type=" + strA + " reason=" + strA2);
                if (!"wait".equals(strA)) {
                    this.a.a(strK, strL, 3, strA2, strA);
                    az.a().m516a(strK, strL);
                    return;
                }
                az.b bVarA = az.a().a(strK, strL);
                if (bVarA != null) {
                    this.a.a(bVarA);
                    bVarA.a(az.c.unbind, 3, 0, strA2, strA);
                    return;
                }
                return;
            }
        } else if (cuVar instanceof ct) {
            ct ctVar = (ct) cuVar;
            if ("redir".equals(ctVar.b())) {
                cr crVarA2 = ctVar.a("hosts");
                if (crVarA2 != null) {
                    a(crVarA2);
                    return;
                }
                return;
            }
        }
        this.a.m473b().a(this.a, strK, cuVar);
    }

    public void b(com.xiaomi.push.bt btVar) {
        StringBuilder sb;
        String strM194a;
        String string;
        az.c cVar;
        int i;
        int i2;
        String strM216a = btVar.m216a();
        if (btVar.a() != 0) {
            String string2 = Integer.toString(btVar.a());
            if ("SECMSG".equals(btVar.m216a())) {
                if (!btVar.m219a()) {
                    this.a.m473b().a(this.a, string2, btVar);
                    return;
                }
                sb = new StringBuilder();
                sb.append("Recv SECMSG errCode = ");
                sb.append(btVar.b());
                sb.append(" errStr = ");
                strM194a = btVar.m223c();
            } else {
                if (!"BIND".equals(strM216a)) {
                    if ("KICK".equals(strM216a)) {
                        com.xiaomi.push.bh.g gVarA = com.xiaomi.push.bh.g.a(btVar.m220a());
                        String strG = btVar.g();
                        String strM189a = gVarA.m189a();
                        String strM191b = gVarA.m191b();
                        com.xiaomi.channel.commonutils.logger.b.m28a("kicked by server, chid=" + string2 + " res= " + az.b.a(strG) + " type=" + strM189a + " reason=" + strM191b);
                        if (!"wait".equals(strM189a)) {
                            this.a.a(string2, strG, 3, strM191b, strM189a);
                            az.a().m516a(string2, strG);
                            return;
                        }
                        az.b bVarA = az.a().a(string2, strG);
                        if (bVarA != null) {
                            this.a.a(bVarA);
                            bVarA.a(az.c.unbind, 3, 0, strM191b, strM189a);
                            return;
                        }
                        return;
                    }
                    return;
                }
                com.xiaomi.push.bh.d dVarA = com.xiaomi.push.bh.d.a(btVar.m220a());
                String strG2 = btVar.g();
                az.b bVarA2 = az.a().a(string2, strG2);
                if (bVarA2 == null) {
                    return;
                }
                if (dVarA.m168a()) {
                    com.xiaomi.channel.commonutils.logger.b.m28a("SMACK: channel bind succeeded, chid=" + btVar.a());
                    bVarA2.a(az.c.binded, 1, 0, (String) null, (String) null);
                    return;
                }
                String strM167a = dVarA.m167a();
                if ("auth".equals(strM167a)) {
                    if ("invalid-sig".equals(dVarA.m169b())) {
                        com.xiaomi.channel.commonutils.logger.b.m28a("SMACK: bind error invalid-sig token = " + bVarA2.c + " sec = " + bVarA2.h);
                    }
                    cVar = az.c.unbind;
                    i = 1;
                    i2 = 5;
                } else {
                    if ("cancel".equals(strM167a)) {
                        cVar = az.c.unbind;
                        i = 1;
                        i2 = 7;
                    } else if ("wait".equals(strM167a)) {
                        this.a.a(bVarA2);
                        bVarA2.a(az.c.unbind, 1, 7, dVarA.m169b(), strM167a);
                    }
                    string = "SMACK: channel bind failed, chid=" + string2 + " reason=" + dVarA.m169b();
                }
                bVarA2.a(cVar, i, i2, dVarA.m169b(), strM167a);
                az.a().m516a(string2, strG2);
                string = "SMACK: channel bind failed, chid=" + string2 + " reason=" + dVarA.m169b();
            }
            com.xiaomi.channel.commonutils.logger.b.m28a(string);
        }
        if ("PING".equals(strM216a)) {
            byte[] bArrM220a = btVar.m220a();
            if (bArrM220a != null && bArrM220a.length > 0) {
                com.xiaomi.push.bh.j jVarA = com.xiaomi.push.bh.j.a(bArrM220a);
                if (jVarA.m202b()) {
                    bn.a().a(jVarA.m200a());
                }
            }
            if (!"com.xiaomi.xmsf".equals(this.a.getPackageName())) {
                this.a.m470a();
            }
            if (BuildConfig.DISABLE_CONSOLE.equals(btVar.e())) {
                com.xiaomi.channel.commonutils.logger.b.m28a("received a server ping");
            }
            this.a.m474b();
            return;
        }
        if ("SYNC".equals(strM216a)) {
            if ("CONF".equals(btVar.m222b())) {
                bn.a().a(com.xiaomi.push.bh.b.a(btVar.m220a()));
                return;
            }
            if (TextUtils.equals("U", btVar.m222b())) {
                com.xiaomi.push.bt btVar2 = new com.xiaomi.push.bt();
                btVar2.a(0);
                btVar2.a(btVar.m216a(), "UCA");
                btVar2.a(btVar.e());
                XMPushService xMPushService = this.a;
                xMPushService.a(new bl(xMPushService, btVar2));
                return;
            }
            if (!TextUtils.equals("P", btVar.m222b())) {
                return;
            }
            com.xiaomi.push.bh.i iVarA = com.xiaomi.push.bh.i.a(btVar.m220a());
            com.xiaomi.push.bt btVar3 = new com.xiaomi.push.bt();
            btVar3.a(0);
            btVar3.a(btVar.m216a(), "PCA");
            btVar3.a(btVar.e());
            com.xiaomi.push.bh.i iVar = new com.xiaomi.push.bh.i();
            if (iVarA.m198a()) {
                iVar.a(iVarA.m197a());
            }
            btVar3.a(iVar.m335a(), (String) null);
            XMPushService xMPushService2 = this.a;
            xMPushService2.a(new bl(xMPushService2, btVar3));
            sb = new StringBuilder();
            sb.append("ACK msgP: id = ");
            strM194a = btVar.e();
        } else {
            if (!"NOTIFY".equals(btVar.m216a())) {
                return;
            }
            com.xiaomi.push.bh.h hVarA = com.xiaomi.push.bh.h.a(btVar.m220a());
            sb = new StringBuilder();
            sb.append("notify by server err = ");
            sb.append(hVarA.c());
            sb.append(" desc = ");
            strM194a = hVarA.m194a();
        }
        sb.append(strM194a);
        string = sb.toString();
        com.xiaomi.channel.commonutils.logger.b.m28a(string);
    }
}
