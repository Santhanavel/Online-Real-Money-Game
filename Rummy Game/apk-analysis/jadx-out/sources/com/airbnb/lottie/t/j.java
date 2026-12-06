package com.airbnb.lottie.t;

import com.airbnb.lottie.parser.moshi.JsonReader;
import in.juspay.hypersdk.core.Labels;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: FontCharacterParser.java */
/* JADX INFO: loaded from: classes.dex */
class j {
    private static final JsonReader.a a = JsonReader.a.a("ch", "size", "w", "style", "fFamily", Labels.Device.DATA);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JsonReader.a f2128b = JsonReader.a.a("shapes");

    static com.airbnb.lottie.model.c a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.c();
        String strX = null;
        String strX2 = null;
        double dP = 0.0d;
        double dP2 = 0.0d;
        char cCharAt = 0;
        while (jsonReader.l()) {
            int iE = jsonReader.E(a);
            if (iE == 0) {
                cCharAt = jsonReader.x().charAt(0);
            } else if (iE == 1) {
                dP = jsonReader.p();
            } else if (iE == 2) {
                dP2 = jsonReader.p();
            } else if (iE == 3) {
                strX = jsonReader.x();
            } else if (iE == 4) {
                strX2 = jsonReader.x();
            } else if (iE != 5) {
                jsonReader.F();
                jsonReader.G();
            } else {
                jsonReader.c();
                while (jsonReader.l()) {
                    if (jsonReader.E(f2128b) != 0) {
                        jsonReader.F();
                        jsonReader.G();
                    } else {
                        jsonReader.b();
                        while (jsonReader.l()) {
                            arrayList.add((com.airbnb.lottie.model.content.j) g.a(jsonReader, eVar));
                        }
                        jsonReader.f();
                    }
                }
                jsonReader.g();
            }
        }
        jsonReader.g();
        return new com.airbnb.lottie.model.c(arrayList, cCharAt, dP, dP2, strX, strX2);
    }
}
