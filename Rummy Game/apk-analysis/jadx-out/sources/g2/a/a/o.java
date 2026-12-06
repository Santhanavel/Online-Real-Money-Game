package g2.a.a;

/* JADX INFO: loaded from: classes4.dex */
final class o {
    int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f5654b;
    int c;
    long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f5655e;
    String f;
    String g;
    int h;
    o i;

    o() {
    }

    o(int i) {
        this.a = i;
    }

    o(int i, o oVar) {
        this.a = i;
        this.f5654b = oVar.f5654b;
        this.c = oVar.c;
        this.d = oVar.d;
        this.f5655e = oVar.f5655e;
        this.f = oVar.f;
        this.g = oVar.g;
        this.h = oVar.h;
    }

    void a(double d) {
        this.f5654b = 6;
        this.d = Double.doubleToRawLongBits(d);
        this.h = Integer.MAX_VALUE & (this.f5654b + ((int) d));
    }

    void b(float f) {
        this.f5654b = 4;
        this.c = Float.floatToRawIntBits(f);
        this.h = Integer.MAX_VALUE & (this.f5654b + ((int) f));
    }

    void c(int i) {
        this.f5654b = 3;
        this.c = i;
        this.h = Integer.MAX_VALUE & (3 + i);
    }

    void d(int i, int i2) {
        this.f5654b = 33;
        this.c = i;
        this.h = i2;
    }

    void e(int i, String str, String str2, String str3) {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        this.f5654b = i;
        this.f5655e = str;
        this.f = str2;
        this.g = str3;
        if (i == 1) {
            iHashCode = str.hashCode();
        } else {
            if (i != 12) {
                if (i != 16 && i != 30) {
                    if (i == 7) {
                        this.c = 0;
                    } else if (i != 8) {
                        iHashCode2 = str.hashCode() * str2.hashCode();
                        iHashCode3 = str3.hashCode();
                    }
                }
                iHashCode = str.hashCode();
            } else {
                iHashCode2 = str.hashCode();
                iHashCode3 = str2.hashCode();
            }
            iHashCode = iHashCode2 * iHashCode3;
        }
        this.h = (i + iHashCode) & Integer.MAX_VALUE;
    }

    void f(long j) {
        this.f5654b = 5;
        this.d = j;
        this.h = Integer.MAX_VALUE & (5 + ((int) j));
    }

    void g(String str, String str2, int i) {
        this.f5654b = 18;
        this.d = i;
        this.f5655e = str;
        this.f = str2;
        this.h = Integer.MAX_VALUE & ((i * str.hashCode() * this.f.hashCode()) + 18);
    }

    boolean h(o oVar) {
        int i = this.f5654b;
        if (i != 1) {
            if (i == 12) {
                return oVar.f5655e.equals(this.f5655e) && oVar.f.equals(this.f);
            }
            if (i != 16) {
                if (i == 18) {
                    return oVar.d == this.d && oVar.f5655e.equals(this.f5655e) && oVar.f.equals(this.f);
                }
                switch (i) {
                    case 3:
                    case 4:
                        return oVar.c == this.c;
                    case 5:
                    case 6:
                        break;
                    default:
                        switch (i) {
                            case 30:
                                break;
                            case 31:
                                return oVar.c == this.c && oVar.f5655e.equals(this.f5655e);
                            case 32:
                                break;
                            default:
                                return oVar.f5655e.equals(this.f5655e) && oVar.f.equals(this.f) && oVar.g.equals(this.g);
                        }
                    case 7:
                    case 8:
                        return oVar.f5655e.equals(this.f5655e);
                }
                return oVar.d == this.d;
            }
        }
        return oVar.f5655e.equals(this.f5655e);
    }
}
