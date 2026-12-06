package com.xiaomi.push;

import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
class cd implements cg {
    final /* synthetic */ cc a;

    cd(cc ccVar) {
        this.a = ccVar;
    }

    @Override // com.xiaomi.push.cg
    public void a(ce ceVar) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + this.a.f245a.format(new Date()) + " Connection started (" + this.a.f242a.hashCode() + ")");
    }

    @Override // com.xiaomi.push.cg
    public void a(ce ceVar, int i, Exception exc) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + this.a.f245a.format(new Date()) + " Connection closed (" + this.a.f242a.hashCode() + ")");
    }

    @Override // com.xiaomi.push.cg
    public void a(ce ceVar, Exception exc) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + this.a.f245a.format(new Date()) + " Reconnection failed due to an exception (" + this.a.f242a.hashCode() + ")");
        exc.printStackTrace();
    }

    @Override // com.xiaomi.push.cg
    public void b(ce ceVar) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + this.a.f245a.format(new Date()) + " Connection reconnected (" + this.a.f242a.hashCode() + ")");
    }
}
