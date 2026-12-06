package com.swmansion.reanimated;

import android.util.SparseArray;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.f;
import com.facebook.react.uimanager.k0;
import com.facebook.react.uimanager.q0;
import com.facebook.react.uimanager.w;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.swmansion.reanimated.nodes.EventNode;
import com.swmansion.reanimated.nodes.g;
import com.swmansion.reanimated.nodes.h;
import com.swmansion.reanimated.nodes.i;
import com.swmansion.reanimated.nodes.k;
import com.swmansion.reanimated.nodes.l;
import com.swmansion.reanimated.nodes.m;
import com.swmansion.reanimated.nodes.n;
import com.swmansion.reanimated.nodes.o;
import com.swmansion.reanimated.nodes.p;
import com.swmansion.reanimated.nodes.q;
import com.swmansion.reanimated.nodes.r;
import com.swmansion.reanimated.nodes.s;
import com.swmansion.reanimated.nodes.t;
import com.swmansion.reanimated.nodes.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: NodesManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements f {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Double f5270t = Double.valueOf(0.0d);
    private final k0 c;
    private final DeviceEventManagerModule.RCTDeviceEventEmitter d;
    private final com.facebook.react.uimanager.f f;
    private final UIManagerModule.d g;
    private final ReactContext j;
    private final UIManagerModule k;
    private boolean n;
    public double o;
    private final SparseArray<m> a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, EventNode> f5271b = new HashMap();
    private final AtomicBoolean h = new AtomicBoolean();
    private List<d> l = new ArrayList();
    private ConcurrentLinkedQueue<com.facebook.react.uimanager.events.c> m = new ConcurrentLinkedQueue<>();
    public Set<String> q = Collections.emptySet();
    public Set<String> r = Collections.emptySet();
    private Queue<c> s = new LinkedList();
    public final com.swmansion.reanimated.d p = new com.swmansion.reanimated.d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ReactChoreographer f5272e = ReactChoreographer.i();
    private final n i = new n(this);

    /* JADX INFO: compiled from: NodesManager.java */
    class a extends com.facebook.react.uimanager.f {
        a(ReactContext reactContext) {
            super(reactContext);
        }

        @Override // com.facebook.react.uimanager.f
        protected void c(long j) {
            b.this.s(j);
        }
    }

    /* JADX INFO: renamed from: com.swmansion.reanimated.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NodesManager.java */
    class C0306b extends GuardedRunnable {
        final /* synthetic */ Queue a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0306b(ReactContext reactContext, Queue queue) {
            super(reactContext);
            this.a = queue;
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            boolean zA = q0.a(b.this.c);
            while (!this.a.isEmpty()) {
                c cVar = (c) this.a.remove();
                w wVarR = b.this.c.R(cVar.a);
                if (wVarR != null) {
                    b.this.k.updateView(cVar.a, wVarR.getViewClass(), cVar.f5274b);
                }
            }
            if (zA) {
                b.this.c.n(-1);
            }
        }
    }

    /* JADX INFO: compiled from: NodesManager.java */
    private final class c {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WritableMap f5274b;

        public c(b bVar, int i, WritableMap writableMap) {
            this.a = i;
            this.f5274b = writableMap;
        }
    }

    /* JADX INFO: compiled from: NodesManager.java */
    public interface d {
        void b();
    }

    public b(ReactContext reactContext) {
        this.j = reactContext;
        this.k = (UIManagerModule) reactContext.getNativeModule(UIManagerModule.class);
        this.c = this.k.getUIImplementation();
        this.g = this.k.getDirectEventNamesResolver();
        this.d = (DeviceEventManagerModule.RCTDeviceEventEmitter) reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        this.f = new a(reactContext);
        this.k.getEventDispatcher().b(this);
    }

    private void A() {
        if (this.h.getAndSet(false)) {
            this.f5272e.o(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, this.f);
        }
    }

    private void r(com.facebook.react.uimanager.events.c cVar) {
        if (this.f5271b.isEmpty()) {
            return;
        }
        String strA = this.g.a(cVar.getEventName());
        EventNode eventNode = this.f5271b.get(cVar.getViewTag() + strA);
        if (eventNode != null) {
            cVar.dispatch(eventNode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(long j) {
        this.o = j / 1000000.0d;
        while (!this.m.isEmpty()) {
            r(this.m.poll());
        }
        if (!this.l.isEmpty()) {
            List<d> list = this.l;
            this.l = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                list.get(i).b();
            }
        }
        if (this.n) {
            m.runUpdates(this.p);
        }
        if (!this.s.isEmpty()) {
            Queue<c> queue = this.s;
            this.s = new LinkedList();
            ReactContext reactContext = this.j;
            reactContext.runOnNativeModulesQueueThread(new C0306b(reactContext, queue));
        }
        this.h.set(false);
        this.n = false;
        if (this.l.isEmpty() && this.m.isEmpty()) {
            return;
        }
        z();
    }

    private void z() {
        if (this.h.getAndSet(true)) {
            return;
        }
        this.f5272e.m(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, this.f);
    }

    @Override // com.facebook.react.uimanager.events.f
    public void a(com.facebook.react.uimanager.events.c cVar) {
        if (UiThreadUtil.isOnUiThread()) {
            r(cVar);
        } else {
            this.m.offer(cVar);
            z();
        }
    }

    public void e(int i, String str, int i2) {
        String str2 = i + str;
        EventNode eventNode = (EventNode) this.a.get(i2);
        if (eventNode != null) {
            if (this.f5271b.containsKey(str2)) {
                throw new JSApplicationIllegalArgumentException("Event handler already set for the given view and event type");
            }
            this.f5271b.put(str2, eventNode);
        } else {
            throw new JSApplicationIllegalArgumentException("Event node " + i2 + " does not exists");
        }
    }

    public void f(Set<String> set, Set<String> set2) {
        this.r = set;
        this.q = set2;
    }

    public void g(int i, int i2) {
        m mVar = this.a.get(i);
        if (mVar == null) {
            throw new JSApplicationIllegalArgumentException("Animated node with ID " + i + " does not exists");
        }
        if (mVar instanceof q) {
            ((q) mVar).d(i2);
            return;
        }
        throw new JSApplicationIllegalArgumentException("Animated node connected to view should beof type " + q.class.getName());
    }

    public void h(int i, int i2) {
        m mVar = this.a.get(i);
        m mVar2 = this.a.get(i2);
        if (mVar2 != null) {
            mVar.addChild(mVar2);
            return;
        }
        throw new JSApplicationIllegalArgumentException("Animated node with ID " + i2 + " does not exists");
    }

    public void i(int i, ReadableMap readableMap) {
        m dVar;
        if (this.a.get(i) != null) {
            throw new JSApplicationIllegalArgumentException("Animated node with ID " + i + " already exists");
        }
        String string = readableMap.getString("type");
        if ("props".equals(string)) {
            dVar = new q(i, readableMap, this, this.c);
        } else if ("style".equals(string)) {
            dVar = new s(i, readableMap, this);
        } else if ("transform".equals(string)) {
            dVar = new t(i, readableMap, this);
        } else if ("value".equals(string)) {
            dVar = new u(i, readableMap, this);
        } else if ("block".equals(string)) {
            dVar = new com.swmansion.reanimated.nodes.c(i, readableMap, this);
        } else if ("cond".equals(string)) {
            dVar = new h(i, readableMap, this);
        } else if ("op".equals(string)) {
            dVar = new o(i, readableMap, this);
        } else if ("set".equals(string)) {
            dVar = new r(i, readableMap, this);
        } else if ("debug".equals(string)) {
            dVar = new i(i, readableMap, this);
        } else if ("clock".equals(string)) {
            dVar = new com.swmansion.reanimated.nodes.e(i, readableMap, this);
        } else if ("clockStart".equals(string)) {
            dVar = new com.swmansion.reanimated.nodes.f.a(i, readableMap, this);
        } else if ("clockStop".equals(string)) {
            dVar = new com.swmansion.reanimated.nodes.f.b(i, readableMap, this);
        } else if ("clockTest".equals(string)) {
            dVar = new com.swmansion.reanimated.nodes.f.c(i, readableMap, this);
        } else if ("call".equals(string)) {
            dVar = new l(i, readableMap, this);
        } else if ("bezier".equals(string)) {
            dVar = new com.swmansion.reanimated.nodes.b(i, readableMap, this);
        } else if ("event".equals(string)) {
            dVar = new EventNode(i, readableMap, this);
        } else if (ReactScrollViewHelper.OVER_SCROLL_ALWAYS.equals(string)) {
            dVar = new com.swmansion.reanimated.nodes.a(i, readableMap, this);
        } else if ("concat".equals(string)) {
            dVar = new g(i, readableMap, this);
        } else if ("param".equals(string)) {
            dVar = new p(i, readableMap, this);
        } else if ("func".equals(string)) {
            dVar = new k(i, readableMap, this);
        } else {
            if (!"callfunc".equals(string)) {
                throw new JSApplicationIllegalArgumentException("Unsupported node type: " + string);
            }
            dVar = new com.swmansion.reanimated.nodes.d(i, readableMap, this);
        }
        this.a.put(i, dVar);
    }

    public void j(int i, String str, int i2) {
        this.f5271b.remove(i + str);
    }

    public void k(int i, int i2) {
        m mVar = this.a.get(i);
        if (mVar == null) {
            throw new JSApplicationIllegalArgumentException("Animated node with ID " + i + " does not exists");
        }
        if (mVar instanceof q) {
            ((q) mVar).e(i2);
            return;
        }
        throw new JSApplicationIllegalArgumentException("Animated node connected to view should beof type " + q.class.getName());
    }

    public void l(int i, int i2) {
        m mVar = this.a.get(i);
        m mVar2 = this.a.get(i2);
        if (mVar2 != null) {
            mVar.removeChild(mVar2);
            return;
        }
        throw new JSApplicationIllegalArgumentException("Animated node with ID " + i2 + " does not exists");
    }

    public void m(int i) {
        this.a.remove(i);
    }

    public void n(int i, WritableMap writableMap) {
        this.s.add(new c(this, i, writableMap));
    }

    public <T extends m> T o(int i, Class<T> cls) {
        T t2 = (T) this.a.get(i);
        if (t2 == null) {
            if (cls == m.class || cls == u.class) {
                return this.i;
            }
            throw new IllegalArgumentException("Requested node with id " + i + " of type " + cls + " cannot be found");
        }
        if (cls.isInstance(t2)) {
            return t2;
        }
        throw new IllegalArgumentException("Node with id " + i + " is of incompatible type " + t2.getClass() + ", requested type was " + cls);
    }

    public Object p(int i) {
        m mVar = this.a.get(i);
        return mVar != null ? mVar.value() : f5270t;
    }

    public void q(int i, Callback callback) {
        callback.invoke(this.a.get(i).value());
    }

    public void t() {
        if (this.h.get()) {
            A();
            this.h.set(true);
        }
    }

    public void u() {
        if (this.h.getAndSet(false)) {
            z();
        }
    }

    public void v(d dVar) {
        this.l.add(dVar);
        z();
    }

    public void w() {
        this.n = true;
        z();
    }

    public void x(String str, WritableMap writableMap) {
        this.d.emit(str, writableMap);
    }

    public void y(int i, Double d3) {
        m mVar = this.a.get(i);
        if (mVar != null) {
            ((u) mVar).c(d3);
        }
    }
}
