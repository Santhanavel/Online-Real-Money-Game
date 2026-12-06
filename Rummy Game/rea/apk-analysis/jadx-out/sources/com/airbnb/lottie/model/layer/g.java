package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.content.j;
import com.airbnb.lottie.model.i.k;
import com.airbnb.lottie.q;
import com.airbnb.lottie.r.c.n;
import com.airbnb.lottie.r.c.p;
import com.airbnb.lottie.u.h;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TextLayer.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends com.airbnb.lottie.model.layer.a {
    private final Paint A;
    private final Paint B;
    private final Map<com.airbnb.lottie.model.c, List<com.airbnb.lottie.r.b.d>> C;
    private final u.b.d<String> D;
    private final n E;
    private final com.airbnb.lottie.g F;
    private final com.airbnb.lottie.e G;
    private com.airbnb.lottie.r.c.a<Integer, Integer> H;
    private com.airbnb.lottie.r.c.a<Integer, Integer> I;
    private com.airbnb.lottie.r.c.a<Integer, Integer> J;
    private com.airbnb.lottie.r.c.a<Integer, Integer> K;
    private com.airbnb.lottie.r.c.a<Float, Float> L;
    private com.airbnb.lottie.r.c.a<Float, Float> M;
    private com.airbnb.lottie.r.c.a<Float, Float> N;
    private com.airbnb.lottie.r.c.a<Float, Float> O;
    private com.airbnb.lottie.r.c.a<Float, Float> P;
    private com.airbnb.lottie.r.c.a<Float, Float> Q;
    private final StringBuilder x;
    private final RectF y;
    private final Matrix z;

    /* JADX INFO: compiled from: TextLayer.java */
    class a extends Paint {
        a(g gVar, int i) {
            super(i);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: compiled from: TextLayer.java */
    class b extends Paint {
        b(g gVar, int i) {
            super(i);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: compiled from: TextLayer.java */
    static /* synthetic */ class c {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            a = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    g(com.airbnb.lottie.g gVar, Layer layer) {
        com.airbnb.lottie.model.i.b bVar;
        com.airbnb.lottie.model.i.b bVar2;
        com.airbnb.lottie.model.i.a aVar;
        com.airbnb.lottie.model.i.a aVar2;
        super(gVar, layer);
        this.x = new StringBuilder(2);
        this.y = new RectF();
        this.z = new Matrix();
        this.A = new a(this, 1);
        this.B = new b(this, 1);
        this.C = new HashMap();
        this.D = new u.b.d<>();
        this.F = gVar;
        this.G = layer.a();
        n nVarA = layer.q().a();
        this.E = nVarA;
        nVarA.a(this);
        i(this.E);
        k kVarR = layer.r();
        if (kVarR != null && (aVar2 = kVarR.a) != null) {
            com.airbnb.lottie.r.c.a<Integer, Integer> aVarA = aVar2.a();
            this.H = aVarA;
            aVarA.a(this);
            i(this.H);
        }
        if (kVarR != null && (aVar = kVarR.f2068b) != null) {
            com.airbnb.lottie.r.c.a<Integer, Integer> aVarA2 = aVar.a();
            this.J = aVarA2;
            aVarA2.a(this);
            i(this.J);
        }
        if (kVarR != null && (bVar2 = kVarR.c) != null) {
            com.airbnb.lottie.r.c.a<Float, Float> aVarA3 = bVar2.a();
            this.L = aVarA3;
            aVarA3.a(this);
            i(this.L);
        }
        if (kVarR == null || (bVar = kVarR.d) == null) {
            return;
        }
        com.airbnb.lottie.r.c.a<Float, Float> aVarA4 = bVar.a();
        this.N = aVarA4;
        aVarA4.a(this);
        i(this.N);
    }

    private void J(DocumentData.Justification justification, Canvas canvas, float f) {
        int i = c.a[justification.ordinal()];
        if (i == 2) {
            canvas.translate(-f, 0.0f);
        } else {
            if (i != 3) {
                return;
            }
            canvas.translate((-f) / 2.0f, 0.0f);
        }
    }

    private String K(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!W(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.D.d(j)) {
            return this.D.f(j);
        }
        this.x.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.x.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.x.toString();
        this.D.j(j, string);
        return string;
    }

    private void L(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private void M(com.airbnb.lottie.model.c cVar, Matrix matrix, float f, DocumentData documentData, Canvas canvas) {
        List<com.airbnb.lottie.r.b.d> listT = T(cVar);
        for (int i = 0; i < listT.size(); i++) {
            Path path = listT.get(i).getPath();
            path.computeBounds(this.y, false);
            this.z.set(matrix);
            this.z.preTranslate(0.0f, (-documentData.g) * h.e());
            this.z.preScale(f, f);
            path.transform(this.z);
            if (documentData.k) {
                P(path, this.A, canvas);
                P(path, this.B, canvas);
            } else {
                P(path, this.B, canvas);
                P(path, this.A, canvas);
            }
        }
    }

    private void N(String str, DocumentData documentData, Canvas canvas) {
        if (documentData.k) {
            L(str, this.A, canvas);
            L(str, this.B, canvas);
        } else {
            L(str, this.B, canvas);
            L(str, this.A, canvas);
        }
    }

    private void O(String str, DocumentData documentData, Canvas canvas, float f) {
        float fFloatValue;
        int length = 0;
        while (length < str.length()) {
            String strK = K(str, length);
            length += strK.length();
            N(strK, documentData, canvas);
            float fMeasureText = this.A.measureText(strK, 0, 1);
            float f3 = documentData.f2033e / 10.0f;
            com.airbnb.lottie.r.c.a<Float, Float> aVar = this.O;
            if (aVar != null) {
                fFloatValue = aVar.h().floatValue();
            } else {
                com.airbnb.lottie.r.c.a<Float, Float> aVar2 = this.N;
                if (aVar2 != null) {
                    fFloatValue = aVar2.h().floatValue();
                }
                canvas.translate(fMeasureText + (f3 * f), 0.0f);
            }
            f3 += fFloatValue;
            canvas.translate(fMeasureText + (f3 * f), 0.0f);
        }
    }

    private void P(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void Q(String str, DocumentData documentData, Matrix matrix, com.airbnb.lottie.model.b bVar, Canvas canvas, float f, float f3) {
        float fFloatValue;
        for (int i = 0; i < str.length(); i++) {
            com.airbnb.lottie.model.c cVarE = this.G.c().e(com.airbnb.lottie.model.c.c(str.charAt(i), bVar.a(), bVar.c()));
            if (cVarE != null) {
                M(cVarE, matrix, f3, documentData, canvas);
                float fB = ((float) cVarE.b()) * f3 * h.e() * f;
                float f4 = documentData.f2033e / 10.0f;
                com.airbnb.lottie.r.c.a<Float, Float> aVar = this.O;
                if (aVar != null) {
                    fFloatValue = aVar.h().floatValue();
                } else {
                    com.airbnb.lottie.r.c.a<Float, Float> aVar2 = this.N;
                    if (aVar2 != null) {
                        fFloatValue = aVar2.h().floatValue();
                    }
                    canvas.translate(fB + (f4 * f), 0.0f);
                }
                f4 += fFloatValue;
                canvas.translate(fB + (f4 * f), 0.0f);
            }
        }
    }

    private void R(DocumentData documentData, Matrix matrix, com.airbnb.lottie.model.b bVar, Canvas canvas) {
        float fFloatValue;
        com.airbnb.lottie.r.c.a<Float, Float> aVar = this.Q;
        if (aVar != null) {
            fFloatValue = aVar.h().floatValue();
        } else {
            com.airbnb.lottie.r.c.a<Float, Float> aVar2 = this.P;
            fFloatValue = aVar2 != null ? aVar2.h().floatValue() : documentData.c;
        }
        float f = fFloatValue / 100.0f;
        float fG = h.g(matrix);
        String str = documentData.a;
        float fE = documentData.f * h.e();
        List<String> listV = V(str);
        int size = listV.size();
        for (int i = 0; i < size; i++) {
            String str2 = listV.get(i);
            float fU = U(str2, bVar, f, fG);
            canvas.save();
            J(documentData.d, canvas, fU);
            canvas.translate(0.0f, (i * fE) - (((size - 1) * fE) / 2.0f));
            Q(str2, documentData, matrix, bVar, canvas, fG, f);
            canvas.restore();
        }
    }

    private void S(DocumentData documentData, com.airbnb.lottie.model.b bVar, Matrix matrix, Canvas canvas) {
        float fFloatValue;
        float fG = h.g(matrix);
        Typeface typefaceE = this.F.E(bVar.a(), bVar.c());
        if (typefaceE == null) {
            return;
        }
        String str = documentData.a;
        q qVarD = this.F.D();
        if (qVarD != null) {
            qVarD.a(str);
            throw null;
        }
        this.A.setTypeface(typefaceE);
        com.airbnb.lottie.r.c.a<Float, Float> aVar = this.Q;
        if (aVar != null) {
            fFloatValue = aVar.h().floatValue();
        } else {
            com.airbnb.lottie.r.c.a<Float, Float> aVar2 = this.P;
            fFloatValue = aVar2 != null ? aVar2.h().floatValue() : documentData.c;
        }
        this.A.setTextSize(fFloatValue * h.e());
        this.B.setTypeface(this.A.getTypeface());
        this.B.setTextSize(this.A.getTextSize());
        float fE = documentData.f * h.e();
        List<String> listV = V(str);
        int size = listV.size();
        for (int i = 0; i < size; i++) {
            String str2 = listV.get(i);
            J(documentData.d, canvas, this.B.measureText(str2));
            canvas.translate(0.0f, (i * fE) - (((size - 1) * fE) / 2.0f));
            O(str2, documentData, canvas, fG);
            canvas.setMatrix(matrix);
        }
    }

    private List<com.airbnb.lottie.r.b.d> T(com.airbnb.lottie.model.c cVar) {
        if (this.C.containsKey(cVar)) {
            return this.C.get(cVar);
        }
        List<j> listA = cVar.a();
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new com.airbnb.lottie.r.b.d(this.F, this, listA.get(i)));
        }
        this.C.put(cVar, arrayList);
        return arrayList;
    }

    private float U(String str, com.airbnb.lottie.model.b bVar, float f, float f3) {
        float fB = 0.0f;
        for (int i = 0; i < str.length(); i++) {
            com.airbnb.lottie.model.c cVarE = this.G.c().e(com.airbnb.lottie.model.c.c(str.charAt(i), bVar.a(), bVar.c()));
            if (cVarE != null) {
                fB = (float) (((double) fB) + (cVarE.b() * ((double) f) * ((double) h.e()) * ((double) f3)));
            }
        }
        return fB;
    }

    private List<String> V(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "\r").split("\r"));
    }

    private boolean W(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 19;
    }

    @Override // com.airbnb.lottie.model.layer.a, com.airbnb.lottie.r.b.e
    public void d(RectF rectF, Matrix matrix, boolean z) {
        super.d(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.G.b().width(), this.G.b().height());
    }

    @Override // com.airbnb.lottie.model.layer.a, com.airbnb.lottie.model.e
    public <T> void g(T t2, com.airbnb.lottie.v.c<T> cVar) {
        super.g(t2, cVar);
        if (t2 == l.a) {
            com.airbnb.lottie.r.c.a<Integer, Integer> aVar = this.I;
            if (aVar != null) {
                C(aVar);
            }
            if (cVar == null) {
                this.I = null;
                return;
            }
            p pVar = new p(cVar);
            this.I = pVar;
            pVar.a(this);
            i(this.I);
            return;
        }
        if (t2 == l.f2027b) {
            com.airbnb.lottie.r.c.a<Integer, Integer> aVar2 = this.K;
            if (aVar2 != null) {
                C(aVar2);
            }
            if (cVar == null) {
                this.K = null;
                return;
            }
            p pVar2 = new p(cVar);
            this.K = pVar2;
            pVar2.a(this);
            i(this.K);
            return;
        }
        if (t2 == l.o) {
            com.airbnb.lottie.r.c.a<Float, Float> aVar3 = this.M;
            if (aVar3 != null) {
                C(aVar3);
            }
            if (cVar == null) {
                this.M = null;
                return;
            }
            p pVar3 = new p(cVar);
            this.M = pVar3;
            pVar3.a(this);
            i(this.M);
            return;
        }
        if (t2 == l.p) {
            com.airbnb.lottie.r.c.a<Float, Float> aVar4 = this.O;
            if (aVar4 != null) {
                C(aVar4);
            }
            if (cVar == null) {
                this.O = null;
                return;
            }
            p pVar4 = new p(cVar);
            this.O = pVar4;
            pVar4.a(this);
            i(this.O);
            return;
        }
        if (t2 == l.B) {
            com.airbnb.lottie.r.c.a<Float, Float> aVar5 = this.Q;
            if (aVar5 != null) {
                C(aVar5);
            }
            if (cVar == null) {
                this.Q = null;
                return;
            }
            p pVar5 = new p(cVar);
            this.Q = pVar5;
            pVar5.a(this);
            i(this.Q);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    void t(Canvas canvas, Matrix matrix, int i) {
        canvas.save();
        if (!this.F.m0()) {
            canvas.setMatrix(matrix);
        }
        DocumentData documentDataH = this.E.h();
        com.airbnb.lottie.model.b bVar = this.G.g().get(documentDataH.f2032b);
        if (bVar == null) {
            canvas.restore();
            return;
        }
        com.airbnb.lottie.r.c.a<Integer, Integer> aVar = this.I;
        if (aVar != null) {
            this.A.setColor(aVar.h().intValue());
        } else {
            com.airbnb.lottie.r.c.a<Integer, Integer> aVar2 = this.H;
            if (aVar2 != null) {
                this.A.setColor(aVar2.h().intValue());
            } else {
                this.A.setColor(documentDataH.h);
            }
        }
        com.airbnb.lottie.r.c.a<Integer, Integer> aVar3 = this.K;
        if (aVar3 != null) {
            this.B.setColor(aVar3.h().intValue());
        } else {
            com.airbnb.lottie.r.c.a<Integer, Integer> aVar4 = this.J;
            if (aVar4 != null) {
                this.B.setColor(aVar4.h().intValue());
            } else {
                this.B.setColor(documentDataH.i);
            }
        }
        int iIntValue = ((this.v.h() == null ? 100 : this.v.h().h().intValue()) * 255) / 100;
        this.A.setAlpha(iIntValue);
        this.B.setAlpha(iIntValue);
        com.airbnb.lottie.r.c.a<Float, Float> aVar5 = this.M;
        if (aVar5 != null) {
            this.B.setStrokeWidth(aVar5.h().floatValue());
        } else {
            com.airbnb.lottie.r.c.a<Float, Float> aVar6 = this.L;
            if (aVar6 != null) {
                this.B.setStrokeWidth(aVar6.h().floatValue());
            } else {
                this.B.setStrokeWidth(documentDataH.j * h.e() * h.g(matrix));
            }
        }
        if (this.F.m0()) {
            R(documentDataH, matrix, bVar, canvas);
        } else {
            S(documentDataH, bVar, matrix, canvas);
        }
        canvas.restore();
    }
}
