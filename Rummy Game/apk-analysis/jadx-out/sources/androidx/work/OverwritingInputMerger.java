package androidx.work;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OverwritingInputMerger extends h {
    @Override // androidx.work.h
    public d b(List<d> list) {
        d.a aVar = new d.a();
        HashMap map = new HashMap();
        Iterator<d> it = list.iterator();
        while (it.hasNext()) {
            map.putAll(it.next().l());
        }
        aVar.d(map);
        return aVar.a();
    }
}
