package g2.a.a;

/* JADX INFO: loaded from: classes4.dex */
public class u {
    byte[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f5666b;

    u(byte[] bArr, int i) {
        this.a = bArr;
        this.f5666b = i;
    }

    public int a() {
        return this.a[this.f5666b];
    }

    public int b(int i) {
        return this.a[this.f5666b + (i * 2) + 1];
    }

    public int c(int i) {
        return this.a[this.f5666b + (i * 2) + 2];
    }

    public String toString() {
        char c;
        int iA = a();
        StringBuffer stringBuffer = new StringBuffer(iA * 2);
        for (int i = 0; i < iA; i++) {
            int iB = b(i);
            if (iB == 0) {
                c = '[';
            } else if (iB == 1) {
                c = '.';
            } else if (iB == 2) {
                c = '*';
            } else if (iB != 3) {
                c = '_';
            } else {
                stringBuffer.append(c(i));
                c = ';';
            }
            stringBuffer.append(c);
        }
        return stringBuffer.toString();
    }
}
