package p1.c.a.c.c;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<b> CREATOR = new o();
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DataHolder f6974b;
    private ParcelFileDescriptor c;
    private long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f6975e;
    private byte[] f;
    private File g;

    public b() {
        this(null, null, null, 0L, null);
    }

    public b(String str, DataHolder dataHolder, ParcelFileDescriptor parcelFileDescriptor, long j, byte[] bArr) {
        this.a = str;
        this.f6974b = dataHolder;
        this.c = parcelFileDescriptor;
        this.d = j;
        this.f6975e = bArr;
    }

    private final FileOutputStream i0() throws Throwable {
        Throwable th;
        File fileCreateTempFile;
        File file = this.g;
        if (file == null) {
            return null;
        }
        try {
            fileCreateTempFile = File.createTempFile("xlb", ".tmp", file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                this.c = ParcelFileDescriptor.open(fileCreateTempFile, 268435456);
                if (fileCreateTempFile != null) {
                    fileCreateTempFile.delete();
                }
                return fileOutputStream;
            } catch (IOException unused) {
                if (fileCreateTempFile != null) {
                    fileCreateTempFile.delete();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                if (fileCreateTempFile != null) {
                    fileCreateTempFile.delete();
                }
                throw th;
            }
        } catch (IOException unused2) {
            fileCreateTempFile = null;
        } catch (Throwable th3) {
            th = th3;
            fileCreateTempFile = null;
        }
    }

    private static void j0(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    public DataHolder G() {
        return this.f6974b;
    }

    public ParcelFileDescriptor H() {
        return this.c;
    }

    public long L() {
        return this.d;
    }

    public String T() {
        return this.a;
    }

    public byte[] a0() {
        return this.f6975e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        boolean z;
        FileOutputStream fileOutputStreamI0;
        if (this.c != null || this.f == null || (fileOutputStreamI0 = i0()) == null) {
            z = false;
        } else {
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(fileOutputStreamI0));
            try {
                dataOutputStream.writeInt(this.f.length);
                dataOutputStream.write(this.f);
                j0(dataOutputStream);
                z = true;
            } catch (IOException unused) {
                j0(dataOutputStream);
                z = false;
            } catch (Throwable th) {
                j0(dataOutputStream);
                throw th;
            }
        }
        if (z) {
            i |= 1;
        }
        o.a(this, parcel, i);
        this.c = null;
    }
}
