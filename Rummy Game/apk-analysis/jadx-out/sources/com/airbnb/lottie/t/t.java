package com.airbnb.lottie.t;

import android.graphics.Rect;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.gameskraft.rummyculture.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LottieCompositionMoshiParser.java */
/* JADX INFO: loaded from: classes.dex */
public class t {
    private static final JsonReader.a a = JsonReader.a.a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static JsonReader.a f2133b = JsonReader.a.a("id", "layers", "w", "h", BuildConfig.SERVICE_USED, "u");
    private static final JsonReader.a c = JsonReader.a.a("list");
    private static final JsonReader.a d = JsonReader.a.a("cm", "tm", "dr");

    public static com.airbnb.lottie.e a(JsonReader jsonReader) throws IOException {
        float fE = com.airbnb.lottie.u.h.e();
        u.b.d<Layer> dVar = new u.b.d<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        u.b.h<com.airbnb.lottie.model.c> hVar = new u.b.h<>();
        com.airbnb.lottie.e eVar = new com.airbnb.lottie.e();
        jsonReader.c();
        int iS = 0;
        float fP = 0.0f;
        float fP2 = 0.0f;
        float fP3 = 0.0f;
        int iS2 = 0;
        while (jsonReader.l()) {
            switch (jsonReader.E(a)) {
                case 0:
                    iS = jsonReader.s();
                    break;
                case 1:
                    iS2 = jsonReader.s();
                    break;
                case 2:
                    fP = (float) jsonReader.p();
                    break;
                case 3:
                    fP2 = ((float) jsonReader.p()) - 0.01f;
                    map3 = map3;
                    arrayList2 = arrayList2;
                    break;
                case 4:
                    fP3 = (float) jsonReader.p();
                    map3 = map3;
                    arrayList2 = arrayList2;
                    break;
                case 5:
                    String[] strArrSplit = jsonReader.x().split("\\.");
                    if (!com.airbnb.lottie.u.h.j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        eVar.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    map3 = map3;
                    arrayList2 = arrayList2;
                    break;
                case 6:
                    e(jsonReader, eVar, arrayList, dVar);
                    map3 = map3;
                    arrayList2 = arrayList2;
                    break;
                case 7:
                    b(jsonReader, eVar, map, map2);
                    map3 = map3;
                    arrayList2 = arrayList2;
                    break;
                case 8:
                    d(jsonReader, map3);
                    map3 = map3;
                    arrayList2 = arrayList2;
                    break;
                case 9:
                    c(jsonReader, eVar, hVar);
                    map3 = map3;
                    arrayList2 = arrayList2;
                    break;
                case 10:
                    f(jsonReader, eVar, arrayList2);
                    map3 = map3;
                    arrayList2 = arrayList2;
                    break;
                default:
                    jsonReader.F();
                    jsonReader.G();
                    map3 = map3;
                    arrayList2 = arrayList2;
                    break;
            }
        }
        eVar.r(new Rect(0, 0, (int) (iS * fE), (int) (iS2 * fE)), fP, fP2, fP3, arrayList, dVar, map, map2, hVar, map3, arrayList2);
        return eVar;
    }

    private static void b(JsonReader jsonReader, com.airbnb.lottie.e eVar, Map<String, List<Layer>> map, Map<String, com.airbnb.lottie.h> map2) throws IOException {
        jsonReader.b();
        while (jsonReader.l()) {
            ArrayList arrayList = new ArrayList();
            u.b.d dVar = new u.b.d();
            jsonReader.c();
            String strX = null;
            String strX2 = null;
            String strX3 = null;
            int iS = 0;
            int iS2 = 0;
            while (jsonReader.l()) {
                int iE = jsonReader.E(f2133b);
                if (iE == 0) {
                    strX = jsonReader.x();
                } else if (iE == 1) {
                    jsonReader.b();
                    while (jsonReader.l()) {
                        Layer layerB = s.b(jsonReader, eVar);
                        dVar.j(layerB.b(), layerB);
                        arrayList.add(layerB);
                    }
                    jsonReader.f();
                } else if (iE == 2) {
                    iS = jsonReader.s();
                } else if (iE == 3) {
                    iS2 = jsonReader.s();
                } else if (iE == 4) {
                    strX2 = jsonReader.x();
                } else if (iE != 5) {
                    jsonReader.F();
                    jsonReader.G();
                } else {
                    strX3 = jsonReader.x();
                }
            }
            jsonReader.g();
            if (strX2 != null) {
                com.airbnb.lottie.h hVar = new com.airbnb.lottie.h(iS, iS2, strX, strX2, strX3);
                map2.put(hVar.d(), hVar);
            } else {
                map.put(strX, arrayList);
            }
        }
        jsonReader.f();
    }

    private static void c(JsonReader jsonReader, com.airbnb.lottie.e eVar, u.b.h<com.airbnb.lottie.model.c> hVar) throws IOException {
        jsonReader.b();
        while (jsonReader.l()) {
            com.airbnb.lottie.model.c cVarA = j.a(jsonReader, eVar);
            hVar.i(cVarA.hashCode(), cVarA);
        }
        jsonReader.f();
    }

    private static void d(JsonReader jsonReader, Map<String, com.airbnb.lottie.model.b> map) throws IOException {
        jsonReader.c();
        while (jsonReader.l()) {
            if (jsonReader.E(c) != 0) {
                jsonReader.F();
                jsonReader.G();
            } else {
                jsonReader.b();
                while (jsonReader.l()) {
                    com.airbnb.lottie.model.b bVarA = k.a(jsonReader);
                    map.put(bVarA.b(), bVarA);
                }
                jsonReader.f();
            }
        }
        jsonReader.g();
    }

    private static void e(JsonReader jsonReader, com.airbnb.lottie.e eVar, List<Layer> list, u.b.d<Layer> dVar) throws IOException {
        jsonReader.b();
        int i = 0;
        while (jsonReader.l()) {
            Layer layerB = s.b(jsonReader, eVar);
            if (layerB.d() == Layer.LayerType.IMAGE) {
                i++;
            }
            list.add(layerB);
            dVar.j(layerB.b(), layerB);
            if (i > 4) {
                com.airbnb.lottie.u.d.c("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.f();
    }

    private static void f(JsonReader jsonReader, com.airbnb.lottie.e eVar, List<com.airbnb.lottie.model.g> list) throws IOException {
        jsonReader.b();
        while (jsonReader.l()) {
            String strX = null;
            jsonReader.c();
            float fP = 0.0f;
            float fP2 = 0.0f;
            while (jsonReader.l()) {
                int iE = jsonReader.E(d);
                if (iE == 0) {
                    strX = jsonReader.x();
                } else if (iE == 1) {
                    fP = (float) jsonReader.p();
                } else if (iE != 2) {
                    jsonReader.F();
                    jsonReader.G();
                } else {
                    fP2 = (float) jsonReader.p();
                }
            }
            jsonReader.g();
            list.add(new com.airbnb.lottie.model.g(strX, fP, fP2));
        }
        jsonReader.f();
    }
}
