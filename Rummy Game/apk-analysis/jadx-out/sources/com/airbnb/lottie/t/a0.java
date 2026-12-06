package com.airbnb.lottie.t;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.gameskraft.rummyculture.BuildConfig;
import java.io.IOException;

/* JADX INFO: compiled from: RectangleShapeParser.java */
/* JADX INFO: loaded from: classes.dex */
class a0 {
    private static JsonReader.a a = JsonReader.a.a("nm", BuildConfig.SERVICE_USED, "s", "r", "hd");

    static com.airbnb.lottie.model.content.f a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strX = null;
        com.airbnb.lottie.model.i.m<PointF, PointF> mVarB = null;
        com.airbnb.lottie.model.i.f fVarI = null;
        com.airbnb.lottie.model.i.b bVarE = null;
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
                bVarE = d.e(jsonReader, eVar);
            } else if (iE != 4) {
                jsonReader.G();
            } else {
                zM = jsonReader.m();
            }
        }
        return new com.airbnb.lottie.model.content.f(strX, mVarB, fVarI, bVarE, zM);
    }
}
