package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.co;
import com.xiaomi.push.service.XMPushService.b;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
public class t extends XMPushService.j {
    private XMPushService a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f802a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5534b;
    private String c;

    public t(XMPushService xMPushService, String str, String str2, String str3, byte[] bArr) {
        super(9);
        this.a = xMPushService;
        this.f802a = str;
        this.f803a = bArr;
        this.f5534b = str2;
        this.c = str3;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "register app";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo267a() {
        az.b next;
        q qVarM555a = r.m555a((Context) this.a);
        if (qVarM555a == null) {
            try {
                qVarM555a = r.a(this.a, this.f802a, this.f5534b, this.c);
            } catch (Exception e2) {
                com.xiaomi.channel.commonutils.logger.b.d("fail to register push account. " + e2);
            }
        }
        if (qVarM555a == null) {
            com.xiaomi.channel.commonutils.logger.b.d("no account for registration.");
            u.a(this.a, ErrorCode.ERROR_AUTHERICATION_ERROR, "no account.");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("do registration now.");
        Collection<az.b> collectionM512a = az.a().m512a("5");
        if (collectionM512a.isEmpty()) {
            next = qVarM555a.a(this.a);
            ad.a(this.a, next);
            az.a().a(next);
        } else {
            next = collectionM512a.iterator().next();
        }
        if (!this.a.m476c()) {
            u.a(this.f802a, this.f803a);
            this.a.a(true);
            return;
        }
        try {
            if (next.f729a == az.c.binded) {
                ad.a(this.a, this.f802a, this.f803a);
            } else if (next.f729a == az.c.unbind) {
                u.a(this.f802a, this.f803a);
                XMPushService xMPushService = this.a;
                XMPushService xMPushService2 = this.a;
                xMPushService2.getClass();
                xMPushService.a(xMPushService2.new b(next));
            }
        } catch (co e3) {
            com.xiaomi.channel.commonutils.logger.b.d("meet error, disconnect connection. " + e3);
            this.a.a(10, e3);
        }
    }
}
