package com.airbnb.lottie.t;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.gameskraft.rummyculture.BuildConfig;
import java.io.IOException;

/* JADX INFO: compiled from: CircleShapeParser.java */
/* JADX INFO: loaded from: classes.dex */
class e {
    private static JsonReader.a a = JsonReader.a.a("nm", BuildConfig.SERVICE_USED, "s", "hd", "d");

    static com.airbnb.lottie.model.content.a a(JsonReader jsonReader, com.airbnb.lottie.e eVar, int i) throws IOException {
        boolean z = i == 3;
        String strX = null;
        com.airbnb.lottie.model.i.m<PointF, PointF> mVarB = null;
        com.airbnb.lottie.model.i.f fVarI = null;
        boolean zM = false;
        while (jsonReader.l()) {
            int iE = jsonReader.E(a);
            if (iE == 0) {
                strX = jsonReader.x();
            } else if (iE == 1) {
                mVarB = a.b(jsonReader, eVar);
            } else if (iE == 2) {
                fVarI = d.i(jsonReader, eVar);
            } else if (iE == 3) {
                zM = jsonReader.m();
            } else if (iE != 4) {
                jsonReader.F();
                jsonReader.G();
            } else {
                z = jsonReader.s() == 3;
            }
        }
        return new com.airbnb.lottie.model.content.a(strX, mVarB, fVarI, z, zM);
    }
}
