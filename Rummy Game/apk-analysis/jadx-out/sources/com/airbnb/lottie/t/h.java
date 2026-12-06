package com.airbnb.lottie.t;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: DocumentDataParser.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements j0<DocumentData> {
    public static final h a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JsonReader.a f2126b = JsonReader.a.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    private h() {
    }

    @Override // com.airbnb.lottie.t.j0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DocumentData a(JsonReader jsonReader, float f) throws IOException {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.c();
        DocumentData.Justification justification2 = justification;
        String strX = null;
        String strX2 = null;
        float fP = 0.0f;
        int iS = 0;
        float fP2 = 0.0f;
        float fP3 = 0.0f;
        int iD = 0;
        int iD2 = 0;
        float fP4 = 0.0f;
        boolean zM = true;
        while (jsonReader.l()) {
            switch (jsonReader.E(f2126b)) {
                case 0:
                    strX = jsonReader.x();
                    break;
                case 1:
                    strX2 = jsonReader.x();
                    break;
                case 2:
                    fP = (float) jsonReader.p();
                    break;
                case 3:
                    int iS2 = jsonReader.s();
                    justification2 = (iS2 <= DocumentData.Justification.CENTER.ordinal() && iS2 >= 0) ? DocumentData.Justification.values()[iS2] : DocumentData.Justification.CENTER;
                    break;
                case 4:
                    iS = jsonReader.s();
                    break;
                case 5:
                    fP2 = (float) jsonReader.p();
                    break;
                case 6:
                    fP3 = (float) jsonReader.p();
                    break;
                case 7:
                    iD = p.d(jsonReader);
                    break;
                case 8:
                    iD2 = p.d(jsonReader);
                    break;
                case 9:
                    fP4 = (float) jsonReader.p();
                    break;
                case 10:
                    zM = jsonReader.m();
                    break;
                default:
                    jsonReader.F();
                    jsonReader.G();
                    break;
            }
        }
        jsonReader.g();
        return new DocumentData(strX, strX2, fP, justification2, iS, fP2, fP3, iD, iD2, fP4, zM);
    }
}
