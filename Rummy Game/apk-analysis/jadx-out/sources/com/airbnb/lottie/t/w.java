package com.airbnb.lottie.t;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: PathKeyframeParser.java */
/* JADX INFO: loaded from: classes.dex */
class w {
    static com.airbnb.lottie.r.c.h a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new com.airbnb.lottie.r.c.h(eVar, q.b(jsonReader, eVar, com.airbnb.lottie.u.h.e(), x.a, jsonReader.z() == JsonReader.Token.BEGIN_OBJECT));
    }
}
