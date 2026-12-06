package p1.c.a.c.d;

import android.content.Context;
import android.os.AsyncTask;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class b extends AsyncTask<Void, Void, Integer> {
    final /* synthetic */ Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a.InterfaceC0422a f6980b;

    b(Context context, a.InterfaceC0422a interfaceC0422a) {
        this.a = context;
        this.f6980b = interfaceC0422a;
    }

    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ Integer doInBackground(Void[] voidArr) {
        try {
            a.a(this.a);
            return 0;
        } catch (GooglePlayServicesNotAvailableException e2) {
            return Integer.valueOf(e2.a);
        } catch (GooglePlayServicesRepairableException e3) {
            return Integer.valueOf(e3.a());
        }
    }

    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ void onPostExecute(Integer num) {
        Integer num2 = num;
        if (num2.intValue() == 0) {
            this.f6980b.c();
        } else {
            this.f6980b.f(num2.intValue(), a.a.d(this.a, num2.intValue(), "pi"));
        }
    }
}
