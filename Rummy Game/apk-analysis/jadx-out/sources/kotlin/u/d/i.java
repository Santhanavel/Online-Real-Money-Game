package kotlin.u.d;

/* JADX INFO: compiled from: FunctionReference.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends c implements h, kotlin.reflect.d {
    private final int h;
    private final int i;

    public i(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.h = i;
        this.i = i2 >> 1;
    }

    @Override // kotlin.u.d.c
    protected kotlin.reflect.a d() {
        y.a(this);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            return l.a(h(), iVar.h()) && getName().equals(iVar.getName()) && j().equals(iVar.j()) && this.i == iVar.i && this.h == iVar.h && l.a(g(), iVar.g());
        }
        if (obj instanceof kotlin.reflect.d) {
            return obj.equals(b());
        }
        return false;
    }

    @Override // kotlin.u.d.h
    public int getArity() {
        return this.h;
    }

    public int hashCode() {
        return (((h() == null ? 0 : h().hashCode() * 31) + getName().hashCode()) * 31) + j().hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.u.d.c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public kotlin.reflect.d i() {
        return (kotlin.reflect.d) super.i();
    }

    public String toString() {
        kotlin.reflect.a aVarB = b();
        if (aVarB != this) {
            return aVarB.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
