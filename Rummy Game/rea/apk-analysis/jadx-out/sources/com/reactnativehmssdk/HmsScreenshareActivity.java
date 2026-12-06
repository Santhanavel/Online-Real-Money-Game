package com.reactnativehmssdk;

import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import com.facebook.react.bridge.Promise;
import kotlin.u.d.l;
import live.hms.video.error.HMSException;

/* JADX INFO: compiled from: HmsScreenshareActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class HmsScreenshareActivity extends ComponentActivity {
    private androidx.activity.result.c<Intent> a;

    /* JADX INFO: compiled from: HmsScreenshareActivity.kt */
    public static final class a implements live.hms.video.e.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5130b;

        a(String str) {
            this.f5130b = str;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            Promise promiseT;
            l.e(hMSException, "error");
            HmsScreenshareActivity.this.finish();
            f fVar = HMSManager.Companion.a().get(this.f5130b);
            if (fVar != null && (promiseT = fVar.t()) != null) {
                promiseT.reject(hMSException);
            }
            f fVar2 = HMSManager.Companion.a().get(this.f5130b);
            if (fVar2 == null) {
                return;
            }
            fVar2.l(hMSException);
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
            Promise promiseT;
            f fVar = HMSManager.Companion.a().get(this.f5130b);
            if (fVar != null && (promiseT = fVar.t()) != null) {
                f fVar2 = HMSManager.Companion.a().get(this.f5130b);
                promiseT.resolve(fVar2 != null ? f.n(fVar2, null, 1, null) : null);
            }
            HmsScreenshareActivity.this.finish();
        }
    }

    public HmsScreenshareActivity() {
        androidx.activity.result.c<Intent> cVarRegisterForActivityResult = registerForActivityResult(new androidx.activity.result.f.c(), new androidx.activity.result.b() { // from class: com.reactnativehmssdk.c
            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                HmsScreenshareActivity.i(this.a, (androidx.activity.result.a) obj);
            }
        });
        l.d(cVarRegisterForActivityResult, "this.registerForActivity…inish()\n        }\n      }");
        this.a = cVarRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(HmsScreenshareActivity hmsScreenshareActivity, androidx.activity.result.a aVar) {
        Promise promiseT;
        live.hms.video.e.h hVarR;
        l.e(hmsScreenshareActivity, "this$0");
        if (aVar.b() == -1) {
            Intent intentA = aVar.a();
            String stringExtra = hmsScreenshareActivity.getIntent().getStringExtra("id");
            f fVar = HMSManager.Companion.a().get(stringExtra);
            if (fVar == null || (hVarR = fVar.r()) == null) {
                return;
            }
            live.hms.video.e.h.A(hVarR, hmsScreenshareActivity.new a(stringExtra), intentA, null, 4, null);
            return;
        }
        String stringExtra2 = hmsScreenshareActivity.getIntent().getStringExtra("id");
        HMSException hMSException = new HMSException(103, "RESULT_CANCELED", "RESULT_CANCELED", "RESULT_CANCELED", "RESULT_CANCELED", null, false, null, 224, null);
        f fVar2 = HMSManager.Companion.a().get(stringExtra2);
        if (fVar2 != null && (promiseT = fVar2.t()) != null) {
            promiseT.reject(hMSException);
        }
        f fVar3 = HMSManager.Companion.a().get(stringExtra2);
        if (fVar3 != null) {
            fVar3.l(hMSException);
        }
        hmsScreenshareActivity.finish();
    }

    private final void j() {
        live.hms.video.e.h hVarR;
        String stringExtra = getIntent().getStringExtra("id");
        f fVar = HMSManager.Companion.a().get(stringExtra);
        Boolean boolValueOf = null;
        if (fVar != null && (hVarR = fVar.r()) != null) {
            boolValueOf = Boolean.valueOf(hVarR.p());
        }
        if (boolValueOf == null || boolValueOf.booleanValue()) {
            f fVar2 = HMSManager.Companion.a().get(stringExtra);
            if (fVar2 != null) {
                fVar2.l(new HMSException(103, "SCREENSHARE_IS_ALREADY_RUNNING", "SCREENSHARE_IS_ALREADY_RUNNING", "SCREENSHARE_IS_ALREADY_RUNNING", "SCREENSHARE_IS_ALREADY_RUNNING", null, false, null, 224, null));
            }
            finish();
            return;
        }
        try {
            Object systemService = getSystemService("media_projection");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
            }
            this.a.a(((MediaProjectionManager) systemService).createScreenCaptureIntent());
        } catch (Exception e2) {
            System.out.println(e2);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j();
    }
}
