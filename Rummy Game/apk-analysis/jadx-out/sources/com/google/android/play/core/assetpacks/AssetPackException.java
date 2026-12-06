package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes2.dex */
public class AssetPackException extends com.google.android.play.core.tasks.j {
    AssetPackException(int i) {
        super(String.format("Asset Pack Download Error(%d): %s", Integer.valueOf(i), com.google.android.play.core.assetpacks.z2.a.a(i)));
        if (i == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
    }
}
