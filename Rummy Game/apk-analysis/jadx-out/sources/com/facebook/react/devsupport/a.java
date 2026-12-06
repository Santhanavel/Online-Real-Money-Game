package com.facebook.react.devsupport;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: DevInternalSettings.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements com.facebook.react.modules.debug.c.a, SharedPreferences.OnSharedPreferenceChangeListener {
    private final SharedPreferences a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0187a f3019b;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DevInternalSettings.java */
    public interface InterfaceC0187a {
        void a();
    }

    @Override // com.facebook.react.modules.debug.c.a
    public void a(boolean z) {
        this.a.edit().putBoolean("remote_js_debug", z).apply();
    }

    @Override // com.facebook.react.modules.debug.c.a
    public boolean b() {
        return this.a.getBoolean("animations_debug", false);
    }

    @Override // com.facebook.react.modules.debug.c.a
    public boolean c() {
        return this.a.getBoolean("remote_js_debug", false);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (this.f3019b != null) {
            if ("fps_debug".equals(str) || "js_dev_mode_debug".equals(str) || "start_sampling_profiler_on_init".equals(str) || "js_minify_debug".equals(str)) {
                this.f3019b.a();
            }
        }
    }
}
