package androidx.core.app;

import android.app.RemoteInput;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: RemoteInput.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f1190b;
    private final CharSequence[] c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1191e;
    private final Bundle f;
    private final Set<String> g;

    /* JADX INFO: compiled from: RemoteInput.java */
    public static final class a {
        private final String a;
        private CharSequence d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence[] f1193e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<String> f1192b = new HashSet();
        private final Bundle c = new Bundle();
        private boolean f = true;
        private int g = 0;

        public a(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Result key can't be null");
            }
            this.a = str;
        }

        public n a() {
            return new n(this.a, this.d, this.f1193e, this.f, this.g, this.c, this.f1192b);
        }

        public a b(boolean z) {
            this.f = z;
            return this;
        }

        public a c(CharSequence[] charSequenceArr) {
            this.f1193e = charSequenceArr;
            return this;
        }

        public a d(int i) {
            this.g = i;
            return this;
        }

        public a e(CharSequence charSequence) {
            this.d = charSequence;
            return this;
        }
    }

    n(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z, int i, Bundle bundle, Set<String> set) {
        this.a = str;
        this.f1190b = charSequence;
        this.c = charSequenceArr;
        this.d = z;
        this.f1191e = i;
        this.f = bundle;
        this.g = set;
        if (g() == 2 && !c()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    static RemoteInput a(n nVar) {
        Set<String> setD;
        RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(nVar.j()).setLabel(nVar.i()).setChoices(nVar.e()).setAllowFreeFormInput(nVar.c()).addExtras(nVar.h());
        if (Build.VERSION.SDK_INT >= 26 && (setD = nVar.d()) != null) {
            Iterator<String> it = setD.iterator();
            while (it.hasNext()) {
                builderAddExtras.setAllowDataType(it.next(), true);
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            builderAddExtras.setEditChoicesBeforeSending(nVar.g());
        }
        return builderAddExtras.build();
    }

    static RemoteInput[] b(n[] nVarArr) {
        if (nVarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[nVarArr.length];
        for (int i = 0; i < nVarArr.length; i++) {
            remoteInputArr[i] = a(nVarArr[i]);
        }
        return remoteInputArr;
    }

    private static Intent f(Intent intent) {
        ClipData clipData = intent.getClipData();
        if (clipData == null) {
            return null;
        }
        ClipDescription description = clipData.getDescription();
        if (description.hasMimeType("text/vnd.android.intent") && description.getLabel().toString().contentEquals("android.remoteinput.results")) {
            return clipData.getItemAt(0).getIntent();
        }
        return null;
    }

    public static Bundle k(Intent intent) {
        Intent intentF;
        int i = Build.VERSION.SDK_INT;
        if (i >= 20) {
            return RemoteInput.getResultsFromIntent(intent);
        }
        if (i < 16 || (intentF = f(intent)) == null) {
            return null;
        }
        return (Bundle) intentF.getExtras().getParcelable("android.remoteinput.resultsData");
    }

    public boolean c() {
        return this.d;
    }

    public Set<String> d() {
        return this.g;
    }

    public CharSequence[] e() {
        return this.c;
    }

    public int g() {
        return this.f1191e;
    }

    public Bundle h() {
        return this.f;
    }

    public CharSequence i() {
        return this.f1190b;
    }

    public String j() {
        return this.a;
    }

    public boolean l() {
        return (c() || (e() != null && e().length != 0) || d() == null || d().isEmpty()) ? false : true;
    }
}
