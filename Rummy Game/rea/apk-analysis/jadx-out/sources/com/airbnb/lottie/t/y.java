package com.airbnb.lottie.t;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: PointFParser.java */
/* JADX INFO: loaded from: classes.dex */
public class y implements j0<PointF> {
    public static final y a = new y();

    private y() {
    }

    @Override // com.airbnb.lottie.t.j0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(JsonReader jsonReader, float f) throws IOException {
        JsonReader.Token tokenZ = jsonReader.z();
        if (tokenZ == JsonReader.Token.BEGIN_ARRAY) {
            return p.e(jsonReader, f);
        }
        if (tokenZ == JsonReader.Token.BEGIN_OBJECT) {
            return p.e(jsonReader, f);
        }
        if (tokenZ == JsonReader.Token.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.p()) * f, ((float) jsonReader.p()) * f);
            while (jsonReader.l()) {
                jsonReader.G();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + tokenZ);
    }
}
