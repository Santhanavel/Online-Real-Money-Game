package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TransitionSet.java */
/* JADX INFO: loaded from: classes.dex */
public class a0 extends w {
    int a0;
    private ArrayList<w> Y = new ArrayList<>();
    private boolean Z = true;
    boolean b0 = false;
    private int c0 = 0;

    /* JADX INFO: compiled from: TransitionSet.java */
    class a extends x {
        final /* synthetic */ w a;

        a(w wVar) {
            this.a = wVar;
        }

        @Override // androidx.transition.w.f
        public void c(w wVar) {
            this.a.Z();
            wVar.V(this);
        }
    }

    /* JADX INFO: compiled from: TransitionSet.java */
    static class b extends x {
        a0 a;

        b(a0 a0Var) {
            this.a = a0Var;
        }

        @Override // androidx.transition.x, androidx.transition.w.f
        public void a(w wVar) {
            a0 a0Var = this.a;
            if (a0Var.b0) {
                return;
            }
            a0Var.h0();
            this.a.b0 = true;
        }

        @Override // androidx.transition.w.f
        public void c(w wVar) {
            a0 a0Var = this.a;
            int i = a0Var.a0 - 1;
            a0Var.a0 = i;
            if (i == 0) {
                a0Var.b0 = false;
                a0Var.o();
            }
            wVar.V(this);
        }
    }

    private void p0(w wVar) {
        this.Y.add(wVar);
        wVar.r = this;
    }

    private void z0() {
        b bVar = new b(this);
        Iterator<w> it = this.Y.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.a0 = this.Y.size();
    }

    @Override // androidx.transition.w
    public void S(View view) {
        super.S(view);
        int size = this.Y.size();
        for (int i = 0; i < size; i++) {
            this.Y.get(i).S(view);
        }
    }

    @Override // androidx.transition.w
    public void X(View view) {
        super.X(view);
        int size = this.Y.size();
        for (int i = 0; i < size; i++) {
            this.Y.get(i).X(view);
        }
    }

    @Override // androidx.transition.w
    protected void Z() {
        if (this.Y.isEmpty()) {
            h0();
            o();
            return;
        }
        z0();
        if (this.Z) {
            Iterator<w> it = this.Y.iterator();
            while (it.hasNext()) {
                it.next().Z();
            }
            return;
        }
        for (int i = 1; i < this.Y.size(); i++) {
            this.Y.get(i - 1).a(new a(this.Y.get(i)));
        }
        w wVar = this.Y.get(0);
        if (wVar != null) {
            wVar.Z();
        }
    }

    @Override // androidx.transition.w
    public /* bridge */ /* synthetic */ w b0(long j) {
        u0(j);
        return this;
    }

    @Override // androidx.transition.w
    public void c0(w.e eVar) {
        super.c0(eVar);
        this.c0 |= 8;
        int size = this.Y.size();
        for (int i = 0; i < size; i++) {
            this.Y.get(i).c0(eVar);
        }
    }

    @Override // androidx.transition.w
    protected void cancel() {
        super.cancel();
        int size = this.Y.size();
        for (int i = 0; i < size; i++) {
            this.Y.get(i).cancel();
        }
    }

    @Override // androidx.transition.w
    public void e0(p pVar) {
        super.e0(pVar);
        this.c0 |= 4;
        if (this.Y != null) {
            for (int i = 0; i < this.Y.size(); i++) {
                this.Y.get(i).e0(pVar);
            }
        }
    }

    @Override // androidx.transition.w
    public void f(c0 c0Var) {
        if (K(c0Var.f1642b)) {
            for (w wVar : this.Y) {
                if (wVar.K(c0Var.f1642b)) {
                    wVar.f(c0Var);
                    c0Var.c.add(wVar);
                }
            }
        }
    }

    @Override // androidx.transition.w
    public void f0(z zVar) {
        super.f0(zVar);
        this.c0 |= 2;
        int size = this.Y.size();
        for (int i = 0; i < size; i++) {
            this.Y.get(i).f0(zVar);
        }
    }

