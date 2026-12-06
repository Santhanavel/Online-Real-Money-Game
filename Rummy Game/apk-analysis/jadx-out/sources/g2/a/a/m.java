package g2.a.a;

/* JADX INFO: loaded from: classes4.dex */
public final class m {
    final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f5651b;
    final String c;
    final String d;

    public m(int i, String str, String str2, String str3) {
        this.a = i;
        this.f5651b = str;
        this.c = str2;
        this.d = str3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.a == mVar.a && this.f5651b.equals(mVar.f5651b) && this.c.equals(mVar.c) && this.d.equals(mVar.d);
    }

    public int hashCode() {
        return this.a + (this.f5651b.hashCode() * this.c.hashCode() * this.d.hashCode());
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f5651b);
        stringBuffer.append('.');
        stringBuffer.append(this.c);
        stringBuffer.append(this.d);
        stringBuffer.append(" (");
        stringBuffer.append(this.a);
        stringBuffer.append(')');
        return stringBuffer.toString();
    }
}
