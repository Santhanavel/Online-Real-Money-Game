package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.widget.RemoteViews;
import androidx.core.R$dimen;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class a {
        final Bundle a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f1159b;
        private final n[] c;
        private final n[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f1160e;
        boolean f;
        private final int g;
        private final boolean h;

        @Deprecated
        public int i;
        public CharSequence j;
        public PendingIntent k;

        /* JADX INFO: renamed from: androidx.core.app.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotificationCompat.java */
        public static final class C0030a {
            private final IconCompat a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final CharSequence f1161b;
            private final PendingIntent c;
            private boolean d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final Bundle f1162e;
            private ArrayList<n> f;
            private int g;
            private boolean h;
            private boolean i;

            public C0030a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false);
            }

            private void c() {
                if (this.i && this.c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            public C0030a a(n nVar) {
                if (this.f == null) {
                    this.f = new ArrayList<>();
                }
                if (nVar != null) {
                    this.f.add(nVar);
                }
                return this;
            }

            public a b() {
                c();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<n> arrayList3 = this.f;
                if (arrayList3 != null) {
                    for (n nVar : arrayList3) {
                        if (nVar.l()) {
                            arrayList.add(nVar);
                        } else {
                            arrayList2.add(nVar);
                        }
                    }
                }
                n[] nVarArr = arrayList.isEmpty() ? null : (n[]) arrayList.toArray(new n[arrayList.size()]);
                return new a(this.a, this.f1161b, this.c, this.f1162e, arrayList2.isEmpty() ? null : (n[]) arrayList2.toArray(new n[arrayList2.size()]), nVarArr, this.d, this.g, this.h, this.i);
            }

            public C0030a d(boolean z) {
                this.d = z;
                return this;
            }

            private C0030a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, n[] nVarArr, boolean z, int i, boolean z2, boolean z3) {
                this.d = true;
                this.h = true;
                this.a = iconCompat;
                this.f1161b = e.g(charSequence);
                this.c = pendingIntent;
                this.f1162e = bundle;
                this.f = nVarArr == null ? null : new ArrayList<>(Arrays.asList(nVarArr));
                this.d = z;
                this.g = i;
                this.h = z2;
                this.i = z3;
            }
        }

        public a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i != 0 ? IconCompat.d(null, "", i) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.k;
        }

        public boolean b() {
            return this.f1160e;
        }

        public n[] c() {
            return this.d;
        }

        public Bundle d() {
            return this.a;
        }

        public IconCompat e() {
            int i;
            if (this.f1159b == null && (i = this.i) != 0) {
                this.f1159b = IconCompat.d(null, "", i);
            }
            return this.f1159b;
        }

        public n[] f() {
            return this.c;
        }

        public int g() {
            return this.g;
        }

        public boolean h() {
            return this.f;
        }

        public CharSequence i() {
            return this.j;
        }

        public boolean j() {
            return this.h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, n[] nVarArr, n[] nVarArr2, boolean z, int i, boolean z2, boolean z3) {
            this.f = true;
            this.f1159b = iconCompat;
            if (iconCompat != null && iconCompat.j() == 2) {
                this.i = iconCompat.f();
            }
            this.j = e.g(charSequence);
            this.k = pendingIntent;
            this.a = bundle == null ? new Bundle() : bundle;
            this.c = nVarArr;
            this.d = nVarArr2;
            this.f1160e = z;
            this.g = i;
            this.f = z2;
            this.h = z3;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class b extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f1163e;
        private IconCompat f;
        private boolean g;

        /* JADX INFO: compiled from: NotificationCompat.java */
        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
                bigPictureStyle.bigLargeIcon(bitmap);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setSummaryText(charSequence);
            }
        }

        /* JADX INFO: renamed from: androidx.core.app.i$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotificationCompat.java */
        private static class C0031b {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        @Override // androidx.core.app.i.h
        public void b(androidx.core.app.h hVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigPictureStyle bigPictureStyleBigPicture = new Notification.BigPictureStyle(hVar.a()).setBigContentTitle(this.f1173b).bigPicture(this.f1163e);
                if (this.g) {
                    IconCompat iconCompat = this.f;
                    if (iconCompat == null) {
                        a.a(bigPictureStyleBigPicture, null);
                    } else if (Build.VERSION.SDK_INT >= 23) {
                        C0031b.a(bigPictureStyleBigPicture, this.f.s(hVar instanceof j ? ((j) hVar).f() : null));
                    } else if (iconCompat.j() == 1) {
                        a.a(bigPictureStyleBigPicture, this.f.e());
                    } else {
                        a.a(bigPictureStyleBigPicture, null);
                    }
                }
                if (this.d) {
                    a.b(bigPictureStyleBigPicture, this.c);
                }
            }
        }

        @Override // androidx.core.app.i.h
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public b h(Bitmap bitmap) {
            this.f = bitmap == null ? null : IconCompat.c(bitmap);
            this.g = true;
            return this;
        }

        public b i(Bitmap bitmap) {
            this.f1163e = bitmap;
            return this;
        }

        public b j(CharSequence charSequence) {
            this.f1173b = e.g(charSequence);
            return this;
        }

        public b k(CharSequence charSequence) {
            this.c = e.g(charSequence);
            this.d = true;
            return this;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class c extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence f1164e;

        @Override // androidx.core.app.i.h
        public void a(Bundle bundle) {
            super.a(bundle);
            if (Build.VERSION.SDK_INT < 21) {
                bundle.putCharSequence("android.bigText", this.f1164e);
            }
        }

        @Override // androidx.core.app.i.h
        public void b(androidx.core.app.h hVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(hVar.a()).setBigContentTitle(this.f1173b).bigText(this.f1164e);
                if (this.d) {
                    bigTextStyleBigText.setSummaryText(this.c);
                }
            }
        }

        @Override // androidx.core.app.i.h
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public c h(CharSequence charSequence) {
            this.f1164e = e.g(charSequence);
            return this;
        }

        public c i(CharSequence charSequence) {
            this.f1173b = e.g(charSequence);
            return this;
        }

        public c j(CharSequence charSequence) {
            this.c = e.g(charSequence);
            this.d = true;
            return this;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static final class d {

        /* JADX INFO: compiled from: NotificationCompat.java */
        private static class a {
            static Notification.BubbleMetadata a(d dVar) {
                if (dVar == null || dVar.f() == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder suppressNotification = new Notification.BubbleMetadata.Builder().setIcon(dVar.e().r()).setIntent(dVar.f()).setDeleteIntent(dVar.b()).setAutoExpandBubble(dVar.a()).setSuppressNotification(dVar.h());
                if (dVar.c() != 0) {
                    suppressNotification.setDesiredHeight(dVar.c());
                }
                if (dVar.d() != 0) {
                    suppressNotification.setDesiredHeightResId(dVar.d());
                }
                return suppressNotification.build();
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        private static class b {
            static Notification.BubbleMetadata a(d dVar) {
                if (dVar == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder builder = dVar.g() != null ? new Notification.BubbleMetadata.Builder(dVar.g()) : new Notification.BubbleMetadata.Builder(dVar.f(), dVar.e().r());
                builder.setDeleteIntent(dVar.b()).setAutoExpandBubble(dVar.a()).setSuppressNotification(dVar.h());
                if (dVar.c() != 0) {
                    builder.setDesiredHeight(dVar.c());
                }
                if (dVar.d() != 0) {
                    builder.setDesiredHeightResId(dVar.d());
                }
                return builder.build();
            }
        }

        public static Notification.BubbleMetadata i(d dVar) {
            if (dVar == null) {
                return null;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                return b.a(dVar);
            }
            if (i == 29) {
                return a.a(dVar);
            }
            return null;
        }

        public abstract boolean a();

        public abstract PendingIntent b();

        public abstract int c();

        public abstract int d();

        @SuppressLint({"InvalidNullConversion"})
        public abstract IconCompat e();

        @SuppressLint({"InvalidNullConversion"})
        public abstract PendingIntent f();

        public abstract String g();

        public abstract boolean h();
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class f extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList<CharSequence> f1169e = new ArrayList<>();

        @Override // androidx.core.app.i.h
        public void b(androidx.core.app.h hVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(hVar.a()).setBigContentTitle(this.f1173b);
                if (this.d) {
                    bigContentTitle.setSummaryText(this.c);
                }
                Iterator<CharSequence> it = this.f1169e.iterator();
                while (it.hasNext()) {
                    bigContentTitle.addLine(it.next());
                }
            }
        }

        @Override // androidx.core.app.i.h
        protected String c() {
            return "androidx.core.app.NotificationCompat$InboxStyle";
        }

        public f h(CharSequence charSequence) {
            if (charSequence != null) {
                this.f1169e.add(e.g(charSequence));
            }
            return this;
        }

        public f i(CharSequence charSequence) {
            this.f1173b = e.g(charSequence);
            return this;
        }

        public f j(CharSequence charSequence) {
            this.c = e.g(charSequence);
            this.d = true;
            return this;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class g extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<a> f1170e = new ArrayList();
        private final List<a> f = new ArrayList();
        private m g;
        private CharSequence h;
        private Boolean i;

        /* JADX INFO: compiled from: NotificationCompat.java */
        public static final class a {
            private final CharSequence a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f1171b;
            private final m c;
            private Bundle d = new Bundle();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private String f1172e;
            private Uri f;

            public a(CharSequence charSequence, long j, m mVar) {
                this.a = charSequence;
                this.f1171b = j;
                this.c = mVar;
            }

            static Bundle[] a(List<a> list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    bundleArr[i] = list.get(i).h();
                }
                return bundleArr;
            }

            private Bundle h() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.f1171b);
                m mVar = this.c;
                if (mVar != null) {
                    bundle.putCharSequence("sender", mVar.c());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable("sender_person", this.c.h());
                    } else {
                        bundle.putBundle("person", this.c.i());
                    }
                }
                String str = this.f1172e;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.d;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                return bundle;
            }

            public String b() {
                return this.f1172e;
            }

            public Uri c() {
                return this.f;
            }

            public m d() {
                return this.c;
            }

            public CharSequence e() {
                return this.a;
            }

            public long f() {
                return this.f1171b;
            }

            Notification.MessagingStyle.Message g() {
                Notification.MessagingStyle.Message message;
                m mVarD = d();
                if (Build.VERSION.SDK_INT >= 28) {
                    message = new Notification.MessagingStyle.Message(e(), f(), mVarD != null ? mVarD.h() : null);
                } else {
                    message = new Notification.MessagingStyle.Message(e(), f(), mVarD != null ? mVarD.c() : null);
                }
                if (b() != null) {
                    message.setData(b(), c());
                }
                return message;
            }
        }

        public g(m mVar) {
            if (TextUtils.isEmpty(mVar.c())) {
                throw new IllegalArgumentException("User's name must not be empty.");
            }
            this.g = mVar;
        }

        private a j() {
            for (int size = this.f1170e.size() - 1; size >= 0; size--) {
                a aVar = this.f1170e.get(size);
                if (aVar.d() != null && !TextUtils.isEmpty(aVar.d().c())) {
                    return aVar;
                }
            }
            if (this.f1170e.isEmpty()) {
                return null;
            }
            List<a> list = this.f1170e;
            return list.get(list.size() - 1);
        }

        private boolean k() {
            for (int size = this.f1170e.size() - 1; size >= 0; size--) {
                a aVar = this.f1170e.get(size);
                if (aVar.d() != null && aVar.d().c() == null) {
                    return true;
                }
            }
            return false;
        }

        private TextAppearanceSpan m(int i) {
            return new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null);
        }

        private CharSequence n(a aVar) {
            androidx.core.e.a aVarC = androidx.core.e.a.c();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z = Build.VERSION.SDK_INT >= 21;
            int iE = z ? -16777216 : -1;
            CharSequence charSequenceC = aVar.d() == null ? "" : aVar.d().c();
            if (TextUtils.isEmpty(charSequenceC)) {
                charSequenceC = this.g.c();
                if (z && this.a.e() != 0) {
                    iE = this.a.e();
                }
            }
            CharSequence charSequenceH = aVarC.h(charSequenceC);
            spannableStringBuilder.append(charSequenceH);
            spannableStringBuilder.setSpan(m(iE), spannableStringBuilder.length() - charSequenceH.length(), spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append(aVarC.h(aVar.e() != null ? aVar.e() : ""));
            return spannableStringBuilder;
        }

        @Override // androidx.core.app.i.h
        public void a(Bundle bundle) {
            super.a(bundle);
            bundle.putCharSequence("android.selfDisplayName", this.g.c());
            bundle.putBundle("android.messagingStyleUser", this.g.i());
            bundle.putCharSequence("android.hiddenConversationTitle", this.h);
            if (this.h != null && this.i.booleanValue()) {
                bundle.putCharSequence("android.conversationTitle", this.h);
            }
            if (!this.f1170e.isEmpty()) {
                bundle.putParcelableArray("android.messages", a.a(this.f1170e));
            }
            if (!this.f.isEmpty()) {
                bundle.putParcelableArray("android.messages.historic", a.a(this.f));
            }
            Boolean bool = this.i;
            if (bool != null) {
                bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
            }
        }

        @Override // androidx.core.app.i.h
        public void b(androidx.core.app.h hVar) {
            p(l());
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                Notification.MessagingStyle messagingStyle = i >= 28 ? new Notification.MessagingStyle(this.g.h()) : new Notification.MessagingStyle(this.g.c());
                Iterator<a> it = this.f1170e.iterator();
                while (it.hasNext()) {
                    messagingStyle.addMessage(it.next().g());
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    Iterator<a> it2 = this.f.iterator();
                    while (it2.hasNext()) {
                        messagingStyle.addHistoricMessage(it2.next().g());
                    }
                }
                if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                    messagingStyle.setConversationTitle(this.h);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    messagingStyle.setGroupConversation(this.i.booleanValue());
                }
                messagingStyle.setBuilder(hVar.a());
                return;
            }
            a aVarJ = j();
            if (this.h != null && this.i.booleanValue()) {
                hVar.a().setContentTitle(this.h);
            } else if (aVarJ != null) {
                hVar.a().setContentTitle("");
                if (aVarJ.d() != null) {
                    hVar.a().setContentTitle(aVarJ.d().c());
                }
            }
            if (aVarJ != null) {
                hVar.a().setContentText(this.h != null ? n(aVarJ) : aVarJ.e());
            }
            if (Build.VERSION.SDK_INT >= 16) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                boolean z = this.h != null || k();
                for (int size = this.f1170e.size() - 1; size >= 0; size--) {
                    a aVar = this.f1170e.get(size);
                    CharSequence charSequenceN = z ? n(aVar) : aVar.e();
                    if (size != this.f1170e.size() - 1) {
                        spannableStringBuilder.insert(0, (CharSequence) ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                    }
                    spannableStringBuilder.insert(0, charSequenceN);
                }
                new Notification.BigTextStyle(hVar.a()).setBigContentTitle(null).bigText(spannableStringBuilder);
            }
        }

        @Override // androidx.core.app.i.h
        protected String c() {
            return "androidx.core.app.NotificationCompat$MessagingStyle";
        }

        public g h(a aVar) {
            if (aVar != null) {
                this.f1170e.add(aVar);
                if (this.f1170e.size() > 25) {
                    this.f1170e.remove(0);
                }
            }
            return this;
        }

        public g i(CharSequence charSequence, long j, m mVar) {
            h(new a(charSequence, j, mVar));
            return this;
        }

        public boolean l() {
            e eVar = this.a;
            if (eVar != null && eVar.a.getApplicationInfo().targetSdkVersion < 28 && this.i == null) {
                return this.h != null;
            }
            Boolean bool = this.i;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public g o(CharSequence charSequence) {
            this.h = charSequence;
            return this;
        }

        public g p(boolean z) {
            this.i = Boolean.valueOf(z);
            return this;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static abstract class h {
        protected e a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CharSequence f1173b;
        CharSequence c;
        boolean d = false;

        public void a(Bundle bundle) {
            if (this.d) {
                bundle.putCharSequence("android.summaryText", this.c);
            }
            CharSequence charSequence = this.f1173b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strC = c();
            if (strC != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strC);
            }
        }

        public void b(androidx.core.app.h hVar) {
        }

        protected String c() {
            return null;
        }

        public RemoteViews d(androidx.core.app.h hVar) {
            return null;
        }

        public RemoteViews e(androidx.core.app.h hVar) {
            return null;
        }

        public RemoteViews f(androidx.core.app.h hVar) {
            return null;
        }

        public void g(e eVar) {
            if (this.a != eVar) {
                this.a = eVar;
                if (eVar != null) {
                    eVar.R(this);
                }
            }
        }
    }

    public static Bundle a(Notification notification) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            return notification.extras;
        }
        if (i >= 16) {
            return k.c(notification);
        }
        return null;
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class e {
        boolean A;
        boolean B;
        String C;
        Bundle D;
        int E;
        int F;
        Notification G;
        RemoteViews H;
        RemoteViews I;
        RemoteViews J;
        String K;
        int L;
        String M;
        androidx.core.content.c N;
        long O;
        int P;
        boolean Q;
        d R;
        Notification S;
        boolean T;
        Icon U;

        @Deprecated
        public ArrayList<String> V;
        public Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<a> f1165b;
        public ArrayList<m> c;
        ArrayList<a> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f1166e;
        CharSequence f;
        PendingIntent g;
        PendingIntent h;
        RemoteViews i;
        Bitmap j;
        CharSequence k;
        int l;
        int m;
        boolean n;
        boolean o;
        h p;
        CharSequence q;
        CharSequence r;
        CharSequence[] s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f1167t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f1168u;
        boolean v;
        String w;
        boolean x;
        String y;
        boolean z;

        public e(Context context, String str) {
            this.f1165b = new ArrayList<>();
            this.c = new ArrayList<>();
            this.d = new ArrayList<>();
            this.n = true;
            this.z = false;
            this.E = 0;
            this.F = 0;
            this.L = 0;
            this.P = 0;
            Notification notification = new Notification();
            this.S = notification;
            this.a = context;
            this.K = str;
            notification.when = System.currentTimeMillis();
            this.S.audioStreamType = -1;
            this.m = 0;
            this.V = new ArrayList<>();
            this.Q = true;
        }

        protected static CharSequence g(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private Bitmap h(Bitmap bitmap) {
            if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
                return bitmap;
            }
            Resources resources = this.a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.compat_notification_large_icon_max_width);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.compat_notification_large_icon_max_height);
            if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                return bitmap;
            }
            double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
            return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
        }

        private void x(int i, boolean z) {
            if (z) {
                Notification notification = this.S;
                notification.flags = i | notification.flags;
            } else {
                Notification notification2 = this.S;
                notification2.flags = (~i) & notification2.flags;
            }
        }

        public e A(int i) {
            this.P = i;
            return this;
        }

        public e B(boolean z) {
            this.x = z;
            return this;
        }

        public e C(Bitmap bitmap) {
            this.j = h(bitmap);
            return this;
        }

        public e D(int i, int i2, int i3) {
            Notification notification = this.S;
            notification.ledARGB = i;
            notification.ledOnMS = i2;
            notification.ledOffMS = i3;
            int i4 = (i2 == 0 || i3 == 0) ? 0 : 1;
            Notification notification2 = this.S;
            notification2.flags = i4 | (notification2.flags & (-2));
            return this;
        }

        public e E(boolean z) {
            this.z = z;
            return this;
        }

        public e F(int i) {
            this.l = i;
            return this;
        }

        public e G(boolean z) {
            x(2, z);
            return this;
        }

        public e H(boolean z) {
            x(8, z);
            return this;
        }

        public e I(int i) {
            this.m = i;
            return this;
        }

        public e J(int i, int i2, boolean z) {
            this.f1167t = i;
            this.f1168u = i2;
            this.v = z;
            return this;
        }

        public e K(CharSequence[] charSequenceArr) {
            this.s = charSequenceArr;
            return this;
        }

        public e L(String str) {
            this.M = str;
            return this;
        }

        public e M(boolean z) {
            this.n = z;
            return this;
        }

        public e N(int i) {
            this.S.icon = i;
            return this;
        }

        public e O(int i, int i2) {
            Notification notification = this.S;
            notification.icon = i;
            notification.iconLevel = i2;
            return this;
        }

        public e P(String str) {
            this.y = str;
            return this;
        }

        public e Q(Uri uri) {
            Notification notification = this.S;
            notification.sound = uri;
            notification.audioStreamType = -1;
            if (Build.VERSION.SDK_INT >= 21) {
                notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            }
            return this;
        }

        public e R(h hVar) {
            if (this.p != hVar) {
                this.p = hVar;
                if (hVar != null) {
                    hVar.g(this);
                }
            }
            return this;
        }

        public e S(CharSequence charSequence) {
            this.q = g(charSequence);
            return this;
        }

        public e T(CharSequence charSequence) {
            this.S.tickerText = g(charSequence);
            return this;
        }

        public e U(long j) {
            this.O = j;
            return this;
        }

        public e V(boolean z) {
            this.o = z;
            return this;
        }

        public e W(long[] jArr) {
            this.S.vibrate = jArr;
            return this;
        }

        public e X(int i) {
            this.F = i;
            return this;
        }

        public e Y(long j) {
            this.S.when = j;
            return this;
        }

        public e a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f1165b.add(new a(i, charSequence, pendingIntent));
            return this;
        }

        public e b(a aVar) {
            if (aVar != null) {
                this.f1165b.add(aVar);
            }
            return this;
        }

        public e c(Bundle bundle) {
            if (bundle != null) {
                Bundle bundle2 = this.D;
                if (bundle2 == null) {
                    this.D = new Bundle(bundle);
                } else {
                    bundle2.putAll(bundle);
                }
            }
            return this;
        }

        public Notification d() {
            return new j(this).c();
        }

        public int e() {
            return this.E;
        }

        public Bundle f() {
            if (this.D == null) {
                this.D = new Bundle();
            }
            return this.D;
        }

        public e i(boolean z) {
            x(16, z);
            return this;
        }

        public e j(int i) {
            this.L = i;
            return this;
        }

        public e k(String str) {
            this.C = str;
            return this;
        }

        public e l(String str) {
            this.K = str;
            return this;
        }

        public e m(boolean z) {
            f().putBoolean("android.chronometerCountDown", z);
            return this;
        }

        public e n(int i) {
            this.E = i;
            return this;
        }

        public e o(boolean z) {
            this.A = z;
            this.B = true;
            return this;
        }

        public e p(PendingIntent pendingIntent) {
            this.g = pendingIntent;
            return this;
        }

        public e q(CharSequence charSequence) {
            this.f = g(charSequence);
            return this;
        }

        public e r(CharSequence charSequence) {
            this.f1166e = g(charSequence);
            return this;
        }

        public e s(RemoteViews remoteViews) {
            this.I = remoteViews;
            return this;
        }

        public e t(RemoteViews remoteViews) {
            this.H = remoteViews;
            return this;
        }

        public e u(int i) {
            Notification notification = this.S;
            notification.defaults = i;
            if ((i & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e v(PendingIntent pendingIntent) {
            this.S.deleteIntent = pendingIntent;
            return this;
        }

        public e w(Bundle bundle) {
            this.D = bundle;
            return this;
        }

        public e y(PendingIntent pendingIntent, boolean z) {
            this.h = pendingIntent;
            x(128, z);
            return this;
        }

        public e z(String str) {
            this.w = str;
            return this;
        }

        @Deprecated
        public e(Context context) {
            this(context, null);
        }
    }
}
