package t.a.b.a;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: compiled from: ResultReceiver.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();
    final boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Handler f7001b = null;
    t.a.b.a.a c;

    /* JADX INFO: compiled from: ResultReceiver.java */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i) {
            return new b[i];
        }
    }

    /* JADX INFO: renamed from: t.a.b.a.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ResultReceiver.java */
    class BinderC0428b extends t.a.b.a.a.AbstractBinderC0426a {
        BinderC0428b() {
        }

        @Override // t.a.b.a.a
        public void R1(int i, Bundle bundle) {
            b bVar = b.this;
            Handler handler = bVar.f7001b;
            if (handler != null) {
                handler.post(bVar.new c(i, bundle));
            } else {
                bVar.a(i, bundle);
            }
        }
    }

    /* JADX INFO: compiled from: ResultReceiver.java */
    class c implements Runnable {
        final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Bundle f7002b;

        c(int i, Bundle bundle) {
            this.a = i;
            this.f7002b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.a, this.f7002b);
        }
    }

    b(Parcel parcel) {
        this.c = t.a.b.a.a.AbstractBinderC0426a.j(parcel.readStrongBinder());
    }

    protected void a(int i, Bundle bundle) {
    }

    public void b(int i, Bundle bundle) {
        if (this.a) {
            Handler handler = this.f7001b;
            if (handler != null) {
                handler.post(new c(i, bundle));
                return;
            } else {
                a(i, bundle);
                return;
            }
        }
        t.a.b.a.a aVar = this.c;
        if (aVar != null) {
            try {
                aVar.R1(i, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            if (this.c == null) {
                this.c = new BinderC0428b();
            }
            parcel.writeStrongBinder(this.c.asBinder());
        }
    }
}
