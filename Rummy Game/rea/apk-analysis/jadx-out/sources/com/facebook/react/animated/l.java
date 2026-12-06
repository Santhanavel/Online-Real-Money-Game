package com.facebook.react.animated;

import android.util.SparseArray;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.m0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: compiled from: NativeAnimatedNodesManager.java */
/* JADX INFO: loaded from: classes2.dex */
class l implements com.facebook.react.uimanager.events.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ReactApplicationContext f2997e;
    private final SparseArray<com.facebook.react.animated.b> a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<d> f2996b = new SparseArray<>();
    private final SparseArray<com.facebook.react.animated.b> c = new SparseArray<>();
    private final Map<String, List<EventAnimationDriver>> d = new HashMap();
    private int f = 0;
    private final List<com.facebook.react.animated.b> g = new LinkedList();
    private boolean h = false;
    private boolean i = false;
    private boolean j = false;

    /* JADX INFO: compiled from: NativeAnimatedNodesManager.java */
    class a implements Runnable {
        final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f2998b;

        a(int i, l lVar) {
            this.a = i;
            this.f2998b = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            UIManager uIManagerF = m0.f(l.this.f2997e, this.a);
            if (uIManagerF != null) {
                ((com.facebook.react.uimanager.events.d) uIManagerF.getEventDispatcher()).b(this.f2998b);
                if (this.a == 2) {
                    l.this.h = true;
                } else {
                    l.this.i = true;
                }
            }
        }
    }

    /* JADX INFO: compiled from: NativeAnimatedNodesManager.java */
    class b implements Runnable {
        final /* synthetic */ com.facebook.react.uimanager.events.c a;

        b(com.facebook.react.uimanager.events.c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.q(this.a);
        }
    }

    public l(ReactApplicationContext reactApplicationContext) {
        this.f2997e = reactApplicationContext;
    }

    private void B(com.facebook.react.animated.b bVar) {
        int i = 0;
        while (i < this.f2996b.size()) {
            d dVarValueAt = this.f2996b.valueAt(i);
            if (bVar.equals(dVarValueAt.f2992b)) {
                if (dVarValueAt.c != null) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    writableMapCreateMap.putBoolean("finished", false);
                    dVarValueAt.c.invoke(writableMapCreateMap);
                }
                this.f2996b.removeAt(i);
                i--;
            }
            i++;
        }
    }

    private void D(List<com.facebook.react.animated.b> list) {
        int i = this.f + 1;
        this.f = i;
        if (i == 0) {
            this.f = i + 1;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        int i2 = 0;
        for (com.facebook.react.animated.b bVar : list) {
            int i3 = bVar.c;
            int i4 = this.f;
            if (i3 != i4) {
                bVar.c = i4;
                i2++;
                arrayDeque.add(bVar);
            }
        }
        while (!arrayDeque.isEmpty()) {
            com.facebook.react.animated.b bVar2 = (com.facebook.react.animated.b) arrayDeque.poll();
            if (bVar2.a != null) {
                for (int i5 = 0; i5 < bVar2.a.size(); i5++) {
                    com.facebook.react.animated.b bVar3 = bVar2.a.get(i5);
                    bVar3.f2991b++;
                    int i6 = bVar3.c;
                    int i7 = this.f;
                    if (i6 != i7) {
                        bVar3.c = i7;
                        i2++;
                        arrayDeque.add(bVar3);
                    }
                }
            }
        }
        int i8 = this.f + 1;
        this.f = i8;
        if (i8 == 0) {
            this.f = i8 + 1;
        }
        int i9 = 0;
        for (com.facebook.react.animated.b bVar4 : list) {
            if (bVar4.f2991b == 0) {
                int i10 = bVar4.c;
                int i11 = this.f;
                if (i10 != i11) {
                    bVar4.c = i11;
                    i9++;
                    arrayDeque.add(bVar4);
                }
            }
        }
        int i12 = 0;
        while (!arrayDeque.isEmpty()) {
            com.facebook.react.animated.b bVar5 = (com.facebook.react.animated.b) arrayDeque.poll();
            try {
                bVar5.g();
                if (bVar5 instanceof m) {
                    ((m) bVar5).k();
                }
            } catch (JSApplicationCausedNativeException e2) {
                p1.b.d.d.a.j("NativeAnimatedNodesManager", "Native animation workaround, frame lost as result of race condition", e2);
            }
            if (bVar5 instanceof s) {
                ((s) bVar5).l();
            }
            if (bVar5.a != null) {
                for (int i13 = 0; i13 < bVar5.a.size(); i13++) {
                    com.facebook.react.animated.b bVar6 = bVar5.a.get(i13);
                    int i14 = bVar6.f2991b - 1;
                    bVar6.f2991b = i14;
                    int i15 = bVar6.c;
                    int i16 = this.f;
                    if (i15 != i16 && i14 == 0) {
                        bVar6.c = i16;
                        i9++;
                        arrayDeque.add(bVar6);
                    } else if (bVar6.c == this.f) {
                        i12++;
                    }
                }
            }
        }
        if (i2 == i9) {
            this.j = false;
            return;
        }
        if (this.j) {
            return;
        }
        this.j = true;
        p1.b.d.d.a.i("NativeAnimatedNodesManager", "Detected animation cycle or disconnected graph. ");
        Iterator<com.facebook.react.animated.b> it = list.iterator();
        while (it.hasNext()) {
            p1.b.d.d.a.i("NativeAnimatedNodesManager", it.next().e());
        }
        IllegalStateException illegalStateException = new IllegalStateException("Looks like animated nodes graph has " + (i12 > 0 ? "cycles (" + i12 + ")" : "disconnected regions") + ", there are " + i2 + " but toposort visited only " + i9);
        if (this.h && i12 == 0) {
            ReactSoftException.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(illegalStateException));
        } else {
            if (!this.h) {
                throw illegalStateException;
            }
            ReactSoftException.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(illegalStateException));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(com.facebook.react.uimanager.events.c cVar) {
        ReactApplicationContext reactApplicationContext;
        UIManager uIManagerH;
        if (this.d.isEmpty() || (reactApplicationContext = this.f2997e) == null || (uIManagerH = m0.h(reactApplicationContext, cVar.getViewTag())) == null) {
            return;
        }
        String strResolveCustomDirectEventName = uIManagerH.resolveCustomDirectEventName(cVar.getEventName());
        if (strResolveCustomDirectEventName == null) {
            strResolveCustomDirectEventName = "";
        }
        List<EventAnimationDriver> list = this.d.get(cVar.getViewTag() + strResolveCustomDirectEventName);
        if (list != null) {
            for (EventAnimationDriver eventAnimationDriver : list) {
                B(eventAnimationDriver.mValueNode);
                cVar.dispatch(eventAnimationDriver);
                this.g.add(eventAnimationDriver.mValueNode);
            }
            D(this.g);
            this.g.clear();
        }
    }

    public void A(int i) {
        for (int i2 = 0; i2 < this.f2996b.size(); i2++) {
            d dVarValueAt = this.f2996b.valueAt(i2);
            if (dVarValueAt.d == i) {
                if (dVarValueAt.c != null) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    writableMapCreateMap.putBoolean("finished", false);
                    dVarValueAt.c.invoke(writableMapCreateMap);
                }
                this.f2996b.removeAt(i2);
                return;
            }
        }
    }

    public void C(int i) {
        com.facebook.react.animated.b bVar = this.a.get(i);
        if (bVar != null && (bVar instanceof s)) {
            ((s) bVar).m(null);
            return;
        }
        throw new JSApplicationIllegalArgumentException("startListeningToAnimatedNodeValue: Animated node [" + i + "] does not exist, or is not a 'value' node");
    }

    @Override // com.facebook.react.uimanager.events.f
    public void a(com.facebook.react.uimanager.events.c cVar) {
        if (UiThreadUtil.isOnUiThread()) {
            q(cVar);
        } else {
            UiThreadUtil.runOnUiThread(new b(cVar));
        }
    }

    public void f(int i, String str, ReadableMap readableMap) {
        int i2 = readableMap.getInt("animatedValueTag");
        com.facebook.react.animated.b bVar = this.a.get(i2);
        if (bVar == null) {
            throw new JSApplicationIllegalArgumentException("addAnimatedEventToView: Animated node with tag [" + i2 + "] does not exist");
        }
        if (!(bVar instanceof s)) {
            throw new JSApplicationIllegalArgumentException("addAnimatedEventToView: Animated node on view [" + i + "] connected to event (" + str + ") should be of type " + s.class.getName());
        }
        ReadableArray array = readableMap.getArray("nativeEventPath");
        ArrayList arrayList = new ArrayList(array.size());
        for (int i3 = 0; i3 < array.size(); i3++) {
            arrayList.add(array.getString(i3));
        }
        EventAnimationDriver eventAnimationDriver = new EventAnimationDriver(arrayList, (s) bVar);
        String str2 = i + str;
        if (this.d.containsKey(str2)) {
            this.d.get(str2).add(eventAnimationDriver);
            return;
        }
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(eventAnimationDriver);
        this.d.put(str2, arrayList2);
    }

    public void g(int i, int i2) {
        com.facebook.react.animated.b bVar = this.a.get(i);
        if (bVar == null) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodeToView: Animated node with tag [" + i + "] does not exist");
        }
        if (!(bVar instanceof m)) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodeToView: Animated node connected to view [" + i2 + "] should be of type " + m.class.getName());
        }
        ReactApplicationContext reactApplicationContext = this.f2997e;
        if (reactApplicationContext == null) {
            throw new IllegalStateException("connectAnimatedNodeToView: Animated node could not be connected, no ReactApplicationContext: " + i2);
        }
        UIManager uIManagerH = m0.h(reactApplicationContext, i2);
        if (uIManagerH != null) {
            ((m) bVar).h(i2, uIManagerH);
            this.c.put(i, bVar);
        } else {
            ReactSoftException.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException("connectAnimatedNodeToView: Animated node could not be connected to UIManager - uiManager disappeared for tag: " + i2));
        }
    }

    public void h(int i, int i2) {
        com.facebook.react.animated.b bVar = this.a.get(i);
        if (bVar == null) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodes: Animated node with tag (parent) [" + i + "] does not exist");
        }
        com.facebook.react.animated.b bVar2 = this.a.get(i2);
        if (bVar2 != null) {
            bVar.a(bVar2);
            this.c.put(i2, bVar2);
        } else {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodes: Animated node with tag (child) [" + i2 + "] does not exist");
        }
    }

    public void i(int i, ReadableMap readableMap) {
        com.facebook.react.animated.b qVar;
        if (this.a.get(i) != null) {
            throw new JSApplicationIllegalArgumentException("createAnimatedNode: Animated node [" + i + "] already exists");
        }
        String string = readableMap.getString("type");
        if ("style".equals(string)) {
            qVar = new o(readableMap, this);
        } else if ("value".equals(string)) {
            qVar = new s(readableMap);
        } else if ("props".equals(string)) {
            qVar = new m(readableMap, this);
        } else if ("interpolation".equals(string)) {
            qVar = new i(readableMap);
        } else if ("addition".equals(string)) {
            qVar = new com.facebook.react.animated.a(readableMap, this);
        } else if ("subtraction".equals(string)) {
            qVar = new p(readableMap, this);
        } else if ("division".equals(string)) {
            qVar = new g(readableMap, this);
        } else if ("multiplication".equals(string)) {
            qVar = new k(readableMap, this);
        } else if ("modulus".equals(string)) {
            qVar = new j(readableMap, this);
        } else if ("diffclamp".equals(string)) {
            qVar = new f(readableMap, this);
        } else if ("transform".equals(string)) {
            qVar = new r(readableMap, this);
        } else {
            if (!"tracking".equals(string)) {
                throw new JSApplicationIllegalArgumentException("Unsupported node type: " + string);
            }
            qVar = new q(readableMap, this);
        }
        qVar.d = i;
        this.a.put(i, qVar);
        this.c.put(i, qVar);
    }

    public void j(int i, int i2) {
        com.facebook.react.animated.b bVar = this.a.get(i);
        if (bVar == null) {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodeFromView: Animated node with tag [" + i + "] does not exist");
        }
        if (bVar instanceof m) {
            ((m) bVar).i(i2);
            return;
        }
        throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodeFromView: Animated node connected to view [" + i2 + "] should be of type " + m.class.getName());
    }

    public void k(int i, int i2) {
        com.facebook.react.animated.b bVar = this.a.get(i);
        if (bVar == null) {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodes: Animated node with tag (parent) [" + i + "] does not exist");
        }
        com.facebook.react.animated.b bVar2 = this.a.get(i2);
        if (bVar2 != null) {
            bVar.f(bVar2);
            this.c.put(i2, bVar2);
        } else {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodes: Animated node with tag (child) [" + i2 + "] does not exist");
        }
    }

    public void l(int i) {
        this.a.remove(i);
        this.c.remove(i);
    }

    public void m(int i) {
        com.facebook.react.animated.b bVar = this.a.get(i);
        if (bVar != null && (bVar instanceof s)) {
            ((s) bVar).h();
            return;
        }
        throw new JSApplicationIllegalArgumentException("extractAnimatedNodeOffset: Animated node [" + i + "] does not exist, or is not a 'value' node");
    }

    public void n(int i) {
        com.facebook.react.animated.b bVar = this.a.get(i);
        if (bVar != null && (bVar instanceof s)) {
            ((s) bVar).i();
            return;
        }
        throw new JSApplicationIllegalArgumentException("flattenAnimatedNodeOffset: Animated node [" + i + "] does not exist, or is not a 'value' node");
    }

    com.facebook.react.animated.b o(int i) {
        return this.a.get(i);
    }

    public void p(int i, Callback callback) {
        com.facebook.react.animated.b bVar = this.a.get(i);
        if (bVar != null && (bVar instanceof s)) {
            callback.invoke(Double.valueOf(((s) bVar).k()));
            return;
        }
        throw new JSApplicationIllegalArgumentException("getValue: Animated node with tag [" + i + "] does not exist or is not a 'value' node");
    }

    public boolean r() {
        return this.f2996b.size() > 0 || this.c.size() > 0;
    }

    public void s(int i) {
        if (i == 2 && this.h) {
            return;
        }
        if (i == 1 && this.i) {
            return;
        }
        this.f2997e.runOnUiQueueThread(new a(i, this));
    }

    public void t(int i, String str, int i2) {
        String str2 = i + str;
        if (this.d.containsKey(str2)) {
            List<EventAnimationDriver> list = this.d.get(str2);
            if (list.size() == 1) {
                this.d.remove(i + str);
                return;
            }
            ListIterator<EventAnimationDriver> listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                if (listIterator.next().mValueNode.d == i2) {
                    listIterator.remove();
                    return;
                }
            }
        }
    }

    public void u(int i) {
        com.facebook.react.animated.b bVar = this.a.get(i);
        if (bVar == null) {
            return;
        }
        if (bVar instanceof m) {
            ((m) bVar).j();
            return;
        }
        throw new JSApplicationIllegalArgumentException("Animated node connected to view [?] should be of type " + m.class.getName());
    }

    public void v(long j) {
        UiThreadUtil.assertOnUiThread();
        for (int i = 0; i < this.c.size(); i++) {
            this.g.add(this.c.valueAt(i));
        }
        this.c.clear();
        boolean z = false;
        for (int i2 = 0; i2 < this.f2996b.size(); i2++) {
            d dVarValueAt = this.f2996b.valueAt(i2);
            dVarValueAt.b(j);
            this.g.add(dVarValueAt.f2992b);
            if (dVarValueAt.a) {
                z = true;
            }
        }
        D(this.g);
        this.g.clear();
        if (z) {
            for (int size = this.f2996b.size() - 1; size >= 0; size--) {
                d dVarValueAt2 = this.f2996b.valueAt(size);
                if (dVarValueAt2.a) {
                    if (dVarValueAt2.c != null) {
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        writableMapCreateMap.putBoolean("finished", true);
                        dVarValueAt2.c.invoke(writableMapCreateMap);
                    }
                    this.f2996b.removeAt(size);
                }
            }
        }
    }

    public void w(int i, double d) {
        com.facebook.react.animated.b bVar = this.a.get(i);
        if (bVar != null && (bVar instanceof s)) {
            ((s) bVar).g = d;
            this.c.put(i, bVar);
        } else {
            throw new JSApplicationIllegalArgumentException("setAnimatedNodeOffset: Animated node [" + i + "] does not exist, or is not a 'value' node");
        }
    }

    public void x(int i, double d) {
        com.facebook.react.animated.b bVar = this.a.get(i);
        if (bVar != null && (bVar instanceof s)) {
            B(bVar);
            ((s) bVar).f = d;
            this.c.put(i, bVar);
        } else {
            throw new JSApplicationIllegalArgumentException("setAnimatedNodeValue: Animated node [" + i + "] does not exist, or is not a 'value' node");
        }
    }

    public void y(int i, int i2, ReadableMap readableMap, Callback callback) {
        d eVar;
        com.facebook.react.animated.b bVar = this.a.get(i2);
        if (bVar == null) {
            throw new JSApplicationIllegalArgumentException("startAnimatingNode: Animated node [" + i2 + "] does not exist");
        }
        if (!(bVar instanceof s)) {
            throw new JSApplicationIllegalArgumentException("startAnimatingNode: Animated node [" + i2 + "] should be of type " + s.class.getName());
        }
        d dVar = this.f2996b.get(i);
        if (dVar != null) {
            dVar.a(readableMap);
            return;
        }
        String string = readableMap.getString("type");
        if ("frames".equals(string)) {
            eVar = new h(readableMap);
        } else if ("spring".equals(string)) {
            eVar = new n(readableMap);
        } else {
            if (!"decay".equals(string)) {
                throw new JSApplicationIllegalArgumentException("startAnimatingNode: Unsupported animation type [" + i2 + "]: " + string);
            }
            eVar = new e(readableMap);
        }
        eVar.d = i;
        eVar.c = callback;
        eVar.f2992b = (s) bVar;
        this.f2996b.put(i, eVar);
    }

    public void z(int i, c cVar) {
        com.facebook.react.animated.b bVar = this.a.get(i);
        if (bVar != null && (bVar instanceof s)) {
            ((s) bVar).m(cVar);
            return;
        }
        throw new JSApplicationIllegalArgumentException("startListeningToAnimatedNodeValue: Animated node [" + i + "] does not exist, or is not a 'value' node");
    }
}
