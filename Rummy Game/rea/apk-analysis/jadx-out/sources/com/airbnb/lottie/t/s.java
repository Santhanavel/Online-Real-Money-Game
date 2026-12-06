package com.airbnb.lottie.t;

import android.graphics.Color;
import android.graphics.Rect;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: LayerParser.java */
/* JADX INFO: loaded from: classes.dex */
public class s {
    private static final JsonReader.a a = JsonReader.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JsonReader.a f2132b = JsonReader.a.a("d", "a");
    private static final JsonReader.a c = JsonReader.a.a("nm");

    public static Layer a(com.airbnb.lottie.e eVar) {
        Rect rectB = eVar.b();
        return new Layer(Collections.emptyList(), eVar, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, Collections.emptyList(), new com.airbnb.lottie.model.i.l(), 0, 0, 0, 0.0f, 0.0f, rectB.width(), rectB.height(), null, null, Collections.emptyList(), Layer.MatteType.NONE, null, false);
    }

    public static Layer b(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        ArrayList arrayList;
        Layer.MatteType matteType = Layer.MatteType.NONE;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        jsonReader.c();
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        Layer.MatteType matteType2 = matteType;
        Layer.LayerType layerType = null;
        String strX = null;
        com.airbnb.lottie.model.i.l lVarG = null;
        com.airbnb.lottie.model.i.j jVarD = null;
        com.airbnb.lottie.model.i.k kVarA = null;
        com.airbnb.lottie.model.i.b bVarF = null;
        long jS = -1;
        float fP = 0.0f;
        float fP2 = 0.0f;
        int iS = 0;
        int iS2 = 0;
        int color = 0;
        float fP3 = 1.0f;
        float fP4 = 0.0f;
        int iS3 = 0;
        int iS4 = 0;
        boolean zM = false;
        long jS2 = 0;
        String strX2 = null;
        String strX3 = "UNSET";
        while (jsonReader.l()) {
            switch (jsonReader.E(a)) {
                case 0:
                    strX3 = jsonReader.x();
                    break;
                case 1:
                    jS2 = jsonReader.s();
                    break;
                case 2:
                    strX = jsonReader.x();
                    break;
                case 3:
                    int iS5 = jsonReader.s();
                    layerType = iS5 >= Layer.LayerType.UNKNOWN.ordinal() ? Layer.LayerType.UNKNOWN : Layer.LayerType.values()[iS5];
                    break;
                case 4:
                    jS = jsonReader.s();
                    break;
                case 5:
                    iS = (int) (jsonReader.s() * com.airbnb.lottie.u.h.e());
                    break;
                case 6:
                    iS2 = (int) (jsonReader.s() * com.airbnb.lottie.u.h.e());
                    break;
                case 7:
                    color = Color.parseColor(jsonReader.x());
                    break;
                case 8:
                    lVarG = c.g(jsonReader, eVar);
                    break;
                case 9:
                    matteType2 = Layer.MatteType.values()[jsonReader.s()];
                    eVar.q(1);
                    break;
                case 10:
                    jsonReader.b();
                    while (jsonReader.l()) {
                        arrayList2.add(u.a(jsonReader, eVar));
                    }
                    eVar.q(arrayList2.size());
                    jsonReader.f();
                    break;
                case 11:
                    jsonReader.b();
                    while (jsonReader.l()) {
                        com.airbnb.lottie.model.content.b bVarA = g.a(jsonReader, eVar);
                        if (bVarA != null) {
                            arrayList3.add(bVarA);
                        }
                    }
                    jsonReader.f();
                    break;
                case 12:
                    jsonReader.c();
                    while (jsonReader.l()) {
                        int iE = jsonReader.E(f2132b);
                        if (iE == 0) {
                            jVarD = d.d(jsonReader, eVar);
                        } else if (iE != 1) {
                            jsonReader.F();
                            jsonReader.G();
                        } else {
                            jsonReader.b();
                            if (jsonReader.l()) {
                                kVarA = b.a(jsonReader, eVar);
                            }
                            while (jsonReader.l()) {
                                jsonReader.G();
                            }
                            jsonReader.f();
                        }
                    }
                    jsonReader.g();
                    break;
                case 13:
                    jsonReader.b();
                    ArrayList arrayList4 = new ArrayList();
                    while (jsonReader.l()) {
                        jsonReader.c();
                        while (jsonReader.l()) {
                            if (jsonReader.E(c) != 0) {
                                jsonReader.F();
                                jsonReader.G();
                            } else {
                                arrayList4.add(jsonReader.x());
                            }
                        }
                        jsonReader.g();
                    }
                    jsonReader.f();
                    eVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList4);
                    break;
                case 14:
                    fP3 = (float) jsonReader.p();
                    break;
                case 15:
                    fP4 = (float) jsonReader.p();
                    break;
                case 16:
                    iS3 = (int) (jsonReader.s() * com.airbnb.lottie.u.h.e());
                    break;
                case 17:
                    iS4 = (int) (jsonReader.s() * com.airbnb.lottie.u.h.e());
                    break;
                case 18:
                    fP = (float) jsonReader.p();
                    break;
                case 19:
                    fP2 = (float) jsonReader.p();
                    break;
                case 20:
                    bVarF = d.f(jsonReader, eVar, false);
                    break;
                case 21:
                    strX2 = jsonReader.x();
                    break;
                case 22:
                    zM = jsonReader.m();
                    break;
                default:
                    jsonReader.F();
                    jsonReader.G();
                    break;
            }
        }
        jsonReader.g();
        float f = fP / fP3;
        float f3 = fP2 / fP3;
        ArrayList arrayList5 = new ArrayList();
        if (f > 0.0f) {
            arrayList = arrayList5;
            arrayList.add(new com.airbnb.lottie.v.a(eVar, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(f)));
        } else {
            arrayList = arrayList5;
        }
        if (f3 <= 0.0f) {
            f3 = eVar.f();
        }
        arrayList.add(new com.airbnb.lottie.v.a(eVar, fValueOf, fValueOf, null, f, Float.valueOf(f3)));
        arrayList.add(new com.airbnb.lottie.v.a(eVar, fValueOf2, fValueOf2, null, f3, Float.valueOf(Float.MAX_VALUE)));
        if (strX3.endsWith(".ai") || "ai".equals(strX2)) {
            eVar.a("Convert your Illustrator layers to shape layers.");
        }
        return new Layer(arrayList3, eVar, strX3, jS2, layerType, jS, strX, arrayList2, lVarG, iS, iS2, color, fP3, fP4, iS3, iS4, jVarD, kVarA, arrayList, matteType2, bVarF, zM);
    }
}
