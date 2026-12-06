package com.fingerprintjs.android.fingerprint.info_providers;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CodecInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements f {
    private final MediaCodecList a;

    /* JADX INFO: compiled from: CodecInfoProvider.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<List<? extends v>> {
        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<v> c() {
            return g.this.c();
        }
    }

    public g(MediaCodecList mediaCodecList) {
        kotlin.u.d.l.e(mediaCodecList, "codecList");
        this.a = mediaCodecList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<v> c() {
        MediaCodecInfo[] codecInfos = this.a.getCodecInfos();
        kotlin.u.d.l.d(codecInfos, "codecList.codecInfos");
        ArrayList arrayList = new ArrayList(codecInfos.length);
        for (MediaCodecInfo mediaCodecInfo : codecInfos) {
            String name = mediaCodecInfo.getName();
            kotlin.u.d.l.d(name, "it.name");
            String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
            kotlin.u.d.l.d(supportedTypes, "it.supportedTypes");
            arrayList.add(new v(name, kotlin.collections.j.G(supportedTypes)));
        }
        return arrayList;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.f
    public List<v> a() {
        return (List) com.fingerprintjs.android.fingerprint.j.a.a(new a(), kotlin.collections.o.i());
    }
}
