package com.horcrux.svg;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.google.logging.type.LogSeverity;

/* JADX INFO: compiled from: FontData.java */
/* JADX INFO: loaded from: classes2.dex */
class f {
    static final f p = new f();
    final double a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f4984b;
    final TextProperties$FontStyle c;
    final ReadableMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextProperties$FontWeight f4985e;
    int f;
    final String g;
    final String h;
    final TextProperties$FontVariantLigatures i;
    final TextProperties$TextAnchor j;
    private final TextProperties$TextDecoration k;
    final double l;
    final double m;
    final double n;
    final boolean o;

    /* JADX INFO: compiled from: FontData.java */
    static class a {
        private static final TextProperties$FontWeight[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int[] f4986b;

        static {
            TextProperties$FontWeight textProperties$FontWeight = TextProperties$FontWeight.w100;
            TextProperties$FontWeight textProperties$FontWeight2 = TextProperties$FontWeight.w900;
            a = new TextProperties$FontWeight[]{textProperties$FontWeight, textProperties$FontWeight, TextProperties$FontWeight.w200, TextProperties$FontWeight.w300, TextProperties$FontWeight.Normal, TextProperties$FontWeight.w500, TextProperties$FontWeight.w600, TextProperties$FontWeight.Bold, TextProperties$FontWeight.w800, textProperties$FontWeight2, textProperties$FontWeight2};
            f4986b = new int[]{LogSeverity.WARNING_VALUE, LogSeverity.ALERT_VALUE, 100, LogSeverity.INFO_VALUE, 300, LogSeverity.WARNING_VALUE, LogSeverity.ERROR_VALUE, LogSeverity.CRITICAL_VALUE, LogSeverity.ALERT_VALUE, LogSeverity.EMERGENCY_VALUE, 900};
        }

        private static int a(int i) {
            if (i < 350) {
                return LogSeverity.WARNING_VALUE;
            }
            if (i < 550) {
                return LogSeverity.ALERT_VALUE;
            }
            if (i < 900) {
                return 900;
            }
            return i;
        }

        static int b(TextProperties$FontWeight textProperties$FontWeight, f fVar) {
            if (textProperties$FontWeight == TextProperties$FontWeight.Bolder) {
                return a(fVar.f);
            }
            return textProperties$FontWeight == TextProperties$FontWeight.Lighter ? c(fVar.f) : f4986b[textProperties$FontWeight.ordinal()];
        }

        private static int c(int i) {
            if (i < 100) {
                return i;
            }
            if (i < 550) {
                return 100;
            }
            return i < 750 ? LogSeverity.WARNING_VALUE : LogSeverity.ALERT_VALUE;
        }

        static TextProperties$FontWeight d(int i) {
            return a[Math.round(i / 100.0f)];
        }
    }

    private f() {
        this.d = null;
        this.f4984b = "";
        this.c = TextProperties$FontStyle.normal;
        this.f4985e = TextProperties$FontWeight.Normal;
        this.f = LogSeverity.WARNING_VALUE;
        this.g = "";
        this.h = "";
        this.i = TextProperties$FontVariantLigatures.normal;
        this.j = TextProperties$TextAnchor.start;
        this.k = TextProperties$TextDecoration.None;
        this.o = false;
        this.l = 0.0d;
        this.a = 12.0d;
        this.m = 0.0d;
        this.n = 0.0d;
    }

    private void a(f fVar, double d) {
        long jRound = Math.round(d);
        if (jRound < 1 || jRound > 1000) {
            b(fVar);
            return;
        }
        int i = (int) jRound;
        this.f = i;
        this.f4985e = a.d(i);
    }

    private void b(f fVar) {
        this.f = fVar.f;
        this.f4985e = fVar.f4985e;
    }

    private double c(ReadableMap readableMap, String str, double d, double d3, double d4) {
        return readableMap.getType(str) == ReadableType.Number ? readableMap.getDouble(str) : v.b(readableMap.getString(str), d4, d, d3);
    }

    f(ReadableMap readableMap, f fVar, double d) {
        double d3 = fVar.a;
        if (readableMap.hasKey("fontSize")) {
            this.a = c(readableMap, "fontSize", 1.0d, d3, d3);
        } else {
            this.a = d3;
        }
        if (readableMap.hasKey("fontWeight")) {
            if (readableMap.getType("fontWeight") == ReadableType.Number) {
                a(fVar, readableMap.getDouble("fontWeight"));
            } else {
                String string = readableMap.getString("fontWeight");
                if (TextProperties$FontWeight.hasEnum(string)) {
                    int iB = a.b(TextProperties$FontWeight.get(string), fVar);
                    this.f = iB;
                    this.f4985e = a.d(iB);
                } else if (string != null) {
                    a(fVar, Double.parseDouble(string));
                } else {
                    b(fVar);
                }
            }
        } else {
            b(fVar);
        }
        this.d = readableMap.hasKey("fontData") ? readableMap.getMap("fontData") : fVar.d;
        this.f4984b = readableMap.hasKey("fontFamily") ? readableMap.getString("fontFamily") : fVar.f4984b;
        this.c = readableMap.hasKey("fontStyle") ? TextProperties$FontStyle.valueOf(readableMap.getString("fontStyle")) : fVar.c;
        this.g = readableMap.hasKey("fontFeatureSettings") ? readableMap.getString("fontFeatureSettings") : fVar.g;
        this.h = readableMap.hasKey("fontVariationSettings") ? readableMap.getString("fontVariationSettings") : fVar.h;
        this.i = readableMap.hasKey("fontVariantLigatures") ? TextProperties$FontVariantLigatures.valueOf(readableMap.getString("fontVariantLigatures")) : fVar.i;
        this.j = readableMap.hasKey("textAnchor") ? TextProperties$TextAnchor.valueOf(readableMap.getString("textAnchor")) : fVar.j;
        this.k = readableMap.hasKey("textDecoration") ? TextProperties$TextDecoration.getEnum(readableMap.getString("textDecoration")) : fVar.k;
        boolean zHasKey = readableMap.hasKey("kerning");
        this.o = zHasKey || fVar.o;
        this.l = zHasKey ? c(readableMap, "kerning", d, this.a, 0.0d) : fVar.l;
        this.m = readableMap.hasKey("wordSpacing") ? c(readableMap, "wordSpacing", d, this.a, 0.0d) : fVar.m;
        this.n = readableMap.hasKey("letterSpacing") ? c(readableMap, "letterSpacing", d, this.a, 0.0d) : fVar.n;
    }
}
