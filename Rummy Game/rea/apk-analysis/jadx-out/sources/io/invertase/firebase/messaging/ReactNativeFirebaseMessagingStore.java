package io.invertase.firebase.messaging;

import com.facebook.react.bridge.WritableMap;
import com.google.firebase.messaging.v0;

/* JADX INFO: loaded from: classes3.dex */
public interface ReactNativeFirebaseMessagingStore {
    void clearFirebaseMessage(String str);

    @Deprecated
    v0 getFirebaseMessage(String str);

    WritableMap getFirebaseMessageMap(String str);

    void storeFirebaseMessage(v0 v0Var);
}
