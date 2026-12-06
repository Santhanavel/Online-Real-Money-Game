package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class cc implements cp {
    public static boolean a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ce f242a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SimpleDateFormat f245a = new SimpleDateFormat("hh:mm:ss aaa");

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f241a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f5390b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private cg f243a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final String f244a = "[Slim] ";

    class a implements ci, cq {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f246a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f247a;

        a(boolean z) {
            this.f247a = true;
            this.f247a = z;
            this.f246a = z ? " RCV " : " Sent ";
        }

        @Override // com.xiaomi.push.ci
        public void a(bt btVar) {
            StringBuilder sb;
            String string;
            if (cc.a) {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(cc.this.f245a.format(new Date()));
                sb.append(this.f246a);
                string = btVar.toString();
            } else {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(cc.this.f245a.format(new Date()));
                sb.append(this.f246a);
                sb.append(" Blob [");
                sb.append(btVar.m216a());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(btVar.a());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(btVar.e());
                string = "]";
            }
            sb.append(string);
            com.xiaomi.channel.commonutils.logger.b.c(sb.toString());
            if (btVar == null || btVar.a() != 99999) {
                return;
            }
            String strM216a = btVar.m216a();
            bt btVar2 = null;
            if (!this.f247a) {
                if ("BIND".equals(strM216a)) {
                    com.xiaomi.channel.commonutils.logger.b.m28a("build binded result for loopback.");
                    bh.d dVar = new bh.d();
                    dVar.a(true);
                    dVar.c("login success.");
                    dVar.b("success");
                    dVar.a("success");
                    bt btVar3 = new bt();
                    btVar3.a(dVar.m335a(), (String) null);
                    btVar3.a((short) 2);
                    btVar3.a(99999);
                    btVar3.a("BIND", (String) null);
                    btVar3.a(btVar.e());
                    btVar3.b(null);
                    btVar3.c(btVar.g());
                    btVar2 = btVar3;
                } else if (!"UBND".equals(strM216a) && "SECMSG".equals(strM216a)) {
                    bt btVar4 = new bt();
                    btVar4.a(99999);
                    btVar4.a("SECMSG", (String) null);
                    btVar4.c(btVar.g());
                    btVar4.a(btVar.e());
                    btVar4.a(btVar.m218a());
                    btVar4.b(btVar.f());
                    btVar4.a(btVar.m221a(com.xiaomi.push.service.az.a().a(String.valueOf(99999), btVar.g()).h), (String) null);
                    btVar2 = btVar4;
                }
            }
            if (btVar2 != null) {
                for (Map.Entry<ci, ce.a> entry : cc.this.f242a.m257a().entrySet()) {
                    if (cc.this.f241a != entry.getKey()) {
                        entry.getValue().a(btVar2);
                    }
                }
            }
        }

        @Override // com.xiaomi.push.ci
        public void a(cu cuVar) {
            StringBuilder sb;
            String strMo272a;
            if (cc.a) {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(cc.this.f245a.format(new Date()));
                sb.append(this.f246a);
                sb.append(" PKT ");
                strMo272a = cuVar.mo272a();
            } else {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(cc.this.f245a.format(new Date()));
                sb.append(this.f246a);
                sb.append(" PKT [");
                sb.append(cuVar.k());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(cuVar.j());
                strMo272a = "]";
            }
            sb.append(strMo272a);
            com.xiaomi.channel.commonutils.logger.b.c(sb.toString());
        }

        @Override // com.xiaomi.push.cq
        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean mo253a(cu cuVar) {
            return true;
        }
    }

    public cc(ce ceVar) {
        this.f242a = null;
        this.f242a = ceVar;
        a();
    }

    private void a() {
        this.f241a = new a(true);
        this.f5390b = new a(false);
        ce ceVar = this.f242a;
        a aVar = this.f241a;
        ceVar.a(aVar, aVar);
        ce ceVar2 = this.f242a;
        a aVar2 = this.f5390b;
        ceVar2.b(aVar2, aVar2);
        this.f243a = new cd(this);
    }
}
