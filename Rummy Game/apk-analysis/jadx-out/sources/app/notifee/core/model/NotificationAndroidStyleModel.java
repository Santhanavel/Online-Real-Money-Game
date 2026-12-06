package app.notifee.core.model;

import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.core.app.i;
import androidx.core.app.m;
import androidx.core.graphics.drawable.IconCompat;
import app.notifee.core.Logger;
import c2$b.a.a.a.a.a.n;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.h;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class NotificationAndroidStyleModel {
    private static final String TAG = "NotificationAndroidStyle";
    private Bundle mNotificationAndroidStyleBundle;

    private NotificationAndroidStyleModel(Bundle bundle) {
        this.mNotificationAndroidStyleBundle = bundle;
    }

    static /* synthetic */ m c(Bundle bundle) throws Exception {
        m.a aVar = new m.a();
        aVar.f(bundle.getString("name"));
        if (bundle.containsKey("id")) {
            aVar.e(bundle.getString("id"));
        }
        if (bundle.containsKey("bot")) {
            aVar.b(bundle.getBoolean("bot"));
        }
        if (bundle.containsKey("important")) {
            aVar.d(bundle.getBoolean("important"));
        }
        if (bundle.containsKey("icon")) {
            String str = (String) Objects.requireNonNull(bundle.getString("icon"));
            Bitmap bitmap = null;
            try {
                bitmap = (Bitmap) h.b(n.b(str), 10L, TimeUnit.SECONDS);
            } catch (TimeoutException e2) {
                Logger.e(TAG, "Timeout occurred whilst trying to retrieve a person icon: " + str, (Exception) e2);
            } catch (Exception e3) {
                Logger.e(TAG, "An error occurred whilst trying to retrieve a person icon: " + str, e3);
            }
            if (bitmap != null) {
                aVar.c(IconCompat.b(bitmap));
            }
        }
        if (bundle.containsKey("uri")) {
            aVar.g(bundle.getString("uri"));
        }
        return aVar.a();
    }

    public static NotificationAndroidStyleModel fromBundle(Bundle bundle) {
        return new NotificationAndroidStyleModel(bundle);
    }

    private Task<i.h> getBigPictureStyleTask(Executor executor) {
        return h.d(executor, new Callable() { // from class: app.notifee.core.model.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a();
            }
        });
    }

    private i.c getBigTextStyle() {
        i.c cVar = new i.c();
        if (this.mNotificationAndroidStyleBundle.containsKey("text")) {
            cVar.h(androidx.core.e.b.a(this.mNotificationAndroidStyleBundle.getString("text"), 0));
        }
        if (this.mNotificationAndroidStyleBundle.containsKey("title")) {
            cVar.i(androidx.core.e.b.a(this.mNotificationAndroidStyleBundle.getString("title"), 0));
        }
        if (this.mNotificationAndroidStyleBundle.containsKey("summary")) {
            cVar.j(androidx.core.e.b.a(this.mNotificationAndroidStyleBundle.getString("summary"), 0));
        }
        return cVar;
    }

    private i.f getInboxStyle() {
        i.f fVar = new i.f();
        if (this.mNotificationAndroidStyleBundle.containsKey("title")) {
            fVar.i(androidx.core.e.b.a(this.mNotificationAndroidStyleBundle.getString("title"), 0));
        }
        if (this.mNotificationAndroidStyleBundle.containsKey("summary")) {
            fVar.j(androidx.core.e.b.a(this.mNotificationAndroidStyleBundle.getString("summary"), 0));
        }
        ArrayList<String> stringArrayList = this.mNotificationAndroidStyleBundle.getStringArrayList("lines");
        for (int i = 0; i < ((ArrayList) Objects.requireNonNull(stringArrayList)).size(); i++) {
            fVar.h(androidx.core.e.b.a(stringArrayList.get(i), 0));
        }
        return fVar;
    }

    private Task<i.h> getMessagingStyleTask(final Executor executor) {
        return h.d(executor, new Callable() { // from class: app.notifee.core.model.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b(executor);
            }
        });
    }

    private static Task<m> getPerson(Executor executor, final Bundle bundle) {
        return h.d(executor, new Callable() { // from class: app.notifee.core.model.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return NotificationAndroidStyleModel.c(bundle);
            }
        });
    }

    public i.h a() throws Exception {
        String string;
        Bitmap bitmap;
        i.b bVar = new i.b();
        Bitmap bitmap2 = null;
        if (this.mNotificationAndroidStyleBundle.containsKey("picture")) {
            String str = (String) Objects.requireNonNull(this.mNotificationAndroidStyleBundle.getString("picture"));
            try {
                bitmap = (Bitmap) h.b(n.b(str), 10L, TimeUnit.SECONDS);
            } catch (TimeoutException e2) {
                Logger.e(TAG, "Timeout occurred whilst trying to retrieve a big picture style image: " + str, (Exception) e2);
                bitmap = null;
            } catch (Exception e3) {
                Logger.e(TAG, "An error occurred whilst trying to retrieve a big picture style image: " + str, e3);
                bitmap = null;
            }
            if (bitmap != null) {
                bVar.i(bitmap);
            }
        }
        if (this.mNotificationAndroidStyleBundle.containsKey("largeIcon")) {
            string = this.mNotificationAndroidStyleBundle.getString("largeIcon");
            if (string == null) {
                bVar.h(null);
            }
        } else {
            string = null;
        }
        if (string != null) {
            try {
                bitmap2 = (Bitmap) h.b(n.b(string), 10L, TimeUnit.SECONDS);
            } catch (TimeoutException e4) {
                Logger.e(TAG, "Timeout occurred whilst trying to retrieve a big picture style large icon: " + string, (Exception) e4);
            } catch (Exception e5) {
                Logger.e(TAG, "An error occurred whilst trying to retrieve a big picture style large icon: " + string, e5);
            }
            if (bitmap2 != null) {
                bVar.h(bitmap2);
            }
        }
        if (this.mNotificationAndroidStyleBundle.containsKey("title")) {
            bVar.j(androidx.core.e.b.a(this.mNotificationAndroidStyleBundle.getString("title"), 0));
        }
        if (this.mNotificationAndroidStyleBundle.containsKey("summary")) {
            bVar.k(androidx.core.e.b.a(this.mNotificationAndroidStyleBundle.getString("summary"), 0));
        }
        return bVar;
    }

    public i.h b(Executor executor) throws Exception {
        i.g gVar = new i.g((m) h.b(getPerson(executor, (Bundle) Objects.requireNonNull(this.mNotificationAndroidStyleBundle.getBundle("person"))), 20L, TimeUnit.SECONDS));
        if (this.mNotificationAndroidStyleBundle.containsKey("title")) {
            gVar.o(androidx.core.e.b.a(this.mNotificationAndroidStyleBundle.getString("title"), 0));
        }
        if (this.mNotificationAndroidStyleBundle.containsKey("group")) {
            gVar.p(this.mNotificationAndroidStyleBundle.getBoolean("group"));
        }
        ArrayList parcelableArrayList = this.mNotificationAndroidStyleBundle.getParcelableArrayList("messages");
        for (int i = 0; i < ((ArrayList) Objects.requireNonNull(parcelableArrayList)).size(); i++) {
            Bundle bundle = (Bundle) parcelableArrayList.get(i);
            m mVar = null;
            long j = (long) bundle.getDouble(PaymentConstants.TIMESTAMP);
            if (bundle.containsKey("person")) {
                mVar = (m) h.b(getPerson(executor, (Bundle) Objects.requireNonNull(bundle.getBundle("person"))), 20L, TimeUnit.SECONDS);
            }
            gVar.i(androidx.core.e.b.a(bundle.getString("text"), 0), j, mVar);
        }
        return gVar;
    }

    public Task<i.h> getStyleTask(Executor executor) {
        int i = (int) this.mNotificationAndroidStyleBundle.getDouble("type");
        if (i == 0) {
            return getBigPictureStyleTask(executor);
        }
        if (i == 1) {
            return h.f(getBigTextStyle());
        }
        if (i == 2) {
            return h.f(getInboxStyle());
        }
        if (i != 3) {
            return null;
        }
        return getMessagingStyleTask(executor);
    }

    public Bundle toBundle() {
        return (Bundle) this.mNotificationAndroidStyleBundle.clone();
    }
}
