package com.airbnb.lottie.t;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: ShapeTrimPathParser.java */
/* JADX INFO: loaded from: classes.dex */
class i0 {
    private static JsonReader.a a = JsonReader.a.a("s", "e", "o", "nm", "m", "hd");

    static ShapeTrimPath a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strX = null;
        ShapeTrimPath.Type typeForId = null;
        com.airbnb.lottie.model.i.b bVarF = null;
        com.airbnb.lottie.model.i.b bVarF2 = null;
        com.airbnb.lottie.model.i.b bVarF3 = null;
        boolean zM = false;
        while (jsonReader.l()) {
            int iE = jsonReader.E(a);
            if (iE == 0) {
                bVarF = d.f(jsonReader, eVar, false);
            } else if (iE == 1) {
                bVarF2 = d.f(jsonReader, eVar, false);
            } else if (iE == 2) {
                bVarF3 = d.f(jsonReader, eVar, false);
            } else if (iE == 3) {
                strX = jsonReader.x();
            } else if (iE == 4) {
                typeForId = ShapeTrimPath.Type.forId(jsonReader.s());
            } else if (iE != 5) {
                jsonReader.G();
            } else {
                zM = jsonReader.m();
            }
        }
        return new ShapeTrimPath(strX, typeForId, bVarF, bVarF2, bVarF3, zM);
    }
}
