package com.airbnb.lottie.t;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: AnimatableValueParser.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private static <T> List<com.airbnb.lottie.v.a<T>> a(JsonReader jsonReader, float f, com.airbnb.lottie.e eVar, j0<T> j0Var) throws IOException {
        return r.a(jsonReader, eVar, f, j0Var);
    }

    private static <T> List<com.airbnb.lottie.v.a<T>> b(JsonReader jsonReader, com.airbnb.lottie.e eVar, j0<T> j0Var) throws IOException {
        return r.a(jsonReader, eVar, 1.0f, j0Var);
    }

    static com.airbnb.lottie.model.i.a c(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new com.airbnb.lottie.model.i.a(b(jsonReader, eVar, f.a));
    }

    static com.airbnb.lottie.model.i.j d(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new com.airbnb.lottie.model.i.j(b(jsonReader, eVar, h.a));
    }

    public static com.airbnb.lottie.model.i.b e(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return f(jsonReader, eVar, true);
    }

    public static com.airbnb.lottie.model.i.b f(JsonReader jsonReader, com.airbnb.lottie.e eVar, boolean z) throws IOException {
        return new com.airbnb.lottie.model.i.b(a(jsonReader, z ? com.airbnb.lottie.u.h.e() : 1.0f, eVar, i.a));
    }

    static com.airbnb.lottie.model.i.c g(JsonReader jsonReader, com.airbnb.lottie.e eVar, int i) throws IOException {
        return new com.airbnb.lottie.model.i.c(b(jsonReader, eVar, new l(i)));
    }

    static com.airbnb.lottie.model.i.d h(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new com.airbnb.lottie.model.i.d(b(jsonReader, eVar, o.a));
    }

    static com.airbnb.lottie.model.i.f i(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new com.airbnb.lottie.model.i.f(a(jsonReader, com.airbnb.lottie.u.h.e(), eVar, y.a));
    }

    static com.airbnb.lottie.model.i.g j(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new com.airbnb.lottie.model.i.g(b(jsonReader, eVar, c0.a));
    }

    static com.airbnb.lottie.model.i.h k(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new com.airbnb.lottie.model.i.h(a(jsonReader, com.airbnb.lottie.u.h.e(), eVar, d0.a));
    }
}
