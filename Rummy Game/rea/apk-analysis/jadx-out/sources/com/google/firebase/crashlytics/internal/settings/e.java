package com.google.firebase.crashlytics.internal.settings;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import com.google.firebase.crashlytics.internal.common.f0;
import com.google.firebase.crashlytics.internal.common.u;
import com.google.firebase.crashlytics.internal.common.v;
import com.google.firebase.crashlytics.internal.common.y;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingsController.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements h {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f4653b;
    private final f c;
    private final u d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.settings.a f4654e;
    private final j f;
    private final v g;
    private final AtomicReference<d> h = new AtomicReference<>();
    private final AtomicReference<com.google.android.gms.tasks.f<d>> i = new AtomicReference<>(new com.google.android.gms.tasks.f());

    /* JADX INFO: compiled from: SettingsController.java */
    class a implements com.google.android.gms.tasks.e<Void, Void> {
        a() {
        }

        @Override // com.google.android.gms.tasks.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Task<Void> a(Void r5) throws Exception {
            JSONObject jSONObjectA = e.this.f.a(e.this.f4653b, true);
            if (jSONObjectA != null) {
                d dVarB = e.this.c.b(jSONObjectA);
                e.this.f4654e.c(dVarB.c, jSONObjectA);
                e.this.q(jSONObjectA, "Loaded settings: ");
                e eVar = e.this;
                eVar.r(eVar.f4653b.f);
                e.this.h.set(dVarB);
                ((com.google.android.gms.tasks.f) e.this.i.get()).e(dVarB);
            }
            return com.google.android.gms.tasks.h.f(null);
        }
    }

    e(Context context, i iVar, u uVar, f fVar, com.google.firebase.crashlytics.internal.settings.a aVar, j jVar, v vVar) {
        this.a = context;
        this.f4653b = iVar;
        this.d = uVar;
        this.c = fVar;
        this.f4654e = aVar;
        this.f = jVar;
        this.g = vVar;
        this.h.set(b.b(uVar));
    }

    public static e l(Context context, String str, y yVar, com.google.firebase.crashlytics.h.k.b bVar, String str2, String str3, com.google.firebase.crashlytics.h.l.f fVar, v vVar) {
        String strG = yVar.g();
        f0 f0Var = new f0();
        return new e(context, new i(str, yVar.h(), yVar.i(), yVar.j(), yVar, CommonUtils.h(CommonUtils.n(context), str, str3, str2), str3, str2, DeliveryMechanism.determineFrom(strG).getId()), f0Var, new f(f0Var), new com.google.firebase.crashlytics.internal.settings.a(fVar), new c(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), bVar), vVar);
    }

    private d m(SettingsCacheBehavior settingsCacheBehavior) throws Throwable {
        d dVar = null;
        try {
            if (!SettingsCacheBehavior.SKIP_CACHE_LOOKUP.equals(settingsCacheBehavior)) {
                JSONObject jSONObjectB = this.f4654e.b();
                if (jSONObjectB != null) {
                    d dVarB = this.c.b(jSONObjectB);
                    if (dVarB != null) {
                        q(jSONObjectB, "Loaded cached settings: ");
                        long currentTimeMillis = this.d.getCurrentTimeMillis();
                        if (SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION.equals(settingsCacheBehavior) || !dVarB.a(currentTimeMillis)) {
                            try {
                                com.google.firebase.crashlytics.h.f.f().i("Returning cached settings.");
                                dVar = dVarB;
                            } catch (Exception e2) {
                                e = e2;
                                dVar = dVarB;
                                com.google.firebase.crashlytics.h.f.f().e("Failed to get cached settings", e);
                            }
                        } else {
                            com.google.firebase.crashlytics.h.f.f().i("Cached settings have expired.");
                        }
                    } else {
                        com.google.firebase.crashlytics.h.f.f().e("Failed to parse cached settings data.", null);
                    }
                } else {
                    com.google.firebase.crashlytics.h.f.f().b("No cached settings data found.");
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        return dVar;
    }

    private String n() {
        return CommonUtils.r(this.a).getString("existing_instance_identifier", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(JSONObject jSONObject, String str) throws JSONException {
        com.google.firebase.crashlytics.h.f.f().b(str + jSONObject.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CommitPrefEdits"})
    public boolean r(String str) {
        SharedPreferences.Editor editorEdit = CommonUtils.r(this.a).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }

    @Override // com.google.firebase.crashlytics.internal.settings.h
    public Task<d> a() {
        return this.i.get().a();
    }

    @Override // com.google.firebase.crashlytics.internal.settings.h
    public d b() {
        return this.h.get();
    }

    boolean k() {
        return !n().equals(this.f4653b.f);
    }

    public Task<Void> o(SettingsCacheBehavior settingsCacheBehavior, Executor executor) throws Throwable {
        d dVarM;
        if (!k() && (dVarM = m(settingsCacheBehavior)) != null) {
            this.h.set(dVarM);
            this.i.get().e(dVarM);
            return com.google.android.gms.tasks.h.f(null);
        }
        d dVarM2 = m(SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION);
        if (dVarM2 != null) {
            this.h.set(dVarM2);
            this.i.get().e(dVarM2);
        }
        return this.g.j(executor).t(executor, new a());
    }

    public Task<Void> p(Executor executor) {
        return o(SettingsCacheBehavior.USE_CACHE, executor);
    }
}
