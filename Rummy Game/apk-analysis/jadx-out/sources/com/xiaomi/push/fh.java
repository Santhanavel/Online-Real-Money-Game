package com.xiaomi.push;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public class fh extends fj {
    protected InputStream a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected OutputStream f622a;

    protected fh() {
        this.a = null;
        this.f622a = null;
    }

    public fh(OutputStream outputStream) {
        this.a = null;
        this.f622a = null;
        this.f622a = outputStream;
    }

    @Override // com.xiaomi.push.fj
    public int a(byte[] bArr, int i, int i2) throws fk {
        InputStream inputStream = this.a;
        if (inputStream == null) {
            throw new fk(1, "Cannot read from null inputStream");
        }
        try {
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 >= 0) {
                return i3;
            }
            throw new fk(4);
        } catch (IOException e2) {
            throw new fk(0, e2);
        }
    }

    @Override // com.xiaomi.push.fj
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo423a(byte[] bArr, int i, int i2) throws fk {
        OutputStream outputStream = this.f622a;
        if (outputStream == null) {
            throw new fk(1, "Cannot write to null outputStream");
        }
        try {
            outputStream.write(bArr, i, i2);
        } catch (IOException e2) {
            throw new fk(0, e2);
        }
    }
}
