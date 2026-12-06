package app.notifee.core;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.TypedValue;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class b1 {
    public static ExecutorService a = Executors.newCachedThreadPool();

    public static Bundle a(NotificationChannel notificationChannel) {
        String strReplace = null;
        if (notificationChannel == null || Build.VERSION.SDK_INT < 26) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", notificationChannel.getId());
        bundle.putString("name", notificationChannel.getName().toString());
        bundle.putBoolean("badge", notificationChannel.canShowBadge());
        bundle.putBoolean("bypassDnd", notificationChannel.canBypassDnd());
        if (notificationChannel.getDescription() != null) {
            bundle.putString("description", notificationChannel.getDescription());
        }
        if (notificationChannel.getGroup() != null) {
            bundle.putString("groupId", notificationChannel.getGroup());
        }
        bundle.putInt("importance", notificationChannel.getImportance());
        bundle.putBoolean("lights", notificationChannel.shouldShowLights());
        bundle.putBoolean("vibration", notificationChannel.shouldVibrate());
        bundle.putBoolean("blocked", notificationChannel.getImportance() == 0);
        if (notificationChannel.getSound() != null) {
            bundle.putString("soundURI", notificationChannel.getSound().toString());
            Uri sound = notificationChannel.getSound();
            if (sound != null && sound.toString().contains("android.resource")) {
                String lastPathSegment = sound.getLastPathSegment();
                try {
                    int iIntValue = Integer.valueOf(lastPathSegment).intValue();
                    Logger.e("ResourceUtils", "Loaded sound by resource id. New app builds will fail to play sound. Create a new channel to resolve. Issue #341");
                    if (iIntValue != 0) {
                        TypedValue typedValue = new TypedValue();
                        c2$b.a.a.a.a.a.e.a.getResources().getValue(iIntValue, typedValue, true);
                        CharSequence charSequence = typedValue.string;
                        if (charSequence != null || charSequence.length() > 0) {
                            strReplace = charSequence.toString().replace("res/raw/", "");
                        }
                    }
                } catch (NumberFormatException unused) {
                    strReplace = lastPathSegment;
                }
            }
            if (strReplace != null) {
                bundle.putString("sound", strReplace);
            }
        }
        if (notificationChannel.getLightColor() != 0) {
            int lightColor = notificationChannel.getLightColor();
            String str = c2$b.a.a.a.a.a.d.a.get(Integer.valueOf(lightColor));
            if (str == null) {
                str = "#" + Integer.toHexString(lightColor).substring(2);
            }
            bundle.putString("lightColor", str);
        }
        long[] vibrationPattern = notificationChannel.getVibrationPattern();
        if (vibrationPattern != null && vibrationPattern.length > 0) {
            try {
                int[] iArr = new int[vibrationPattern.length];
                for (int i = 0; i < vibrationPattern.length; i++) {
                    iArr[i] = (int) vibrationPattern[i];
                }
                bundle.putIntArray("vibrationPattern", iArr);
            } catch (Exception e2) {
                Logger.e("ChannelManager", "Unable to convert Vibration Pattern to Channel Bundle", e2);
            }
        }
        int lockscreenVisibility = notificationChannel.getLockscreenVisibility();
        if (lockscreenVisibility != -1000) {
            bundle.putInt("visibility", lockscreenVisibility);
        }
        return bundle;
    }

    public static Bundle b(NotificationChannelGroup notificationChannelGroup) {
        if (notificationChannelGroup == null || Build.VERSION.SDK_INT < 26) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", notificationChannelGroup.getId());
        bundle.putString("name", notificationChannelGroup.getName().toString());
        List<NotificationChannel> channels = notificationChannelGroup.getChannels();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(channels.size());
        Iterator<NotificationChannel> it = channels.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        bundle.putParcelableArrayList("channels", arrayList);
        if (Build.VERSION.SDK_INT >= 28) {
            bundle.putBoolean("blocked", notificationChannelGroup.isBlocked());
            bundle.putString("description", notificationChannelGroup.getDescription());
        } else {
            bundle.putBoolean("blocked", false);
        }
        return bundle;
    }

    public static Task<List<Bundle>> c() {
        return com.google.android.gms.tasks.h.d(a, new Callable() { // from class: app.notifee.core.w0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return b1.o();
            }
        });
    }

    public static Task<Bundle> d(final String str) {
        return com.google.android.gms.tasks.h.d(a, new Callable() { // from class: app.notifee.core.j0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return b1.s(str);
            }
        });
    }

    public static Task<Void> e(final List<c2$b.a.a.a.a.a.b> list) {
        return com.google.android.gms.tasks.h.d(a, new Callable() { // from class: app.notifee.core.k0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return b1.n(list);
            }
        });
    }

    public static Task<Void> f(final c2$b.a.a.a.a.a.b bVar) {
        return com.google.android.gms.tasks.h.d(a, new Callable() { // from class: app.notifee.core.h0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return b1.k(bVar);
            }
        });
    }

    public static Task<Void> g(final c2$b.a.a.a.a.a.c cVar) {
        return com.google.android.gms.tasks.h.d(a, new Callable() { // from class: app.notifee.core.m0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return b1.l(cVar);
            }
        });
    }

    public static Task<List<Bundle>> h() {
        return com.google.android.gms.tasks.h.d(a, new Callable() { // from class: app.notifee.core.z
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return b1.r();
            }
        });
    }

    public static Task<Bundle> i(final String str) {
        return com.google.android.gms.tasks.h.d(a, new Callable() { // from class: app.notifee.core.v0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return b1.t(str);
            }
        });
    }

    public static Task<Void> j(final List<c2$b.a.a.a.a.a.c> list) {
        return com.google.android.gms.tasks.h.d(a, new Callable() { // from class: app.notifee.core.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return b1.q(list);
            }
        });
    }

    public static Void k(c2$b.a.a.a.a.a.b bVar) throws Exception {
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return null;
        }
        NotificationChannelGroup notificationChannelGroup = new NotificationChannelGroup((String) Objects.requireNonNull(bVar.a.getString("id")), (String) Objects.requireNonNull(bVar.a.getString("name")));
        if (i >= 28 && bVar.a.getString("description") != null) {
            notificationChannelGroup.setDescription(bVar.a.getString("description"));
        }
        androidx.core.app.l.i(c2$b.a.a.a.a.a.e.a).f(notificationChannelGroup);
        return null;
    }

    public static Void l(c2$b.a.a.a.a.a.c cVar) throws Exception {
        long[] jArr;
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        NotificationChannel notificationChannel = new NotificationChannel((String) Objects.requireNonNull(cVar.a.getString("id")), (String) Objects.requireNonNull(cVar.a.getString("name")), (cVar.a.containsKey("importance") ? Integer.valueOf((int) cVar.a.getDouble("importance")) : 3).intValue());
        notificationChannel.setShowBadge(Boolean.valueOf(cVar.a.getBoolean("badge", true)).booleanValue());
        notificationChannel.setBypassDnd(Boolean.valueOf(cVar.a.getBoolean("bypassDnd", false)).booleanValue());
        notificationChannel.setDescription(cVar.a.getString("description"));
        notificationChannel.setGroup(cVar.a.getString("groupId"));
        notificationChannel.enableLights(Boolean.valueOf(cVar.a.getBoolean("lights", true)).booleanValue());
        if (cVar.a() != null) {
            notificationChannel.setLightColor(cVar.a().intValue());
        }
        notificationChannel.setLockscreenVisibility(cVar.a.containsKey("visibility") ? (int) cVar.a.getDouble("visibility") : 0);
        notificationChannel.enableVibration(Boolean.valueOf(cVar.a.getBoolean("vibration", true)).booleanValue());
        if (cVar.a.containsKey("vibrationPattern")) {
            ArrayList arrayList = (ArrayList) Objects.requireNonNull(cVar.a.getParcelableArrayList("vibrationPattern"));
            long[] jArr2 = new long[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                jArr2[i] = ((Integer) arrayList.get(i)).longValue();
            }
            jArr = jArr2;
        } else {
            jArr = new long[0];
        }
        if (jArr.length > 0) {
            notificationChannel.setVibrationPattern(jArr);
        }
        if ((!cVar.a.containsKey("sound") ? null : cVar.a.getString("sound")) != null) {
            Uri uriE = c2$b.a.a.a.a.a.n.e(!cVar.a.containsKey("sound") ? null : cVar.a.getString("sound"));
            if (uriE != null) {
                notificationChannel.setSound(uriE, new AudioAttributes.Builder().setUsage(5).setContentType(4).build());
            } else {
                Logger.w("ChannelManager", "Unable to retrieve sound for channel, sound was specified as: " + notificationChannel.getSound());
            }
        } else {
            notificationChannel.setSound(null, null);
        }
        androidx.core.app.l.i(c2$b.a.a.a.a.a.e.a).e(notificationChannel);
        return null;
    }

    public static Task<Boolean> m(final String str) {
        return com.google.android.gms.tasks.h.d(a, new Callable() { // from class: app.notifee.core.t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return b1.u(str);
            }
        });
    }

    public static /* synthetic */ Void n(List list) throws Exception {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.tasks.h.a(f((c2$b.a.a.a.a.a.b) it.next()));
        }
        return null;
    }

    public static List o() throws Exception {
        List<NotificationChannelGroup> listM = androidx.core.app.l.i(c2$b.a.a.a.a.a.e.a).m();
        if (listM.size() == 0 || Build.VERSION.SDK_INT < 26) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(listM.size());
        Iterator<NotificationChannelGroup> it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(b(it.next()));
        }
        return arrayList;
    }

    public static Task<Boolean> p(final String str) {
        return com.google.android.gms.tasks.h.d(a, new Callable() { // from class: app.notifee.core.e0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return b1.v(str);
            }
        });
    }

    public static /* synthetic */ Void q(List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.tasks.h.a(g((c2$b.a.a.a.a.a.c) it.next()));
        }
        return null;
    }

    public static List r() throws Exception {
        List<NotificationChannel> listN = androidx.core.app.l.i(c2$b.a.a.a.a.a.e.a).n();
        if (listN.size() == 0 || Build.VERSION.SDK_INT < 26) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(listN.size());
        Iterator<NotificationChannel> it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public static Bundle s(String str) throws Exception {
        return a(androidx.core.app.l.i(c2$b.a.a.a.a.a.e.a).k(str));
    }

    public static Bundle t(String str) throws Exception {
        return b(androidx.core.app.l.i(c2$b.a.a.a.a.a.e.a).l(str));
    }

    public static Boolean u(String str) throws Exception {
        if (Build.VERSION.SDK_INT < 26) {
            return Boolean.FALSE;
        }
        NotificationChannel notificationChannelK = androidx.core.app.l.i(c2$b.a.a.a.a.a.e.a).k(str);
        if (notificationChannelK == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(notificationChannelK.getImportance() == 0);
    }

    public static Boolean v(String str) throws Exception {
        if (Build.VERSION.SDK_INT < 26) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(androidx.core.app.l.i(c2$b.a.a.a.a.a.e.a).k(str) != null);
    }
}
