package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.views.text.ReactFontManager;
import java.text.Bidi;
import java.util.ArrayList;

/* JADX INFO: compiled from: TSpanView.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class b0 extends d0 {
    private Path n;
    String o;
    private c0 p;
    private final ArrayList<String> q;
    private final ArrayList<Matrix> r;
    private final AssetManager s;

    /* JADX INFO: compiled from: TSpanView.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f4979b;
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[TextProperties$AlignmentBaseline.values().length];
            c = iArr;
            try {
                iArr[TextProperties$AlignmentBaseline.baseline.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[TextProperties$AlignmentBaseline.textBottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[TextProperties$AlignmentBaseline.afterEdge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[TextProperties$AlignmentBaseline.textAfterEdge.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                c[TextProperties$AlignmentBaseline.alphabetic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                c[TextProperties$AlignmentBaseline.ideographic.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                c[TextProperties$AlignmentBaseline.middle.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                c[TextProperties$AlignmentBaseline.central.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                c[TextProperties$AlignmentBaseline.mathematical.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                c[TextProperties$AlignmentBaseline.hanging.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                c[TextProperties$AlignmentBaseline.textTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                c[TextProperties$AlignmentBaseline.beforeEdge.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                c[TextProperties$AlignmentBaseline.textBeforeEdge.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                c[TextProperties$AlignmentBaseline.bottom.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                c[TextProperties$AlignmentBaseline.center.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                c[TextProperties$AlignmentBaseline.top.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            int[] iArr2 = new int[TextProperties$TextLengthAdjust.values().length];
            f4979b = iArr2;
            try {
                iArr2[TextProperties$TextLengthAdjust.spacing.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f4979b[TextProperties$TextLengthAdjust.spacingAndGlyphs.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr3 = new int[TextProperties$TextAnchor.values().length];
            a = iArr3;
            try {
                iArr3[TextProperties$TextAnchor.start.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[TextProperties$TextAnchor.middle.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[TextProperties$TextAnchor.end.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
        }
    }

    public b0(ReactContext reactContext) {
        super(reactContext);
        this.q = new ArrayList<>();
        this.r = new ArrayList<>();
        this.s = this.mContext.getResources().getAssets();
    }

    private void p(Paint paint, f fVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            double d = fVar.n;
            paint.setLetterSpacing((float) (d / (fVar.a * ((double) this.mScale))));
            if (d == 0.0d && fVar.i == TextProperties$FontVariantLigatures.normal) {
                paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + fVar.g);
            } else {
                paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + fVar.g);
            }
            if (Build.VERSION.SDK_INT >= 26) {
                paint.setFontVariationSettings("'wght' " + fVar.f + fVar.h);
            }
        }
    }

    private void q(Paint paint, f fVar) {
        int i = 0;
        boolean z = fVar.f4985e == TextProperties$FontWeight.Bold || fVar.f >= 550;
        boolean z2 = fVar.c == TextProperties$FontStyle.italic;
        if (z && z2) {
            i = 3;
        } else if (z) {
            i = 1;
        } else if (z2) {
            i = 2;
        }
        Typeface typeface = null;
        int i2 = fVar.f;
        String str = fVar.f4984b;
        if (str != null && str.length() > 0) {
            String str2 = "fonts/" + str + ".otf";
            String str3 = "fonts/" + str + ".ttf";
            if (Build.VERSION.SDK_INT >= 26) {
                Typeface.Builder builder = new Typeface.Builder(this.s, str2);
                builder.setFontVariationSettings("'wght' " + i2 + fVar.h);
                builder.setWeight(i2);
                builder.setItalic(z2);
                typeface = builder.build();
                if (typeface == null) {
                    Typeface.Builder builder2 = new Typeface.Builder(this.s, str3);
                    builder2.setFontVariationSettings("'wght' " + i2 + fVar.h);
                    builder2.setWeight(i2);
                    builder2.setItalic(z2);
                    typeface = builder2.build();
                }
            } else {
                try {
                    try {
                        typeface = Typeface.create(Typeface.createFromAsset(this.s, str2), i);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    typeface = Typeface.create(Typeface.createFromAsset(this.s, str3), i);
                }
            }
        }
        if (typeface == null) {
            try {
                typeface = ReactFontManager.getInstance().getTypeface(str, i, this.s);
            } catch (Exception unused3) {
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            typeface = Typeface.create(typeface, i2, z2);
        }
        paint.setLinearText(true);
        paint.setSubpixelText(true);
        paint.setTypeface(typeface);
        paint.setTextSize((float) (fVar.a * ((double) this.mScale)));
        if (Build.VERSION.SDK_INT >= 21) {
            paint.setLetterSpacing(0.0f);
        }
    }

    private void r(Canvas canvas, Paint paint) {
        Layout.Alignment alignment;
        h hVarE = e();
        g();
        f fVarB = hVarE.b();
        TextPaint textPaint = new TextPaint(paint);
        q(textPaint, fVarB);
        p(textPaint, fVarB);
        double dC = hVarE.c();
        int i = a.a[fVarB.j.ordinal()];
        if (i != 2) {
            alignment = i != 3 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        } else {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        StaticLayout staticLayoutU = u(textPaint, alignment, true, new SpannableString(this.o), (int) v.a(this.c, canvas.getWidth(), 0.0d, this.mScale, dC));
        int lineAscent = staticLayoutU.getLineAscent(0);
        float fL = (float) hVarE.l(0.0d);
        float fM = (float) (hVarE.m() + ((double) lineAscent));
        f();
        canvas.save();
        canvas.translate(fL, fM);
        staticLayoutU.draw(canvas);
        canvas.restore();
    }

    private double s(SVGLength sVGLength, double d, double d3) {
        return v.a(sVGLength, d, 0.0d, this.mScale, d3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0255  */
    /* JADX WARN: Code duplicated, block: B:190:0x050c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0208  */
    private Path t(String str, Paint paint, Canvas canvas) {
        PathMeasure pathMeasure;
        double d;
        boolean z;
        double d3;
        double d4;
        int i;
        boolean z2;
        double d5;
        boolean z3;
        boolean z4;
        int i2;
        String str2;
        b0 b0Var;
        Paint paint2;
        PathMeasure pathMeasure2;
        double d6;
        i iVar;
        int i3;
        Path path;
        String str3;
        i iVar2;
        Path pathB;
        int i4;
        double d7;
        int i5;
        byte b2;
        double d8;
        b0 b0Var2 = this;
        Paint paint3 = paint;
        int length = str.length();
        Path path2 = new Path();
        b0Var2.q.clear();
        b0Var2.r.clear();
        if (length == 0) {
            return path2;
        }
        boolean z5 = b0Var2.p != null;
        if (z5) {
            PathMeasure pathMeasure3 = new PathMeasure(b0Var2.p.s(canvas, paint3), false);
            double length2 = pathMeasure3.getLength();
            boolean zIsClosed = pathMeasure3.isClosed();
            if (length2 == 0.0d) {
                return path2;
            }
            pathMeasure = pathMeasure3;
            d = length2;
            z = zIsClosed;
        } else {
            pathMeasure = null;
            d = 0.0d;
            z = false;
        }
        h hVarE = e();
        f fVarB = hVarE.b();
        b0Var2.q(paint3, fVarB);
        i iVar3 = new i(paint3);
        boolean[] zArr = new boolean[length];
        char[] charArray = str.toCharArray();
        Path path3 = path2;
        double d9 = fVarB.l;
        double d10 = fVarB.m;
        double d11 = fVarB.n;
        boolean z6 = !fVarB.o;
        boolean z7 = d11 == 0.0d && fVarB.i == TextProperties$FontVariantLigatures.normal;
        if (Build.VERSION.SDK_INT >= 21) {
            if (z7) {
                paint3.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + fVarB.g);
            } else {
                paint3.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + fVarB.g);
            }
            if (Build.VERSION.SDK_INT >= 26) {
                paint3.setFontVariationSettings("'wght' " + fVarB.f + fVarB.h);
            }
        }
        ReadableMap readableMap = fVarB.d;
        float[] fArr = new float[length];
        paint3.getTextWidths(str, fArr);
        TextProperties$TextAnchor textProperties$TextAnchor = fVarB.j;
        PathMeasure pathMeasure4 = pathMeasure;
        double d12 = d11;
        double dM = n().m(paint3);
        double dV = b0Var2.v(textProperties$TextAnchor, dM);
        double dC = hVarE.c();
        if (z5) {
            boolean z8 = b0Var2.p.p() == TextProperties$TextPathMidLine.sharp;
            int i6 = b0Var2.p.q() == TextProperties$TextPathSide.right ? -1 : 1;
            boolean z9 = z8;
            double dS = s(b0Var2.p.r(), d, dC);
            dV += dS;
            if (z) {
                d4 = dS + (textProperties$TextAnchor == TextProperties$TextAnchor.middle ? -(d / 2.0d) : 0.0d);
                d3 = d4 + d;
            } else {
                d3 = d;
                d4 = 0.0d;
            }
            i = i6;
            z2 = z9;
        } else {
            d3 = d;
            d4 = 0.0d;
            i = 1;
            z2 = false;
        }
        double d13 = 1.0d;
        SVGLength sVGLength = b0Var2.d;
        double d14 = d;
        if (sVGLength != null) {
            z3 = z2;
            d5 = d4;
            double dA = v.a(sVGLength, canvas.getWidth(), 0.0d, b0Var2.mScale, dC);
            if (dA < 0.0d) {
                throw new IllegalArgumentException("Negative textLength value");
            }
            if (a.f4979b[b0Var2.f.ordinal()] != 2) {
                d12 += (dA - dM) / ((double) (length - 1));
            } else {
                d13 = dA / dM;
            }
        } else {
            d5 = d4;
            z3 = z2;
        }
        double d15 = i;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        double d16 = fontMetrics.descent;
        float f = fontMetrics.leading;
        double d17 = d13 * d15;
        double dB = ((double) f) + d16;
        int i7 = i;
        double d18 = d3;
        double d19 = (-fontMetrics.ascent) + f;
        double d20 = -fontMetrics.top;
        double d21 = d20 + dB;
        String strK = k();
        TextProperties$AlignmentBaseline textProperties$AlignmentBaselineJ = j();
        if (textProperties$AlignmentBaselineJ != null) {
            switch (a.c[textProperties$AlignmentBaselineJ.ordinal()]) {
                case 2:
                case 3:
                case 4:
                case 6:
                    dB = -d16;
                    break;
                case 5:
                default:
                    dB = 0.0d;
                    break;
                case 7:
                    Rect rect = new Rect();
                    paint3.getTextBounds("x", 0, 1, rect);
                    dB = ((double) rect.height()) / 2.0d;
                    break;
                case 8:
                    dB = (d19 - d16) / 2.0d;
                    break;
                case 9:
                    d8 = 0.5d;
                    dB = d19 * d8;
                    break;
                case 10:
                    d8 = 0.8d;
                    dB = d19 * d8;
                    break;
                case 11:
                case 12:
                case 13:
                    dB = d19;
                    break;
                case 14:
                    break;
                case 15:
                    dB = d21 / 2.0d;
                    break;
                case 16:
                    dB = d20;
                    break;
            }
        } else {
            dB = 0.0d;
        }
        if (strK != null && !strK.isEmpty() && (i5 = a.c[textProperties$AlignmentBaselineJ.ordinal()]) != 14 && i5 != 16) {
            int iHashCode = strK.hashCode();
            if (iHashCode != -1720785339) {
                if (iHashCode != 114240) {
                    if (iHashCode == 109801339 && strK.equals("super")) {
                        b2 = 1;
                    } else {
                        b2 = -1;
                    }
                } else if (strK.equals("sub")) {
                    b2 = 0;
                } else {
                    b2 = -1;
                }
            } else if (strK.equals("baseline")) {
                b2 = 2;
            } else {
                b2 = -1;
            }
            if (b2 != 0) {
                if (b2 != 1) {
                    if (b2 != 2) {
                        float f3 = b0Var2.mScale;
                        dB -= v.b(strK, ((double) f3) * dC, f3, dC);
                    }
                } else if (readableMap != null && readableMap.hasKey("tables") && readableMap.hasKey("unitsPerEm")) {
                    int i8 = readableMap.getInt("unitsPerEm");
                    ReadableMap map = readableMap.getMap("tables");
                    if (map.hasKey("os2")) {
                        ReadableMap map2 = map.getMap("os2");
                        if (map2.hasKey("ySuperscriptYOffset")) {
                            dB -= ((((double) b0Var2.mScale) * dC) * map2.getDouble("ySuperscriptYOffset")) / ((double) i8);
                        }
                    }
                }
            } else if (readableMap != null && readableMap.hasKey("tables") && readableMap.hasKey("unitsPerEm")) {
                int i9 = readableMap.getInt("unitsPerEm");
                ReadableMap map3 = readableMap.getMap("tables");
                if (map3.hasKey("os2")) {
                    ReadableMap map4 = map3.getMap("os2");
                    if (map4.hasKey("ySubscriptYOffset")) {
                        dB += ((((double) b0Var2.mScale) * dC) * map4.getDouble("ySubscriptYOffset")) / ((double) i9);
                    }
                }
            }
        }
        double d22 = dB;
        Matrix matrix = new Matrix();
        Matrix matrix2 = new Matrix();
        Matrix matrix3 = new Matrix();
        float[] fArr2 = new float[9];
        float[] fArr3 = new float[9];
        int i10 = 0;
        while (i10 < length) {
            char c = charArray[i10];
            String strValueOf = String.valueOf(c);
            boolean z10 = zArr[i10];
            if (z10) {
                str2 = "";
                i2 = length;
                z4 = false;
            } else {
                String str4 = strValueOf;
                int i11 = i10;
                z4 = false;
                while (true) {
                    int i12 = i11 + 1;
                    if (i12 < length && fArr[i12] <= 0.0f) {
                        str4 = str4 + charArray[i12];
                        zArr[i12] = true;
                        i11 = i12;
                        length = length;
                        z4 = true;
                    }
                }
                i2 = length;
                str2 = str4;
            }
            double dMeasureText = ((double) paint3.measureText(str2)) * d13;
            String str5 = str2;
            if (z6) {
                d9 = (((double) fArr[i10]) * d13) - dMeasureText;
            }
            boolean z11 = c == ' ';
            double d23 = (z11 ? d10 : 0.0d) + d12 + dMeasureText;
            double dL = hVarE.l(z10 ? 0.0d : d9 + d23);
            float[] fArr4 = fArr3;
            float[] fArr5 = fArr2;
            double dM2 = hVarE.m();
            double dI = hVarE.i();
            double dJ = hVarE.j();
            double dK = hVarE.k();
            if (z10 || z11) {
                b0Var = this;
                paint2 = paint;
                hVarE = hVarE;
                d10 = d10;
                pathMeasure2 = pathMeasure4;
                i2 = i2;
                i10 = i10;
                fArr5 = fArr5;
                fArr4 = fArr4;
                d6 = d17;
                iVar = iVar3;
                d14 = d14;
                i3 = i7;
                d15 = d15;
                path = path3;
                matrix3 = matrix3;
            } else {
                double d24 = dMeasureText * d15;
                double d25 = (dV + ((dL + dI) * d15)) - (d23 * d15);
                if (z5) {
                    double d26 = d25 + d24;
                    double d27 = d24 / 2.0d;
                    double d28 = d25 + d27;
                    if (d28 <= d18 && d28 >= d5) {
                        if (z3) {
                            PathMeasure pathMeasure5 = pathMeasure4;
                            pathMeasure5.getMatrix((float) d28, matrix2, 3);
                            pathMeasure2 = pathMeasure5;
                            dK = dK;
                        } else {
                            pathMeasure2 = pathMeasure4;
                            if (d25 < 0.0d) {
                                pathMeasure2.getMatrix(0.0f, matrix, 3);
                                matrix.preTranslate((float) d25, 0.0f);
                                i4 = 1;
                            } else {
                                i4 = 1;
                                pathMeasure2.getMatrix((float) d25, matrix, 1);
                            }
                            pathMeasure2.getMatrix((float) d28, matrix2, i4);
                            if (d26 > d14) {
                                d7 = d14;
                                pathMeasure2.getMatrix((float) d7, matrix3, 3);
                                matrix3.preTranslate((float) (d26 - d7), 0.0f);
                            } else {
                                d7 = d14;
                                pathMeasure2.getMatrix((float) d26, matrix3, i4);
                            }
                            matrix.getValues(fArr5);
                            matrix3.getValues(fArr4);
                            double d29 = fArr5[2];
                            d14 = d7;
                            double d30 = fArr5[5];
                            fArr5 = fArr5;
                            matrix2.preRotate((float) (Math.atan2(((double) fArr4[5]) - d30, ((double) fArr4[2]) - d29) * 57.29577951308232d * d15));
                        }
                        matrix2.preTranslate((float) (-d27), (float) (dJ + d22));
                        d6 = d17;
                        i3 = i7;
                        matrix2.preScale((float) d6, i3);
                        matrix2.postTranslate(0.0f, (float) dM2);
                    } else {
                        b0Var = this;
                        paint2 = paint;
                        hVarE = hVarE;
                        d10 = d10;
                        pathMeasure2 = pathMeasure4;
                        i2 = i2;
                        i10 = i10;
                        fArr5 = fArr5;
                        fArr4 = fArr4;
                        d6 = d17;
                        iVar = iVar3;
                        d14 = d14;
                        i3 = i7;
                        d15 = d15;
                        path = path3;
                        matrix3 = matrix3;
                    }
                } else {
                    dK = dK;
                    pathMeasure2 = pathMeasure4;
                    d6 = d17;
                    i3 = i7;
                    matrix2.setTranslate((float) d25, (float) (dM2 + dJ + d22));
                }
                matrix2.preRotate((float) dK);
                if (z4) {
                    pathB = new Path();
                    path = path3;
                    paint.getTextPath(str5, 0, str5.length(), 0.0f, 0.0f, pathB);
                    str3 = str5;
                    iVar2 = iVar3;
                } else {
                    str3 = str5;
                    path = path3;
                    iVar2 = iVar3;
                    pathB = iVar2.b(c, str3);
                }
                RectF rectF = new RectF();
                pathB.computeBounds(rectF, true);
                if (rectF.width() == 0.0f) {
                    canvas.save();
                    iVar = iVar2;
                    canvas.concat(matrix2);
                    b0Var = this;
                    b0Var.q.add(str3);
                    b0Var.r.add(new Matrix(matrix2));
                    paint2 = paint;
                    canvas.drawText(str3, 0.0f, 0.0f, paint2);
                    canvas.restore();
                } else {
                    b0Var = this;
                    paint2 = paint;
                    iVar = iVar2;
                    pathB.transform(matrix2);
                    path.addPath(pathB);
                }
            }
            int i13 = i10 + 1;
            fArr2 = fArr5;
            i7 = i3;
            iVar3 = iVar;
            b0Var2 = b0Var;
            length = i2;
            matrix3 = matrix3;
            d10 = d10;
            pathMeasure4 = pathMeasure2;
            d14 = d14;
            path3 = path;
            i10 = i13;
            paint3 = paint2;
            fArr3 = fArr4;
            d17 = d6;
            d15 = d15;
            d22 = d22;
            hVarE = hVarE;
        }
        return path3;
    }

    private StaticLayout u(TextPaint textPaint, Layout.Alignment alignment, boolean z, SpannableString spannableString, int i) {
        return Build.VERSION.SDK_INT < 23 ? new StaticLayout(spannableString, textPaint, i, alignment, 1.0f, 0.0f, z) : StaticLayout.Builder.obtain(spannableString, 0, spannableString.length(), textPaint, i).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(z).setBreakStrategy(1).setHyphenationFrequency(1).build();
    }

    private double v(TextProperties$TextAnchor textProperties$TextAnchor, double d) {
        int i = a.a[textProperties$TextAnchor.ordinal()];
        if (i == 2) {
            return (-d) / 2.0d;
        }
        if (i != 3) {
            return 0.0d;
        }
        return -d;
    }

    private void w() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent.getClass() == c0.class) {
                this.p = (c0) parent;
                return;
            } else {
                if (!(parent instanceof d0)) {
                    return;
                }
            }
        }
    }

    public static String x(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        Bidi bidi = new Bidi(str, -2);
        if (bidi.isLeftToRight()) {
            return str;
        }
        int runCount = bidi.getRunCount();
        byte[] bArr = new byte[runCount];
        Integer[] numArr = new Integer[runCount];
        for (int i = 0; i < runCount; i++) {
            bArr[i] = (byte) bidi.getRunLevel(i);
            numArr[i] = Integer.valueOf(i);
        }
        Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < runCount; i2++) {
            int iIntValue = numArr[i2].intValue();
            int runStart = bidi.getRunStart(iIntValue);
            int runLimit = bidi.getRunLimit(iIntValue);
            if ((bArr[iIntValue] & 1) != 0) {
                while (true) {
                    runLimit--;
                    if (runLimit >= runStart) {
                        sb.append(str.charAt(runLimit));
                    }
                }
            } else {
                sb.append((CharSequence) str, runStart, runLimit);
            }
        }
        return sb.toString();
    }

    @Override // com.horcrux.svg.d0, com.horcrux.svg.VirtualView
    void clearCache() {
        this.n = null;
        super.clearCache();
    }

    @Override // com.horcrux.svg.d0, com.horcrux.svg.j, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    void draw(Canvas canvas, Paint paint, float f) {
        if (this.o == null) {
            clip(canvas, paint);
            a(canvas, paint, f);
            return;
        }
        SVGLength sVGLength = this.c;
        if (sVGLength != null && sVGLength.a != 0.0d) {
            if (setupFillPaint(paint, this.fillOpacity * f)) {
                r(canvas, paint);
            }
            if (setupStrokePaint(paint, f * this.strokeOpacity)) {
                r(canvas, paint);
                return;
            }
            return;
        }
        int size = this.q.size();
        if (size > 0) {
            q(paint, e().b());
            for (int i = 0; i < size; i++) {
                String str = this.q.get(i);
                Matrix matrix = this.r.get(i);
                canvas.save();
                canvas.concat(matrix);
                canvas.drawText(str, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
        b(canvas, paint, f);
    }

    @Override // com.horcrux.svg.d0, com.horcrux.svg.j, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    Path getPath(Canvas canvas, Paint paint) {
        Path path = this.n;
        if (path != null) {
            return path;
        }
        if (this.o == null) {
            Path pathL = l(canvas, paint);
            this.n = pathL;
            return pathL;
        }
        w();
        g();
        this.n = t(x(this.o), paint, canvas);
        f();
        return this.n;
    }

    @Override // com.horcrux.svg.j, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    int hitTest(float[] fArr) {
        Region region;
        if (this.o == null) {
            return super.hitTest(fArr);
        }
        if (((VirtualView) this).mPath != null && this.mInvertible && this.mTransformInvertible) {
            float[] fArr2 = new float[2];
            this.mInvMatrix.mapPoints(fArr2, fArr);
            this.mInvTransform.mapPoints(fArr2);
            int iRound = Math.round(fArr2[0]);
            int iRound2 = Math.round(fArr2[1]);
            initBounds();
            Region region2 = this.mRegion;
            if ((region2 != null && region2.contains(iRound, iRound2)) || ((region = this.mStrokeRegion) != null && region.contains(iRound, iRound2))) {
                if (getClipPath() == null || this.mClipRegion.contains(iRound, iRound2)) {
                    return getId();
                }
                return -1;
            }
        }
        return -1;
    }

    @Override // com.horcrux.svg.d0, com.horcrux.svg.VirtualView, android.view.View
    public void invalidate() {
        this.n = null;
        super.invalidate();
    }

    @Override // com.horcrux.svg.d0
    double m(Paint paint) {
        if (!Double.isNaN(this.m)) {
            return this.m;
        }
        String str = this.o;
        double dM = 0.0d;
        if (str == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof d0) {
                    dM += ((d0) childAt).m(paint);
                }
            }
            this.m = dM;
            return dM;
        }
        if (str.length() == 0) {
            this.m = 0.0d;
            return 0.0d;
        }
        f fVarB = e().b();
        q(paint, fVarB);
        p(paint, fVarB);
        double dMeasureText = paint.measureText(str);
        this.m = dMeasureText;
        return dMeasureText;
    }

    @com.facebook.react.uimanager.b1.a(name = "content")
    public void setContent(String str) {
        this.o = str;
        invalidate();
    }
}
