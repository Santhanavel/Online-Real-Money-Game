package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.service.at;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class d implements AbstractPushManager {
    private static volatile d a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f69a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private PushConfiguration f70a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f72a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<c, AbstractPushManager> f71a = new HashMap();

    private d(Context context) {
        this.f69a = context.getApplicationContext();
    }

    public static d a(Context context) {
        if (a == null) {
            synchronized (d.class) {
                if (a == null) {
                    a = new d(context);
                }
            }
        }
        return a;
    }

    private void a() {
        AbstractPushManager abstractPushManagerA;
        AbstractPushManager abstractPushManagerA2;
        AbstractPushManager abstractPushManagerA3;
        AbstractPushManager abstractPushManagerA4;
        PushConfiguration pushConfiguration = this.f70a;
        if (pushConfiguration != null) {
            if (pushConfiguration.getOpenHmsPush()) {
                StringBuilder sb = new StringBuilder();
                sb.append("ASSEMBLE_PUSH : ");
                sb.append(" HW user switch : " + this.f70a.getOpenHmsPush() + " HW online switch : " + g.m77a(this.f69a, c.ASSEMBLE_PUSH_HUAWEI) + " HW isSupport : " + y.HUAWEI.equals(l.a(this.f69a)));
                com.xiaomi.channel.commonutils.logger.b.m28a(sb.toString());
            }
            if (this.f70a.getOpenHmsPush() && g.m77a(this.f69a, c.ASSEMBLE_PUSH_HUAWEI) && y.HUAWEI.equals(l.a(this.f69a))) {
                if (!m71a(c.ASSEMBLE_PUSH_HUAWEI)) {
                    c cVar = c.ASSEMBLE_PUSH_HUAWEI;
                    a(cVar, ac.a(this.f69a, cVar));
                }
                com.xiaomi.channel.commonutils.logger.b.c("hw manager add to list");
            } else if (m71a(c.ASSEMBLE_PUSH_HUAWEI) && (abstractPushManagerA = a(c.ASSEMBLE_PUSH_HUAWEI)) != null) {
                m70a(c.ASSEMBLE_PUSH_HUAWEI);
                abstractPushManagerA.unregister();
            }
            if (this.f70a.getOpenFCMPush()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("ASSEMBLE_PUSH : ");
                sb2.append(" FCM user switch : " + this.f70a.getOpenFCMPush() + " FCM online switch : " + g.m77a(this.f69a, c.ASSEMBLE_PUSH_FCM) + " FCM isSupport : " + l.m81a(this.f69a));
                com.xiaomi.channel.commonutils.logger.b.m28a(sb2.toString());
            }
            if (this.f70a.getOpenFCMPush() && g.m77a(this.f69a, c.ASSEMBLE_PUSH_FCM) && l.m81a(this.f69a)) {
                if (!m71a(c.ASSEMBLE_PUSH_FCM)) {
                    c cVar2 = c.ASSEMBLE_PUSH_FCM;
                    a(cVar2, ac.a(this.f69a, cVar2));
                }
                com.xiaomi.channel.commonutils.logger.b.c("fcm manager add to list");
            } else if (m71a(c.ASSEMBLE_PUSH_FCM) && (abstractPushManagerA2 = a(c.ASSEMBLE_PUSH_FCM)) != null) {
                m70a(c.ASSEMBLE_PUSH_FCM);
                abstractPushManagerA2.unregister();
            }
            if (this.f70a.getOpenCOSPush()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("ASSEMBLE_PUSH : ");
                sb3.append(" COS user switch : " + this.f70a.getOpenCOSPush() + " COS online switch : " + g.m77a(this.f69a, c.ASSEMBLE_PUSH_COS) + " COS isSupport : " + l.b(this.f69a));
                com.xiaomi.channel.commonutils.logger.b.m28a(sb3.toString());
            }
            if (this.f70a.getOpenCOSPush() && g.m77a(this.f69a, c.ASSEMBLE_PUSH_COS) && l.b(this.f69a)) {
                c cVar3 = c.ASSEMBLE_PUSH_COS;
                a(cVar3, ac.a(this.f69a, cVar3));
            } else if (m71a(c.ASSEMBLE_PUSH_COS) && (abstractPushManagerA3 = a(c.ASSEMBLE_PUSH_COS)) != null) {
                m70a(c.ASSEMBLE_PUSH_COS);
                abstractPushManagerA3.unregister();
            }
            if (this.f70a.getOpenFTOSPush() && g.m77a(this.f69a, c.ASSEMBLE_PUSH_FTOS) && l.c(this.f69a)) {
                c cVar4 = c.ASSEMBLE_PUSH_FTOS;
                a(cVar4, ac.a(this.f69a, cVar4));
            } else {
                if (!m71a(c.ASSEMBLE_PUSH_FTOS) || (abstractPushManagerA4 = a(c.ASSEMBLE_PUSH_FTOS)) == null) {
                    return;
                }
                m70a(c.ASSEMBLE_PUSH_FTOS);
                abstractPushManagerA4.unregister();
            }
        }
    }

    public AbstractPushManager a(c cVar) {
        return this.f71a.get(cVar);
    }

    public void a(PushConfiguration pushConfiguration) {
        this.f70a = pushConfiguration;
        this.f72a = true;
        if (pushConfiguration.getOpenHmsPush() || this.f70a.getOpenFCMPush() || this.f70a.getOpenCOSPush() || this.f70a.getOpenFTOSPush()) {
            at.a(this.f69a).a(new e(this, 101, "assemblePush"));
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m70a(c cVar) {
        this.f71a.remove(cVar);
    }

    public void a(c cVar, AbstractPushManager abstractPushManager) {
        if (abstractPushManager != null) {
            if (this.f71a.containsKey(cVar)) {
                this.f71a.remove(cVar);
            }
            this.f71a.put(cVar, abstractPushManager);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m71a(c cVar) {
        return this.f71a.containsKey(cVar);
    }

    public boolean b(c cVar) {
        int i = f.a[cVar.ordinal()];
        boolean openCOSPush = false;
        if (i == 1) {
            PushConfiguration pushConfiguration = this.f70a;
            if (pushConfiguration != null) {
                return pushConfiguration.getOpenHmsPush();
            }
            return false;
        }
        if (i == 2) {
            PushConfiguration pushConfiguration2 = this.f70a;
            if (pushConfiguration2 != null) {
                return pushConfiguration2.getOpenFCMPush();
            }
            return false;
        }
        if (i == 3) {
            PushConfiguration pushConfiguration3 = this.f70a;
            if (pushConfiguration3 != null) {
                openCOSPush = pushConfiguration3.getOpenCOSPush();
            }
        } else if (i != 4) {
            return false;
        }
        PushConfiguration pushConfiguration4 = this.f70a;
        return pushConfiguration4 != null ? pushConfiguration4.getOpenFTOSPush() : openCOSPush;
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void register() {
        com.xiaomi.channel.commonutils.logger.b.m28a("ASSEMBLE_PUSH : assemble push register");
        if (this.f71a.size() <= 0) {
            a();
        }
        if (this.f71a.size() > 0) {
            for (AbstractPushManager abstractPushManager : this.f71a.values()) {
                if (abstractPushManager != null) {
                    abstractPushManager.register();
                }
            }
            g.m73a(this.f69a);
        }
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void unregister() {
        com.xiaomi.channel.commonutils.logger.b.m28a("ASSEMBLE_PUSH : assemble push unregister");
        for (AbstractPushManager abstractPushManager : this.f71a.values()) {
            if (abstractPushManager != null) {
                abstractPushManager.unregister();
            }
        }
        this.f71a.clear();
    }
}
