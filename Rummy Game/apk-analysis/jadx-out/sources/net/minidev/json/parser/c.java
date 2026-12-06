package net.minidev.json.parser;

import java.io.IOException;

/* JADX INFO: compiled from: JSONParserMemory.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class c extends b {
    protected int w;

    public c(int i) {
        super(i);
    }

    @Override // net.minidev.json.parser.b
    protected void j(boolean[] zArr) throws IOException {
        int i = this.f;
        s(zArr);
        v(i, this.f);
    }

    @Override // net.minidev.json.parser.b
    protected Object l(boolean[] zArr) throws ParseException, IOException {
        int i = this.f;
        f();
        r();
        char c = this.a;
        if (c != '.' && c != 'E' && c != 'e') {
            t();
            char c2 = this.a;
            if (c2 < 0 || c2 >= '~' || zArr[c2] || c2 == 26) {
                v(i, this.f);
                return e(this.f6554e);
            }
            s(zArr);
            v(i, this.f);
            if (this.i) {
                return this.f6554e;
            }
            throw new ParseException(this.f, 1, this.f6554e);
        }
        if (this.a == '.') {
            f();
            r();
        }
        char c3 = this.a;
        if (c3 != 'E' && c3 != 'e') {
            t();
            char c4 = this.a;
            if (c4 < 0 || c4 >= '~' || zArr[c4] || c4 == 26) {
                v(i, this.f);
                return c();
            }
            s(zArr);
            v(i, this.f);
            if (this.i) {
                return this.f6554e;
            }
            throw new ParseException(this.f, 1, this.f6554e);
        }
        this.c.a('E');
        f();
        char c5 = this.a;
        if (c5 != '+' && c5 != '-' && (c5 < '0' || c5 > '9')) {
            s(zArr);
            v(i, this.f);
            if (!this.i) {
                throw new ParseException(this.f, 1, this.f6554e);
            }
            if (!this.g) {
                b();
            }
            return this.f6554e;
        }
        this.c.a(this.a);
        f();
        r();
        t();
        char c6 = this.a;
        if (c6 < 0 || c6 >= '~' || zArr[c6] || c6 == 26) {
            v(i, this.f);
            return c();
        }
        s(zArr);
        v(i, this.f);
        if (this.i) {
            return this.f6554e;
        }
        throw new ParseException(this.f, 1, this.f6554e);
    }

    @Override // net.minidev.json.parser.b
    protected void o() throws ParseException, IOException {
        if (!this.j && this.a == '\'') {
            if (!this.i) {
                throw new ParseException(this.f, 0, Character.valueOf(this.a));
            }
            j(b.r);
            return;
        }
        int iW = w(this.a, this.f + 1);
        if (iW == -1) {
            throw new ParseException(this.w, 3, null);
        }
        u(this.f + 1, iW);
        if (this.f6554e.indexOf(92) != -1) {
            this.c.b();
            p();
        } else {
            a();
            this.f = iW;
            f();
        }
    }

    protected abstract void u(int i, int i2);

    protected abstract void v(int i, int i2);

    protected abstract int w(char c, int i);
}
