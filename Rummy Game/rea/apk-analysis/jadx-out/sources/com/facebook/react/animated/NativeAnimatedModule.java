package com.facebook.react.animated;

import com.facebook.fbreact.specs.NativeAnimatedModuleSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftException;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.j0;
import com.facebook.react.uimanager.m0;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
@com.facebook.react.x.a.a(name = NativeAnimatedModule.NAME)
public class NativeAnimatedModule extends NativeAnimatedModuleSpec implements LifecycleEventListener, UIManagerListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final boolean ANIMATED_MODULE_DEBUG = false;
    public static final String NAME = "NativeAnimatedModule";
    private final com.facebook.react.uimanager.f mAnimatedFrameCallback;
    private boolean mBatchingControlledByJS;
    private volatile long mCurrentBatchNumber;
    private volatile long mCurrentFrameNumber;
    private boolean mInitializedForFabric;
    private boolean mInitializedForNonFabric;
    private final AtomicReference<com.facebook.react.animated.l> mNodesManager;
    private int mNumFabricAnimations;
    private int mNumNonFabricAnimations;
    private final ConcurrentLinkedQueue<w> mOperations;
    private final ConcurrentLinkedQueue<w> mPreOperations;
    private final ReactChoreographer mReactChoreographer;
    private int mUIManagerType;

    class a extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2969b;
        final /* synthetic */ double c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(NativeAnimatedModule nativeAnimatedModule, int i, double d) {
            super(nativeAnimatedModule, null);
            this.f2969b = i;
            this.c = d;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.w(this.f2969b, this.c);
        }
    }

    class b extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2970b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(NativeAnimatedModule nativeAnimatedModule, int i) {
            super(nativeAnimatedModule, null);
            this.f2970b = i;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.n(this.f2970b);
        }
    }

    class c extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2971b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(NativeAnimatedModule nativeAnimatedModule, int i) {
            super(nativeAnimatedModule, null);
            this.f2971b = i;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.m(this.f2971b);
        }
    }

    class d extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2972b;
        final /* synthetic */ int c;
        final /* synthetic */ ReadableMap d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Callback f2973e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(NativeAnimatedModule nativeAnimatedModule, int i, int i2, ReadableMap readableMap, Callback callback) {
            super(nativeAnimatedModule, null);
            this.f2972b = i;
            this.c = i2;
            this.d = readableMap;
            this.f2973e = callback;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.y(this.f2972b, this.c, this.d, this.f2973e);
        }
    }

    class e extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2974b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(NativeAnimatedModule nativeAnimatedModule, int i) {
            super(nativeAnimatedModule, null);
            this.f2974b = i;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.A(this.f2974b);
        }
    }

    class f extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2975b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(NativeAnimatedModule nativeAnimatedModule, int i, int i2) {
            super(nativeAnimatedModule, null);
            this.f2975b = i;
            this.c = i2;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.h(this.f2975b, this.c);
        }
    }

    class g extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2976b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(NativeAnimatedModule nativeAnimatedModule, int i, int i2) {
            super(nativeAnimatedModule, null);
            this.f2976b = i;
            this.c = i2;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.k(this.f2976b, this.c);
        }
    }

    class h extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2977b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(NativeAnimatedModule nativeAnimatedModule, int i, int i2) {
            super(nativeAnimatedModule, null);
            this.f2977b = i;
            this.c = i2;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.g(this.f2977b, this.c);
        }
    }

    class i extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2978b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(NativeAnimatedModule nativeAnimatedModule, int i, int i2) {
            super(nativeAnimatedModule, null);
            this.f2978b = i;
            this.c = i2;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.j(this.f2978b, this.c);
        }
    }

    class j extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2979b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(NativeAnimatedModule nativeAnimatedModule, int i) {
            super(nativeAnimatedModule, null);
            this.f2979b = i;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.u(this.f2979b);
        }
    }

    class k extends com.facebook.react.uimanager.f {
        k(ReactContext reactContext) {
            super(reactContext);
        }

        @Override // com.facebook.react.uimanager.f
        protected void c(long j) {
            try {
                com.facebook.react.animated.l nodesManager = NativeAnimatedModule.this.getNodesManager();
                if (nodesManager != null && nodesManager.r()) {
                    nodesManager.v(j);
                }
                if (nodesManager == null && NativeAnimatedModule.this.mReactChoreographer == null) {
                    return;
                }
                ReactChoreographer reactChoreographer = NativeAnimatedModule.this.mReactChoreographer;
                com.facebook.infer.annotation.a.c(reactChoreographer);
                reactChoreographer.m(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, NativeAnimatedModule.this.mAnimatedFrameCallback);
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    class l extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2980b;
        final /* synthetic */ String c;
        final /* synthetic */ ReadableMap d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(NativeAnimatedModule nativeAnimatedModule, int i, String str, ReadableMap readableMap) {
            super(nativeAnimatedModule, null);
            this.f2980b = i;
            this.c = str;
            this.d = readableMap;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.f(this.f2980b, this.c, this.d);
        }
    }

    class m extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2981b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(NativeAnimatedModule nativeAnimatedModule, int i, String str, int i2) {
            super(nativeAnimatedModule, null);
            this.f2981b = i;
            this.c = str;
            this.d = i2;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.t(this.f2981b, this.c, this.d);
        }
    }

    class n extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2982b;
        final /* synthetic */ Callback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(NativeAnimatedModule nativeAnimatedModule, int i, Callback callback) {
            super(nativeAnimatedModule, null);
            this.f2982b = i;
            this.c = callback;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.p(this.f2982b, this.c);
        }
    }

    class o implements j0 {
        final /* synthetic */ long a;

        o(long j) {
            this.a = j;
        }

        @Override // com.facebook.react.uimanager.j0
        public void a(com.facebook.react.uimanager.l lVar) {
            NativeAnimatedModule nativeAnimatedModule = NativeAnimatedModule.this;
            nativeAnimatedModule.executeAllOperations(nativeAnimatedModule.mPreOperations, this.a);
        }
    }

    class p implements j0 {
        final /* synthetic */ long a;

        p(long j) {
            this.a = j;
        }

        @Override // com.facebook.react.uimanager.j0
        public void a(com.facebook.react.uimanager.l lVar) {
            NativeAnimatedModule nativeAnimatedModule = NativeAnimatedModule.this;
            nativeAnimatedModule.executeAllOperations(nativeAnimatedModule.mOperations, this.a);
        }
    }

    class q extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2985b;
        final /* synthetic */ ReadableMap c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(NativeAnimatedModule nativeAnimatedModule, int i, ReadableMap readableMap) {
            super(nativeAnimatedModule, null);
            this.f2985b = i;
            this.c = readableMap;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.i(this.f2985b, this.c);
        }
    }

    class r implements com.facebook.react.animated.c {
        final /* synthetic */ int a;

        r(int i) {
            this.a = i;
        }

        @Override // com.facebook.react.animated.c
        public void a(double d) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("tag", this.a);
            writableMapCreateMap.putDouble("value", d);
            ReactApplicationContext reactApplicationContextIfActiveOrWarn = NativeAnimatedModule.this.getReactApplicationContextIfActiveOrWarn();
            if (reactApplicationContextIfActiveOrWarn != null) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContextIfActiveOrWarn.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("onAnimatedValueUpdate", writableMapCreateMap);
            }
        }
    }

    class s extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2987b;
        final /* synthetic */ com.facebook.react.animated.c c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(NativeAnimatedModule nativeAnimatedModule, int i, com.facebook.react.animated.c cVar) {
            super(nativeAnimatedModule, null);
            this.f2987b = i;
            this.c = cVar;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.z(this.f2987b, this.c);
        }
    }

    class t extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2988b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(NativeAnimatedModule nativeAnimatedModule, int i) {
            super(nativeAnimatedModule, null);
            this.f2988b = i;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.C(this.f2988b);
        }
    }

    class u extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2989b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(NativeAnimatedModule nativeAnimatedModule, int i) {
            super(nativeAnimatedModule, null);
            this.f2989b = i;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.l(this.f2989b);
        }
    }

    class v extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2990b;
        final /* synthetic */ double c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        v(NativeAnimatedModule nativeAnimatedModule, int i, double d) {
            super(nativeAnimatedModule, null);
            this.f2990b = i;
            this.c = d;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.w
        public void a(com.facebook.react.animated.l lVar) {
            lVar.x(this.f2990b, this.c);
        }
    }

    public NativeAnimatedModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mOperations = new ConcurrentLinkedQueue<>();
        this.mPreOperations = new ConcurrentLinkedQueue<>();
        this.mNodesManager = new AtomicReference<>();
        this.mBatchingControlledByJS = false;
        this.mInitializedForFabric = false;
        this.mInitializedForNonFabric = false;
        this.mUIManagerType = 1;
        this.mNumFabricAnimations = 0;
        this.mNumNonFabricAnimations = 0;
        this.mReactChoreographer = ReactChoreographer.i();
        this.mAnimatedFrameCallback = new k(reactApplicationContext);
    }

    private void addOperation(w wVar) {
        wVar.c(this.mCurrentBatchNumber);
        this.mOperations.add(wVar);
    }

    private void addPreOperation(w wVar) {
        wVar.c(this.mCurrentBatchNumber);
        this.mPreOperations.add(wVar);
    }

    private void addUnbatchedOperation(w wVar) {
        wVar.c(-1L);
        this.mOperations.add(wVar);
    }

    private void clearFrameCallback() {
        ReactChoreographer reactChoreographer = this.mReactChoreographer;
        com.facebook.infer.annotation.a.c(reactChoreographer);
        reactChoreographer.o(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, this.mAnimatedFrameCallback);
    }

    private void decrementInFlightAnimationsForViewTag(int i2) {
        if (com.facebook.react.uimanager.c1.a.a(i2) == 2) {
            this.mNumFabricAnimations--;
        } else {
            this.mNumNonFabricAnimations--;
        }
        if (this.mNumNonFabricAnimations == 0 && this.mNumFabricAnimations > 0 && this.mUIManagerType != 2) {
            this.mUIManagerType = 2;
        } else {
            if (this.mNumFabricAnimations != 0 || this.mNumNonFabricAnimations <= 0 || this.mUIManagerType == 1) {
                return;
            }
            this.mUIManagerType = 1;
        }
    }

    private void enqueueFrameCallback() {
        ReactChoreographer reactChoreographer = this.mReactChoreographer;
        com.facebook.infer.annotation.a.c(reactChoreographer);
        reactChoreographer.m(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, this.mAnimatedFrameCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeAllOperations(Queue<w> queue, long j2) {
        w wVarPoll;
        com.facebook.react.animated.l nodesManager = getNodesManager();
        while (true) {
            w wVarPeek = queue.peek();
            if (wVarPeek == null || wVarPeek.b() > j2 || (wVarPoll = queue.poll()) == null) {
                return;
            } else {
                wVarPoll.a(nodesManager);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.facebook.react.animated.l getNodesManager() {
        ReactApplicationContext reactApplicationContextIfActiveOrWarn;
        if (this.mNodesManager.get() == null && (reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn()) != null) {
            this.mNodesManager.compareAndSet(null, new com.facebook.react.animated.l(reactApplicationContextIfActiveOrWarn));
        }
        return this.mNodesManager.get();
    }

    private void initializeLifecycleEventListenersForViewTag(int i2) {
        ReactApplicationContext reactApplicationContext;
        UIManager uIManagerF;
        int iA = com.facebook.react.uimanager.c1.a.a(i2);
        this.mUIManagerType = iA;
        if (iA == 2) {
            this.mNumFabricAnimations++;
        } else {
            this.mNumNonFabricAnimations++;
        }
        com.facebook.react.animated.l nodesManager = getNodesManager();
        if (nodesManager != null) {
            nodesManager.s(this.mUIManagerType);
        } else {
            ReactSoftException.logSoftException(NAME, new RuntimeException("initializeLifecycleEventListenersForViewTag could not get NativeAnimatedNodesManager"));
        }
        if (this.mInitializedForFabric && this.mUIManagerType == 2) {
            return;
        }
        if ((this.mInitializedForNonFabric && this.mUIManagerType == 1) || (reactApplicationContext = getReactApplicationContext()) == null || (uIManagerF = m0.f(reactApplicationContext, this.mUIManagerType)) == null) {
            return;
        }
        uIManagerF.addUIManagerEventListener(this);
        if (this.mUIManagerType == 2) {
            this.mInitializedForFabric = true;
        } else {
            this.mInitializedForNonFabric = true;
        }
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void addAnimatedEventToView(double d3, String str, ReadableMap readableMap) {
        int i2 = (int) d3;
        initializeLifecycleEventListenersForViewTag(i2);
        addOperation(new l(this, i2, str, readableMap));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void addListener(String str) {
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void connectAnimatedNodeToView(double d3, double d4) {
        int i2 = (int) d4;
        initializeLifecycleEventListenersForViewTag(i2);
        addOperation(new h(this, (int) d3, i2));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void connectAnimatedNodes(double d3, double d4) {
        addOperation(new f(this, (int) d3, (int) d4));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void createAnimatedNode(double d3, ReadableMap readableMap) {
        addOperation(new q(this, (int) d3, readableMap));
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didDispatchMountItems(UIManager uIManager) {
        if (this.mUIManagerType != 2) {
            return;
        }
        long j2 = this.mCurrentBatchNumber - 1;
        if (!this.mBatchingControlledByJS) {
            this.mCurrentFrameNumber++;
            if (this.mCurrentFrameNumber - this.mCurrentBatchNumber > 2) {
                this.mCurrentBatchNumber = this.mCurrentFrameNumber;
                j2 = this.mCurrentBatchNumber;
            }
        }
        executeAllOperations(this.mPreOperations, j2);
        executeAllOperations(this.mOperations, j2);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didScheduleMountItems(UIManager uIManager) {
        this.mCurrentFrameNumber++;
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void disconnectAnimatedNodeFromView(double d3, double d4) {
        int i2 = (int) d4;
        decrementInFlightAnimationsForViewTag(i2);
        addOperation(new i(this, (int) d3, i2));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void disconnectAnimatedNodes(double d3, double d4) {
        addOperation(new g(this, (int) d3, (int) d4));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void dropAnimatedNode(double d3) {
        addOperation(new u(this, (int) d3));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void extractAnimatedNodeOffset(double d3) {
        addOperation(new c(this, (int) d3));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void finishOperationBatch() {
        this.mBatchingControlledByJS = true;
        this.mCurrentBatchNumber++;
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void flattenAnimatedNodeOffset(double d3) {
        addOperation(new b(this, (int) d3));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void getValue(double d3, Callback callback) {
        addOperation(new n(this, (int) d3, callback));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        if (reactApplicationContextIfActiveOrWarn != null) {
            reactApplicationContextIfActiveOrWarn.addLifecycleEventListener(this);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        if (reactApplicationContextIfActiveOrWarn != null) {
            reactApplicationContextIfActiveOrWarn.removeLifecycleEventListener(this);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        clearFrameCallback();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        clearFrameCallback();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        enqueueFrameCallback();
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void removeAnimatedEventFromView(double d3, String str, double d4) {
        int i2 = (int) d3;
        decrementInFlightAnimationsForViewTag(i2);
        addOperation(new m(this, i2, str, (int) d4));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void removeListeners(double d3) {
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void restoreDefaultValues(double d3) {
        addPreOperation(new j(this, (int) d3));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void setAnimatedNodeOffset(double d3, double d4) {
        addOperation(new a(this, (int) d3, d4));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void setAnimatedNodeValue(double d3, double d4) {
        addOperation(new v(this, (int) d3, d4));
    }

    public void setNodesManager(com.facebook.react.animated.l lVar) {
        this.mNodesManager.set(lVar);
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void startAnimatingNode(double d3, double d4, ReadableMap readableMap, Callback callback) {
        addUnbatchedOperation(new d(this, (int) d3, (int) d4, readableMap, callback));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void startListeningToAnimatedNodeValue(double d3) {
        int i2 = (int) d3;
        addOperation(new s(this, i2, new r(i2)));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void startOperationBatch() {
        this.mBatchingControlledByJS = true;
        this.mCurrentBatchNumber++;
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void stopAnimation(double d3) {
        addOperation(new e(this, (int) d3));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void stopListeningToAnimatedNodeValue(double d3) {
        addOperation(new t(this, (int) d3));
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willDispatchViewUpdates(UIManager uIManager) {
        if ((this.mOperations.isEmpty() && this.mPreOperations.isEmpty()) || this.mUIManagerType == 2) {
            return;
        }
        long j2 = this.mCurrentBatchNumber;
        this.mCurrentBatchNumber = 1 + j2;
        o oVar = new o(j2);
        p pVar = new p(j2);
        UIManagerModule uIManagerModule = (UIManagerModule) uIManager;
        uIManagerModule.prependUIBlock(oVar);
        uIManagerModule.addUIBlock(pVar);
    }

    private abstract class w {
        long a;

        private w(NativeAnimatedModule nativeAnimatedModule) {
            this.a = -1L;
        }

        abstract void a(com.facebook.react.animated.l lVar);

        public long b() {
            return this.a;
        }

        public void c(long j) {
            this.a = j;
        }

        /* synthetic */ w(NativeAnimatedModule nativeAnimatedModule, k kVar) {
            this(nativeAnimatedModule);
        }
    }
}
