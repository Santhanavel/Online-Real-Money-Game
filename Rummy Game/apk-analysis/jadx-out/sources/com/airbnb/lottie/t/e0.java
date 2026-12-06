package com.airbnb.lottie.t;

import android.graphics.Path;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: ShapeFillParser.java */
/* JADX INFO: loaded from: classes.dex */
class e0 {
    private static final JsonReader.a a = JsonReader.a.a("nm", "c", "o", "fillEnabled", "r", "hd");

    static com.airbnb.lottie.model.content.i a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strX = null;
        com.airbnb.lottie.model.i.a aVarC = null;
        com.airbnb.lottie.model.i.d dVarH = null;
        int iS = 1;
        boolean zM = false;
        boolean zM2 = false;
        while (jsonReader.l()) {
            int iE = jsonReader.E(a);
            if (iE == 0) {
                strX = jsonReader.x();
            } else if (iE == 1) {
                aVarC = d.c(jsonReader, eVar);
            } else if (iE == 2) {
                dVarH = d.h(jsonReader, eVar);
            } else if (iE == 3) {
                zM = jsonReader.m();
            } else if (iE == 4) {
                iS = jsonReader.s();
            } else if (iE != 5) {
                jsonReader.F();
                jsonReader.G();
            } else {
                zM2 = jsonReader.m();
            }
        }
        return new com.airbnb.lottie.model.content.i(strX, zM, iS == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarC, dVarH, zM2);
    }
}
