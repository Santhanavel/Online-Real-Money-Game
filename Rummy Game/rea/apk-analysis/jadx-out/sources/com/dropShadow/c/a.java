package com.dropShadow.c;

import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.c;
import com.facebook.react.uimanager.events.d;
import com.facebook.react.uimanager.events.f;
import com.facebook.react.views.image.ReactImageView;
import com.facebook.react.views.view.ReactViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DropShadowListener.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements f {
    private Map<Integer, com.dropShadow.b.a> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<com.dropShadow.b.a> f2668b = new ArrayList();
    private d c;
    private CountDownTimer d;

    /* JADX INFO: renamed from: com.dropShadow.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DropShadowListener.java */
    class RunnableC0159a implements Runnable {
        final /* synthetic */ c a;

        RunnableC0159a(c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.d(this.a);
        }
    }

    /* JADX INFO: compiled from: DropShadowListener.java */
    class b extends CountDownTimer {
        b(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Iterator it = a.this.f2668b.iterator();
            while (it.hasNext()) {
                ((com.dropShadow.b.a) it.next()).invalidate();
            }
            a.this.f2668b.clear();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            Iterator it = a.this.f2668b.iterator();
            while (it.hasNext()) {
                ((com.dropShadow.b.a) it.next()).invalidate();
            }
        }
    }

    public a(ReactContext reactContext) {
        d eventDispatcher = ((UIManagerModule) reactContext.getNativeModule(UIManagerModule.class)).getEventDispatcher();
        this.c = eventDispatcher;
        eventDispatcher.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(c cVar) {
        if (cVar.getEventName() == "topLoadEnd" && this.a.containsKey(Integer.valueOf(cVar.getViewTag()))) {
            this.f2668b.add(this.a.get(Integer.valueOf(cVar.getViewTag())));
            CountDownTimer countDownTimer = this.d;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.d = new b(500L, 33L).start();
        }
    }

    @Override // com.facebook.react.uimanager.events.f
    public void a(c cVar) {
        if (UiThreadUtil.isOnUiThread()) {
            d(cVar);
        } else {
            UiThreadUtil.runOnUiThread(new RunnableC0159a(cVar));
        }
    }

    public void e(com.dropShadow.b.a aVar, View view) {
        if (view instanceof ReactImageView) {
            ((ReactImageView) view).setShouldNotifyLoadEvents(true);
            this.a.put(Integer.valueOf(view.getId()), aVar);
        } else {
            if (!(view instanceof ReactViewGroup)) {
                return;
            }
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    return;
                }
                e(aVar, viewGroup.getChildAt(i));
                i++;
            }
        }
    }

    public void f() {
        this.c.e(this);
    }
}
