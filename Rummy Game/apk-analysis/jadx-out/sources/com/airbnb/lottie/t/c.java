package com.airbnb.lottie.t;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.gameskraft.rummyculture.BuildConfig;
import java.io.IOException;

/* JADX INFO: compiled from: AnimatableTransformParser.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private static JsonReader.a a = JsonReader.a.a("a", BuildConfig.SERVICE_USED, "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static JsonReader.a f2124b = JsonReader.a.a("k");

    private static boolean a(com.airbnb.lottie.model.i.e eVar) {
        return eVar == null || (eVar.c() && eVar.b().get(0).f2139b.equals(0.0f, 0.0f));
    }

    private static boolean b(com.airbnb.lottie.model.i.m<PointF, PointF> mVar) {
        return mVar == null || (!(mVar instanceof com.airbnb.lottie.model.i.i) && mVar.c() && mVar.b().get(0).f2139b.equals(0.0f, 0.0f));
    }

    private static boolean c(com.airbnb.lottie.model.i.b bVar) {
        return bVar == null || (bVar.c() && bVar.b().get(0).f2139b.floatValue() == 0.0f);
    }

    private static boolean d(com.airbnb.lottie.model.i.g gVar) {
        return gVar == null || (gVar.c() && gVar.b().get(0).f2139b.a(1.0f, 1.0f));
    }

    private static boolean e(com.airbnb.lottie.model.i.b bVar) {
        return bVar == null || (bVar.c() && bVar.b().get(0).f2139b.floatValue() == 0.0f);
    }

    private static boolean f(com.airbnb.lottie.model.i.b bVar) {
        return bVar == null || (bVar.c() && bVar.b().get(0).f2139b.floatValue() == 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:23:0x0091  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a0  */
    public static com.airbnb.lottie.model.i.l g(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        com.airbnb.lottie.model.i.b bVarF;
        boolean z = false;
        boolean z2 = jsonReader.z() == JsonReader.Token.BEGIN_OBJECT;
        if (z2) {
            jsonReader.c();
        }
        com.airbnb.lottie.model.i.b bVar = null;
        com.airbnb.lottie.model.i.e eVarA = null;
        com.airbnb.lottie.model.i.m<PointF, PointF> mVarB = null;
        com.airbnb.lottie.model.i.g gVarJ = null;
        com.airbnb.lottie.model.i.b bVarF2 = null;
        com.airbnb.lottie.model.i.b bVarF3 = null;
        com.airbnb.lottie.model.i.d dVarH = null;
        com.airbnb.lottie.model.i.b bVarF4 = null;
        com.airbnb.lottie.model.i.b bVarF5 = null;
        while (jsonReader.l()) {
            switch (jsonReader.E(a)) {
                case 0:
                    jsonReader.c();
                    while (jsonReader.l()) {
                        if (jsonReader.E(f2124b) != 0) {
                            jsonReader.F();
                            jsonReader.G();
                        } else {
                            eVarA = a.a(jsonReader, eVar);
                        }
                    }
                    jsonReader.g();
                    z = false;
                    break;
                case 1:
                    mVarB = a.b(jsonReader, eVar);
                    z = false;
                    break;
                case 2:
                    gVarJ = d.j(jsonReader, eVar);
                    z = false;
                    break;
                case 3:
                    eVar.a("Lottie doesn't support 3D layers.");
                    bVarF = d.f(jsonReader, eVar, z);
                    if (bVarF.b().isEmpty()) {
                        if (bVarF.b().get(0).f2139b == null) {
                            bVarF.b().set(0, new com.airbnb.lottie.v.a<>(eVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(eVar.f())));
                        }
                        bVar = bVarF;
                        z = false;
                    } else {
                        bVarF.b().add(new com.airbnb.lottie.v.a<>(eVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(eVar.f())));
                    }
                    bVar = bVarF;
                    z = false;
                    break;
                case 4:
                    bVarF = d.f(jsonReader, eVar, z);
                    if (bVarF.b().isEmpty()) {
                        if (bVarF.b().get(0).f2139b == null) {
                            bVarF.b().set(0, new com.airbnb.lottie.v.a<>(eVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(eVar.f())));
                        }
                        bVar = bVarF;
                        z = false;
                    } else {
                        bVarF.b().add(new com.airbnb.lottie.v.a<>(eVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(eVar.f())));
                    }
                    bVar = bVarF;
                    z = false;
                    break;
                case 5:
                    dVarH = d.h(jsonReader, eVar);
                    break;
                case 6:
                    bVarF4 = d.f(jsonReader, eVar, z);
                    break;
                case 7:
                    bVarF5 = d.f(jsonReader, eVar, z);
                    break;
                case 8:
                    bVarF2 = d.f(jsonReader, eVar, z);
                    break;
                case 9:
                    bVarF3 = d.f(jsonReader, eVar, z);
                    break;
                default:
                    jsonReader.F();
                    jsonReader.G();
                    z = false;
                    break;
            }
        }
        if (z2) {
            jsonReader.g();
        }
        com.airbnb.lottie.model.i.e eVar2 = a(eVarA) ? null : eVarA;
        com.airbnb.lottie.model.i.m<PointF, PointF> mVar = b(mVarB) ? null : mVarB;
        com.airbnb.lottie.model.i.b bVar2 = c(bVar) ? null : bVar;
        if (d(gVarJ)) {
            gVarJ = null;
        }
        return new com.airbnb.lottie.model.i.l(eVar2, mVar, gVarJ, bVar2, dVarH, bVarF4, bVarF5, f(bVarF2) ? null : bVarF2, e(bVarF3) ? null : bVarF3);
    }
}
