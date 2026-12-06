package com.airbnb.lottie.t;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: AnimatableTextPropertiesParser.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static JsonReader.a a = JsonReader.a.a("a");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static JsonReader.a f2123b = JsonReader.a.a("fc", "sc", "sw", "t");

    public static com.airbnb.lottie.model.i.k a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        jsonReader.c();
        com.airbnb.lottie.model.i.k kVarB = null;
        while (jsonReader.l()) {
            if (jsonReader.E(a) != 0) {
                jsonReader.F();
                jsonReader.G();
            } else {
                kVarB = b(jsonReader, eVar);
            }
        }
        jsonReader.g();
        return kVarB == null ? new com.airbnb.lottie.model.i.k(null, null, null, null) : kVarB;
    }

    private static com.airbnb.lottie.model.i.k b(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        jsonReader.c();
        com.airbnb.lottie.model.i.a aVarC = null;
        com.airbnb.lottie.model.i.a aVarC2 = null;
        com.airbnb.lottie.model.i.b bVarE = null;
        com.airbnb.lottie.model.i.b bVarE2 = null;
        while (jsonReader.l()) {
            int iE = jsonReader.E(f2123b);
            if (iE == 0) {
                aVarC = d.c(jsonReader, eVar);
            } else if (iE == 1) {
                aVarC2 = d.c(jsonReader, eVar);
            } else if (iE == 2) {
                bVarE = d.e(jsonReader, eVar);
            } else if (iE != 3) {
                jsonReader.F();
                jsonReader.G();
            } else {
                bVarE2 = d.e(jsonReader, eVar);
            }
        }
        jsonReader.g();
        return new com.airbnb.lottie.model.i.k(aVarC, aVarC2, bVarE, bVarE2);
    }
}
