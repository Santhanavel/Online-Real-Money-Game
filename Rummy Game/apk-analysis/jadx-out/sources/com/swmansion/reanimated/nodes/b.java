package com.swmansion.reanimated.nodes;

import android.graphics.PointF;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: BezierNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends m {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f5279b;

    public b(int i, ReadableMap readableMap, com.swmansion.reanimated.b bVar) {
        super(i, readableMap, bVar);
        this.a = com.swmansion.reanimated.a.a(readableMap, "input", "Reanimated: Argument passed to bezier node is either of wrong type or is missing.");
        this.f5279b = new a((float) readableMap.getDouble("mX1"), (float) readableMap.getDouble("mY1"), (float) readableMap.getDouble("mX2"), (float) readableMap.getDouble("mY2"));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.swmansion.reanimated.nodes.m
    public Double evaluate() {
        return Double.valueOf(this.f5279b.c(((Double) this.mNodesManager.p(this.a)).floatValue()));
    }

    /* JADX INFO: compiled from: BezierNode.java */
    private static class a {
        protected PointF a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected PointF f5280b;
        protected PointF c;
        protected PointF d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected PointF f5281e;

        public a(PointF pointF, PointF pointF2) {
            this.c = new PointF();
            this.d = new PointF();
            this.f5281e = new PointF();
            this.a = pointF;
            this.f5280b = pointF2;
        }

        private float a(float f) {
            PointF pointF = this.f5281e;
            PointF pointF2 = this.a;
            float f3 = pointF2.x * 3.0f;
            pointF.x = f3;
            PointF pointF3 = this.d;
            float f4 = ((this.f5280b.x - pointF2.x) * 3.0f) - f3;
            pointF3.x = f4;
            PointF pointF4 = this.c;
            float f5 = (1.0f - pointF.x) - f4;
            pointF4.x = f5;
            return f * (pointF.x + ((pointF3.x + (f5 * f)) * f));
        }

        private float d(float f) {
            return this.f5281e.x + (f * ((this.d.x * 2.0f) + (this.c.x * 3.0f * f)));
        }

        protected float b(float f) {
            PointF pointF = this.f5281e;
            PointF pointF2 = this.a;
            float f3 = pointF2.y * 3.0f;
            pointF.y = f3;
            PointF pointF3 = this.d;
            float f4 = ((this.f5280b.y - pointF2.y) * 3.0f) - f3;
            pointF3.y = f4;
            PointF pointF4 = this.c;
            float f5 = (1.0f - pointF.y) - f4;
            pointF4.y = f5;
            return f * (pointF.y + ((pointF3.y + (f5 * f)) * f));
        }

        public float c(float f) {
            return b(e(f));
        }

        protected float e(float f) {
            float fD = f;
            for (int i = 1; i < 14; i++) {
                float fA = a(fD) - f;
                if (Math.abs(fA) < 0.001d) {
                    break;
                }
                fD -= fA / d(fD);
            }
            return fD;
        }

        public a(float f, float f3, float f4, float f5) {
            this(new PointF(f, f3), new PointF(f4, f5));
        }
    }
}
