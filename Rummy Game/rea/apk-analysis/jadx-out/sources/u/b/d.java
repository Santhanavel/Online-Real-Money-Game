package u.b;

/* JADX INFO: compiled from: LongSparseArray.java */
/* JADX INFO: loaded from: classes.dex */
public class d<E> implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f7016e = new Object();
    private boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f7017b;
    private Object[] c;
    private int d;

    public d() {
        this(10);
    }

    private void e() {
        int i = this.d;
        long[] jArr = this.f7017b;
        Object[] objArr = this.c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f7016e) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.a = false;
        this.d = i2;
    }

    public void a(long j, E e2) {
        int i = this.d;
        if (i != 0 && j <= this.f7017b[i - 1]) {
            j(j, e2);
            return;
        }
        if (this.a && this.d >= this.f7017b.length) {
            e();
        }
        int i2 = this.d;
        if (i2 >= this.f7017b.length) {
            int iF = c.f(i2 + 1);
            long[] jArr = new long[iF];
            Object[] objArr = new Object[iF];
            long[] jArr2 = this.f7017b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f7017b = jArr;
            this.c = objArr;
        }
        this.f7017b[i2] = j;
        this.c[i2] = e2;
        this.d = i2 + 1;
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
    public d<E> clone() {
        try {
            d<E> dVar = (d) super.clone();
            dVar.f7017b = (long[]) this.f7017b.clone();
            dVar.c = (Object[]) this.c.clone();
            return dVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public boolean d(long j) {
        return h(j) >= 0;
    }

    public E f(long j) {
        return g(j, null);
    }

    public E g(long j, E e2) {
        int iB = c.b(this.f7017b, this.d, j);
        if (iB >= 0) {
            Object[] objArr = this.c;
            if (objArr[iB] != f7016e) {
                return (E) objArr[iB];
            }
        }
        return e2;
    }

    public int h(long j) {
        if (this.a) {
            e();
        }
        return c.b(this.f7017b, this.d, j);
    }

    public long i(int i) {
        if (this.a) {
            e();
        }
        return this.f7017b[i];
    }

    public void j(long j, E e2) {
        int iB = c.b(this.f7017b, this.d, j);
        if (iB >= 0) {
            this.c[iB] = e2;
            return;
        }
        int i = ~iB;
        if (i < this.d) {
            Object[] objArr = this.c;
            if (objArr[i] == f7016e) {
                this.f7017b[i] = j;
                objArr[i] = e2;
                return;
            }
        }
        if (this.a && this.d >= this.f7017b.length) {
            e();
            i = ~c.b(this.f7017b, this.d, j);
        }
        int i2 = this.d;
        if (i2 >= this.f7017b.length) {
            int iF = c.f(i2 + 1);
            long[] jArr = new long[iF];
            Object[] objArr2 = new Object[iF];
            long[] jArr2 = this.f7017b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f7017b = jArr;
            this.c = objArr2;
        }
        int i3 = this.d;
        if (i3 - i != 0) {
            long[] jArr3 = this.f7017b;
            int i4 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i4, i3 - i);
            Object[] objArr4 = this.c;
            System.arraycopy(objArr4, i, objArr4, i4, this.d - i);
        }
        this.f7017b[i] = j;
        this.c[i] = e2;
        this.d++;
    }

    public void k(long j) {
        int iB = c.b(this.f7017b, this.d, j);
        if (iB >= 0) {
            Object[] objArr = this.c;
            Object obj = objArr[iB];
            Object obj2 = f7016e;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.a = true;
            }
        }
    }

    public void l(int i) {
        Object[] objArr = this.c;
        Object obj = objArr[i];
        Object obj2 = f7016e;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.a = true;
        }
    }

    public int m() {
        if (this.a) {
            e();
        }
        return this.d;
    }

    public E n(int i) {
        if (this.a) {
            e();
        }
        return (E) this.c[i];
    }

    public String toString() {
        if (m() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        for (int i = 0; i < this.d; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(i(i));
            sb.append('=');
            E eN = n(i);
            if (eN != this) {
                sb.append(eN);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public d(int i) {
        this.a = false;
        if (i == 0) {
            this.f7017b = c.f7015b;
            this.c = c.c;
        } else {
            int iF = c.f(i);
            this.f7017b = new long[iF];
            this.c = new Object[iF];
        }
    }
}
