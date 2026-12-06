package f2;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: BufferedSource.kt */
/* JADX INFO: loaded from: classes4.dex */
public interface h extends c0, ReadableByteChannel {
    byte[] A() throws IOException;

    long C(i iVar) throws IOException;

    void C0(long j) throws IOException;

    long G0() throws IOException;

    InputStream H0();

    boolean I() throws IOException;

    int I0(t tVar) throws IOException;

    void P(f fVar, long j) throws IOException;

    long Q(i iVar) throws IOException;

    long S() throws IOException;

    String U(long j) throws IOException;

    String c0(Charset charset) throws IOException;

    void e(long j) throws IOException;

    f i();

    boolean k0(long j) throws IOException;

    String n0() throws IOException;

    i o(long j) throws IOException;

    byte[] o0(long j) throws IOException;

    byte readByte() throws IOException;

    void readFully(byte[] bArr) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    long v0(a0 a0Var) throws IOException;
}
