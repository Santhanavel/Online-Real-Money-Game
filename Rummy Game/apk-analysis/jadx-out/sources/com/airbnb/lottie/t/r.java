package com.airbnb.lottie.t;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: KeyframesParser.java */
/* JADX INFO: loaded from: classes.dex */
class r {
    static JsonReader.a a = JsonReader.a.a("k");

    static <T> List<com.airbnb.lottie.v.a<T>> a(JsonReader jsonReader, com.airbnb.lottie.e eVar, float f, j0<T> j0Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.z() == JsonReader.Token.STRING) {
            eVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.c();
        while (jsonReader.l()) {
            if (jsonReader.E(a) != 0) {
                jsonReader.G();
            } else if (jsonReader.z() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.b();
                if (jsonReader.z() == JsonReader.Token.NUMBER) {
                    arrayList.add(q.b(jsonReader, eVar, f, j0Var, false));
                } else {
                    while (jsonReader.l()) {
                        arrayList.add(q.b(jsonReader, eVar, f, j0Var, true));
                    }
                }
                jsonReader.f();
            } else {
                arrayList.add(q.b(jsonReader, eVar, f, j0Var, false));
            }
        }
        jsonReader.g();
        b(arrayList);
        return arrayList;
    }

    public static <T> void b(List<? extends com.airbnb.lottie.v.a<T>> list) {
        int i;
        T t2;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            com.airbnb.lottie.v.a<T> aVar = list.get(i2);
            i2++;
            com.airbnb.lottie.v.a<T> aVar2 = list.get(i2);
            aVar.f = Float.valueOf(aVar2.f2140e);
            if (aVar.c == null && (t2 = aVar2.f2139b) != null) {
                aVar.c = t2;
                if (aVar instanceof com.airbnb.lottie.r.c.h) {
                    ((com.airbnb.lottie.r.c.h) aVar).i();
                }
            }
        }
        com.airbnb.lottie.v.a<T> aVar3 = list.get(i);
        if ((aVar3.f2139b == null || aVar3.c == null) && list.size() > 1) {
            list.remove(aVar3);
        }
    }
}
