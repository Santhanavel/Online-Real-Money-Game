package com.airbnb.lottie.t;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: ShapePathParser.java */
/* JADX INFO: loaded from: classes.dex */
class g0 {
    static JsonReader.a a = JsonReader.a.a("nm", "ind", "ks", "hd");

    static com.airbnb.lottie.model.content.k a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        int iS = 0;
        String strX = null;
        com.airbnb.lottie.model.i.h hVarK = null;
        boolean zM = false;
        while (jsonReader.l()) {
            int iE = jsonReader.E(a);
            if (iE == 0) {
                strX = jsonReader.x();
            } else if (iE == 1) {
                iS = jsonReader.s();
            } else if (iE == 2) {
                hVarK = d.k(jsonReader, eVar);
            } else if (iE != 3) {
                jsonReader.G();
            } else {
                zM = jsonReader.m();
            }
        }
        return new com.airbnb.lottie.model.content.k(strX, iS, hVarK, zM);
    }
}
