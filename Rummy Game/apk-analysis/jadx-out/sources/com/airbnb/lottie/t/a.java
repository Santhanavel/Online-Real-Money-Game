package com.airbnb.lottie.t;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: AnimatablePathValueParser.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static JsonReader.a a = JsonReader.a.a("k", "x", "y");

    public static com.airbnb.lottie.model.i.e a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.z() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.b();
            while (jsonReader.l()) {
                arrayList.add(w.a(jsonReader, eVar));
            }
            jsonReader.f();
            r.b(arrayList);
        } else {
            arrayList.add(new com.airbnb.lottie.v.a(p.e(jsonReader, com.airbnb.lottie.u.h.e())));
        }
        return new com.airbnb.lottie.model.i.e(arrayList);
    }

    static com.airbnb.lottie.model.i.m<PointF, PointF> b(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        jsonReader.c();
        com.airbnb.lottie.model.i.e eVarA = null;
        com.airbnb.lottie.model.i.b bVarE = null;
        com.airbnb.lottie.model.i.b bVarE2 = null;
        boolean z = false;
        while (jsonReader.z() != JsonReader.Token.END_OBJECT) {
            int iE = jsonReader.E(a);
            if (iE == 0) {
                eVarA = a(jsonReader, eVar);
            } else if (iE != 1) {
                if (iE != 2) {
                    jsonReader.F();
                    jsonReader.G();
                } else if (jsonReader.z() == JsonReader.Token.STRING) {
                    jsonReader.G();
                    z = true;
                } else {
                    bVarE2 = d.e(jsonReader, eVar);
                }
            } else if (jsonReader.z() == JsonReader.Token.STRING) {
                jsonReader.G();
                z = true;
            } else {
                bVarE = d.e(jsonReader, eVar);
            }
        }
        jsonReader.g();
        if (z) {
            eVar.a("Lottie doesn't support expressions.");
        }
        return eVarA != null ? eVarA : new com.airbnb.lottie.model.i.i(bVarE, bVarE2);
    }
}
