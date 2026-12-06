package androidx.browser.customtabs;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.f;
import java.util.ArrayList;

/* JADX INFO: compiled from: CustomTabsIntent.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final Intent a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f1111b;

    /* JADX INFO: renamed from: androidx.browser.customtabs.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CustomTabsIntent.java */
    public static final class C0022a {
        private final Intent a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList<Bundle> f1112b;
        private Bundle c;
        private ArrayList<Bundle> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f1113e;

        public C0022a() {
            this(null);
        }

        public a a() {
            ArrayList<Bundle> arrayList = this.f1112b;
            if (arrayList != null) {
                this.a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.d;
            if (arrayList2 != null) {
                this.a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f1113e);
            return new a(this.a, this.c);
        }

        public C0022a b(int i) {
            this.a.putExtra("android.support.customtabs.extra.TOOLBAR_COLOR", i);
            return this;
        }

        public C0022a(b bVar) {
            Intent intent = new Intent("android.intent.action.VIEW");
            this.a = intent;
            this.f1112b = null;
            this.c = null;
            this.d = null;
            this.f1113e = true;
            if (bVar != null) {
                intent.setPackage(bVar.b().getPackageName());
            }
            Bundle bundle = new Bundle();
            f.b(bundle, "android.support.customtabs.extra.SESSION", bVar != null ? bVar.a() : null);
            this.a.putExtras(bundle);
        }
    }

    a(Intent intent, Bundle bundle) {
        this.a = intent;
        this.f1111b = bundle;
    }

    public void a(Context context, Uri uri) {
        this.a.setData(uri);
        androidx.core.content.b.k(context, this.a, this.f1111b);
    }
}
