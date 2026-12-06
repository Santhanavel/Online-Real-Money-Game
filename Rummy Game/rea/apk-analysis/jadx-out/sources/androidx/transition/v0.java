package androidx.transition;

import android.view.View;

/* JADX INFO: compiled from: VisibilityPropagation.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class v0 extends z {
    private static final String[] a = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    private static int d(c0 c0Var, int i) {
        int[] iArr;
        if (c0Var == null || (iArr = (int[]) c0Var.a.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i];
    }

    @Override // androidx.transition.z
    public void a(c0 c0Var) {
        View view = c0Var.f1642b;
        Integer numValueOf = (Integer) c0Var.a.get("android:visibility:visibility");
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        }
        c0Var.a.put("android:visibilityPropagation:visibility", numValueOf);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        iArr[0] = iArr[0] + Math.round(view.getTranslationX());
        iArr[0] = iArr[0] + (view.getWidth() / 2);
        iArr[1] = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iArr[1] + (view.getHeight() / 2);
        c0Var.a.put("android:visibilityPropagation:center", iArr);
    }

    @Override // androidx.transition.z
    public String[] b() {
        return a;
    }

    public int e(c0 c0Var) {
        Integer num;
        if (c0Var == null || (num = (Integer) c0Var.a.get("android:visibilityPropagation:visibility")) == null) {
            return 8;
        }
        return num.intValue();
    }

    public int f(c0 c0Var) {
        return d(c0Var, 0);
    }

    public int g(c0 c0Var) {
        return d(c0Var, 1);
    }
}
