package u.b;

/* JADX INFO: compiled from: SparseArrayCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class h<E> implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f7026e = new Object();
    private boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f7027b;
    private Object[] c;
    private int d;

    public h() {
        this(10);
    }

    private void d() {
        int i = this.d;
        int[] iArr = this.f7027b;
        Object[] objArr = this.c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f7026e) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.a = false;
        this.d = i2;
    }

    public void a(int i, E e2) {
        int i2 = this.d;
        if (i2 != 0 && i <= this.f7027b[i2 - 1]) {
            i(i, e2);
            return;
        }
        if (this.a && this.d >= this.f7027b.length) {
            d();
        }
        int i3 = this.d;
        if (i3 >= this.f7027b.length) {
            int iE = c.e(i3 + 1);
            int[] iArr = new int[iE];
            Object[] objArr = new Object[iE];
            int[] iArr2 = this.f7027b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f7027b = iArr;
            this.c = objArr;
        }
        this.f7027b[i3] = i;
        this.c[i3] = e2;
        this.d = i3 + 1;
    }

    public void b() {
        int i = this.d;
        Object[] objArr = this.c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.d = 0;
        this.a = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public h<E> clone() {
        try {
            h<E> hVar = (h) super.clone();
            hVar.f7027b = (int[]) this.f7027b.clone();
            hVar.c = (Object[]) this.c.clone();
            return hVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public E e(int i) {
        return f(i, null);
    }

    public E f(int i, E e2) {
        int iA = c.a(this.f7027b, this.d, i);
        if (iA >= 0) {
            Object[] objArr = this.c;
            if (objArr[iA] != f7026e) {
                return (E) objArr[iA];
            }
        }
        return e2;
    }

    public int g(E e2) {
        if (this.a) {
            d();
        }
        for (int i = 0; i < this.d; i++) {
            if (this.c[i] == e2) {
                return i;
            }
        }
        return -1;
    }

    public int h(int i) {
        if (this.a) {
            d();
        }
        return this.f7027b[i];
    }

    public void i(int i, E e2) {
        int iA = c.a(this.f7027b, this.d, i);
        if (iA >= 0) {
            this.c[iA] = e2;
            return;
        }
        int i2 = ~iA;
        if (i2 < this.d) {
            Object[] objArr = this.c;
            if (objArr[i2] == f7026e) {
                this.f7027b[i2] = i;
                objArr[i2] = e2;
                return;
            }
        }
        if (this.a && this.d >= this.f7027b.length) {
            d();
            i2 = ~c.a(this.f7027b, this.d, i);
        }
        int i3 = this.d;
        if (i3 >= this.f7027b.length) {
            int iE = c.e(i3 + 1);
            int[] iArr = new int[iE];
            Object[] objArr2 = new Object[iE];
            int[] iArr2 = this.f7027b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f7027b = iArr;
            this.c = objArr2;
        }
        int i4 = this.d;
        if (i4 - i2 != 0) {
            int[] iArr3 = this.f7027b;
            int i5 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i5, i4 - i2);
            Object[] objArr4 = this.c;
            System.arraycopy(objArr4, i2, objArr4, i5, this.d - i2);
        }
        this.f7027b[i2] = i;
        this.c[i2] = e2;
        this.d++;
    }

    public int j() {
        if (this.a) {
            d();
        }
        return this.d;
    }

    public E k(int i) {
        if (this.a) {
            d();
        }
        return (E) this.c[i];
    }

    public String toString() {
        if (j() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        for (int i = 0; i < this.d; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(h(i));
            sb.append('=');
            E eK = k(i);
            if (eK != this) {
                sb.append(eK);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public h(int i) {
        this.a = false;
        if (i == 0) {
            this.f7027b = c.a;
            this.c = c.c;
        } else {
            int iE = c.e(i);
            this.f7027b = new int[iE];
            this.c = new Object[iE];
        }
    }
}
