package com.airbnb.lottie.t;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: FontParser.java */
/* JADX INFO: loaded from: classes.dex */
class k {
    private static final JsonReader.a a = JsonReader.a.a("fFamily", "fName", "fStyle", "ascent");

    static com.airbnb.lottie.model.b a(JsonReader jsonReader) throws IOException {
        jsonReader.c();
        String strX = null;
        String strX2 = null;
        String strX3 = null;
        float fP = 0.0f;
        while (jsonReader.l()) {
            int iE = jsonReader.E(a);
            if (iE == 0) {
                strX = jsonReader.x();
            } else if (iE == 1) {
                strX2 = jsonReader.x();
            } else if (iE == 2) {
                strX3 = jsonReader.x();
            } else if (iE != 3) {
                jsonReader.F();
                jsonReader.G();
            } else {
                fP = (float) jsonReader.p();
            }
        }
        jsonReader.g();
        return new com.airbnb.lottie.model.b(strX, strX2, strX3, fP);
    }
}
