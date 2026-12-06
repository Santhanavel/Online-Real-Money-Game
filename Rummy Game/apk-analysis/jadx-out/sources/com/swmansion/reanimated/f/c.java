package com.swmansion.reanimated.f;

import android.view.View;
import android.view.ViewGroup;
import androidx.transition.y;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.j0;
import com.facebook.react.uimanager.l;

/* JADX INFO: compiled from: TransitionModule.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    private final UIManagerModule a;

    /* JADX INFO: compiled from: TransitionModule.java */
    class a implements j0 {
        final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ReadableMap f5277b;

        a(c cVar, int i, ReadableMap readableMap) {
            this.a = i;
            this.f5277b = readableMap;
        }

        @Override // com.facebook.react.uimanager.j0
        public void a(l lVar) {
            try {
                View viewW = lVar.w(this.a);
                if (viewW instanceof ViewGroup) {
                    ReadableArray array = this.f5277b.getArray("transitions");
                    int size = array.size();
                    for (int i = 0; i < size; i++) {
                        y.a((ViewGroup) viewW, d.c(array.getMap(i)));
                    }
                }
            } catch (IllegalViewOperationException unused) {
            }
        }
    }

    public c(UIManagerModule uIManagerModule) {
        this.a = uIManagerModule;
    }

    public void a(int i, ReadableMap readableMap) {
        this.a.prependUIBlock(new a(this, i, readableMap));
    }
}
