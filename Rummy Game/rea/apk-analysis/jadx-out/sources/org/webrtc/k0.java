package org.webrtc;

import java.util.Arrays;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: DefaultVideoEncoderFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class k0 implements VideoEncoderFactory {
    private final VideoEncoderFactory a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final VideoEncoderFactory f6869b = new s1();

    public k0(m0.b bVar, boolean z, boolean z2) {
        this.a = new x0(bVar, z, z2);
    }

    @Override // org.webrtc.VideoEncoderFactory
    public y1[] a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(Arrays.asList(this.f6869b.a()));
        linkedHashSet.addAll(Arrays.asList(this.a.a()));
        return (y1[]) linkedHashSet.toArray(new y1[linkedHashSet.size()]);
    }
}