    @Override // androidx.transition.w
    void h(c0 c0Var) {
        super.h(c0Var);
        int size = this.Y.size();
        for (int i = 0; i < size; i++) {
            this.Y.get(i).h(c0Var);
        }
    }

    @Override // androidx.transition.w
    public void i(c0 c0Var) {
        if (K(c0Var.f1642b)) {
            for (w wVar : this.Y) {
                if (wVar.K(c0Var.f1642b)) {
                    wVar.i(c0Var);
                    c0Var.c.add(wVar);
                }
            }
        }
    }

    @Override // androidx.transition.w
    String k0(String str) {
        String strK0 = super.k0(str);
        for (int i = 0; i < this.Y.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strK0);
            sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sb.append(this.Y.get(i).k0(str + "  "));
            strK0 = sb.toString();
        }
        return strK0;
    }

    @Override // androidx.transition.w
    /* JADX INFO: renamed from: l */
    public w clone() {
        a0 a0Var = (a0) super.clone();
        a0Var.Y = new ArrayList<>();
        int size = this.Y.size();
        for (int i = 0; i < size; i++) {
            a0Var.p0(this.Y.get(i).clone());
        }
        return a0Var;
    }

    @Override // androidx.transition.w
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public a0 a(w.f fVar) {
        super.a(fVar);
        return this;
    }

    @Override // androidx.transition.w
    protected void n(ViewGroup viewGroup, d0 d0Var, d0 d0Var2, ArrayList<c0> arrayList, ArrayList<c0> arrayList2) {
        long jZ = z();
        int size = this.Y.size();
        for (int i = 0; i < size; i++) {
            w wVar = this.Y.get(i);
            if (jZ > 0 && (this.Z || i == 0)) {
                long jZ2 = wVar.z();
                if (jZ2 > 0) {
                    wVar.g0(jZ2 + jZ);
                } else {
                    wVar.g0(jZ);
                }
            }
            wVar.n(viewGroup, d0Var, d0Var2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.w
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public a0 b(View view) {
        for (int i = 0; i < this.Y.size(); i++) {
            this.Y.get(i).b(view);
        }
        super.b(view);
        return this;
    }

    public a0 o0(w wVar) {
        p0(wVar);
        long j = this.c;
        if (j >= 0) {
            wVar.b0(j);
        }
        if ((this.c0 & 1) != 0) {
            wVar.d0(s());
        }
        if ((this.c0 & 2) != 0) {
            wVar.f0(x());
        }
        if ((this.c0 & 4) != 0) {
            wVar.e0(v());
        }
        if ((this.c0 & 8) != 0) {
            wVar.c0(r());
        }
        return this;
    }

    public w q0(int i) {
        if (i < 0 || i >= this.Y.size()) {
            return null;
        }
        return this.Y.get(i);
    }

    public int r0() {
        return this.Y.size();
    }

    @Override // androidx.transition.w
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public a0 V(w.f fVar) {
        super.V(fVar);
        return this;
    }

    @Override // androidx.transition.w
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public a0 W(View view) {
        for (int i = 0; i < this.Y.size(); i++) {
            this.Y.get(i).W(view);
        }
        super.W(view);
        return this;
    }

    public a0 u0(long j) {
        ArrayList<w> arrayList;
        super.b0(j);
        if (this.c >= 0 && (arrayList = this.Y) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.Y.get(i).b0(j);
            }
        }
        return this;
    }

    @Override // androidx.transition.w
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public a0 d0(TimeInterpolator timeInterpolator) {
        this.c0 |= 1;
        ArrayList<w> arrayList = this.Y;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.Y.get(i).d0(timeInterpolator);
            }
        }
        super.d0(timeInterpolator);
        return this;
    }

    public a0 w0(int i) {
        if (i == 0) {
            this.Z = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
            }
            this.Z = false;
        }
        return this;
    }

    @Override // androidx.transition.w
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public a0 g0(long j) {
        super.g0(j);
        return this;
    }
}
