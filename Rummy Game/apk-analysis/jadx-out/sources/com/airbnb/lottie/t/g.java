package com.airbnb.lottie.t;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: ContentModelParser.java */
/* JADX INFO: loaded from: classes.dex */
class g {
    private static JsonReader.a a = JsonReader.a.a("ty", "d");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:56:0x00bf  */
    static com.airbnb.lottie.model.content.b a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        com.airbnb.lottie.model.content.b bVarA;
        String strX;
        jsonReader.c();
        byte b2 = 2;
        int iS = 2;
        while (true) {
            bVarA = null;
            if (!jsonReader.l()) {
                strX = null;
                break;
            }
            int iE = jsonReader.E(a);
            if (iE == 0) {
                strX = jsonReader.x();
                break;
            }
            if (iE != 1) {
                jsonReader.F();
                jsonReader.G();
            } else {
                iS = jsonReader.s();
            }
        }
        if (strX == null) {
            return null;
        }
        switch (strX.hashCode()) {
            case 3239:
                if (!strX.equals("el")) {
                    b2 = -1;
                } else {
                    b2 = 7;
                }
                break;
            case 3270:
                if (!strX.equals("fl")) {
                    b2 = -1;
                } else {
                    b2 = 3;
                }
                break;
            case 3295:
                if (!strX.equals("gf")) {
                    b2 = -1;
                } else {
                    b2 = 4;
                }
                break;
            case 3307:
                if (!strX.equals("gr")) {
                    b2 = -1;
                } else {
                    b2 = 0;
                }
                break;
            case 3308:
                if (!strX.equals("gs")) {
                    b2 = -1;
                }
                break;
            case 3488:
                if (!strX.equals("mm")) {
                    b2 = -1;
                } else {
                    b2 = 11;
                }
                break;
            case 3633:
                if (!strX.equals("rc")) {
                    b2 = -1;
                } else {
                    b2 = 8;
                }
                break;
            case 3646:
                if (!strX.equals("rp")) {
                    b2 = -1;
                } else {
                    b2 = 12;
                }
                break;
            case 3669:
                if (!strX.equals("sh")) {
                    b2 = -1;
                } else {
                    b2 = 6;
                }
                break;
            case 3679:
                if (!strX.equals("sr")) {
                    b2 = -1;
                } else {
                    b2 = 10;
                }
                break;
            case 3681:
                if (!strX.equals("st")) {
                    b2 = -1;
                } else {
                    b2 = 1;
                }
                break;
            case 3705:
                if (!strX.equals("tm")) {
                    b2 = -1;
                } else {
                    b2 = 9;
                }
                break;
            case 3710:
                if (!strX.equals("tr")) {
                    b2 = -1;
                } else {
                    b2 = 5;
                }
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                bVarA = f0.a(jsonReader, eVar);
                break;
            case 1:
                bVarA = h0.a(jsonReader, eVar);
                break;
            case 2:
                bVarA = n.a(jsonReader, eVar);
                break;
            case 3:
                bVarA = e0.a(jsonReader, eVar);
                break;
            case 4:
                bVarA = m.a(jsonReader, eVar);
                break;
            case 5:
                bVarA = c.g(jsonReader, eVar);
                break;
            case 6:
                bVarA = g0.a(jsonReader, eVar);
                break;
            case 7:
                bVarA = e.a(jsonReader, eVar, iS);
                break;
            case 8:
                bVarA = a0.a(jsonReader, eVar);
                break;
            case 9:
                bVarA = i0.a(jsonReader, eVar);
                break;
            case 10:
                bVarA = z.a(jsonReader, eVar);
                break;
            case 11:
                bVarA = v.a(jsonReader);
                eVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 12:
                bVarA = b0.a(jsonReader, eVar);
                break;
            default:
                com.airbnb.lottie.u.d.c("Unknown shape type " + strX);
                break;
        }
        while (jsonReader.l()) {
            jsonReader.G();
        }
        jsonReader.g();
        return bVarA;
    }
}
