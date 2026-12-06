package com.airbnb.lottie.t;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: JsonUtils.java */
/* JADX INFO: loaded from: classes.dex */
class p {
    private static final JsonReader.a a = JsonReader.a.a("x", "y");

    /* JADX INFO: compiled from: JsonUtils.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            a = iArr;
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static PointF a(JsonReader jsonReader, float f) throws IOException {
        jsonReader.b();
        float fP = (float) jsonReader.p();
        float fP2 = (float) jsonReader.p();
        while (jsonReader.z() != JsonReader.Token.END_ARRAY) {
            jsonReader.G();
        }
        jsonReader.f();
        return new PointF(fP * f, fP2 * f);
    }

    private static PointF b(JsonReader jsonReader, float f) throws IOException {
        float fP = (float) jsonReader.p();
        float fP2 = (float) jsonReader.p();
        while (jsonReader.l()) {
            jsonReader.G();
        }
        return new PointF(fP * f, fP2 * f);
    }

    private static PointF c(JsonReader jsonReader, float f) throws IOException {
        jsonReader.c();
        float fG = 0.0f;
        float fG2 = 0.0f;
        while (jsonReader.l()) {
            int iE = jsonReader.E(a);
            if (iE == 0) {
                fG = g(jsonReader);
            } else if (iE != 1) {
                jsonReader.F();
                jsonReader.G();
            } else {
                fG2 = g(jsonReader);
            }
        }
        jsonReader.g();
        return new PointF(fG * f, fG2 * f);
    }

    static int d(JsonReader jsonReader) throws IOException {
        jsonReader.b();
        int iP = (int) (jsonReader.p() * 255.0d);
        int iP2 = (int) (jsonReader.p() * 255.0d);
        int iP3 = (int) (jsonReader.p() * 255.0d);
        while (jsonReader.l()) {
            jsonReader.G();
        }
        jsonReader.f();
        return Color.argb(255, iP, iP2, iP3);
    }

    static PointF e(JsonReader jsonReader, float f) throws IOException {
        int i = a.a[jsonReader.z().ordinal()];
        if (i == 1) {
            return b(jsonReader, f);
        }
        if (i == 2) {
            return a(jsonReader, f);
        }
        if (i == 3) {
            return c(jsonReader, f);
        }
        throw new IllegalArgumentException("Unknown point starts with " + jsonReader.z());
    }

    static List<PointF> f(JsonReader jsonReader, float f) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.b();
        while (jsonReader.z() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.b();
            arrayList.add(e(jsonReader, f));
            jsonReader.f();
        }
        jsonReader.f();
        return arrayList;
    }

    static float g(JsonReader jsonReader) throws IOException {
        JsonReader.Token tokenZ = jsonReader.z();
        int i = a.a[tokenZ.ordinal()];
        if (i == 1) {
            return (float) jsonReader.p();
        }
        if (i != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + tokenZ);
        }
        jsonReader.b();
        float fP = (float) jsonReader.p();
        while (jsonReader.l()) {
            jsonReader.G();
        }
        jsonReader.f();
        return fP;
    }
}
