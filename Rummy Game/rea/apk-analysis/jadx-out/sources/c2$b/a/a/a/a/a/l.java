package c2$b.a.a.a.a.a;

import android.os.Bundle;
import android.os.Parcel;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class l {

    public interface a<T> {
        void a(T t2);
    }

    public static Bundle a(byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(l.class.getClassLoader());
        parcelObtain.recycle();
        return (Bundle) Objects.requireNonNull(bundle);
    }

    public static byte[] b(Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
