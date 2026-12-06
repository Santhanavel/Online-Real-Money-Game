package com.facebook.react.fabric;

import android.annotation.SuppressLint;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: FabricUIManager.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"MissingNativeLoadLibrary"})
public class c implements UIManager, LifecycleEventListener {
    @Override // com.facebook.react.bridge.UIManager
    public abstract void receiveEvent(int i, int i2, String str, WritableMap writableMap);
}
