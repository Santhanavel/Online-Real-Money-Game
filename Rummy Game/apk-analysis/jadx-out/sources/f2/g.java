package f2;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: BufferedSink.kt */
/* JADX INFO: loaded from: classes4.dex */
public interface g extends a0, WritableByteChannel {
    g D0(long j) throws IOException;

    OutputStream E0();

    g K(int i) throws IOException;

    g R() throws IOException;

    g X(String str) throws IOException;

    g d0(byte[] bArr, int i, int i2) throws IOException;

    g f0(String str, int i, int i2) throws IOException;

    @Override // f2.a0, java.io.Flushable
    void flush() throws IOException;

    long g0(c0 c0Var) throws IOException;

    g h0(long j) throws IOException;

    f i();

    g q() throws IOException;

    g q0(byte[] bArr) throws IOException;

    g r(int i) throws IOException;

    g s0(i iVar) throws IOException;

    g u(int i) throws IOException;
}
