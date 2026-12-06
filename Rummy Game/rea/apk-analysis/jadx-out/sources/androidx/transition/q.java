package androidx.transition;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: compiled from: PathProperty.java */
/* JADX INFO: loaded from: classes.dex */
class q<T> extends Property<T, Float> {
    private final Property<T, PointF> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PathMeasure f1677b;
    private final float c;
    private final float[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PointF f1678e;
    private float f;

    q(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.d = new float[2];
        this.f1678e = new PointF();
        this.a = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f1677b = pathMeasure;
        this.c = pathMeasure.getLength();
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float get(T t2) {
        return Float.valueOf(this.f);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(T t2, Float f) {
        this.f = f.floatValue();
        this.f1677b.getPosTan(this.c * f.floatValue(), this.d, null);
        PointF pointF = this.f1678e;
        float[] fArr = this.d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.a.set(t2, pointF);
    }
}
