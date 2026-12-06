package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class la extends wa {
    la(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final void a() {
        if (!j()) {
            for (int i = 0; i < b(); i++) {
                Map.Entry entryG = g(i);
                if (((m8) entryG.getKey()).E()) {
                    entryG.setValue(Collections.unmodifiableList((List) entryG.getValue()));
                }
            }
            for (Map.Entry entry : c()) {
                if (((m8) entry.getKey()).E()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
