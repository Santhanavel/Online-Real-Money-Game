package io.sentry.android.core.internal.gestures;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
interface ViewTargetSelector {
    boolean select(View view);

    boolean skipChildren();
}
