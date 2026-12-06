package com.xiaomi.push;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
class az extends at {
    at a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ax f122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ at f5359b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    az(ax axVar, String str, at atVar) {
        super(str);
        this.f122a = axVar;
        this.f5359b = atVar;
        at atVar2 = this.f5359b;
        this.a = atVar2;
        ((at) this).f108b = ((at) this).f108b;
        if (atVar2 != null) {
            this.f = atVar2.f;
        }
    }

    @Override // com.xiaomi.push.at
    public synchronized ArrayList<String> a(boolean z) {
        ArrayList<String> arrayList;
        arrayList = new ArrayList<>();
        if (this.a != null) {
            arrayList.addAll(this.a.a(true));
        }
        synchronized (ax.f5358b) {
            at atVar = ax.f5358b.get(((at) this).f108b);
            if (atVar != null) {
                for (String str : atVar.a(true)) {
                    if (arrayList.indexOf(str) == -1) {
                        arrayList.add(str);
                    }
                }
                arrayList.remove(((at) this).f108b);
                arrayList.add(((at) this).f108b);
            }
        }
        return arrayList;
    }

    @Override // com.xiaomi.push.at
    public synchronized void a(String str, as asVar) {
        if (this.a != null) {
            this.a.a(str, asVar);
        }
    }

    @Override // com.xiaomi.push.at
    public boolean b() {
        return false;
    }
}
