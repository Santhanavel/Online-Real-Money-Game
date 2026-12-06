package com.google.firebase.crashlytics.internal.model.c0;

import android.util.Base64;
import android.util.JsonReader;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.a0;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import io.sentry.protocol.App;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static final com.google.firebase.encoders.a a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
    interface a<T> {
        T a(JsonReader jsonReader) throws IOException;
    }

    static {
        com.google.firebase.encoders.json.d dVar = new com.google.firebase.encoders.json.d();
        dVar.g(com.google.firebase.crashlytics.internal.model.a.a);
        dVar.h(true);
        a = dVar.f();
    }

    private static CrashlyticsReport A(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.b bVarB = CrashlyticsReport.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "sdkVersion":
                    bVarB.h(jsonReader.nextString());
                    break;
                case "gmpAppId":
                    bVarB.d(jsonReader.nextString());
                    break;
                case "platform":
                    bVarB.g(jsonReader.nextInt());
                    break;
                case "installationUuid":
                    bVarB.e(jsonReader.nextString());
                    break;
                case "buildVersion":
                    bVarB.b(jsonReader.nextString());
                    break;
                case "displayVersion":
                    bVarB.c(jsonReader.nextString());
                    break;
                case "session":
                    bVarB.i(B(jsonReader));
                    break;
                case "ndkPayload":
                    bVarB.f(y(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarB.a();
    }

    private static CrashlyticsReport.e B(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.b bVarA = CrashlyticsReport.e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "generator":
                    bVarA.g(jsonReader.nextString());
                    break;
                case "identifier":
                    bVarA.j(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "startedAt":
                    bVarA.l(jsonReader.nextLong());
                    break;
                case "endedAt":
                    bVarA.e(Long.valueOf(jsonReader.nextLong()));
                    break;
                case "crashed":
                    bVarA.c(jsonReader.nextBoolean());
                    break;
                case "user":
                    bVarA.m(C(jsonReader));
                    break;
                case "app":
                    bVarA.b(i(jsonReader));
                    break;
                case "os":
                    bVarA.k(z(jsonReader));
                    break;
                case "device":
                    bVarA.d(m(jsonReader));
                    break;
                case "events":
                    bVarA.f(k(jsonReader, new a() { // from class: com.google.firebase.crashlytics.internal.model.c0.b
                        @Override // com.google.firebase.crashlytics.internal.model.c0.g.a
                        public final Object a(JsonReader jsonReader2) {
                            return g.n(jsonReader2);
                        }
                    }));
                    break;
                case "generatorType":
                    bVarA.h(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    private static CrashlyticsReport.e.f C(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.f.a aVarA = CrashlyticsReport.e.f.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            if (strNextName.hashCode() == -1618432855 && strNextName.equals("identifier")) {
                b2 = 0;
            }
            if (b2 != 0) {
                jsonReader.skipValue();
            } else {
                aVarA.b(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static CrashlyticsReport.e.a i(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.a.AbstractC0249a abstractC0249aA = CrashlyticsReport.e.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            switch (strNextName.hashCode()) {
                case -1618432855:
                    if (strNextName.equals("identifier")) {
                        b2 = 0;
                    }
                    break;
                case -519438642:
                    if (strNextName.equals("developmentPlatform")) {
                        b2 = 4;
                    }
                    break;
                case 213652010:
                    if (strNextName.equals("developmentPlatformVersion")) {
                        b2 = 5;
                    }
                    break;
                case 351608024:
                    if (strNextName.equals(Constants.VERSION)) {
                        b2 = 1;
                    }
                    break;
                case 719853845:
                    if (strNextName.equals("installationUuid")) {
                        b2 = 3;
                    }
                    break;
                case 1975623094:
                    if (strNextName.equals("displayVersion")) {
                        b2 = 2;
                    }
                    break;
            }
            if (b2 == 0) {
                abstractC0249aA.e(jsonReader.nextString());
            } else if (b2 == 1) {
                abstractC0249aA.g(jsonReader.nextString());
            } else if (b2 == 2) {
                abstractC0249aA.d(jsonReader.nextString());
            } else if (b2 == 3) {
                abstractC0249aA.f(jsonReader.nextString());
            } else if (b2 == 4) {
                abstractC0249aA.b(jsonReader.nextString());
            } else if (b2 != 5) {
                jsonReader.skipValue();
            } else {
                abstractC0249aA.c(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return abstractC0249aA.a();
    }

    private static CrashlyticsReport.a j(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.a.AbstractC0248a abstractC0248aA = CrashlyticsReport.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "pid":
                    abstractC0248aA.c(jsonReader.nextInt());
                    break;
                case "processName":
                    abstractC0248aA.d(jsonReader.nextString());
                    break;
                case "reasonCode":
                    abstractC0248aA.f(jsonReader.nextInt());
                    break;
                case "importance":
                    abstractC0248aA.b(jsonReader.nextInt());
                    break;
                case "pss":
                    abstractC0248aA.e(jsonReader.nextLong());
                    break;
                case "rss":
                    abstractC0248aA.g(jsonReader.nextLong());
                    break;
                case "timestamp":
                    abstractC0248aA.h(jsonReader.nextLong());
                    break;
                case "traceFile":
                    abstractC0248aA.i(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0248aA.a();
    }

    private static <T> a0<T> k(JsonReader jsonReader, a<T> aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(aVar.a(jsonReader));
        }
        jsonReader.endArray();
        return a0.a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CrashlyticsReport.c l(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.c.a aVarA = CrashlyticsReport.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            int iHashCode = strNextName.hashCode();
            if (iHashCode != 106079) {
                if (iHashCode == 111972721 && strNextName.equals("value")) {
                    b2 = 1;
                }
            } else if (strNextName.equals("key")) {
                b2 = 0;
            }
            if (b2 == 0) {
                aVarA.b(jsonReader.nextString());
            } else if (b2 != 1) {
                jsonReader.skipValue();
            } else {
                aVarA.c(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static CrashlyticsReport.e.c m(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.c.a aVarA = CrashlyticsReport.e.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "arch":
                    aVarA.b(jsonReader.nextInt());
                    break;
                case "model":
                    aVarA.f(jsonReader.nextString());
                    break;
                case "cores":
                    aVarA.c(jsonReader.nextInt());
                    break;
                case "ram":
                    aVarA.h(jsonReader.nextLong());
                    break;
                case "diskSpace":
                    aVarA.d(jsonReader.nextLong());
                    break;
                case "simulator":
                    aVarA.i(jsonReader.nextBoolean());
                    break;
                case "state":
                    aVarA.j(jsonReader.nextInt());
                    break;
                case "manufacturer":
                    aVarA.e(jsonReader.nextString());
                    break;
                case "modelClass":
                    aVarA.g(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static CrashlyticsReport.e.d n(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.b bVarA = CrashlyticsReport.e.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            switch (strNextName.hashCode()) {
                case -1335157162:
                    if (strNextName.equals("device")) {
                        b2 = 3;
                    }
                    break;
                case 96801:
                    if (strNextName.equals(App.TYPE)) {
                        b2 = 2;
                    }
                    break;
                case 107332:
                    if (strNextName.equals("log")) {
                        b2 = 4;
                    }
                    break;
                case 3575610:
                    if (strNextName.equals("type")) {
                        b2 = 1;
                    }
                    break;
                case 55126294:
                    if (strNextName.equals(PaymentConstants.TIMESTAMP)) {
                        b2 = 0;
                    }
                    break;
            }
            if (b2 == 0) {
                bVarA.e(jsonReader.nextLong());
            } else if (b2 == 1) {
                bVarA.f(jsonReader.nextString());
            } else if (b2 == 2) {
                bVarA.b(o(jsonReader));
            } else if (b2 == 3) {
                bVarA.c(q(jsonReader));
            } else if (b2 != 4) {
                jsonReader.skipValue();
            } else {
                bVarA.d(u(jsonReader));
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static CrashlyticsReport.e.d.a o(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.a.AbstractC0250a abstractC0250aA = CrashlyticsReport.e.d.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            switch (strNextName.hashCode()) {
                case -1332194002:
                    if (strNextName.equals(AppStateModule.APP_STATE_BACKGROUND)) {
                        b2 = 0;
                    }
                    break;
                case -1090974952:
                    if (strNextName.equals("execution")) {
                        b2 = 2;
                    }
                    break;
                case -80231855:
                    if (strNextName.equals("internalKeys")) {
                        b2 = 4;
                    }
                    break;
                case 555169704:
                    if (strNextName.equals("customAttributes")) {
                        b2 = 3;
                    }
                    break;
                case 928737948:
                    if (strNextName.equals("uiOrientation")) {
                        b2 = 1;
                    }
                    break;
            }
            if (b2 == 0) {
                abstractC0250aA.b(Boolean.valueOf(jsonReader.nextBoolean()));
            } else if (b2 == 1) {
                abstractC0250aA.f(jsonReader.nextInt());
            } else if (b2 == 2) {
                abstractC0250aA.d(r(jsonReader));
            } else if (b2 == 3) {
                abstractC0250aA.c(k(jsonReader, new a() { // from class: com.google.firebase.crashlytics.internal.model.c0.d
                    @Override // com.google.firebase.crashlytics.internal.model.c0.g.a
                    public final Object a(JsonReader jsonReader2) {
                        return g.l(jsonReader2);
                    }
                }));
            } else if (b2 != 4) {
                jsonReader.skipValue();
            } else {
                abstractC0250aA.e(k(jsonReader, new a() { // from class: com.google.firebase.crashlytics.internal.model.c0.d
                    @Override // com.google.firebase.crashlytics.internal.model.c0.g.a
                    public final Object a(JsonReader jsonReader2) {
                        return g.l(jsonReader2);
                    }
                }));
            }
        }
        jsonReader.endObject();
        return abstractC0250aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static CrashlyticsReport.e.d.a.b.AbstractC0251a p(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.a.b.AbstractC0251a.AbstractC0252a abstractC0252aA = CrashlyticsReport.e.d.a.b.AbstractC0251a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            switch (strNextName.hashCode()) {
                case 3373707:
                    if (strNextName.equals("name")) {
                        b2 = 0;
                    }
                    break;
                case 3530753:
                    if (strNextName.equals("size")) {
                        b2 = 2;
                    }
                    break;
                case 3601339:
                    if (strNextName.equals("uuid")) {
                        b2 = 3;
                    }
                    break;
                case 1153765347:
                    if (strNextName.equals("baseAddress")) {
                        b2 = 1;
                    }
                    break;
            }
            if (b2 == 0) {
                abstractC0252aA.c(jsonReader.nextString());
            } else if (b2 == 1) {
                abstractC0252aA.b(jsonReader.nextLong());
            } else if (b2 == 2) {
                abstractC0252aA.d(jsonReader.nextLong());
            } else if (b2 != 3) {
                jsonReader.skipValue();
            } else {
                abstractC0252aA.f(Base64.decode(jsonReader.nextString(), 2));
            }
        }
        jsonReader.endObject();
        return abstractC0252aA.a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static CrashlyticsReport.e.d.c q(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.c.a aVarA = CrashlyticsReport.e.d.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            switch (strNextName.hashCode()) {
                case -1708606089:
                    if (strNextName.equals("batteryLevel")) {
                        b2 = 0;
                    }
                    break;
                case -1455558134:
                    if (strNextName.equals("batteryVelocity")) {
                        b2 = 1;
                    }
                    break;
                case -1439500848:
                    if (strNextName.equals("orientation")) {
                        b2 = 4;
                    }
                    break;
                case 279795450:
                    if (strNextName.equals("diskUsed")) {
                        b2 = 2;
                    }
                    break;
                case 976541947:
                    if (strNextName.equals("ramUsed")) {
                        b2 = 5;
                    }
                    break;
                case 1516795582:
                    if (strNextName.equals("proximityOn")) {
                        b2 = 3;
                    }
                    break;
            }
            if (b2 == 0) {
                aVarA.b(Double.valueOf(jsonReader.nextDouble()));
            } else if (b2 == 1) {
                aVarA.c(jsonReader.nextInt());
            } else if (b2 == 2) {
                aVarA.d(jsonReader.nextLong());
            } else if (b2 == 3) {
                aVarA.f(jsonReader.nextBoolean());
            } else if (b2 == 4) {
                aVarA.e(jsonReader.nextInt());
            } else if (b2 != 5) {
                jsonReader.skipValue();
            } else {
                aVarA.g(jsonReader.nextLong());
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static CrashlyticsReport.e.d.a.b r(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.a.b.AbstractC0253b abstractC0253bA = CrashlyticsReport.e.d.a.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            switch (strNextName.hashCode()) {
                case -1375141843:
                    if (strNextName.equals("appExitInfo")) {
                        b2 = 4;
                    }
                    break;
                case -1337936983:
                    if (strNextName.equals("threads")) {
                        b2 = 0;
                    }
                    break;
                case -902467928:
                    if (strNextName.equals("signal")) {
                        b2 = 2;
                    }
                    break;
                case 937615455:
                    if (strNextName.equals("binaries")) {
                        b2 = 3;
                    }
                    break;
                case 1481625679:
                    if (strNextName.equals("exception")) {
                        b2 = 1;
                    }
                    break;
            }
            if (b2 == 0) {
                abstractC0253bA.f(k(jsonReader, new a() { // from class: com.google.firebase.crashlytics.internal.model.c0.c
                    @Override // com.google.firebase.crashlytics.internal.model.c0.g.a
                    public final Object a(JsonReader jsonReader2) {
                        return g.w(jsonReader2);
                    }
                }));
            } else if (b2 == 1) {
                abstractC0253bA.d(s(jsonReader));
            } else if (b2 == 2) {
                abstractC0253bA.e(v(jsonReader));
            } else if (b2 == 3) {
                abstractC0253bA.c(k(jsonReader, new a() { // from class: com.google.firebase.crashlytics.internal.model.c0.a
                    @Override // com.google.firebase.crashlytics.internal.model.c0.g.a
                    public final Object a(JsonReader jsonReader2) {
                        return g.p(jsonReader2);
                    }
                }));
            } else if (b2 != 4) {
                jsonReader.skipValue();
            } else {
                abstractC0253bA.b(j(jsonReader));
            }
        }
        jsonReader.endObject();
        return abstractC0253bA.a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static CrashlyticsReport.e.d.a.b.c s(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.a.b.c.AbstractC0254a abstractC0254aA = CrashlyticsReport.e.d.a.b.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            switch (strNextName.hashCode()) {
                case -1266514778:
                    if (strNextName.equals("frames")) {
                        b2 = 1;
                    }
                    break;
                case -934964668:
                    if (strNextName.equals("reason")) {
                        b2 = 4;
                    }
                    break;
                case 3575610:
                    if (strNextName.equals("type")) {
                        b2 = 3;
                    }
                    break;
                case 91997906:
                    if (strNextName.equals("causedBy")) {
                        b2 = 0;
                    }
                    break;
                case 581754413:
                    if (strNextName.equals("overflowCount")) {
                        b2 = 2;
                    }
                    break;
            }
            if (b2 == 0) {
                abstractC0254aA.b(s(jsonReader));
            } else if (b2 == 1) {
                abstractC0254aA.c(k(jsonReader, f.a));
            } else if (b2 == 2) {
                abstractC0254aA.d(jsonReader.nextInt());
            } else if (b2 == 3) {
                abstractC0254aA.f(jsonReader.nextString());
            } else if (b2 != 4) {
                jsonReader.skipValue();
            } else {
                abstractC0254aA.e(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return abstractC0254aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b t(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.AbstractC0260a abstractC0260aA = CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            switch (strNextName.hashCode()) {
                case -1019779949:
                    if (strNextName.equals("offset")) {
                        b2 = 2;
                    }
                    break;
                case -887523944:
                    if (strNextName.equals("symbol")) {
                        b2 = 4;
                    }
                    break;
                case 3571:
                    if (strNextName.equals("pc")) {
                        b2 = 3;
                    }
                    break;
                case 3143036:
                    if (strNextName.equals("file")) {
                        b2 = 1;
                    }
                    break;
                case 2125650548:
                    if (strNextName.equals("importance")) {
                        b2 = 0;
                    }
                    break;
            }
            if (b2 == 0) {
                abstractC0260aA.c(jsonReader.nextInt());
            } else if (b2 == 1) {
                abstractC0260aA.b(jsonReader.nextString());
            } else if (b2 == 2) {
                abstractC0260aA.d(jsonReader.nextLong());
            } else if (b2 == 3) {
                abstractC0260aA.e(jsonReader.nextLong());
            } else if (b2 != 4) {
                jsonReader.skipValue();
            } else {
                abstractC0260aA.f(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return abstractC0260aA.a();
    }

    private static CrashlyticsReport.e.d.AbstractC0261d u(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.AbstractC0261d.a aVarA = CrashlyticsReport.e.d.AbstractC0261d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            if (strNextName.hashCode() == 951530617 && strNextName.equals("content")) {
                b2 = 0;
            }
            if (b2 != 0) {
                jsonReader.skipValue();
            } else {
                aVarA.b(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static CrashlyticsReport.e.d.a.b.AbstractC0255d v(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.a.b.AbstractC0255d.AbstractC0256a abstractC0256aA = CrashlyticsReport.e.d.a.b.AbstractC0255d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            int iHashCode = strNextName.hashCode();
            if (iHashCode != -1147692044) {
                if (iHashCode != 3059181) {
                    if (iHashCode == 3373707 && strNextName.equals("name")) {
                        b2 = 0;
                    }
                } else if (strNextName.equals("code")) {
                    b2 = 1;
                }
            } else if (strNextName.equals("address")) {
                b2 = 2;
            }
            if (b2 == 0) {
                abstractC0256aA.d(jsonReader.nextString());
            } else if (b2 == 1) {
                abstractC0256aA.c(jsonReader.nextString());
            } else if (b2 != 2) {
                jsonReader.skipValue();
            } else {
                abstractC0256aA.b(jsonReader.nextLong());
            }
        }
        jsonReader.endObject();
        return abstractC0256aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CrashlyticsReport.e.d.a.b.AbstractC0257e w(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0258a abstractC0258aA = CrashlyticsReport.e.d.a.b.AbstractC0257e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            int iHashCode = strNextName.hashCode();
            if (iHashCode != -1266514778) {
                if (iHashCode != 3373707) {
                    if (iHashCode == 2125650548 && strNextName.equals("importance")) {
                        b2 = 0;
                    }
                } else if (strNextName.equals("name")) {
                    b2 = 1;
                }
            } else if (strNextName.equals("frames")) {
                b2 = 2;
            }
            if (b2 == 0) {
                abstractC0258aA.c(jsonReader.nextInt());
            } else if (b2 == 1) {
                abstractC0258aA.d(jsonReader.nextString());
            } else if (b2 != 2) {
                jsonReader.skipValue();
            } else {
                abstractC0258aA.b(k(jsonReader, f.a));
            }
        }
        jsonReader.endObject();
        return abstractC0258aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CrashlyticsReport.d.b x(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.d.b.a aVarA = CrashlyticsReport.d.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            int iHashCode = strNextName.hashCode();
            if (iHashCode != -734768633) {
                if (iHashCode == -567321830 && strNextName.equals("contents")) {
                    b2 = 1;
                }
            } else if (strNextName.equals("filename")) {
                b2 = 0;
            }
            if (b2 == 0) {
                aVarA.c(jsonReader.nextString());
            } else if (b2 != 1) {
                jsonReader.skipValue();
            } else {
                aVarA.b(Base64.decode(jsonReader.nextString(), 2));
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static CrashlyticsReport.d y(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.d.a aVarA = CrashlyticsReport.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            int iHashCode = strNextName.hashCode();
            if (iHashCode != 97434231) {
                if (iHashCode == 106008351 && strNextName.equals("orgId")) {
                    b2 = 1;
                }
            } else if (strNextName.equals("files")) {
                b2 = 0;
            }
            if (b2 == 0) {
                aVarA.b(k(jsonReader, new a() { // from class: com.google.firebase.crashlytics.internal.model.c0.e
                    @Override // com.google.firebase.crashlytics.internal.model.c0.g.a
                    public final Object a(JsonReader jsonReader2) {
                        return g.x(jsonReader2);
                    }
                }));
            } else if (b2 != 1) {
                jsonReader.skipValue();
            } else {
                aVarA.c(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static CrashlyticsReport.e.AbstractC0262e z(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.AbstractC0262e.a aVarA = CrashlyticsReport.e.AbstractC0262e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            switch (strNextName.hashCode()) {
                case -911706486:
                    if (strNextName.equals("buildVersion")) {
                        b2 = 2;
                    }
                    break;
                case -293026577:
                    if (strNextName.equals("jailbroken")) {
                        b2 = 3;
                    }
                    break;
                case 351608024:
                    if (strNextName.equals(Constants.VERSION)) {
                        b2 = 1;
                    }
                    break;
                case 1874684019:
                    if (strNextName.equals("platform")) {
                        b2 = 0;
                    }
                    break;
            }
            if (b2 == 0) {
                aVarA.d(jsonReader.nextInt());
            } else if (b2 == 1) {
                aVarA.e(jsonReader.nextString());
            } else if (b2 == 2) {
                aVarA.b(jsonReader.nextString());
            } else if (b2 != 3) {
                jsonReader.skipValue();
            } else {
                aVarA.c(jsonReader.nextBoolean());
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    public CrashlyticsReport D(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                CrashlyticsReport crashlyticsReportA = A(jsonReader);
                jsonReader.close();
                return crashlyticsReportA;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e2) {
            throw new IOException(e2);
        }
    }

    public String E(CrashlyticsReport crashlyticsReport) {
        return a.b(crashlyticsReport);
    }

    public CrashlyticsReport.e.d a(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                CrashlyticsReport.e.d dVarN = n(jsonReader);
                jsonReader.close();
                return dVarN;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e2) {
            throw new IOException(e2);
        }
    }

    public String b(CrashlyticsReport.e.d dVar) {
        return a.b(dVar);
    }
}
