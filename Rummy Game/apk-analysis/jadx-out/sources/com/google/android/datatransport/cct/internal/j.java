package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;
import java.util.List;

/* JADX INFO: compiled from: BatchedLogRequest.java */
/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class j {
    public static j a(List<l> list) {
        return new d(list);
    }

    public static com.google.firebase.encoders.a b() {
        com.google.firebase.encoders.json.d dVar = new com.google.firebase.encoders.json.d();
        dVar.g(b.a);
        dVar.h(true);
        return dVar.f();
    }

    public abstract List<l> c();
}
