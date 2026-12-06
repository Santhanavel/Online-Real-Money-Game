package com.airbnb.lottie.t;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: RepeaterParser.java */
/* JADX INFO: loaded from: classes.dex */
class b0 {
    private static JsonReader.a a = JsonReader.a.a("nm", "c", "o", "tr", "hd");

    static com.airbnb.lottie.model.content.g a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strX = null;
        com.airbnb.lottie.model.i.b bVarF = null;
        com.airbnb.lottie.model.i.b bVarF2 = null;
        com.airbnb.lottie.model.i.l lVarG = null;
        boolean zM = false;
        while (jsonReader.l()) {
            int iE = jsonReader.E(a);
            if (iE == 0) {
                strX = jsonReader.x();
            } else if (iE == 1) {
                bVarF = d.f(jsonReader, eVar, false);
            } else if (iE == 2) {
                bVarF2 = d.f(jsonReader, eVar, false);
            } else if (iE == 3) {
                lVarG = c.g(jsonReader, eVar);
            } else if (iE != 4) {
                jsonReader.G();
            } else {
                zM = jsonReader.m();
            }
        }
        return new com.airbnb.lottie.model.content.g(strX, bVarF, bVarF2, lVarG, zM);
    }
}
