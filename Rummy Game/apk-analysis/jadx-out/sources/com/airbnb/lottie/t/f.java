package com.airbnb.lottie.t;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: ColorParser.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements j0<Integer> {
    public static final f a = new f();

    private f() {
    }

    @Override // com.airbnb.lottie.t.j0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(JsonReader jsonReader, float f) throws IOException {
        boolean z = jsonReader.z() == JsonReader.Token.BEGIN_ARRAY;
        if (z) {
            jsonReader.b();
        }
        double dP = jsonReader.p();
        double dP2 = jsonReader.p();
        double dP3 = jsonReader.p();
        double dP4 = jsonReader.p();
        if (z) {
            jsonReader.f();
        }
        if (dP <= 1.0d && dP2 <= 1.0d && dP3 <= 1.0d) {
            dP *= 255.0d;
            dP2 *= 255.0d;
            dP3 *= 255.0d;
            if (dP4 <= 1.0d) {
                dP4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dP4, (int) dP, (int) dP2, (int) dP3));
    }
}
