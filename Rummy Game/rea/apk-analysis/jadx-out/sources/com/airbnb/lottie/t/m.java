package com.airbnb.lottie.t;

import android.graphics.Path;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.gameskraft.rummyculture.BuildConfig;
import java.io.IOException;

/* JADX INFO: compiled from: GradientFillParser.java */
/* JADX INFO: loaded from: classes.dex */
class m {
    private static final JsonReader.a a = JsonReader.a.a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JsonReader.a f2129b = JsonReader.a.a(BuildConfig.SERVICE_USED, "k");

    static com.airbnb.lottie.model.content.d a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        Path.FillType fillType = Path.FillType.WINDING;
        String strX = null;
        GradientType gradientType = null;
        com.airbnb.lottie.model.i.c cVarG = null;
        com.airbnb.lottie.model.i.d dVarH = null;
        com.airbnb.lottie.model.i.f fVarI = null;
        com.airbnb.lottie.model.i.f fVarI2 = null;
        boolean zM = false;
        while (jsonReader.l()) {
            switch (jsonReader.E(a)) {
                case 0:
                    strX = jsonReader.x();
                    break;
                case 1:
                    int iS = -1;
                    jsonReader.c();
                    while (jsonReader.l()) {
                        int iE = jsonReader.E(f2129b);
                        if (iE == 0) {
                            iS = jsonReader.s();
                        } else if (iE != 1) {
                            jsonReader.F();
                            jsonReader.G();
                        } else {
                            cVarG = d.g(jsonReader, eVar, iS);
                        }
                    }
                    jsonReader.g();
                    break;
                case 2:
                    dVarH = d.h(jsonReader, eVar);
                    break;
                case 3:
                    gradientType = jsonReader.s() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    fVarI = d.i(jsonReader, eVar);
                    break;
                case 5:
                    fVarI2 = d.i(jsonReader, eVar);
                    break;
                case 6:
                    fillType = jsonReader.s() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zM = jsonReader.m();
                    break;
                default:
                    jsonReader.F();
                    jsonReader.G();
                    break;
            }
        }
        return new com.airbnb.lottie.model.content.d(strX, gradientType, fillType, cVarG, dVarH, fVarI, fVarI2, null, null, zM);
    }
}
