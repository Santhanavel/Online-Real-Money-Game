package org.webrtc;

import java.util.Arrays;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: DefaultVideoDecoderFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class j0 implements VideoDecoderFactory {
    private final VideoDecoderFactory a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final VideoDecoderFactory f6868b = new r1();
    private final VideoDecoderFactory c;

    public j0(m0.b bVar) {
        this.a = new v0(bVar);
        this.c = new i1(bVar);
    }

    @Override // org.webrtc.VideoDecoderFactory
    public y1[] a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(Arrays.asList(this.f6868b.a()));
        linkedHashSet.addAll(Arrays.asList(this.a.a()));
        VideoDecoderFactory videoDecoderFactory = this.c;
        if (videoDecoderFactory != null) {
            linkedHashSet.addAll(Arrays.asList(videoDecoderFactory.a()));
        }
        return (y1[]) linkedHashSet.toArray(new y1[linkedHashSet.size()]);
    }
}
