package com.airbnb.lottie.t;

import android.graphics.PointF;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.gameskraft.rummyculture.BuildConfig;
import io.sentry.protocol.OperatingSystem;
import java.io.IOException;

/* JADX INFO: compiled from: PolystarShapeParser.java */
/* JADX INFO: loaded from: classes.dex */
class z {
    private static final JsonReader.a a = JsonReader.a.a("nm", "sy", "pt", BuildConfig.SERVICE_USED, "r", "or", OperatingSystem.TYPE, "ir", "is", "hd");

    static PolystarShape a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strX = null;
        PolystarShape.Type typeForValue = null;
        com.airbnb.lottie.model.i.b bVarF = null;
        com.airbnb.lottie.model.i.m<PointF, PointF> mVarB = null;
        com.airbnb.lottie.model.i.b bVarF2 = null;
        com.airbnb.lottie.model.i.b bVarE = null;
        com.airbnb.lottie.model.i.b bVarE2 = null;
        com.airbnb.lottie.model.i.b bVarF3 = null;
        com.airbnb.lottie.model.i.b bVarF4 = null;
        boolean zM = false;
        while (jsonReader.l()) {
            switch (jsonReader.E(a)) {
                case 0:
                    strX = jsonReader.x();
                    break;
                case 1:
                    typeForValue = PolystarShape.Type.forValue(jsonReader.s());
                    break;
                case 2:
                    bVarF = d.f(jsonReader, eVar, false);
                    break;
                case 3:
                    mVarB = a.b(jsonReader, eVar);
                    break;
                case 4:
                    bVarF2 = d.f(jsonReader, eVar, false);
                    break;
                case 5:
                    bVarE2 = d.e(jsonReader, eVar);
                    break;
                case 6:
                    bVarF4 = d.f(jsonReader, eVar, false);
                    break;
                case 7:
                    bVarE = d.e(jsonReader, eVar);
                    break;
                case 8:
                    bVarF3 = d.f(jsonReader, eVar, false);
                    break;
                case 9:
                    zM = jsonReader.m();
                    break;
                default:
                    jsonReader.F();
                    jsonReader.G();
                    break;
            }
        }
        return new PolystarShape(strX, typeForValue, bVarF, mVarB, bVarF2, bVarE, bVarE2, bVarF3, bVarF4, zM);
    }
}
