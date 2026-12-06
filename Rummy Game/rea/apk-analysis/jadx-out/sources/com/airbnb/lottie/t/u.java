package com.airbnb.lottie.t;

import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: MaskParser.java */
/* JADX INFO: loaded from: classes.dex */
class u {
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    static Mask a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        byte b2;
        jsonReader.c();
        Mask.MaskMode maskMode = null;
        com.airbnb.lottie.model.i.h hVarK = null;
        com.airbnb.lottie.model.i.d dVarH = null;
        boolean zM = false;
        while (jsonReader.l()) {
            String strW = jsonReader.w();
            int iHashCode = strW.hashCode();
            byte b3 = -1;
            if (iHashCode != 111) {
                if (iHashCode != 3588) {
                    if (iHashCode != 104433) {
                        if (iHashCode == 3357091 && strW.equals("mode")) {
                            b2 = 0;
                        } else {
                            b2 = -1;
                        }
                    } else if (strW.equals("inv")) {
                        b2 = 3;
                    } else {
                        b2 = -1;
                    }
                } else if (strW.equals("pt")) {
                    b2 = 1;
                } else {
                    b2 = -1;
                }
            } else if (strW.equals("o")) {
                b2 = 2;
            } else {
                b2 = -1;
            }
            if (b2 == 0) {
                String strX = jsonReader.x();
                int iHashCode2 = strX.hashCode();
                if (iHashCode2 != 97) {
                    if (iHashCode2 != 105) {
                        if (iHashCode2 != 110) {
                            if (iHashCode2 == 115 && strX.equals("s")) {
                                b3 = 1;
                            }
                        } else if (strX.equals("n")) {
                            b3 = 2;
                        }
                    } else if (strX.equals("i")) {
                        b3 = 3;
                    }
                } else if (strX.equals("a")) {
                    b3 = 0;
                }
                if (b3 == 0) {
                    maskMode = Mask.MaskMode.MASK_MODE_ADD;
                } else if (b3 == 1) {
                    maskMode = Mask.MaskMode.MASK_MODE_SUBTRACT;
                } else if (b3 == 2) {
                    maskMode = Mask.MaskMode.MASK_MODE_NONE;
                } else if (b3 != 3) {
                    com.airbnb.lottie.u.d.c("Unknown mask mode " + strW + ". Defaulting to Add.");
                    maskMode = Mask.MaskMode.MASK_MODE_ADD;
                } else {
                    eVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                    maskMode = Mask.MaskMode.MASK_MODE_INTERSECT;
                }
            } else if (b2 == 1) {
                hVarK = d.k(jsonReader, eVar);
            } else if (b2 == 2) {
                dVarH = d.h(jsonReader, eVar);
            } else if (b2 != 3) {
                jsonReader.G();
            } else {
                zM = jsonReader.m();
            }
        }
        jsonReader.g();
        return new Mask(maskMode, hVarK, dVarH, zM);
    }
}
