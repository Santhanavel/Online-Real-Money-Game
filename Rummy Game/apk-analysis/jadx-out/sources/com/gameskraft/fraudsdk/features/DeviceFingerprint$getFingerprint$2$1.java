package com.gameskraft.fraudsdk.features;

import com.fingerprintjs.android.fingerprint.e;
import com.fingerprintjs.android.fingerprint.f;
import com.gameskraft.fraudsdk.DEVICE_FINGERPRINT_TYPE;
import kotlin.q;
import kotlin.t.d;
import kotlin.u.c.l;
import kotlin.u.d.m;

/* JADX INFO: compiled from: DeviceFingerprint.kt */
/* JADX INFO: loaded from: classes2.dex */
final class DeviceFingerprint$getFingerprint$2$1 extends m implements l<e, q> {
    final /* synthetic */ d<DEVICE_FINGERPRINT_TYPE> $continuation;
    final /* synthetic */ f $fingerprinter;
    final /* synthetic */ DeviceFingerprint this$0;

    /* JADX INFO: renamed from: com.gameskraft.fraudsdk.features.DeviceFingerprint$getFingerprint$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceFingerprint.kt */
    static final class AnonymousClass1 extends m implements l<com.fingerprintjs.android.fingerprint.d, q> {
        final /* synthetic */ d<DEVICE_FINGERPRINT_TYPE> $continuation;
        final /* synthetic */ DeviceFingerprint this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(DeviceFingerprint deviceFingerprint, d<? super DEVICE_FINGERPRINT_TYPE> dVar) {
            super(1);
            this.this$0 = deviceFingerprint;
            this.$continuation = dVar;
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ q invoke(com.fingerprintjs.android.fingerprint.d dVar) {
            invoke2(dVar);
            return q.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(com.fingerprintjs.android.fingerprint.d dVar) {
            kotlin.u.d.l.e(dVar, "result");
            this.this$0.deviceId = dVar.a();
            d<DEVICE_FINGERPRINT_TYPE> dVar2 = this.$continuation;
            kotlin.l.a aVar = kotlin.l.a;
            DEVICE_FINGERPRINT_TYPE device_fingerprint_type = new DEVICE_FINGERPRINT_TYPE(this.this$0.fingerprint, this.this$0.deviceId);
            kotlin.l.a(device_fingerprint_type);
            dVar2.resumeWith(device_fingerprint_type);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DeviceFingerprint$getFingerprint$2$1(DeviceFingerprint deviceFingerprint, f fVar, d<? super DEVICE_FINGERPRINT_TYPE> dVar) {
        super(1);
        this.this$0 = deviceFingerprint;
        this.$fingerprinter = fVar;
        this.$continuation = dVar;
    }

    @Override // kotlin.u.c.l
    public /* bridge */ /* synthetic */ q invoke(e eVar) {
        invoke2(eVar);
        return q.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(e eVar) {
        kotlin.u.d.l.e(eVar, "fingerprintResult");
        this.this$0.fingerprint = eVar.a();
        this.$fingerprinter.b(new AnonymousClass1(this.this$0, this.$continuation));
    }
}
