package com.airbnb.lottie.t;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: ShapeGroupParser.java */
/* JADX INFO: loaded from: classes.dex */
class f0 {
    private static JsonReader.a a = JsonReader.a.a("nm", "hd", "it");

    static com.airbnb.lottie.model.content.j a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strX = null;
        boolean zM = false;
        while (jsonReader.l()) {
            int iE = jsonReader.E(a);
            if (iE == 0) {
                strX = jsonReader.x();
            } else if (iE == 1) {
                zM = jsonReader.m();
            } else if (iE != 2) {
                jsonReader.G();
            } else {
                jsonReader.b();
                while (jsonReader.l()) {
                    com.airbnb.lottie.model.content.b bVarA = g.a(jsonReader, eVar);
                    if (bVarA != null) {
                        arrayList.add(bVarA);
                    }
                }
                jsonReader.f();
            }
        }
        return new com.airbnb.lottie.model.content.j(strX, arrayList, zM);
    }
}
