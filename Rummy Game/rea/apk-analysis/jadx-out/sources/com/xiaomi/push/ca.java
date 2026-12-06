package com.xiaomi.push;

import android.os.SystemClock;
import android.text.TextUtils;
import com.gameskraft.rummyculture.BuildConfig;
import com.xiaomi.push.service.XMPushService;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class ca extends ck {
    private bv a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bw f238a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Thread f239a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f240a;

    public ca(XMPushService xMPushService, cf cfVar) {
        super(xMPushService, cfVar);
    }

    private bt a(boolean z) {
        bz bzVar = new bz();
        if (z) {
            bzVar.a(BuildConfig.DISABLE_CONSOLE);
        }
        return bzVar;
    }

    private void h() throws co {
        try {
            this.a = new bv(((ck) this).f268a.getInputStream(), this);
            this.f238a = new bw(((ck) this).f268a.getOutputStream(), this);
            cb cbVar = new cb(this, "Blob Reader (" + ((ce) this).f5391b + ")");
            this.f239a = cbVar;
            cbVar.start();
        } catch (Exception e2) {
            throw new co("Error to init reader and writer", e2);
        }
    }

    @Override // com.xiaomi.push.ck
    /* JADX INFO: renamed from: a */
    protected synchronized void mo266a() {
        h();
        this.f238a.a();
    }

    @Override // com.xiaomi.push.ck
    protected synchronized void a(int i, Exception exc) {
        if (this.a != null) {
            this.a.b();
            this.a = null;
        }
        if (this.f238a != null) {
            try {
                this.f238a.b();
            } catch (Exception e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
            }
            this.f238a = null;
        }
        this.f240a = null;
        super.a(i, exc);
    }

    void a(bt btVar) {
        if (btVar == null) {
            return;
        }
        if (btVar.m219a()) {
            com.xiaomi.channel.commonutils.logger.b.m28a("[Slim] RCV blob chid=" + btVar.a() + "; id=" + btVar.e() + "; errCode=" + btVar.b() + "; err=" + btVar.m223c());
        }
        if (btVar.a() == 0) {
            if ("PING".equals(btVar.m216a())) {
                com.xiaomi.channel.commonutils.logger.b.m28a("[Slim] RCV ping id=" + btVar.e());
                g();
            } else if ("CLOSE".equals(btVar.m216a())) {
                c(13, null);
            }
        }
        Iterator<ce.a> it = ((ce) this).f257a.values().iterator();
        while (it.hasNext()) {
            it.next().a(btVar);
        }
    }

    @Override // com.xiaomi.push.ce
    @Deprecated
    public void a(cu cuVar) throws co {
        b(bt.a(cuVar, (String) null));
    }

    @Override // com.xiaomi.push.ce
    public synchronized void a(com.xiaomi.push.service.az.b bVar) {
        bs.a(bVar, c(), this);
    }

    @Override // com.xiaomi.push.ce
    public synchronized void a(String str, String str2) {
        bs.a(str, str2, this);
    }

    @Override // com.xiaomi.push.ck
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected void mo248a(boolean z) throws co {
        if (this.f238a == null) {
            throw new co("The BlobWriter is null.");
        }
        bt btVarA = a(z);
        com.xiaomi.channel.commonutils.logger.b.m28a("[Slim] SND ping id=" + btVarA.e());
        b(btVarA);
        f();
    }

    @Override // com.xiaomi.push.ck, com.xiaomi.push.ce
    public void a(bt[] btVarArr) throws co {
        for (bt btVar : btVarArr) {
            b(btVar);
        }
    }

    @Override // com.xiaomi.push.ce
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean mo249a() {
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized byte[] m250a() {
        if (this.f240a == null && !TextUtils.isEmpty(((ce) this).f254a)) {
            String strM523a = com.xiaomi.push.service.bn.m523a();
            this.f240a = com.xiaomi.push.service.bh.a(((ce) this).f254a.getBytes(), (((ce) this).f254a.substring(((ce) this).f254a.length() / 2) + strM523a.substring(strM523a.length() / 2)).getBytes());
        }
        return this.f240a;
    }

    @Override // com.xiaomi.push.ce
    public void b(bt btVar) throws co {
        bw bwVar = this.f238a;
        if (bwVar == null) {
            throw new co("the writer is null.");
        }
        try {
            int iA = bwVar.a(btVar);
            ((ce) this).d = SystemClock.elapsedRealtime();
            String strF = btVar.f();
            if (!TextUtils.isEmpty(strF)) {
                di.a(((ce) this).f253a, strF, iA, false, true, System.currentTimeMillis());
            }
            Iterator<ce.a> it = ((ce) this).f260b.values().iterator();
            while (it.hasNext()) {
                it.next().a(btVar);
            }
        } catch (Exception e2) {
            throw new co(e2);
        }
    }

    void b(cu cuVar) {
        if (cuVar == null) {
            return;
        }
        Iterator<ce.a> it = ((ce) this).f257a.values().iterator();
        while (it.hasNext()) {
            it.next().a(cuVar);
        }
    }
}
