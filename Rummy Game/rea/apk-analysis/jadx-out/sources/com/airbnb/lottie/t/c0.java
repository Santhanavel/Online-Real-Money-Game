package com.airbnb.lottie.t;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: ScaleXYParser.java */
/* JADX INFO: loaded from: classes.dex */
public class c0 implements j0<com.airbnb.lottie.v.d> {
    public static final c0 a = new c0();

    private c0() {
    }

    @Override // com.airbnb.lottie.t.j0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.airbnb.lottie.v.d a(JsonReader jsonReader, float f) throws IOException {
        boolean z = jsonReader.z() == JsonReader.Token.BEGIN_ARRAY;
        if (z) {
            jsonReader.b();
        }
        float fP = (float) jsonReader.p();
        float fP2 = (float) jsonReader.p();
        while (jsonReader.l()) {
            jsonReader.G();
        }
        if (z) {
            jsonReader.f();
        }
        return new com.airbnb.lottie.v.d((fP / 100.0f) * f, (fP2 / 100.0f) * f);
    }
}
