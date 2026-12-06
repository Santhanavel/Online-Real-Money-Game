package u.d.a;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import com.google.logging.type.LogSeverity;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: ExifInterface.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final byte[] A;
    private static final byte[] B;
    private static final byte[] C;
    private static final byte[] D;
    private static final byte[] E;
    private static final byte[] F;
    private static final byte[] G;
    private static final byte[] H;
    private static final byte[] I;
    private static final byte[] J;
    private static final byte[] K;
    private static final byte[] L;
    private static final byte[] M;
    private static final byte[] N;
    private static final byte[] O;
    private static SimpleDateFormat P;
    static final String[] Q;
    static final int[] R;
    static final byte[] S;
    private static final e[] T;
    private static final e[] U;
    private static final e[] V;
    private static final e[] W;
    private static final e[] X;
    private static final e Y;
    private static final e[] Z;
    private static final e[] a0;
    private static final e[] b0;
    private static final e[] c0;
    static final e[][] d0;
    private static final e[] e0;
    private static final e f0;
    private static final e g0;
    private static final HashMap<Integer, e>[] h0;
    private static final HashMap<String, e>[] i0;
    private static final HashSet<String> j0;
    private static final HashMap<Integer, Integer> k0;
    static final Charset l0;
    static final byte[] m0;
    private static final byte[] n0;
    private static final Pattern o0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final boolean f7030t = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f7031u;
    public static final int[] v;
    static final byte[] w;
    private static final byte[] x;
    private static final byte[] y;
    private static final byte[] z;
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileDescriptor f7032b;
    private AssetManager.AssetInputStream c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7033e;
    private final HashMap<String, d>[] f;
    private Set<Integer> g;
    private ByteOrder h;
    private boolean i;
    private boolean j;
    private int k;
    private int l;
    private byte[] m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private boolean s;

    /* JADX INFO: renamed from: u.d.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExifInterface.java */
    class C0433a extends MediaDataSource {
        long a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f7034b;

        C0433a(a aVar, b bVar) {
            this.f7034b = bVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
            if (i2 == 0) {
                return 0;
            }
            if (j < 0) {
                return -1;
            }
            try {
                if (this.a != j) {
                    if (this.a >= 0 && j >= this.a + ((long) this.f7034b.available())) {
                        return -1;
                    }
                    this.f7034b.f(j);
                    this.a = j;
                }
                if (i2 > this.f7034b.available()) {
                    i2 = this.f7034b.available();
                }
                int i3 = this.f7034b.read(bArr, i, i2);
                if (i3 >= 0) {
                    this.a += (long) i3;
                    return i3;
                }
            } catch (IOException unused) {
            }
            this.a = -1L;
            return -1;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ByteOrder f7035e = ByteOrder.LITTLE_ENDIAN;
        private static final ByteOrder f = ByteOrder.BIG_ENDIAN;
        private DataInputStream a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteOrder f7036b;
        final int c;
        int d;

        public b(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        public int a() {
            return this.c;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.a.available();
        }

        public int b() {
            return this.d;
        }

        public long c() throws IOException {
            return ((long) readInt()) & 4294967295L;
        }

        public void f(long j) throws IOException {
            int i = this.d;
            if (i > j) {
                this.d = 0;
                this.a.reset();
                this.a.mark(this.c);
            } else {
                j -= (long) i;
            }
            int i2 = (int) j;
            if (skipBytes(i2) != i2) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        public void g(ByteOrder byteOrder) {
            this.f7036b = byteOrder;
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i) {
            this.a.mark(i);
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.d++;
            return this.a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.d++;
            return this.a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            int i = this.d + 1;
            this.d = i;
            if (i > this.c) {
                throw new EOFException();
            }
            int i2 = this.a.read();
            if (i2 >= 0) {
                return (byte) i2;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.d += 2;
            return this.a.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.d + i2;
            this.d = i3;
            if (i3 > this.c) {
                throw new EOFException();
            }
            if (this.a.read(bArr, i, i2) != i2) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            int i = this.d + 4;
            this.d = i;
            if (i > this.c) {
                throw new EOFException();
            }
            int i2 = this.a.read();
            int i3 = this.a.read();
            int i4 = this.a.read();
            int i5 = this.a.read();
            if ((i2 | i3 | i4 | i5) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f7036b;
            if (byteOrder == f7035e) {
                return (i5 << 24) + (i4 << 16) + (i3 << 8) + i2;
            }
            if (byteOrder == f) {
                return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
            }
            throw new IOException("Invalid byte order: " + this.f7036b);
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            int i = this.d + 8;
            this.d = i;
            if (i > this.c) {
                throw new EOFException();
            }
            int i2 = this.a.read();
            int i3 = this.a.read();
            int i4 = this.a.read();
            int i5 = this.a.read();
            int i6 = this.a.read();
            int i7 = this.a.read();
            int i8 = this.a.read();
            int i9 = this.a.read();
            if ((i2 | i3 | i4 | i5 | i6 | i7 | i8 | i9) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f7036b;
            if (byteOrder == f7035e) {
                return (((long) i9) << 56) + (((long) i8) << 48) + (((long) i7) << 40) + (((long) i6) << 32) + (((long) i5) << 24) + (((long) i4) << 16) + (((long) i3) << 8) + ((long) i2);
            }
            if (byteOrder == f) {
                return (((long) i2) << 56) + (((long) i3) << 48) + (((long) i4) << 40) + (((long) i5) << 32) + (((long) i6) << 24) + (((long) i7) << 16) + (((long) i8) << 8) + ((long) i9);
            }
            throw new IOException("Invalid byte order: " + this.f7036b);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            int i = this.d + 2;
            this.d = i;
            if (i > this.c) {
                throw new EOFException();
            }
            int i2 = this.a.read();
            int i3 = this.a.read();
            if ((i2 | i3) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f7036b;
            if (byteOrder == f7035e) {
                return (short) ((i3 << 8) + i2);
            }
            if (byteOrder == f) {
                return (short) ((i2 << 8) + i3);
            }
            throw new IOException("Invalid byte order: " + this.f7036b);
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.d += 2;
            return this.a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.d++;
            return this.a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            int i = this.d + 2;
            this.d = i;
            if (i > this.c) {
                throw new EOFException();
            }
            int i2 = this.a.read();
            int i3 = this.a.read();
            if ((i2 | i3) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f7036b;
            if (byteOrder == f7035e) {
                return (i3 << 8) + i2;
            }
            if (byteOrder == f) {
                return (i2 << 8) + i3;
            }
            throw new IOException("Invalid byte order: " + this.f7036b);
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) throws IOException {
            int iMin = Math.min(i, this.c - this.d);
            int iSkipBytes = 0;
            while (iSkipBytes < iMin) {
                iSkipBytes += this.a.skipBytes(iMin - iSkipBytes);
            }
            this.d += iSkipBytes;
            return iSkipBytes;
        }

        b(InputStream inputStream, ByteOrder byteOrder) throws IOException {
            this.f7036b = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.a = dataInputStream;
            int iAvailable = dataInputStream.available();
            this.c = iAvailable;
            this.d = 0;
            this.a.mark(iAvailable);
            this.f7036b = byteOrder;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.a.read(bArr, i, i2);
            this.d += i3;
            return i3;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            int length = this.d + bArr.length;
            this.d = length;
            if (length <= this.c) {
                if (this.a.read(bArr, 0, bArr.length) != bArr.length) {
                    throw new IOException("Couldn't read up to the length of buffer");
                }
                return;
            }
            throw new EOFException();
        }

        public b(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr));
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class c extends FilterOutputStream {
        final OutputStream a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteOrder f7037b;

        public c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.a = outputStream;
            this.f7037b = byteOrder;
        }

        public void a(ByteOrder byteOrder) {
            this.f7037b = byteOrder;
        }

        public void b(int i) throws IOException {
            this.a.write(i);
        }

        public void c(int i) throws IOException {
            ByteOrder byteOrder = this.f7037b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.a.write((i >>> 0) & 255);
                this.a.write((i >>> 8) & 255);
                this.a.write((i >>> 16) & 255);
                this.a.write((i >>> 24) & 255);
                return;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.a.write((i >>> 24) & 255);
                this.a.write((i >>> 16) & 255);
                this.a.write((i >>> 8) & 255);
                this.a.write((i >>> 0) & 255);
            }
        }

        public void f(short s) throws IOException {
            ByteOrder byteOrder = this.f7037b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.a.write((s >>> 0) & 255);
                this.a.write((s >>> 8) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.a.write((s >>> 8) & 255);
                this.a.write((s >>> 0) & 255);
            }
        }

        public void g(long j) throws IOException {
            c((int) j);
        }

        public void l(int i) throws IOException {
            f((short) i);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.a.write(bArr, i, i2);
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class d {
        public final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f7038b;
        public final long c;
        public final byte[] d;

        d(int i, int i2, byte[] bArr) {
            this(i, i2, -1L, bArr);
        }

        public static d a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(a.l0);
            return new d(1, bytes.length, bytes);
        }

        public static d b(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.R[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d : dArr) {
                byteBufferWrap.putDouble(d);
            }
            return new d(12, dArr.length, byteBufferWrap.array());
        }

        public static d c(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.R[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i : iArr) {
                byteBufferWrap.putInt(i);
            }
            return new d(9, iArr.length, byteBufferWrap.array());
        }

        public static d d(g[] gVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.R[10] * gVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (g gVar : gVarArr) {
                byteBufferWrap.putInt((int) gVar.a);
                byteBufferWrap.putInt((int) gVar.f7040b);
            }
            return new d(10, gVarArr.length, byteBufferWrap.array());
        }

        public static d e(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.l0);
            return new d(2, bytes.length, bytes);
        }

        public static d f(long j, ByteOrder byteOrder) {
            return g(new long[]{j}, byteOrder);
        }

        public static d g(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.R[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j : jArr) {
                byteBufferWrap.putInt((int) j);
            }
            return new d(4, jArr.length, byteBufferWrap.array());
        }

        public static d h(g gVar, ByteOrder byteOrder) {
            return i(new g[]{gVar}, byteOrder);
        }

        public static d i(g[] gVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.R[5] * gVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (g gVar : gVarArr) {
                byteBufferWrap.putInt((int) gVar.a);
                byteBufferWrap.putInt((int) gVar.f7040b);
            }
            return new d(5, gVarArr.length, byteBufferWrap.array());
        }

        public static d j(int i, ByteOrder byteOrder) {
            return k(new int[]{i}, byteOrder);
        }

        public static d k(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.R[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i : iArr) {
                byteBufferWrap.putShort((short) i);
            }
            return new d(3, iArr.length, byteBufferWrap.array());
        }

        public double l(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objO instanceof String) {
                return Double.parseDouble((String) objO);
            }
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objO instanceof int[]) {
                int[] iArr = (int[]) objO;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objO instanceof double[]) {
                double[] dArr = (double[]) objO;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objO instanceof g[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            g[] gVarArr = (g[]) objO;
            if (gVarArr.length == 1) {
                return gVarArr[0].a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        public int m(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objO instanceof String) {
                return Integer.parseInt((String) objO);
            }
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objO instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objO;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String n(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                return null;
            }
            if (objO instanceof String) {
                return (String) objO;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                return sb.toString();
            }
            if (objO instanceof int[]) {
                int[] iArr = (int[]) objO;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                return sb.toString();
            }
            if (objO instanceof double[]) {
                double[] dArr = (double[]) objO;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                return sb.toString();
            }
            if (!(objO instanceof g[])) {
                return null;
            }
            g[] gVarArr = (g[]) objO;
            while (i < gVarArr.length) {
                sb.append(gVarArr[i].a);
                sb.append('/');
                sb.append(gVarArr[i].f7040b);
                i++;
                if (i != gVarArr.length) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Code duplicated, block: B:165:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:97:0x011b A[Catch: IOException -> 0x0191, all -> 0x01a7, TryCatch #2 {all -> 0x01a7, blocks: (B:4:0x000c, B:5:0x0013, B:7:0x0018, B:8:0x001c, B:10:0x0020, B:17:0x0032, B:18:0x0036, B:20:0x003a, B:27:0x004d, B:28:0x0051, B:30:0x0055, B:37:0x0072, B:38:0x0076, B:40:0x007a, B:47:0x008c, B:48:0x0090, B:50:0x0094, B:57:0x00a6, B:58:0x00aa, B:60:0x00ae, B:67:0x00c9, B:68:0x00cd, B:70:0x00d1, B:77:0x00e3, B:78:0x00e7, B:80:0x00eb, B:87:0x00fd, B:90:0x0105, B:92:0x010a, B:95:0x0116, B:97:0x011b, B:98:0x011e, B:99:0x0123, B:101:0x0127, B:106:0x0132, B:108:0x013c, B:107:0x0137, B:109:0x013f, B:115:0x014c, B:117:0x0151, B:119:0x0157, B:121:0x015d, B:127:0x0176, B:144:0x0197), top: B:161:0x0005 }] */
        /* JADX WARN: Not initialized variable reg: 3, insn: 0x01a8: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:152:0x01a8 */
        Object o(ByteOrder byteOrder) throws Throwable {
            b bVar;
            InputStream inputStream;
            byte b2;
            InputStream inputStream2 = null;
            try {
                try {
                    bVar = new b(this.d);
                    try {
                        bVar.g(byteOrder);
                        boolean z = true;
                        int length = 0;
                        switch (this.a) {
                            case 1:
                            case 6:
                                if (this.d.length != 1 || this.d[0] < 0 || this.d[0] > 1) {
                                    String str = new String(this.d, a.l0);
                                    try {
                                        bVar.close();
                                        break;
                                    } catch (IOException e2) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (this.d[0] + 48)});
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e3) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (this.f7038b >= a.S.length) {
                                    for (int i = 0; i < a.S.length; i++) {
                                        if (this.d[i] != a.S[i]) {
                                            z = false;
                                            if (z) {
                                                length = a.S.length;
                                            }
                                        }
                                    }
                                    if (z) {
                                        length = a.S.length;
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                while (length < this.f7038b && (b2 = this.d[length]) != 0) {
                                    if (b2 >= 32) {
                                        sb.append((char) b2);
                                    } else {
                                        sb.append('?');
                                    }
                                    length++;
                                }
                                String string = sb.toString();
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e4) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                }
                                return string;
                            case 3:
                                int[] iArr = new int[this.f7038b];
                                while (length < this.f7038b) {
                                    iArr[length] = bVar.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e5) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                                }
                                return iArr;
                            case 4:
                                long[] jArr = new long[this.f7038b];
                                while (length < this.f7038b) {
                                    jArr[length] = bVar.c();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e6) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                                }
                                return jArr;
                            case 5:
                                g[] gVarArr = new g[this.f7038b];
                                while (length < this.f7038b) {
                                    gVarArr[length] = new g(bVar.c(), bVar.c());
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e7) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                                }
                                return gVarArr;
                            case 8:
                                int[] iArr2 = new int[this.f7038b];
                                while (length < this.f7038b) {
                                    iArr2[length] = bVar.readShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e8) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                                }
                                return iArr2;
                            case 9:
                                int[] iArr3 = new int[this.f7038b];
                                while (length < this.f7038b) {
                                    iArr3[length] = bVar.readInt();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e9) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
                                }
                                return iArr3;
                            case 10:
                                g[] gVarArr2 = new g[this.f7038b];
                                while (length < this.f7038b) {
                                    gVarArr2[length] = new g(bVar.readInt(), bVar.readInt());
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e10) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                }
                                return gVarArr2;
                            case 11:
                                double[] dArr = new double[this.f7038b];
                                while (length < this.f7038b) {
                                    dArr[length] = bVar.readFloat();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                }
                                return dArr;
                            case 12:
                                double[] dArr2 = new double[this.f7038b];
                                while (length < this.f7038b) {
                                    dArr2[length] = bVar.readDouble();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                }
                                return dArr2;
                            default:
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e13) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                }
                                return null;
                        }
                    } catch (IOException e14) {
                        e = e14;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (IOException e15) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e16) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                        }
                    }
                    throw th;
                }
            } catch (IOException e17) {
                e = e17;
                bVar = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th;
            }
        }

        public int p() {
            return a.R[this.a] * this.f7038b;
        }

        public String toString() {
            return "(" + a.Q[this.a] + ", data length:" + this.d.length + ")";
        }

        d(int i, int i2, long j, byte[] bArr) {
            this.a = i;
            this.f7038b = i2;
            this.c = j;
            this.d = bArr;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class f {
        static void a(FileDescriptor fileDescriptor) {
            try {
                Os.close(fileDescriptor);
            } catch (ErrnoException unused) {
                Log.e("ExifInterface", "Error closing fd.");
            }
        }

        static FileDescriptor b(FileDescriptor fileDescriptor) throws IOException {
            try {
                return Os.dup(fileDescriptor);
            } catch (ErrnoException e2) {
                throw new IOException("Failed to duplicate file descriptor", e2);
            }
        }

        static void c(FileDescriptor fileDescriptor, int i, int i2) throws IOException {
            try {
                Os.lseek(fileDescriptor, i, i2);
            } catch (ErrnoException e2) {
                throw new IOException("Failed to seek file descriptor", e2);
            }
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class g {
        public final long a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f7040b;

        g(double d) {
            this((long) (d * 10000.0d), 10000L);
        }

        public double a() {
            return this.a / this.f7040b;
        }

        public String toString() {
            return this.a + "/" + this.f7040b;
        }

        g(long j, long j2) {
            if (j2 == 0) {
                this.a = 0L;
                this.f7040b = 1L;
            } else {
                this.a = j;
                this.f7040b = j2;
            }
        }
    }

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        f7031u = new int[]{8, 8, 8};
        v = new int[]{8};
        w = new byte[]{-1, -40, -1};
        x = new byte[]{102, 116, 121, 112};
        y = new byte[]{109, 105, 102, 49};
        z = new byte[]{104, 101, 105, 99};
        A = new byte[]{79, 76, 89, 77, 80, 0};
        B = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        C = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        D = new byte[]{101, 88, 73, 102};
        E = new byte[]{73, 72, 68, 82};
        F = new byte[]{73, 69, 78, 68};
        G = new byte[]{82, 73, 70, 70};
        H = new byte[]{87, 69, 66, 80};
        I = new byte[]{69, 88, 73, 70};
        J = new byte[]{-99, 1, 42};
        K = "VP8X".getBytes(Charset.defaultCharset());
        L = "VP8L".getBytes(Charset.defaultCharset());
        M = "VP8 ".getBytes(Charset.defaultCharset());
        N = "ANIM".getBytes(Charset.defaultCharset());
        O = "ANMF".getBytes(Charset.defaultCharset());
        Q = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        R = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        S = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        T = new e[]{new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ImageWidth", 256, 3, 4), new e("ImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("Orientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("SensorTopBorder", 4, 4), new e("SensorLeftBorder", 5, 4), new e("SensorBottomBorder", 6, 4), new e("SensorRightBorder", 7, 4), new e("ISO", 23, 3), new e("JpgFromRaw", 46, 7), new e("Xmp", LogSeverity.ALERT_VALUE, 1)};
        U = new e[]{new e("ExposureTime", 33434, 5), new e("FNumber", 33437, 5), new e("ExposureProgram", 34850, 3), new e("SpectralSensitivity", 34852, 2), new e("PhotographicSensitivity", 34855, 3), new e("OECF", 34856, 7), new e("SensitivityType", 34864, 3), new e("StandardOutputSensitivity", 34865, 4), new e("RecommendedExposureIndex", 34866, 4), new e("ISOSpeed", 34867, 4), new e("ISOSpeedLatitudeyyy", 34868, 4), new e("ISOSpeedLatitudezzz", 34869, 4), new e("ExifVersion", 36864, 2), new e("DateTimeOriginal", 36867, 2), new e("DateTimeDigitized", 36868, 2), new e("OffsetTime", 36880, 2), new e("OffsetTimeOriginal", 36881, 2), new e("OffsetTimeDigitized", 36882, 2), new e("ComponentsConfiguration", 37121, 7), new e("CompressedBitsPerPixel", 37122, 5), new e("ShutterSpeedValue", 37377, 10), new e("ApertureValue", 37378, 5), new e("BrightnessValue", 37379, 10), new e("ExposureBiasValue", 37380, 10), new e("MaxApertureValue", 37381, 5), new e("SubjectDistance", 37382, 5), new e("MeteringMode", 37383, 3), new e("LightSource", 37384, 3), new e("Flash", 37385, 3), new e("FocalLength", 37386, 5), new e("SubjectArea", 37396, 3), new e("MakerNote", 37500, 7), new e("UserComment", 37510, 7), new e("SubSecTime", 37520, 2), new e("SubSecTimeOriginal", 37521, 2), new e("SubSecTimeDigitized", 37522, 2), new e("FlashpixVersion", 40960, 7), new e("ColorSpace", 40961, 3), new e("PixelXDimension", 40962, 3, 4), new e("PixelYDimension", 40963, 3, 4), new e("RelatedSoundFile", 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e("FlashEnergy", 41483, 5), new e("SpatialFrequencyResponse", 41484, 7), new e("FocalPlaneXResolution", 41486, 5), new e("FocalPlaneYResolution", 41487, 5), new e("FocalPlaneResolutionUnit", 41488, 3), new e("SubjectLocation", 41492, 3), new e("ExposureIndex", 41493, 5), new e("SensingMethod", 41495, 3), new e("FileSource", 41728, 7), new e("SceneType", 41729, 7), new e("CFAPattern", 41730, 7), new e("CustomRendered", 41985, 3), new e("ExposureMode", 41986, 3), new e("WhiteBalance", 41987, 3), new e("DigitalZoomRatio", 41988, 5), new e("FocalLengthIn35mmFilm", 41989, 3), new e("SceneCaptureType", 41990, 3), new e("GainControl", 41991, 3), new e("Contrast", 41992, 3), new e("Saturation", 41993, 3), new e("Sharpness", 41994, 3), new e("DeviceSettingDescription", 41995, 7), new e("SubjectDistanceRange", 41996, 3), new e("ImageUniqueID", 42016, 2), new e("CameraOwnerName", 42032, 2), new e("BodySerialNumber", 42033, 2), new e("LensSpecification", 42034, 5), new e("LensMake", 42035, 2), new e("LensModel", 42036, 2), new e("Gamma", 42240, 5), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        V = new e[]{new e("GPSVersionID", 0, 1), new e("GPSLatitudeRef", 1, 2), new e("GPSLatitude", 2, 5), new e("GPSLongitudeRef", 3, 2), new e("GPSLongitude", 4, 5), new e("GPSAltitudeRef", 5, 1), new e("GPSAltitude", 6, 5), new e("GPSTimeStamp", 7, 5), new e("GPSSatellites", 8, 2), new e("GPSStatus", 9, 2), new e("GPSMeasureMode", 10, 2), new e("GPSDOP", 11, 5), new e("GPSSpeedRef", 12, 2), new e("GPSSpeed", 13, 5), new e("GPSTrackRef", 14, 2), new e("GPSTrack", 15, 5), new e("GPSImgDirectionRef", 16, 2), new e("GPSImgDirection", 17, 5), new e("GPSMapDatum", 18, 2), new e("GPSDestLatitudeRef", 19, 2), new e("GPSDestLatitude", 20, 5), new e("GPSDestLongitudeRef", 21, 2), new e("GPSDestLongitude", 22, 5), new e("GPSDestBearingRef", 23, 2), new e("GPSDestBearing", 24, 5), new e("GPSDestDistanceRef", 25, 2), new e("GPSDestDistance", 26, 5), new e("GPSProcessingMethod", 27, 7), new e("GPSAreaInformation", 28, 7), new e("GPSDateStamp", 29, 2), new e("GPSDifferential", 30, 3), new e("GPSHPositioningError", 31, 5)};
        W = new e[]{new e("InteroperabilityIndex", 1, 2)};
        X = new e[]{new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ThumbnailImageWidth", 256, 3, 4), new e("ThumbnailImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("ThumbnailOrientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        Y = new e("StripOffsets", 273, 3);
        Z = new e[]{new e("ThumbnailImage", 256, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)};
        a0 = new e[]{new e("PreviewImageStart", 257, 4), new e("PreviewImageLength", 258, 4)};
        b0 = new e[]{new e("AspectFrame", 4371, 3)};
        e[] eVarArr = {new e("ColorSpace", 55, 3)};
        c0 = eVarArr;
        e[] eVarArr2 = T;
        d0 = new e[][]{eVarArr2, U, V, W, X, eVarArr2, Z, a0, b0, eVarArr};
        e0 = new e[]{new e("SubIFDPointer", 330, 4), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        f0 = new e("JPEGInterchangeFormat", 513, 4);
        g0 = new e("JPEGInterchangeFormatLength", 514, 4);
        e[][] eVarArr3 = d0;
        h0 = new HashMap[eVarArr3.length];
        i0 = new HashMap[eVarArr3.length];
        j0 = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        k0 = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        l0 = charsetForName;
        m0 = "Exif\u0000\u0000".getBytes(charsetForName);
        n0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(l0);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        P = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        for (int i = 0; i < d0.length; i++) {
            h0[i] = new HashMap<>();
            i0[i] = new HashMap<>();
            for (e eVar : d0[i]) {
                h0[i].put(Integer.valueOf(eVar.a), eVar);
                i0[i].put(eVar.f7039b, eVar);
            }
        }
        k0.put(Integer.valueOf(e0[0].a), 5);
        k0.put(Integer.valueOf(e0[1].a), 1);
        k0.put(Integer.valueOf(e0[2].a), 2);
        k0.put(Integer.valueOf(e0[3].a), 3);
        k0.put(Integer.valueOf(e0[4].a), 7);
        k0.put(Integer.valueOf(e0[5].a), 8);
        Pattern.compile(".*[1-9].*");
        o0 = Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
    }

    public a(File file) throws Throwable {
        this.f = new HashMap[d0.length];
        this.g = new HashSet(d0.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (file == null) {
            throw new NullPointerException("file cannot be null");
        }
        B(file.getAbsolutePath());
    }

    private void A(b bVar, HashMap map) throws IOException {
        d dVar = (d) map.get("StripOffsets");
        d dVar2 = (d) map.get("StripByteCounts");
        if (dVar == null || dVar2 == null) {
            return;
        }
        long[] jArrE = e(dVar.o(this.h));
        long[] jArrE2 = e(dVar2.o(this.h));
        if (jArrE == null || jArrE.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrE2 == null || jArrE2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrE.length != jArrE2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j = 0;
        for (long j2 : jArrE2) {
            j += j2;
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int i2 = 1;
        this.j = true;
        this.i = true;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < jArrE.length) {
            int i6 = (int) jArrE[i3];
            int i7 = (int) jArrE2[i3];
            if (i3 < jArrE.length - i2 && i6 + i7 != jArrE[i3 + 1]) {
                this.j = false;
            }
            int i8 = i6 - i4;
            if (i8 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            long j3 = i8;
            if (bVar.skip(j3) != j3) {
                Log.d("ExifInterface", "Failed to skip " + i8 + " bytes.");
                return;
            }
            int i9 = i4 + i8;
            byte[] bArr2 = new byte[i7];
            if (bVar.read(bArr2) != i7) {
                Log.d("ExifInterface", "Failed to read " + i7 + " bytes.");
                return;
            }
            i4 = i9 + i7;
            System.arraycopy(bArr2, 0, bArr, i5, i7);
            i5 += i7;
            i3++;
            i2 = 1;
        }
        this.m = bArr;
        if (this.j) {
            this.k = (int) jArrE[0];
            this.l = i;
        }
    }

    private void B(String str) throws Throwable {
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.c = null;
        this.a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (J(fileInputStream2.getFD())) {
                    this.f7032b = fileInputStream2.getFD();
                } else {
                    this.f7032b = null;
                }
                O(fileInputStream2);
                d(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                d(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean C(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(m0.length);
        byte[] bArr = new byte[m0.length];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr2 = m0;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    private boolean D(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            try {
                b bVar2 = new b(bArr);
                try {
                    long length = bVar2.readInt();
                    byte[] bArr2 = new byte[4];
                    bVar2.read(bArr2);
                    if (!Arrays.equals(bArr2, x)) {
                        bVar2.close();
                        return false;
                    }
                    long j = 16;
                    if (length == 1) {
                        length = bVar2.readLong();
                        if (length < 16) {
                            bVar2.close();
                            return false;
                        }
                    } else {
                        j = 8;
                    }
                    if (length > bArr.length) {
                        length = bArr.length;
                    }
                    long j2 = length - j;
                    if (j2 < 8) {
                        bVar2.close();
                        return false;
                    }
                    byte[] bArr3 = new byte[4];
                    boolean z2 = false;
                    boolean z3 = false;
                    for (long j3 = 0; j3 < j2 / 4; j3++) {
                        if (bVar2.read(bArr3) != 4) {
                            bVar2.close();
                            return false;
                        }
                        if (j3 != 1) {
                            if (Arrays.equals(bArr3, y)) {
                                z2 = true;
                            } else if (Arrays.equals(bArr3, z)) {
                                z3 = true;
                            }
                            if (z2 && z3) {
                                bVar2.close();
                                return true;
                            }
                        }
                    }
                    bVar2.close();
                } catch (Exception e2) {
                    e = e2;
                    bVar = bVar2;
                    if (f7030t) {
                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                    }
                    if (bVar != null) {
                        bVar.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    bVar = bVar2;
                    if (bVar != null) {
                        bVar.close();
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean E(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = w;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    private boolean F(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderR = R(bVar2);
                this.h = byteOrderR;
                bVar2.g(byteOrderR);
                short s = bVar2.readShort();
                boolean z2 = s == 20306 || s == 21330;
                bVar2.close();
                return z2;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean G(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = C;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    private boolean H(byte[] bArr) throws IOException {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }

    private boolean I(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderR = R(bVar2);
                this.h = byteOrderR;
                bVar2.g(byteOrderR);
                boolean z2 = bVar2.readShort() == 85;
                bVar2.close();
                return z2;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean J(FileDescriptor fileDescriptor) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                f.c(fileDescriptor, 0, OsConstants.SEEK_CUR);
                return true;
            } catch (Exception unused) {
                if (f7030t) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
            }
        }
        return false;
    }

    private boolean K(HashMap map) throws IOException {
        d dVar;
        int iM;
        d dVar2 = (d) map.get("BitsPerSample");
        if (dVar2 != null) {
            int[] iArr = (int[]) dVar2.o(this.h);
            if (Arrays.equals(f7031u, iArr)) {
                return true;
            }
            if (this.d == 3 && (dVar = (d) map.get("PhotometricInterpretation")) != null && (((iM = dVar.m(this.h)) == 1 && Arrays.equals(iArr, v)) || (iM == 6 && Arrays.equals(iArr, f7031u)))) {
                return true;
            }
        }
        if (!f7030t) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    private boolean L() {
        int i = this.d;
        return i == 4 || i == 13 || i == 14;
    }

    private boolean M(HashMap map) throws IOException {
        d dVar = (d) map.get("ImageLength");
        d dVar2 = (d) map.get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.m(this.h) <= 512 && dVar2.m(this.h) <= 512;
    }

    private boolean N(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = G;
            if (i >= bArr2.length) {
                int i2 = 0;
                while (true) {
                    byte[] bArr3 = H;
                    if (i2 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[G.length + i2 + 4] != bArr3[i2]) {
                        return false;
                    }
                    i2++;
                }
            } else {
                if (bArr[i] != bArr2[i]) {
                    return false;
                }
                i++;
            }
        }
    }

    private void O(InputStream inputStream) {
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i = 0; i < d0.length; i++) {
            try {
                try {
                    this.f[i] = new HashMap<>();
                } catch (IOException e2) {
                    if (f7030t) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e2);
                    }
                    a();
                    if (!f7030t) {
                        return;
                    }
                }
            } catch (Throwable th) {
                a();
                if (f7030t) {
                    Q();
                }
                throw th;
            }
        }
        if (!this.f7033e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.d = o(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        b bVar = new b(inputStream);
        if (this.f7033e) {
            u(bVar);
        } else {
            switch (this.d) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                case 8:
                case 11:
                    s(bVar);
                    break;
                case 4:
                    n(bVar, 0, 0);
                    a();
                    if (f7030t) {
                        Q();
                        return;
                    }
                    return;
                case 7:
                    p(bVar);
                    break;
                case 9:
                    r(bVar);
                    a();
                    if (f7030t) {
                        Q();
                        return;
                    }
                    return;
                case 10:
                    t(bVar);
                    a();
                    if (f7030t) {
                        Q();
                        return;
                    }
                    return;
                case 12:
                    m(bVar);
                    break;
                case 13:
                    q(bVar);
                    a();
                    if (f7030t) {
                        Q();
                        return;
                    }
                    return;
                case 14:
                    x(bVar);
                    a();
                    if (f7030t) {
                        Q();
                        return;
                    }
                    return;
            }
        }
        bVar.f(this.o);
        b0(bVar);
        a();
        if (!f7030t) {
            return;
        }
        Q();
    }

    private void P(b bVar, int i) throws IOException {
        ByteOrder byteOrderR = R(bVar);
        this.h = byteOrderR;
        bVar.g(byteOrderR);
        int unsignedShort = bVar.readUnsignedShort();
        int i2 = this.d;
        if (i2 != 7 && i2 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i3 = bVar.readInt();
        if (i3 < 8 || i3 >= i) {
            throw new IOException("Invalid first Ifd offset: " + i3);
        }
        int i4 = i3 - 8;
        if (i4 <= 0 || bVar.skipBytes(i4) == i4) {
            return;
        }
        throw new IOException("Couldn't jump to first Ifd: " + i4);
    }

    private void Q() {
        for (int i = 0; i < this.f.length; i++) {
            Log.d("ExifInterface", "The size of tag group[" + i + "]: " + this.f[i].size());
            for (Map.Entry<String, d> entry : this.f[i].entrySet()) {
                d value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.n(this.h) + "'");
            }
        }
    }

    private ByteOrder R(b bVar) throws IOException {
        short s = bVar.readShort();
        if (s == 18761) {
            if (f7030t) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s == 19789) {
            if (f7030t) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s));
    }

    private void S(byte[] bArr, int i) throws IOException {
        b bVar = new b(bArr);
        P(bVar, bArr.length);
        T(bVar, i);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x027f  */
    /* JADX WARN: Code duplicated, block: B:106:0x029e  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:116:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:118:0x0301  */
    /* JADX WARN: Code duplicated, block: B:120:0x033a  */
    /* JADX WARN: Code duplicated, block: B:134:0x037d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0380 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x014e  */
    /* JADX WARN: Code duplicated, block: B:56:0x015b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0163  */
    /* JADX WARN: Code duplicated, block: B:60:0x016d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0184  */
    /* JADX WARN: Code duplicated, block: B:64:0x018b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0195  */
    /* JADX WARN: Code duplicated, block: B:67:0x0198  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:80:0x0215  */
    /* JADX WARN: Code duplicated, block: B:83:0x0231  */
    /* JADX WARN: Code duplicated, block: B:86:0x0251  */
    /* JADX WARN: Code duplicated, block: B:88:0x0258  */
    /* JADX WARN: Code duplicated, block: B:90:0x025b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x025d  */
    /* JADX WARN: Code duplicated, block: B:97:0x026b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0270  */
    /* JADX WARN: Code duplicated, block: B:99:0x0275  */
    /* JADX WARN: Instruction removed from duplicated block: B:116:0x02e7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x016d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x01fb, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x0231, please report this as an issue */
    private void T(b bVar, int i) throws IOException {
        String str;
        long j;
        long j2;
        boolean z2;
        long j3;
        short s;
        Integer num;
        long jC;
        int i2;
        int unsignedShort;
        int i3;
        long j4;
        this.g.add(Integer.valueOf(bVar.d));
        if (bVar.d + 2 > bVar.c) {
            return;
        }
        short s2 = bVar.readShort();
        String str2 = "ExifInterface";
        if (f7030t) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s2));
        }
        if (bVar.d + (s2 * 12) > bVar.c || s2 <= 0) {
            return;
        }
        char c2 = 0;
        short s3 = 0;
        while (s3 < s2) {
            int unsignedShort2 = bVar.readUnsignedShort();
            int unsignedShort3 = bVar.readUnsignedShort();
            int i4 = bVar.readInt();
            long jB = ((long) bVar.b()) + 4;
            e eVar = h0[i].get(Integer.valueOf(unsignedShort2));
            if (f7030t) {
                Object[] objArr = new Object[5];
                objArr[c2] = Integer.valueOf(i);
                objArr[1] = Integer.valueOf(unsignedShort2);
                objArr[2] = eVar != null ? eVar.f7039b : null;
                objArr[3] = Integer.valueOf(unsignedShort3);
                objArr[4] = Integer.valueOf(i4);
                Log.d(str2, String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", objArr));
            }
            if (eVar != null) {
                if (unsignedShort3 <= 0 || unsignedShort3 >= R.length) {
                    j = jB;
                    if (f7030t) {
                        Log.d(str2, "Skip the tag entry since data format is invalid: " + unsignedShort3);
                    }
                    z2 = false;
                    j2 = 0;
                } else if (eVar.a(unsignedShort3)) {
                    if (unsignedShort3 == 7) {
                        unsignedShort3 = eVar.c;
                    }
                    j = jB;
                    j2 = ((long) R[unsignedShort3]) * ((long) i4);
                    if (j2 < 0 || j2 > 2147483647L) {
                        if (f7030t) {
                            Log.d(str2, "Skip the tag entry since the number of components is invalid: " + i4);
                        }
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                } else if (f7030t) {
                    Log.d(str2, "Skip the tag entry since data format (" + Q[unsignedShort3] + ") is unexpected for tag: " + eVar.f7039b);
                }
                if (z2) {
                    j3 = j;
                    if (j2 > 4) {
                        i3 = bVar.readInt();
                        s = s2;
                        if (f7030t) {
                            Log.d(str2, "seek to data offset: " + i3);
                        }
                        if (this.d != 7) {
                            if ("MakerNote".equals(eVar.f7039b)) {
                                this.p = i3;
                            } else if (i != 6 && "ThumbnailImage".equals(eVar.f7039b)) {
                                this.q = i3;
                                this.r = i4;
                                d dVarJ = d.j(6, this.h);
                                d dVarF = d.f(this.q, this.h);
                                d dVarF2 = d.f(this.r, this.h);
                                this.f[4].put("Compression", dVarJ);
                                this.f[4].put("JPEGInterchangeFormat", dVarF);
                                this.f[4].put("JPEGInterchangeFormatLength", dVarF2);
                            }
                        }
                        j4 = i3;
                        if (j4 + j2 <= bVar.c) {
                            bVar.f(j4);
                        } else {
                            if (f7030t) {
                                Log.d(str2, "Skip the tag entry since data offset is invalid: " + i3);
                            }
                            bVar.f(j3);
                        }
                    } else {
                        s = s2;
                        s3 = s3;
                        unsignedShort3 = unsignedShort3;
                        i4 = i4;
                    }
                    num = k0.get(Integer.valueOf(unsignedShort2));
                    if (f7030t) {
                        Log.d(str2, "nextIfdType: " + num + " byteCount: " + j2);
                    }
                    if (num != null) {
                        jC = -1;
                        i2 = unsignedShort3;
                        if (i2 != 3) {
                            if (i2 != 4) {
                                jC = bVar.c();
                            } else if (i2 == 8) {
                                unsignedShort = bVar.readShort();
                            } else if (i2 != 9 || i2 == 13) {
                                unsignedShort = bVar.readInt();
                            }
                            if (f7030t) {
                                Log.d(str2, String.format("Offset: %d, tagName: %s", Long.valueOf(jC), eVar.f7039b));
                            }
                            if (jC > 0 || jC >= bVar.c) {
                                if (f7030t) {
                                    Log.d(str2, "Skip jump into the IFD since its offset is invalid: " + jC);
                                }
                            } else if (!this.g.contains(Integer.valueOf((int) jC))) {
                                bVar.f(jC);
                                T(bVar, num.intValue());
                            } else if (f7030t) {
                                Log.d(str2, "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jC + ")");
                            }
                            bVar.f(j3);
                            str2 = str2;
                        } else {
                            unsignedShort = bVar.readUnsignedShort();
                        }
                        jC = unsignedShort;
                        if (f7030t) {
                            Log.d(str2, String.format("Offset: %d, tagName: %s", Long.valueOf(jC), eVar.f7039b));
                        }
                        if (jC > 0) {
                            if (f7030t) {
                                Log.d(str2, "Skip jump into the IFD since its offset is invalid: " + jC);
                            }
                        } else if (f7030t) {
                            Log.d(str2, "Skip jump into the IFD since its offset is invalid: " + jC);
                        }
                        bVar.f(j3);
                        str2 = str2;
                    } else {
                        int iB = bVar.b() + this.o;
                        byte[] bArr = new byte[(int) j2];
                        bVar.readFully(bArr);
                        str2 = str2;
                        d dVar = new d(unsignedShort3, i4, iB, bArr);
                        this.f[i].put(eVar.f7039b, dVar);
                        if ("DNGVersion".equals(eVar.f7039b)) {
                            this.d = 3;
                        }
                        if (((!"Make".equals(eVar.f7039b) || "Model".equals(eVar.f7039b)) && dVar.n(this.h).contains("PENTAX")) || ("Compression".equals(eVar.f7039b) && dVar.m(this.h) == 65535)) {
                            this.d = 8;
                        }
                        if (bVar.b() != j3) {
                            bVar.f(j3);
                        }
                    }
                    s3 = (short) (s3 + 1);
                    str2 = str2;
                    s2 = s;
                    c2 = 0;
                } else {
                    bVar.f(j);
                    s = s2;
                    s3 = s3;
                }
                s3 = (short) (s3 + 1);
                str2 = str2;
                s2 = s;
                c2 = 0;
            } else if (f7030t) {
                Log.d(str2, "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            j = jB;
            z2 = false;
            j2 = 0;
            if (z2) {
                bVar.f(j);
                s = s2;
                s3 = s3;
            } else {
                j3 = j;
                if (j2 > 4) {
                    i3 = bVar.readInt();
                    s = s2;
                    if (f7030t) {
                        Log.d(str2, "seek to data offset: " + i3);
                    }
                    if (this.d != 7) {
                        if ("MakerNote".equals(eVar.f7039b)) {
                            this.p = i3;
                        } else if (i != 6) {
                        }
                    }
                    j4 = i3;
                    if (j4 + j2 <= bVar.c) {
                        bVar.f(j4);
                    } else {
                        if (f7030t) {
                            Log.d(str2, "Skip the tag entry since data offset is invalid: " + i3);
                        }
                        bVar.f(j3);
                    }
                } else {
                    s = s2;
                    s3 = s3;
                    unsignedShort3 = unsignedShort3;
                    i4 = i4;
                }
                num = k0.get(Integer.valueOf(unsignedShort2));
                if (f7030t) {
                    Log.d(str2, "nextIfdType: " + num + " byteCount: " + j2);
                }
                if (num != null) {
                    jC = -1;
                    i2 = unsignedShort3;
                    if (i2 != 3) {
                        if (i2 != 4) {
                            jC = bVar.c();
                        } else if (i2 == 8) {
                            if (i2 != 9) {
                            }
                            unsignedShort = bVar.readInt();
                        } else {
                            unsignedShort = bVar.readShort();
                        }
                        if (f7030t) {
                            Log.d(str2, String.format("Offset: %d, tagName: %s", Long.valueOf(jC), eVar.f7039b));
                        }
                        if (jC > 0) {
                            if (f7030t) {
                                Log.d(str2, "Skip jump into the IFD since its offset is invalid: " + jC);
                            }
                        } else if (f7030t) {
                            Log.d(str2, "Skip jump into the IFD since its offset is invalid: " + jC);
                        }
                        bVar.f(j3);
                        str2 = str2;
                    } else {
                        unsignedShort = bVar.readUnsignedShort();
                    }
                    jC = unsignedShort;
                    if (f7030t) {
                        Log.d(str2, String.format("Offset: %d, tagName: %s", Long.valueOf(jC), eVar.f7039b));
                    }
                    if (jC > 0) {
                        if (f7030t) {
                            Log.d(str2, "Skip jump into the IFD since its offset is invalid: " + jC);
                        }
                    } else if (f7030t) {
                        Log.d(str2, "Skip jump into the IFD since its offset is invalid: " + jC);
                    }
                    bVar.f(j3);
                    str2 = str2;
                } else {
                    int iB2 = bVar.b() + this.o;
                    byte[] bArr2 = new byte[(int) j2];
                    bVar.readFully(bArr2);
                    str2 = str2;
                    d dVar2 = new d(unsignedShort3, i4, iB2, bArr2);
                    this.f[i].put(eVar.f7039b, dVar2);
                    if ("DNGVersion".equals(eVar.f7039b)) {
                        this.d = 3;
                    }
                    if (!"Make".equals(eVar.f7039b)) {
                    }
                    this.d = 8;
                    if (bVar.b() != j3) {
                        bVar.f(j3);
                    }
                }
                s3 = (short) (s3 + 1);
                str2 = str2;
                s2 = s;
                c2 = 0;
            }
            s3 = (short) (s3 + 1);
            str2 = str2;
            s2 = s;
            c2 = 0;
        }
        String str3 = str2;
        if (bVar.b() + 4 <= bVar.c) {
            int i5 = bVar.readInt();
            if (f7030t) {
                str = str3;
                Log.d(str, String.format("nextIfdOffset: %d", Integer.valueOf(i5)));
            } else {
                str = str3;
            }
            long j5 = i5;
            if (j5 <= 0 || i5 >= bVar.c) {
                if (f7030t) {
                    Log.d(str, "Stop reading file since a wrong offset may cause an infinite loop: " + i5);
                    return;
                }
                return;
            }
            if (this.g.contains(Integer.valueOf(i5))) {
                if (f7030t) {
                    Log.d(str, "Stop reading file since re-reading an IFD may cause an infinite loop: " + i5);
                    return;
                }
                return;
            }
            bVar.f(j5);
            if (this.f[4].isEmpty()) {
                T(bVar, 4);
            } else if (this.f[5].isEmpty()) {
                T(bVar, 5);
            }
        }
    }

    private void U(String str) {
        for (int i = 0; i < d0.length; i++) {
            this.f[i].remove(str);
        }
    }

    private void V(b bVar, int i) throws Throwable {
        d dVar = this.f[i].get("ImageLength");
        d dVar2 = this.f[i].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            d dVar3 = this.f[i].get("JPEGInterchangeFormat");
            d dVar4 = this.f[i].get("JPEGInterchangeFormatLength");
            if (dVar3 == null || dVar4 == null) {
                return;
            }
            int iM = dVar3.m(this.h);
            int iM2 = dVar3.m(this.h);
            bVar.f(iM);
            byte[] bArr = new byte[iM2];
            bVar.read(bArr);
            n(new b(bArr), iM, i);
        }
    }

    private void X(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (f7030t) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        if (dataInputStream.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.b(-1);
        if (dataInputStream.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.b(-40);
        d dVarRemove = null;
        if (j("Xmp") != null && this.s) {
            dVarRemove = this.f[0].remove("Xmp");
        }
        cVar.b(-1);
        cVar.b(-31);
        g0(cVar);
        if (dVarRemove != null) {
            this.f[0].put("Xmp", dVarRemove);
        }
        byte[] bArr = new byte[4096];
        while (dataInputStream.readByte() == -1) {
            byte b2 = dataInputStream.readByte();
            if (b2 == -39 || b2 == -38) {
                cVar.b(-1);
                cVar.b(b2);
                f(dataInputStream, cVar);
                return;
            }
            if (b2 != -31) {
                cVar.b(-1);
                cVar.b(b2);
                int unsignedShort = dataInputStream.readUnsignedShort();
                cVar.l(unsignedShort);
                int i = unsignedShort - 2;
                if (i < 0) {
                    throw new IOException("Invalid length");
                }
                while (i > 0) {
                    int i2 = dataInputStream.read(bArr, 0, Math.min(i, 4096));
                    if (i2 < 0) {
                        break;
                    }
                    cVar.write(bArr, 0, i2);
                    i -= i2;
                }
            } else {
                int unsignedShort2 = dataInputStream.readUnsignedShort() - 2;
                if (unsignedShort2 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (unsignedShort2 >= 6) {
                    if (dataInputStream.read(bArr2) != 6) {
                        throw new IOException("Invalid exif");
                    }
                    if (Arrays.equals(bArr2, m0)) {
                        int i3 = unsignedShort2 - 6;
                        if (dataInputStream.skipBytes(i3) != i3) {
                            throw new IOException("Invalid length");
                        }
                    }
                }
                cVar.b(-1);
                cVar.b(b2);
                cVar.l(unsignedShort2 + 2);
                if (unsignedShort2 >= 6) {
                    unsignedShort2 -= 6;
                    cVar.write(bArr2);
                }
                while (unsignedShort2 > 0) {
                    int i4 = dataInputStream.read(bArr, 0, Math.min(unsignedShort2, 4096));
                    if (i4 < 0) {
                        break;
                    }
                    cVar.write(bArr, 0, i4);
                    unsignedShort2 -= i4;
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    private void Y(InputStream inputStream, OutputStream outputStream) throws Throwable {
        if (f7030t) {
            Log.d("ExifInterface", "savePngAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        g(dataInputStream, cVar, C.length);
        int i = this.o;
        if (i == 0) {
            int i2 = dataInputStream.readInt();
            cVar.c(i2);
            g(dataInputStream, cVar, i2 + 4 + 4);
        } else {
            g(dataInputStream, cVar, ((i - C.length) - 4) - 4);
            dataInputStream.skipBytes(dataInputStream.readInt() + 4 + 4);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                c cVar2 = new c(byteArrayOutputStream2, ByteOrder.BIG_ENDIAN);
                g0(cVar2);
                byte[] byteArray = ((ByteArrayOutputStream) cVar2.a).toByteArray();
                cVar.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                cVar.c((int) crc32.getValue());
                d(byteArrayOutputStream2);
                f(dataInputStream, cVar);
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                d(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x01b9 A[Catch: all -> 0x01fd, Exception -> 0x0200, TryCatch #4 {Exception -> 0x0200, all -> 0x01fd, blocks: (B:7:0x004f, B:9:0x005a, B:63:0x01db, B:10:0x0079, B:12:0x0081, B:14:0x008d, B:16:0x0095, B:18:0x0099, B:22:0x00ac, B:24:0x00b9, B:25:0x00be, B:27:0x00cb, B:28:0x00d0, B:29:0x00d4, B:30:0x00e0, B:32:0x00e8, B:34:0x00f0, B:36:0x00f8, B:38:0x00fc, B:40:0x0109, B:42:0x0114, B:44:0x011c, B:56:0x0167, B:58:0x01b9, B:62:0x01d5, B:59:0x01c5, B:61:0x01cd, B:45:0x012b, B:46:0x0132, B:47:0x0133, B:49:0x013b, B:51:0x0141, B:52:0x015a, B:53:0x0161, B:66:0x01f5, B:67:0x01fc), top: B:81:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01c5 A[Catch: all -> 0x01fd, Exception -> 0x0200, TryCatch #4 {Exception -> 0x0200, all -> 0x01fd, blocks: (B:7:0x004f, B:9:0x005a, B:63:0x01db, B:10:0x0079, B:12:0x0081, B:14:0x008d, B:16:0x0095, B:18:0x0099, B:22:0x00ac, B:24:0x00b9, B:25:0x00be, B:27:0x00cb, B:28:0x00d0, B:29:0x00d4, B:30:0x00e0, B:32:0x00e8, B:34:0x00f0, B:36:0x00f8, B:38:0x00fc, B:40:0x0109, B:42:0x0114, B:44:0x011c, B:56:0x0167, B:58:0x01b9, B:62:0x01d5, B:59:0x01c5, B:61:0x01cd, B:45:0x012b, B:46:0x0132, B:47:0x0133, B:49:0x013b, B:51:0x0141, B:52:0x015a, B:53:0x0161, B:66:0x01f5, B:67:0x01fc), top: B:81:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01cd A[Catch: all -> 0x01fd, Exception -> 0x0200, TryCatch #4 {Exception -> 0x0200, all -> 0x01fd, blocks: (B:7:0x004f, B:9:0x005a, B:63:0x01db, B:10:0x0079, B:12:0x0081, B:14:0x008d, B:16:0x0095, B:18:0x0099, B:22:0x00ac, B:24:0x00b9, B:25:0x00be, B:27:0x00cb, B:28:0x00d0, B:29:0x00d4, B:30:0x00e0, B:32:0x00e8, B:34:0x00f0, B:36:0x00f8, B:38:0x00fc, B:40:0x0109, B:42:0x0114, B:44:0x011c, B:56:0x0167, B:58:0x01b9, B:62:0x01d5, B:59:0x01c5, B:61:0x01cd, B:45:0x012b, B:46:0x0132, B:47:0x0133, B:49:0x013b, B:51:0x0141, B:52:0x015a, B:53:0x0161, B:66:0x01f5, B:67:0x01fc), top: B:81:0x004f }] */
    private void Z(InputStream inputStream, OutputStream outputStream) throws Throwable {
        int i;
        int i2;
        int i3;
        int i4;
        if (f7030t) {
            Log.d("ExifInterface", "saveWebpAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        b bVar = new b(inputStream, ByteOrder.LITTLE_ENDIAN);
        c cVar = new c(outputStream, ByteOrder.LITTLE_ENDIAN);
        g(bVar, cVar, G.length);
        bVar.skipBytes(H.length + 4);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    c cVar2 = new c(byteArrayOutputStream2, ByteOrder.LITTLE_ENDIAN);
                    if (this.o != 0) {
                        g(bVar, cVar2, ((this.o - ((G.length + 4) + H.length)) - 4) - 4);
                        bVar.skipBytes(4);
                        bVar.skipBytes(bVar.readInt());
                        g0(cVar2);
                    } else {
                        byte[] bArr = new byte[4];
                        if (bVar.read(bArr) != 4) {
                            throw new IOException("Encountered invalid length while parsing WebP chunk type");
                        }
                        boolean z2 = true;
                        if (Arrays.equals(bArr, K)) {
                            int i5 = bVar.readInt();
                            byte[] bArr2 = new byte[i5 % 2 == 1 ? i5 + 1 : i5];
                            bVar.read(bArr2);
                            bArr2[0] = (byte) (8 | bArr2[0]);
                            if (((bArr2[0] >> 1) & 1) != 1) {
                                z2 = false;
                            }
                            cVar2.write(K);
                            cVar2.c(i5);
                            cVar2.write(bArr2);
                            if (z2) {
                                h(bVar, cVar2, N, null);
                                while (true) {
                                    byte[] bArr3 = new byte[4];
                                    inputStream.read(bArr3);
                                    if (!Arrays.equals(bArr3, O)) {
                                        break;
                                    } else {
                                        i(bVar, cVar2, bArr3);
                                    }
                                }
                                g0(cVar2);
                            } else {
                                h(bVar, cVar2, M, L);
                                g0(cVar2);
                            }
                        } else if (Arrays.equals(bArr, M) || Arrays.equals(bArr, L)) {
                            int i6 = bVar.readInt();
                            int i7 = i6 % 2 == 1 ? i6 + 1 : i6;
                            byte[] bArr4 = new byte[3];
                            if (Arrays.equals(bArr, M)) {
                                bVar.read(bArr4);
                                byte[] bArr5 = new byte[3];
                                if (bVar.read(bArr5) != 3 || !Arrays.equals(J, bArr5)) {
                                    throw new IOException("Encountered error while checking VP8 signature");
                                }
                                i = bVar.readInt();
                                i2 = (i << 18) >> 18;
                                i3 = (i << 2) >> 18;
                                i7 -= 10;
                            } else {
                                if (!Arrays.equals(bArr, L)) {
                                    i = 0;
                                    i2 = 0;
                                    i3 = 0;
                                } else {
                                    if (bVar.readByte() != 47) {
                                        throw new IOException("Encountered error while checking VP8L signature");
                                    }
                                    i = bVar.readInt();
                                    i4 = i & 8;
                                    i7 -= 5;
                                    i3 = ((i << 4) >> 18) + 1;
                                    i2 = ((i << 18) >> 18) + 1;
                                }
                                cVar2.write(K);
                                cVar2.c(10);
                                byte[] bArr6 = new byte[10];
                                bArr6[0] = (byte) (bArr6[0] | 8);
                                bArr6[0] = (byte) (bArr6[0] | (i4 << 4));
                                int i8 = i2 - 1;
                                int i9 = i3 - 1;
                                bArr6[4] = (byte) i8;
                                bArr6[5] = (byte) (i8 >> 8);
                                bArr6[6] = (byte) (i8 >> 16);
                                bArr6[7] = (byte) i9;
                                bArr6[8] = (byte) (i9 >> 8);
                                bArr6[9] = (byte) (i9 >> 16);
                                cVar2.write(bArr6);
                                cVar2.write(bArr);
                                cVar2.c(i6);
                                if (Arrays.equals(bArr, M)) {
                                    cVar2.write(bArr4);
                                    cVar2.write(J);
                                    cVar2.c(i);
                                } else if (Arrays.equals(bArr, L)) {
                                    cVar2.write(47);
                                    cVar2.c(i);
                                }
                                g(bVar, cVar2, i7);
                                g0(cVar2);
                            }
                            i4 = 0;
                            cVar2.write(K);
                            cVar2.c(10);
                            byte[] bArr7 = new byte[10];
                            bArr7[0] = (byte) (bArr7[0] | 8);
                            bArr7[0] = (byte) (bArr7[0] | (i4 << 4));
                            int i10 = i2 - 1;
                            int i11 = i3 - 1;
                            bArr7[4] = (byte) i10;
                            bArr7[5] = (byte) (i10 >> 8);
                            bArr7[6] = (byte) (i10 >> 16);
                            bArr7[7] = (byte) i11;
                            bArr7[8] = (byte) (i11 >> 8);
                            bArr7[9] = (byte) (i11 >> 16);
                            cVar2.write(bArr7);
                            cVar2.write(bArr);
                            cVar2.c(i6);
                            if (Arrays.equals(bArr, M)) {
                                cVar2.write(bArr4);
                                cVar2.write(J);
                                cVar2.c(i);
                            } else if (Arrays.equals(bArr, L)) {
                                cVar2.write(47);
                                cVar2.c(i);
                            }
                            g(bVar, cVar2, i7);
                            g0(cVar2);
                        }
                    }
                    f(bVar, cVar2);
                    cVar.c(byteArrayOutputStream2.size() + H.length);
                    cVar.write(H);
                    byteArrayOutputStream2.writeTo(cVar);
                    d(byteArrayOutputStream2);
                } catch (Exception e2) {
                    e = e2;
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    d(byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    private void a() {
        String strJ = j("DateTimeOriginal");
        if (strJ != null && j("DateTime") == null) {
            this.f[0].put("DateTime", d.e(strJ));
        }
        if (j("ImageWidth") == null) {
            this.f[0].put("ImageWidth", d.f(0L, this.h));
        }
        if (j("ImageLength") == null) {
            this.f[0].put("ImageLength", d.f(0L, this.h));
        }
        if (j("Orientation") == null) {
            this.f[0].put("Orientation", d.f(0L, this.h));
        }
        if (j("LightSource") == null) {
            this.f[1].put("LightSource", d.f(0L, this.h));
        }
    }

    private static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b2)));
        }
        return sb.toString();
    }

    private void b0(b bVar) throws Throwable {
        HashMap<String, d> map = this.f[4];
        d dVar = map.get("Compression");
        if (dVar == null) {
            this.n = 6;
            z(bVar, map);
            return;
        }
        int iM = dVar.m(this.h);
        this.n = iM;
        if (iM != 1) {
            if (iM == 6) {
                z(bVar, map);
                return;
            } else if (iM != 7) {
                return;
            }
        }
        if (K(map)) {
            A(bVar, map);
        }
    }

    private static void c(FileDescriptor fileDescriptor) {
        if (Build.VERSION.SDK_INT >= 21) {
            f.a(fileDescriptor);
        } else {
            Log.e("ExifInterface", "closeFileDescriptor is called in API < 21, which must be wrong.");
        }
    }

    private static boolean c0(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr.length < bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    private static void d(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    private void d0(int i, int i2) throws Throwable {
        if (this.f[i].isEmpty() || this.f[i2].isEmpty()) {
            if (f7030t) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        d dVar = this.f[i].get("ImageLength");
        d dVar2 = this.f[i].get("ImageWidth");
        d dVar3 = this.f[i2].get("ImageLength");
        d dVar4 = this.f[i2].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            if (f7030t) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (dVar3 == null || dVar4 == null) {
            if (f7030t) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM = dVar.m(this.h);
        int iM2 = dVar2.m(this.h);
        int iM3 = dVar3.m(this.h);
        int iM4 = dVar4.m(this.h);
        if (iM >= iM3 || iM2 >= iM4) {
            return;
        }
        HashMap<String, d>[] mapArr = this.f;
        HashMap<String, d> map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    private static long[] e(Object obj) {
        if (!(obj instanceof int[])) {
            if (obj instanceof long[]) {
                return (long[]) obj;
            }
            return null;
        }
        int[] iArr = (int[]) obj;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    private void e0(b bVar, int i) throws Throwable {
        d dVarJ;
        d dVarJ2;
        d dVar = this.f[i].get("DefaultCropSize");
        d dVar2 = this.f[i].get("SensorTopBorder");
        d dVar3 = this.f[i].get("SensorLeftBorder");
        d dVar4 = this.f[i].get("SensorBottomBorder");
        d dVar5 = this.f[i].get("SensorRightBorder");
        if (dVar == null) {
            if (dVar2 == null || dVar3 == null || dVar4 == null || dVar5 == null) {
                V(bVar, i);
                return;
            }
            int iM = dVar2.m(this.h);
            int iM2 = dVar4.m(this.h);
            int iM3 = dVar5.m(this.h);
            int iM4 = dVar3.m(this.h);
            if (iM2 <= iM || iM3 <= iM4) {
                return;
            }
            d dVarJ3 = d.j(iM2 - iM, this.h);
            d dVarJ4 = d.j(iM3 - iM4, this.h);
            this.f[i].put("ImageLength", dVarJ3);
            this.f[i].put("ImageWidth", dVarJ4);
            return;
        }
        if (dVar.a == 5) {
            g[] gVarArr = (g[]) dVar.o(this.h);
            if (gVarArr == null || gVarArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(gVarArr));
                return;
            }
            dVarJ = d.h(gVarArr[0], this.h);
            dVarJ2 = d.h(gVarArr[1], this.h);
        } else {
            int[] iArr = (int[]) dVar.o(this.h);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            dVarJ = d.j(iArr[0], this.h);
            dVarJ2 = d.j(iArr[1], this.h);
        }
        this.f[i].put("ImageWidth", dVarJ);
        this.f[i].put("ImageLength", dVarJ2);
    }

    private static int f(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i = 0;
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return i;
            }
            i += i2;
            outputStream.write(bArr, 0, i2);
        }
    }

    private void f0() throws Throwable {
        d0(0, 5);
        d0(0, 4);
        d0(5, 4);
        d dVar = this.f[1].get("PixelXDimension");
        d dVar2 = this.f[1].get("PixelYDimension");
        if (dVar != null && dVar2 != null) {
            this.f[0].put("ImageWidth", dVar);
            this.f[0].put("ImageLength", dVar2);
        }
        if (this.f[4].isEmpty() && M(this.f[5])) {
            HashMap<String, d>[] mapArr = this.f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        if (M(this.f[4])) {
            return;
        }
        Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
    }

    private static void g(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[8192];
        while (i > 0) {
            int iMin = Math.min(i, 8192);
            int i2 = inputStream.read(bArr, 0, iMin);
            if (i2 != iMin) {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            i -= i2;
            outputStream.write(bArr, 0, i2);
        }
    }

    private int g0(c cVar) throws IOException {
        e[][] eVarArr = d0;
        int[] iArr = new int[eVarArr.length];
        int[] iArr2 = new int[eVarArr.length];
        for (e eVar : e0) {
            U(eVar.f7039b);
        }
        U(f0.f7039b);
        U(g0.f7039b);
        for (int i = 0; i < d0.length; i++) {
            for (Object obj : this.f[i].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.f[i].remove(entry.getKey());
                }
            }
        }
        if (!this.f[1].isEmpty()) {
            this.f[0].put(e0[1].f7039b, d.f(0L, this.h));
        }
        if (!this.f[2].isEmpty()) {
            this.f[0].put(e0[2].f7039b, d.f(0L, this.h));
        }
        if (!this.f[3].isEmpty()) {
            this.f[1].put(e0[3].f7039b, d.f(0L, this.h));
        }
        if (this.i) {
            this.f[4].put(f0.f7039b, d.f(0L, this.h));
            this.f[4].put(g0.f7039b, d.f(this.l, this.h));
        }
        for (int i2 = 0; i2 < d0.length; i2++) {
            Iterator<Map.Entry<String, d>> it = this.f[i2].entrySet().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                int iP = it.next().getValue().p();
                if (iP > 4) {
                    i3 += iP;
                }
            }
            iArr2[i2] = iArr2[i2] + i3;
        }
        int size = 8;
        for (int i4 = 0; i4 < d0.length; i4++) {
            if (!this.f[i4].isEmpty()) {
                iArr[i4] = size;
                size += (this.f[i4].size() * 12) + 2 + 4 + iArr2[i4];
            }
        }
        if (this.i) {
            this.f[4].put(f0.f7039b, d.f(size, this.h));
            this.k = size;
            size += this.l;
        }
        if (this.d == 4) {
            size += 8;
        }
        if (f7030t) {
            for (int i5 = 0; i5 < d0.length; i5++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i5), Integer.valueOf(iArr[i5]), Integer.valueOf(this.f[i5].size()), Integer.valueOf(iArr2[i5]), Integer.valueOf(size)));
            }
        }
        if (!this.f[1].isEmpty()) {
            this.f[0].put(e0[1].f7039b, d.f(iArr[1], this.h));
        }
        if (!this.f[2].isEmpty()) {
            this.f[0].put(e0[2].f7039b, d.f(iArr[2], this.h));
        }
        if (!this.f[3].isEmpty()) {
            this.f[1].put(e0[3].f7039b, d.f(iArr[3], this.h));
        }
        int i6 = this.d;
        if (i6 == 4) {
            cVar.l(size);
            cVar.write(m0);
        } else if (i6 == 13) {
            cVar.c(size);
            cVar.write(D);
        } else if (i6 == 14) {
            cVar.write(I);
            cVar.c(size);
        }
        cVar.f(this.h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.a(this.h);
        cVar.l(42);
        cVar.g(8L);
        for (int i7 = 0; i7 < d0.length; i7++) {
            if (!this.f[i7].isEmpty()) {
                cVar.l(this.f[i7].size());
                int size2 = iArr[i7] + 2 + (this.f[i7].size() * 12) + 4;
                for (Map.Entry<String, d> entry2 : this.f[i7].entrySet()) {
                    int i8 = i0[i7].get(entry2.getKey()).a;
                    d value = entry2.getValue();
                    int iP2 = value.p();
                    cVar.l(i8);
                    cVar.l(value.a);
                    cVar.c(value.f7038b);
                    if (iP2 > 4) {
                        cVar.g(size2);
                        size2 += iP2;
                    } else {
                        cVar.write(value.d);
                        if (iP2 < 4) {
                            while (iP2 < 4) {
                                cVar.b(0);
                                iP2++;
                            }
                        }
                    }
                }
                if (i7 != 0 || this.f[4].isEmpty()) {
                    cVar.g(0L);
                } else {
                    cVar.g(iArr[4]);
                }
                Iterator<Map.Entry<String, d>> it2 = this.f[i7].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = it2.next().getValue().d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.i) {
            cVar.write(w());
        }
        if (this.d == 14 && size % 2 == 1) {
            cVar.b(0);
        }
        cVar.a(ByteOrder.BIG_ENDIAN);
        return size;
    }

    private void h(b bVar, c cVar, byte[] bArr, byte[] bArr2) throws IOException {
        String str;
        while (true) {
            byte[] bArr3 = new byte[4];
            if (bVar.read(bArr3) != 4) {
                StringBuilder sb = new StringBuilder();
                sb.append("Encountered invalid length while copying WebP chunks up tochunk type ");
                sb.append(new String(bArr, l0));
                if (bArr2 == null) {
                    str = "";
                } else {
                    str = " or " + new String(bArr2, l0);
                }
                sb.append(str);
                throw new IOException(sb.toString());
            }
            i(bVar, cVar, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    private void i(b bVar, c cVar, byte[] bArr) throws IOException {
        int i = bVar.readInt();
        cVar.write(bArr);
        cVar.c(i);
        if (i % 2 == 1) {
            i++;
        }
        g(bVar, cVar, i);
    }

    private d l(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f7030t) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < d0.length; i++) {
            d dVar = this.f[i].get(str);
            if (dVar != null) {
                return dVar;
            }
        }
        return null;
    }

    private void m(b bVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                mediaMetadataRetriever.setDataSource(new C0433a(this, bVar));
            } else if (this.f7032b != null) {
                mediaMetadataRetriever.setDataSource(this.f7032b);
            } else {
                if (this.a == null) {
                    mediaMetadataRetriever.release();
                    return;
                }
                mediaMetadataRetriever.setDataSource(this.a);
            }
            String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(33);
            String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(34);
            String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(26);
            String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(17);
            String strExtractMetadata7 = null;
            if ("yes".equals(strExtractMetadata5)) {
                strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(29);
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(30);
                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
            } else if ("yes".equals(strExtractMetadata6)) {
                strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(18);
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(19);
                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
            } else {
                strExtractMetadata = null;
                strExtractMetadata2 = null;
            }
            if (strExtractMetadata7 != null) {
                this.f[0].put("ImageWidth", d.j(Integer.parseInt(strExtractMetadata7), this.h));
            }
            if (strExtractMetadata != null) {
                this.f[0].put("ImageLength", d.j(Integer.parseInt(strExtractMetadata), this.h));
            }
            if (strExtractMetadata2 != null) {
                int i = 1;
                int i2 = Integer.parseInt(strExtractMetadata2);
                if (i2 == 90) {
                    i = 6;
                } else if (i2 == 180) {
                    i = 3;
                } else if (i2 == 270) {
                    i = 8;
                }
                this.f[0].put("Orientation", d.j(i, this.h));
            }
            if (strExtractMetadata3 != null && strExtractMetadata4 != null) {
                int i3 = Integer.parseInt(strExtractMetadata3);
                int i4 = Integer.parseInt(strExtractMetadata4);
                if (i4 <= 6) {
                    throw new IOException("Invalid exif length");
                }
                bVar.f(i3);
                byte[] bArr = new byte[6];
                if (bVar.read(bArr) != 6) {
                    throw new IOException("Can't read identifier");
                }
                int i5 = i3 + 6;
                int i6 = i4 - 6;
                if (!Arrays.equals(bArr, m0)) {
                    throw new IOException("Invalid identifier");
                }
                byte[] bArr2 = new byte[i6];
                if (bVar.read(bArr2) != i6) {
                    throw new IOException("Can't read exif");
                }
                this.o = i5;
                S(bArr2, 0);
            }
            if (f7030t) {
                Log.d("ExifInterface", "Heif meta: " + strExtractMetadata7 + "x" + strExtractMetadata + ", rotation " + strExtractMetadata2);
            }
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00bf A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:59:0x018f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0195 A[LOOP:0: B:10:0x003c->B:61:0x0195, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x019c A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    private void n(u.d.a.a.b r22, int r23, int r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u.d.a.a.n(u.d.a.a$b, int, int):void");
    }

    private int o(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (E(bArr)) {
            return 4;
        }
        if (H(bArr)) {
            return 9;
        }
        if (D(bArr)) {
            return 12;
        }
        if (F(bArr)) {
            return 7;
        }
        if (I(bArr)) {
            return 10;
        }
        if (G(bArr)) {
            return 13;
        }
        return N(bArr) ? 14 : 0;
    }

    private void p(b bVar) throws Throwable {
        s(bVar);
        d dVar = this.f[1].get("MakerNote");
        if (dVar != null) {
            b bVar2 = new b(dVar.d);
            bVar2.g(this.h);
            byte[] bArr = new byte[A.length];
            bVar2.readFully(bArr);
            bVar2.f(0L);
            byte[] bArr2 = new byte[B.length];
            bVar2.readFully(bArr2);
            if (Arrays.equals(bArr, A)) {
                bVar2.f(8L);
            } else if (Arrays.equals(bArr2, B)) {
                bVar2.f(12L);
            }
            T(bVar2, 6);
            d dVar2 = this.f[7].get("PreviewImageStart");
            d dVar3 = this.f[7].get("PreviewImageLength");
            if (dVar2 != null && dVar3 != null) {
                this.f[5].put("JPEGInterchangeFormat", dVar2);
                this.f[5].put("JPEGInterchangeFormatLength", dVar3);
            }
            d dVar4 = this.f[8].get("AspectFrame");
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.o(this.h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                if (iArr[2] <= iArr[0] || iArr[3] <= iArr[1]) {
                    return;
                }
                int i = (iArr[2] - iArr[0]) + 1;
                int i2 = (iArr[3] - iArr[1]) + 1;
                if (i < i2) {
                    int i3 = i + i2;
                    i2 = i3 - i2;
                    i = i3 - i2;
                }
                d dVarJ = d.j(i, this.h);
                d dVarJ2 = d.j(i2, this.h);
                this.f[0].put("ImageWidth", dVarJ);
                this.f[0].put("ImageLength", dVarJ2);
            }
        }
    }

    private void q(b bVar) throws Throwable {
        if (f7030t) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.mark(0);
        bVar.g(ByteOrder.BIG_ENDIAN);
        bVar.skipBytes(C.length);
        int length = C.length + 0;
        while (true) {
            try {
                int i = bVar.readInt();
                int i2 = length + 4;
                byte[] bArr = new byte[4];
                if (bVar.read(bArr) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i3 = i2 + 4;
                if (i3 == 16 && !Arrays.equals(bArr, E)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr, F)) {
                    return;
                }
                if (Arrays.equals(bArr, D)) {
                    byte[] bArr2 = new byte[i];
                    if (bVar.read(bArr2) != i) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + b(bArr));
                    }
                    int i4 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr);
                    crc32.update(bArr2);
                    if (((int) crc32.getValue()) == i4) {
                        this.o = i3;
                        S(bArr2, 0);
                        f0();
                        b0(new b(bArr2));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i4 + ", calculated CRC value: " + crc32.getValue());
                }
                int i5 = i + 4;
                bVar.skipBytes(i5);
                length = i3 + i5;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    private void r(b bVar) throws Throwable {
        if (f7030t) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.mark(0);
        bVar.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.read(bArr);
        bVar.read(bArr2);
        bVar.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        bVar.f(i);
        bVar.read(bArr4);
        n(new b(bArr4), i, 5);
        bVar.f(i3);
        bVar.g(ByteOrder.BIG_ENDIAN);
        int i4 = bVar.readInt();
        if (f7030t) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == Y.a) {
                short s = bVar.readShort();
                short s2 = bVar.readShort();
                d dVarJ = d.j(s, this.h);
                d dVarJ2 = d.j(s2, this.h);
                this.f[0].put("ImageLength", dVarJ);
                this.f[0].put("ImageWidth", dVarJ2);
                if (f7030t) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s) + ", width: " + ((int) s2));
                    return;
                }
                return;
            }
            bVar.skipBytes(unsignedShort2);
        }
    }

    private void s(b bVar) throws Throwable {
        d dVar;
        P(bVar, bVar.available());
        T(bVar, 0);
        e0(bVar, 0);
        e0(bVar, 5);
        e0(bVar, 4);
        f0();
        if (this.d != 8 || (dVar = this.f[1].get("MakerNote")) == null) {
            return;
        }
        b bVar2 = new b(dVar.d);
        bVar2.g(this.h);
        bVar2.f(6L);
        T(bVar2, 9);
        d dVar2 = this.f[9].get("ColorSpace");
        if (dVar2 != null) {
            this.f[1].put("ColorSpace", dVar2);
        }
    }

    private void t(b bVar) throws Throwable {
        if (f7030t) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + bVar);
        }
        s(bVar);
        d dVar = this.f[0].get("JpgFromRaw");
        if (dVar != null) {
            n(new b(dVar.d), (int) dVar.c, 5);
        }
        d dVar2 = this.f[0].get("ISO");
        d dVar3 = this.f[1].get("PhotographicSensitivity");
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        this.f[1].put("PhotographicSensitivity", dVar2);
    }

    private void u(b bVar) throws IOException {
        bVar.skipBytes(m0.length);
        byte[] bArr = new byte[bVar.available()];
        bVar.readFully(bArr);
        this.o = m0.length;
        S(bArr, 0);
    }

    private void x(b bVar) throws Throwable {
        if (f7030t) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.mark(0);
        bVar.g(ByteOrder.LITTLE_ENDIAN);
        bVar.skipBytes(G.length);
        int i = bVar.readInt() + 8;
        int iSkipBytes = bVar.skipBytes(H.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (bVar.read(bArr) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i2 = bVar.readInt();
                int i3 = iSkipBytes + 4 + 4;
                if (Arrays.equals(I, bArr)) {
                    byte[] bArr2 = new byte[i2];
                    if (bVar.read(bArr2) == i2) {
                        this.o = i3;
                        S(bArr2, 0);
                        b0(new b(bArr2));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + b(bArr));
                    }
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                int i4 = i3 + i2;
                if (i4 == i) {
                    return;
                }
                if (i4 > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                int iSkipBytes2 = bVar.skipBytes(i2);
                if (iSkipBytes2 != i2) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                iSkipBytes = i3 + iSkipBytes2;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    private static Pair<Integer, Integer> y(String str) {
        if (str.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
            Pair<Integer, Integer> pairY = y(strArrSplit[0]);
            if (((Integer) pairY.first).intValue() == 2) {
                return pairY;
            }
            for (int i = 1; i < strArrSplit.length; i++) {
                Pair<Integer, Integer> pairY2 = y(strArrSplit[i]);
                int iIntValue = (((Integer) pairY2.first).equals(pairY.first) || ((Integer) pairY2.second).equals(pairY.first)) ? ((Integer) pairY.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairY.second).intValue() == -1 || !(((Integer) pairY2.first).equals(pairY.second) || ((Integer) pairY2.second).equals(pairY.second))) ? -1 : ((Integer) pairY.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairY = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairY = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairY;
        }
        if (!str.contains("/")) {
            try {
                try {
                    Long lValueOf = Long.valueOf(Long.parseLong(str));
                    if (lValueOf.longValue() < 0 || lValueOf.longValue() > 65535) {
                        return lValueOf.longValue() < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
                    }
                    return new Pair<>(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair<>(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair<>(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j = (long) Double.parseDouble(strArrSplit2[0]);
                long j2 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j >= 0 && j2 >= 0) {
                    if (j <= 2147483647L && j2 <= 2147483647L) {
                        return new Pair<>(10, 5);
                    }
                    return new Pair<>(5, -1);
                }
                return new Pair<>(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair<>(2, -1);
    }

    private void z(b bVar, HashMap map) throws Throwable {
        d dVar = (d) map.get("JPEGInterchangeFormat");
        d dVar2 = (d) map.get("JPEGInterchangeFormatLength");
        if (dVar == null || dVar2 == null) {
            return;
        }
        int iM = dVar.m(this.h);
        int iM2 = dVar2.m(this.h);
        if (this.d == 7) {
            iM += this.p;
        }
        int iMin = Math.min(iM2, bVar.a() - iM);
        if (iM > 0 && iMin > 0) {
            this.i = true;
            if (this.a == null && this.c == null && this.f7032b == null) {
                byte[] bArr = new byte[iMin];
                bVar.skip(iM);
                bVar.read(bArr);
                this.m = bArr;
            }
            this.k = iM;
            this.l = iMin;
        }
        if (f7030t) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM + ", length: " + iMin);
        }
    }

    public void W() throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2;
        Exception exc;
        BufferedOutputStream bufferedOutputStream;
        Throwable th;
        if (!L()) {
            throw new IOException("ExifInterface only supports saving attributes on JPEG, PNG, or WebP formats.");
        }
        if (this.f7032b == null && this.a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        this.m = v();
        InputStream inputStream = null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (this.a != null) {
                fileInputStream = new FileInputStream(this.a);
            } else if (Build.VERSION.SDK_INT < 21 || this.f7032b == null) {
                fileInputStream = null;
            } else {
                f.c(this.f7032b, 0, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(this.f7032b);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    f(fileInputStream, fileOutputStream);
                    d(fileInputStream);
                    d(fileOutputStream);
                    try {
                        try {
                            FileInputStream fileInputStream2 = new FileInputStream(fileCreateTempFile);
                            if (this.a != null) {
                                fileOutputStream2 = new FileOutputStream(this.a);
                            } else if (Build.VERSION.SDK_INT < 21 || this.f7032b == null) {
                                fileOutputStream2 = null;
                            } else {
                                f.c(this.f7032b, 0, OsConstants.SEEK_SET);
                                fileOutputStream2 = new FileOutputStream(this.f7032b);
                            }
                            try {
                                BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream2);
                                try {
                                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                    try {
                                        if (this.d == 4) {
                                            X(bufferedInputStream, bufferedOutputStream);
                                        } else if (this.d == 13) {
                                            Y(bufferedInputStream, bufferedOutputStream);
                                        } else if (this.d == 14) {
                                            Z(bufferedInputStream, bufferedOutputStream);
                                        }
                                        d(bufferedInputStream);
                                        d(bufferedOutputStream);
                                        fileCreateTempFile.delete();
                                        this.m = null;
                                    } catch (Exception e2) {
                                        exc = e2;
                                        inputStream = bufferedInputStream;
                                        try {
                                            d(inputStream);
                                            d(bufferedOutputStream);
                                            FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                            if (this.a != null) {
                                                fileOutputStream2 = new FileOutputStream(this.a);
                                            } else if (Build.VERSION.SDK_INT >= 21 && this.f7032b != null) {
                                                try {
                                                    f.c(this.f7032b, 0, OsConstants.SEEK_SET);
                                                    fileOutputStream2 = new FileOutputStream(this.f7032b);
                                                } catch (Exception e3) {
                                                    throw new IOException("Failed to save new file. Original file may be corrupted since error occurred while trying to restore it.", e3);
                                                }
                                            }
                                            f(fileInputStream3, fileOutputStream2);
                                            d(fileInputStream3);
                                            d(fileOutputStream2);
                                            throw new IOException("Failed to save new file", exc);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            d(inputStream);
                                            d(bufferedOutputStream);
                                            fileCreateTempFile.delete();
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        inputStream = bufferedInputStream;
                                        d(inputStream);
                                        d(bufferedOutputStream);
                                        fileCreateTempFile.delete();
                                        throw th;
                                    }
                                } catch (Exception e4) {
                                    bufferedOutputStream = null;
                                    inputStream = bufferedInputStream;
                                    exc = e4;
                                } catch (Throwable th4) {
                                    th = th4;
                                    bufferedOutputStream = null;
                                }
                            } catch (Exception e5) {
                                exc = e5;
                                bufferedOutputStream = null;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            bufferedOutputStream = null;
                        }
                    } catch (Exception e6) {
                        fileOutputStream2 = null;
                        exc = e6;
                        bufferedOutputStream = null;
                    }
                } catch (Exception e7) {
                    e = e7;
                    inputStream = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th6) {
                        th = th6;
                        d(inputStream);
                        d(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    inputStream = fileInputStream;
                    d(inputStream);
                    d(fileOutputStream);
                    throw th;
                }
            } catch (Exception e8) {
                e = e8;
                fileOutputStream = null;
            } catch (Throwable th8) {
                th = th8;
                fileOutputStream = null;
            }
        } catch (Exception e9) {
            e = e9;
            fileOutputStream = null;
        } catch (Throwable th9) {
            th = th9;
            fileOutputStream = null;
        }
    }

    public void a0(String str, String str2) {
        e eVar;
        int i;
        String str3;
        String str4;
        String str5 = str;
        String string = str2;
        if (str5 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        String str6 = "ExifInterface";
        if ("ISOSpeedRatings".equals(str5)) {
            if (f7030t) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str5 = "PhotographicSensitivity";
        }
        int i2 = 2;
        int i3 = 1;
        if (string != null && j0.contains(str5)) {
            if (str5.equals("GPSTimeStamp")) {
                Matcher matcher = o0.matcher(string);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str5 + " : " + string);
                    return;
                }
                string = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    string = new g(Double.parseDouble(str2)).toString();
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str5 + " : " + string);
                    return;
                }
            }
        }
        char c2 = 0;
        int i4 = 0;
        while (i4 < d0.length) {
            if ((i4 != 4 || this.i) && (eVar = i0[i4].get(str5)) != null) {
                if (string != null) {
                    Pair<Integer, Integer> pairY = y(string);
                    int i5 = -1;
                    if (eVar.c == ((Integer) pairY.first).intValue() || eVar.c == ((Integer) pairY.second).intValue()) {
                        i = eVar.c;
                    } else {
                        int i6 = eVar.d;
                        if (i6 == -1 || !(i6 == ((Integer) pairY.first).intValue() || eVar.d == ((Integer) pairY.second).intValue())) {
                            int i7 = eVar.c;
                            if (i7 == i3 || i7 == 7 || i7 == i2) {
                                i = eVar.c;
                            } else if (f7030t) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("Given tag (");
                                sb.append(str5);
                                sb.append(") value didn't match with one of expected formats: ");
                                sb.append(Q[eVar.c]);
                                sb.append(eVar.d == -1 ? "" : ", " + Q[eVar.d]);
                                sb.append(" (guess: ");
                                sb.append(Q[((Integer) pairY.first).intValue()]);
                                sb.append(((Integer) pairY.second).intValue() != -1 ? ", " + Q[((Integer) pairY.second).intValue()] : "");
                                sb.append(")");
                                Log.d(str6, sb.toString());
                            }
                        } else {
                            i = eVar.d;
                        }
                    }
                    switch (i) {
                        case 1:
                            str3 = str6;
                            this.f[i4].put(str5, d.a(string));
                            str6 = str3;
                            break;
                        case 2:
                        case 7:
                            str3 = str6;
                            this.f[i4].put(str5, d.e(string));
                            str6 = str3;
                            break;
                        case 3:
                            str3 = str6;
                            String[] strArrSplit = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i8 = 0; i8 < strArrSplit.length; i8++) {
                                iArr[i8] = Integer.parseInt(strArrSplit[i8]);
                            }
                            this.f[i4].put(str5, d.k(iArr, this.h));
                            str6 = str3;
                            break;
                        case 4:
                            str3 = str6;
                            String[] strArrSplit2 = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i9 = 0; i9 < strArrSplit2.length; i9++) {
                                jArr[i9] = Long.parseLong(strArrSplit2[i9]);
                            }
                            this.f[i4].put(str5, d.g(jArr, this.h));
                            str6 = str3;
                            break;
                        case 5:
                            str3 = str6;
                            String[] strArrSplit3 = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                            g[] gVarArr = new g[strArrSplit3.length];
                            int i10 = 0;
                            while (i10 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i10].split("/", i5);
                                gVarArr[i10] = new g((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[1]));
                                i10++;
                                i5 = -1;
                            }
                            this.f[i4].put(str5, d.i(gVarArr, this.h));
                            str6 = str3;
                            break;
                        case 6:
                        case 8:
                        case 11:
                        default:
                            str3 = str6;
                            if (f7030t) {
                                str6 = str3;
                                Log.d(str6, "Data format isn't one of expected formats: " + i);
                            } else {
                                str6 = str3;
                            }
                            break;
                        case 9:
                            str4 = str6;
                            String[] strArrSplit5 = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i11 = 0; i11 < strArrSplit5.length; i11++) {
                                iArr2[i11] = Integer.parseInt(strArrSplit5[i11]);
                            }
                            this.f[i4].put(str5, d.c(iArr2, this.h));
                            str6 = str4;
                            break;
                        case 10:
                            String[] strArrSplit6 = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                            g[] gVarArr2 = new g[strArrSplit6.length];
                            int i12 = 0;
                            while (i12 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i12].split("/", -1);
                                gVarArr2[i12] = new g((long) Double.parseDouble(strArrSplit7[c2]), (long) Double.parseDouble(strArrSplit7[i3]));
                                i12++;
                                str6 = str6;
                                i3 = 1;
                                c2 = 0;
                            }
                            str4 = str6;
                            this.f[i4].put(str5, d.d(gVarArr2, this.h));
                            str6 = str4;
                            break;
                        case 12:
                            String[] strArrSplit8 = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i13 = 0; i13 < strArrSplit8.length; i13++) {
                                dArr[i13] = Double.parseDouble(strArrSplit8[i13]);
                            }
                            this.f[i4].put(str5, d.b(dArr, this.h));
                            break;
                    }
                } else {
                    this.f[i4].remove(str5);
                }
            }
            i4++;
            i2 = 2;
            i3 = 1;
            c2 = 0;
        }
    }

    public String j(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarL = l(str);
        if (dVarL != null) {
            if (!j0.contains(str)) {
                return dVarL.n(this.h);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = dVarL.a;
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + dVarL.a);
                    return null;
                }
                g[] gVarArr = (g[]) dVarL.o(this.h);
                if (gVarArr != null && gVarArr.length == 3) {
                    return String.format("%02d:%02d:%02d", Integer.valueOf((int) (gVarArr[0].a / gVarArr[0].f7040b)), Integer.valueOf((int) (gVarArr[1].a / gVarArr[1].f7040b)), Integer.valueOf((int) (gVarArr[2].a / gVarArr[2].f7040b)));
                }
                Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(gVarArr));
                return null;
            }
            try {
                return Double.toString(dVarL.l(this.h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public int k(String str, int i) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarL = l(str);
        if (dVarL == null) {
            return i;
        }
        try {
            return dVarL.m(this.h);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public byte[] v() {
        int i = this.n;
        if (i == 6 || i == 7) {
            return w();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [android.content.res.AssetManager$AssetInputStream, java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    public byte[] w() throws Throwable {
        FileDescriptor fileDescriptor;
        ?? r1;
        Exception e2;
        FileDescriptor fileDescriptor2;
        ?? fileInputStream;
        ?? fileInputStream2;
        ?? r2 = 0;
        r2 = 0;
        if (!this.i) {
            return null;
        }
        ?? r3 = this.m;
        try {
            if (r3 != 0) {
                return r3;
            }
            try {
                if (this.c != null) {
                    r3 = this.c;
                    try {
                        if (!r3.markSupported()) {
                            Log.d("ExifInterface", "Cannot read thumbnail from inputstream without mark/reset support");
                            d(r3);
                            return null;
                        }
                        r3.reset();
                        fileInputStream2 = r3;
                        fileDescriptor2 = null;
                        fileInputStream = fileInputStream2;
                    } catch (Exception e3) {
                        e2 = e3;
                        fileDescriptor2 = null;
                        r1 = r3;
                        Log.d("ExifInterface", "Encountered exception while getting thumbnail", e2);
                        d(r1);
                        if (fileDescriptor2 != null) {
                            c(fileDescriptor2);
                        }
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        fileDescriptor = null;
                        r2 = r3;
                        d(r2);
                        if (fileDescriptor != null) {
                            c(fileDescriptor);
                        }
                        throw th;
                    }
                } else if (this.a != null) {
                    fileInputStream2 = new FileInputStream(this.a);
                    fileDescriptor2 = null;
                    fileInputStream = fileInputStream2;
                } else if (Build.VERSION.SDK_INT < 21 || this.f7032b == null) {
                    fileInputStream = 0;
                    fileDescriptor2 = null;
                } else {
                    FileDescriptor fileDescriptorB = f.b(this.f7032b);
                    try {
                        f.c(fileDescriptorB, 0, OsConstants.SEEK_SET);
                        fileDescriptor2 = fileDescriptorB;
                        fileInputStream = new FileInputStream(fileDescriptorB);
                    } catch (Exception e4) {
                        e2 = e4;
                        fileDescriptor2 = fileDescriptorB;
                        r1 = 0;
                        Log.d("ExifInterface", "Encountered exception while getting thumbnail", e2);
                        d(r1);
                        if (fileDescriptor2 != null) {
                            c(fileDescriptor2);
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileDescriptor = fileDescriptorB;
                        d(r2);
                        if (fileDescriptor != null) {
                            c(fileDescriptor);
                        }
                        throw th;
                    }
                }
                try {
                    if (fileInputStream == 0) {
                        throw new FileNotFoundException();
                    }
                    if (fileInputStream.skip(this.k + this.o) != this.k + this.o) {
                        throw new IOException("Corrupted image");
                    }
                    byte[] bArr = new byte[this.l];
                    if (fileInputStream.read(bArr) != this.l) {
                        throw new IOException("Corrupted image");
                    }
                    this.m = bArr;
                    d(fileInputStream);
                    if (fileDescriptor2 != null) {
                        c(fileDescriptor2);
                    }
                    return bArr;
                } catch (Exception e5) {
                    e2 = e5;
                    r1 = fileInputStream;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e2);
                    d(r1);
                    if (fileDescriptor2 != null) {
                        c(fileDescriptor2);
                    }
                    return null;
                }
            } catch (Exception e6) {
                r1 = 0;
                e2 = e6;
                fileDescriptor2 = null;
            } catch (Throwable th3) {
                th = th3;
                fileDescriptor = null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    static class e {
        public final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f7039b;
        public final int c;
        public final int d;

        e(String str, int i, int i2) {
            this.f7039b = str;
            this.a = i;
            this.c = i2;
            this.d = -1;
        }

        boolean a(int i) {
            int i2;
            int i3 = this.c;
            if (i3 == 7 || i == 7 || i3 == i || (i2 = this.d) == i) {
                return true;
            }
            if ((i3 == 4 || i2 == 4) && i == 3) {
                return true;
            }
            if ((this.c == 9 || this.d == 9) && i == 8) {
                return true;
            }
            return (this.c == 12 || this.d == 12) && i == 11;
        }

        e(String str, int i, int i2, int i3) {
            this.f7039b = str;
            this.a = i;
            this.c = i2;
            this.d = i3;
        }
    }

    public a(String str) throws Throwable {
        this.f = new HashMap[d0.length];
        this.g = new HashSet(d0.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            B(str);
            return;
        }
        throw new NullPointerException("filename cannot be null");
    }

    public a(InputStream inputStream) throws IOException {
        this(inputStream, 0);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    public a(InputStream inputStream, int i) throws IOException {
        this.f = new HashMap[d0.length];
        this.g = new HashSet(d0.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.a = null;
            if (i == 1) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
                if (!C(bufferedInputStream)) {
                    Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                    return;
                }
                this.f7033e = true;
                this.c = null;
                this.f7032b = null;
                inputStream = bufferedInputStream;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.c = (AssetManager.AssetInputStream) inputStream;
                this.f7032b = null;
            } else if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                if (J(fileInputStream.getFD())) {
                    this.c = null;
                    this.f7032b = fileInputStream.getFD();
                } else {
                    this.c = null;
                    this.f7032b = null;
                }
            } else {
                this.c = null;
                this.f7032b = null;
            }
            O(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }
}
