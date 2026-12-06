package kotlin.u.d;

/* JADX INFO: compiled from: PropertyReference.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class t extends c implements kotlin.reflect.h {
    public t() {
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            return h().equals(tVar.h()) && getName().equals(tVar.getName()) && j().equals(tVar.j()) && l.a(g(), tVar.g());
        }
        if (obj instanceof kotlin.reflect.h) {
            return obj.equals(b());
        }
        return false;
    }

    public int hashCode() {
        return (((h().hashCode() * 31) + getName().hashCode()) * 31) + j().hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.u.d.c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public kotlin.reflect.h i() {
        return (kotlin.reflect.h) super.i();
    }

    public String toString() {
        kotlin.reflect.a aVarB = b();
        if (aVarB != this) {
            return aVarB.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    public t(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
    }
}
