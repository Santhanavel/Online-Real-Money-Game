package com.airbnb.lottie.t;

import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.gameskraft.rummyculture.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: GradientStrokeParser.java */
/* JADX INFO: loaded from: classes.dex */
class n {
    private static JsonReader.a a = JsonReader.a.a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JsonReader.a f2130b = JsonReader.a.a(BuildConfig.SERVICE_USED, "k");
    private static final JsonReader.a c = JsonReader.a.a("n", "v");

    static com.airbnb.lottie.model.content.e a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strX = null;
        GradientType gradientType = null;
        com.airbnb.lottie.model.i.c cVarG = null;
        com.airbnb.lottie.model.i.d dVarH = null;
        com.airbnb.lottie.model.i.f fVarI = null;
        com.airbnb.lottie.model.i.f fVarI2 = null;
        com.airbnb.lottie.model.i.b bVarE = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        float fP = 0.0f;
        com.airbnb.lottie.model.i.b bVar = null;
        boolean zM = false;
        while (jsonReader.l()) {
            switch (jsonReader.E(a)) {
                case 0:
                    strX = jsonReader.x();
                    break;
                case 1:
                    int iS = -1;
                    jsonReader.c();
                    while (jsonReader.l()) {
                        int iE = jsonReader.E(f2130b);
                        if (iE == 0) {
                            iS = jsonReader.s();
                        } else if (iE != 1) {
                            jsonReader.F();
                            jsonReader.G();
                        } else {
                            cVarG = d.g(jsonReader, eVar, iS);
                        }
                        cVarG = cVarG;
                    }
                    jsonReader.g();
                    break;
                case 2:
                    dVarH = d.h(jsonReader, eVar);
                    break;
                case 3:
                    gradientType = jsonReader.s() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    fVarI = d.i(jsonReader, eVar);
                    break;
                case 5:
                    fVarI2 = d.i(jsonReader, eVar);
                    break;
                case 6:
                    bVarE = d.e(jsonReader, eVar);
                    break;
                case 7:
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.s() - 1];
                    break;
                case 8:
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.s() - 1];
                    break;
                case 9:
                    fP = (float) jsonReader.p();
                    break;
                case 10:
                    zM = jsonReader.m();
                    break;
                case 11:
                    jsonReader.b();
                    while (jsonReader.l()) {
                        jsonReader.c();
                        String strX2 = null;
                        com.airbnb.lottie.model.i.b bVarE2 = null;
                        while (jsonReader.l()) {
                            int iE2 = jsonReader.E(c);
                            if (iE2 != 0) {
                                com.airbnb.lottie.model.i.b bVar2 = bVar;
                                if (iE2 != 1) {
                                    jsonReader.F();
                                    jsonReader.G();
                                } else {
                                    bVarE2 = d.e(jsonReader, eVar);
                                }
                                bVar = bVar2;
                            } else {
                                strX2 = jsonReader.x();
                            }
                        }
                        com.airbnb.lottie.model.i.b bVar3 = bVar;
                        jsonReader.g();
                        if (strX2.equals("o")) {
                            bVar = bVarE2;
                        } else {
                            if (strX2.equals("d") || strX2.equals("g")) {
                                eVar.t(true);
                                arrayList.add(bVarE2);
                            }
                            bVar = bVar3;
                        }
                    }
                    com.airbnb.lottie.model.i.b bVar4 = bVar;
                    jsonReader.f();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    bVar = bVar4;
                    break;
                default:
                    jsonReader.F();
                    jsonReader.G();
                    break;
            }
        }
        return new com.airbnb.lottie.model.content.e(strX, gradientType, cVarG, dVarH, fVarI, fVarI2, bVarE, lineCapType, lineJoinType, fP, arrayList, bVar, zM);
    }
}
