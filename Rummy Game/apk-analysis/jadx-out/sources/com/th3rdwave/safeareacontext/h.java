package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.m;
import com.facebook.react.uimanager.o;
import com.facebook.react.uimanager.z0;
import java.util.EnumSet;

/* JADX INFO: compiled from: SafeAreaViewShadowNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class h extends com.facebook.react.uimanager.i {
    private g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f5332b;
    private float[] c;
    private boolean d = false;

    public h() {
        int[] iArr = z0.f3207b;
        this.f5332b = new float[iArr.length];
        this.c = new float[iArr.length];
        for (int i = 0; i < z0.f3207b.length; i++) {
            this.f5332b[i] = Float.NaN;
            this.c[i] = Float.NaN;
        }
    }

    private void a(SafeAreaViewMode safeAreaViewMode) {
        if (safeAreaViewMode == SafeAreaViewMode.PADDING) {
            super.setPadding(1, this.f5332b[1]);
            super.setPadding(2, this.f5332b[1]);
            super.setPadding(3, this.f5332b[3]);
            super.setPadding(0, this.f5332b[0]);
            return;
        }
        super.setMargin(1, this.c[1]);
        super.setMargin(2, this.c[1]);
        super.setMargin(3, this.c[3]);
        super.setMargin(0, this.c[0]);
    }

    private void b() {
        float f;
        float f3;
        float f4;
        g gVar = this.a;
        if (gVar == null) {
            return;
        }
        float[] fArr = gVar.c() == SafeAreaViewMode.PADDING ? this.f5332b : this.c;
        float f5 = fArr[8];
        if (Float.isNaN(f5)) {
            f5 = 0.0f;
            f = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
        } else {
            f = f5;
            f3 = f;
            f4 = f3;
        }
        float f6 = fArr[7];
        if (!Float.isNaN(f6)) {
            f5 = f6;
            f3 = f5;
        }
        float f7 = fArr[6];
        if (!Float.isNaN(f7)) {
            f = f7;
            f4 = f;
        }
        float f8 = fArr[1];
        if (!Float.isNaN(f8)) {
            f5 = f8;
        }
        float f9 = fArr[2];
        if (!Float.isNaN(f9)) {
            f = f9;
        }
        float f10 = fArr[3];
        if (!Float.isNaN(f10)) {
            f3 = f10;
        }
        float f11 = fArr[0];
        if (!Float.isNaN(f11)) {
            f4 = f11;
        }
        float fC = o.c(f5);
        float fC2 = o.c(f);
        float fC3 = o.c(f3);
        float fC4 = o.c(f4);
        EnumSet<SafeAreaViewEdges> enumSetA = this.a.a();
        a aVarB = this.a.b();
        float f12 = enumSetA.contains(SafeAreaViewEdges.TOP) ? aVarB.a : 0.0f;
        float f13 = enumSetA.contains(SafeAreaViewEdges.RIGHT) ? aVarB.f5326b : 0.0f;
        float f14 = enumSetA.contains(SafeAreaViewEdges.BOTTOM) ? aVarB.c : 0.0f;
        float f15 = enumSetA.contains(SafeAreaViewEdges.LEFT) ? aVarB.d : 0.0f;
        if (this.a.c() == SafeAreaViewMode.PADDING) {
            super.setPadding(1, f12 + fC);
            super.setPadding(2, f13 + fC2);
            super.setPadding(3, f14 + fC3);
            super.setPadding(0, f15 + fC4);
            return;
        }
        super.setMargin(1, f12 + fC);
        super.setMargin(2, f13 + fC2);
        super.setMargin(3, f14 + fC3);
        super.setMargin(0, f15 + fC4);
    }

    @Override // com.facebook.react.uimanager.x, com.facebook.react.uimanager.w
    public void onBeforeLayout(m mVar) {
        if (this.d) {
            this.d = false;
            b();
        }
    }

    @Override // com.facebook.react.uimanager.x, com.facebook.react.uimanager.w
    public void setLocalData(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            g gVar2 = this.a;
            if (gVar2 != null && gVar2.c() != gVar.c()) {
                a(this.a.c());
            }
            this.a = gVar;
            this.d = false;
            b();
        }
    }

    @Override // com.facebook.react.uimanager.i
    @com.facebook.react.uimanager.b1.b(names = {"margin", "marginVertical", "marginHorizontal", "marginStart", "marginEnd", "marginTop", "marginBottom", "marginLeft", "marginRight"})
    public void setMargins(int i, Dynamic dynamic) {
        this.c[z0.f3207b[i]] = dynamic.getType() == ReadableType.Number ? (float) dynamic.asDouble() : Float.NaN;
        super.setMargins(i, dynamic);
        this.d = true;
    }

    @Override // com.facebook.react.uimanager.i
    @com.facebook.react.uimanager.b1.b(names = {"padding", "paddingVertical", "paddingHorizontal", "paddingStart", "paddingEnd", "paddingTop", "paddingBottom", "paddingLeft", "paddingRight"})
    public void setPaddings(int i, Dynamic dynamic) {
        this.f5332b[z0.f3207b[i]] = dynamic.getType() == ReadableType.Number ? (float) dynamic.asDouble() : Float.NaN;
        super.setPaddings(i, dynamic);
        this.d = true;
    }
}
