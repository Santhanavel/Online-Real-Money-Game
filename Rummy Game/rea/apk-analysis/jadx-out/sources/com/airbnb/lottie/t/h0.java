package com.airbnb.lottie.t;

import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: ShapeStrokeParser.java */
/* JADX INFO: loaded from: classes.dex */
class h0 {
    private static JsonReader.a a = JsonReader.a.a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JsonReader.a f2127b = JsonReader.a.a("n", "v");

    /* JADX WARN: Code duplicated, block: B:36:0x008a  */
    static ShapeStroke a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        byte b2;
        ArrayList arrayList = new ArrayList();
        String strX = null;
        com.airbnb.lottie.model.i.b bVar = null;
        com.airbnb.lottie.model.i.a aVarC = null;
        com.airbnb.lottie.model.i.d dVarH = null;
        com.airbnb.lottie.model.i.b bVarE = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        float fP = 0.0f;
        boolean zM = false;
        while (jsonReader.l()) {
            int i = 1;
            switch (jsonReader.E(a)) {
                case 0:
                    strX = jsonReader.x();
                    break;
                case 1:
                    aVarC = d.c(jsonReader, eVar);
                    break;
                case 2:
                    bVarE = d.e(jsonReader, eVar);
                    break;
                case 3:
                    dVarH = d.h(jsonReader, eVar);
                    break;
                case 4:
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.s() - 1];
                    break;
                case 5:
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.s() - 1];
                    break;
                case 6:
                    fP = (float) jsonReader.p();
                    break;
                case 7:
                    zM = jsonReader.m();
                    break;
                case 8:
                    jsonReader.b();
                    while (jsonReader.l()) {
                        jsonReader.c();
                        String strX2 = null;
                        com.airbnb.lottie.model.i.b bVarE2 = null;
                        while (jsonReader.l()) {
                            int iE = jsonReader.E(f2127b);
                            if (iE == 0) {
                                strX2 = jsonReader.x();
                            } else if (iE != i) {
                                jsonReader.F();
                                jsonReader.G();
                            } else {
                                bVarE2 = d.e(jsonReader, eVar);
                            }
                        }
                        jsonReader.g();
                        int iHashCode = strX2.hashCode();
                        if (iHashCode != 100) {
                            if (iHashCode != 103) {
                                if (iHashCode == 111 && strX2.equals("o")) {
                                    b2 = 0;
                                } else {
                                    b2 = -1;
                                }
                            } else if (strX2.equals("g")) {
                                b2 = 2;
                            } else {
                                b2 = -1;
                            }
                        } else if (strX2.equals("d")) {
                            b2 = 1;
                        } else {
                            b2 = -1;
                        }
                        if (b2 == 0) {
                            bVar = bVarE2;
                        } else if (b2 == 1 || b2 == 2) {
                            eVar.t(true);
                            arrayList.add(bVarE2);
                        }
                        i = 1;
                    }
                    jsonReader.f();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    break;
                default:
                    jsonReader.G();
                    break;
            }
        }
        return new ShapeStroke(strX, bVar, arrayList, aVarC, dVarH, bVarE, lineCapType, lineJoinType, fP, zM);
    }
}
