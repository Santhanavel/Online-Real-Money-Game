package com.google.android.gms.tasks;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class i implements a<Void, Task<List<Task<?>>>> {
    final /* synthetic */ Collection a;

    i(Collection collection) {
        this.a = collection;
    }

    @Override // com.google.android.gms.tasks.a
    public final /* bridge */ /* synthetic */ Task<List<Task<?>>> a(Task<Void> task) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.a);
        return h.f(arrayList);
    }
}
