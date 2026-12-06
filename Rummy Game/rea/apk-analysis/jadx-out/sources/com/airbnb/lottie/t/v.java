package com.airbnb.lottie.t;

import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: MergePathsParser.java */
/* JADX INFO: loaded from: classes.dex */
class v {
    private static final JsonReader.a a = JsonReader.a.a("nm", "mm", "hd");

    static MergePaths a(JsonReader jsonReader) throws IOException {
        String strX = null;
        MergePaths.MergePathsMode mergePathsModeForId = null;
        boolean zM = false;
        while (jsonReader.l()) {
            int iE = jsonReader.E(a);
            if (iE == 0) {
                strX = jsonReader.x();
            } else if (iE == 1) {
                mergePathsModeForId = MergePaths.MergePathsMode.forId(jsonReader.s());
            } else if (iE != 2) {
                jsonReader.F();
                jsonReader.G();
            } else {
                zM = jsonReader.m();
            }
        }
        return new MergePaths(strX, mergePathsModeForId, zM);
    }
}
