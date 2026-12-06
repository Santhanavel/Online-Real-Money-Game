package com.facebook.react.modules.image;

import android.net.Uri;
import android.os.AsyncTask;
import android.util.SparseArray;
import com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec;
import com.facebook.imagepipeline.c.h;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.image.ReactCallerContextFactory;
import com.facebook.react.views.imagehelper.ImageSource;
import com.facebook.react.views.text.ReactBaseTextShadowNode;
import in.juspay.hypersdk.core.Labels;

/* JADX INFO: loaded from: classes2.dex */
@com.facebook.react.x.a.a(name = ImageLoaderModule.NAME)
public class ImageLoaderModule extends NativeImageLoaderAndroidSpec implements LifecycleEventListener {
    private static final String ERROR_GET_SIZE_FAILURE = "E_GET_SIZE_FAILURE";
    private static final String ERROR_INVALID_URI = "E_INVALID_URI";
    private static final String ERROR_PREFETCH_FAILURE = "E_PREFETCH_FAILURE";
    public static final String NAME = "ImageLoader";
    private final Object mCallerContext;
    private ReactCallerContextFactory mCallerContextFactory;
    private final Object mEnqueuedRequestMonitor;
    private final SparseArray<com.facebook.datasource.b<Void>> mEnqueuedRequests;
    private h mImagePipeline;

    class a extends com.facebook.datasource.a<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
        final /* synthetic */ Promise a;

        a(ImageLoaderModule imageLoaderModule, Promise promise) {
            this.a = promise;
        }

        @Override // com.facebook.datasource.a
        protected void e(com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> bVar) {
            this.a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE, bVar.b());
        }

        @Override // com.facebook.datasource.a
        protected void f(com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> bVar) {
            if (bVar.isFinished()) {
                com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVarE = bVar.e();
                try {
                    if (aVarE == null) {
                        this.a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE);
                        return;
                    }
                    try {
                        com.facebook.imagepipeline.image.b bVarL = aVarE.l();
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        writableMapCreateMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, bVarL.b());
                        writableMapCreateMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, bVarL.a());
                        this.a.resolve(writableMapCreateMap);
                    } catch (Exception e2) {
                        this.a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE, e2);
                    }
                } finally {
                    com.facebook.common.references.a.g(aVarE);
                }
            }
        }
    }

    class b extends com.facebook.datasource.a<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
        final /* synthetic */ Promise a;

        b(ImageLoaderModule imageLoaderModule, Promise promise) {
            this.a = promise;
        }

        @Override // com.facebook.datasource.a
        protected void e(com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> bVar) {
            this.a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE, bVar.b());
        }

        @Override // com.facebook.datasource.a
        protected void f(com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> bVar) {
            if (bVar.isFinished()) {
                com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVarE = bVar.e();
                try {
                    if (aVarE == null) {
                        this.a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE);
                        return;
                    }
                    try {
                        com.facebook.imagepipeline.image.b bVarL = aVarE.l();
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        writableMapCreateMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, bVarL.b());
                        writableMapCreateMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, bVarL.a());
                        this.a.resolve(writableMapCreateMap);
                    } catch (Exception e2) {
                        this.a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE, e2);
                    }
                } finally {
                    com.facebook.common.references.a.g(aVarE);
                }
            }
        }
    }

    class c extends com.facebook.datasource.a<Void> {
        final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f3074b;

        c(int i, Promise promise) {
            this.a = i;
            this.f3074b = promise;
        }

        @Override // com.facebook.datasource.a
        protected void e(com.facebook.datasource.b<Void> bVar) {
            try {
                ImageLoaderModule.this.removeRequest(this.a);
                this.f3074b.reject(ImageLoaderModule.ERROR_PREFETCH_FAILURE, bVar.b());
            } finally {
                bVar.close();
            }
        }

        @Override // com.facebook.datasource.a
        protected void f(com.facebook.datasource.b<Void> bVar) {
            try {
                if (bVar.isFinished()) {
                    try {
                        ImageLoaderModule.this.removeRequest(this.a);
                        this.f3074b.resolve(Boolean.TRUE);
                    } catch (Exception e2) {
                        this.f3074b.reject(ImageLoaderModule.ERROR_PREFETCH_FAILURE, e2);
                    }
                }
            } finally {
                bVar.close();
            }
        }
    }

    class d extends GuardedAsyncTask<Void, Void> {
        final /* synthetic */ ReadableArray a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f3075b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ReactContext reactContext, ReadableArray readableArray, Promise promise) {
            super(reactContext);
            this.a = readableArray;
            this.f3075b = promise;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.react.bridge.GuardedAsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void doInBackgroundGuarded(Void... voidArr) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            h imagePipeline = ImageLoaderModule.this.getImagePipeline();
            for (int i = 0; i < this.a.size(); i++) {
                String string = this.a.getString(i);
                Uri uri = Uri.parse(string);
                if (imagePipeline.m(uri)) {
                    writableMapCreateMap.putString(string, Labels.Device.MEMORY);
                } else if (imagePipeline.o(uri)) {
                    writableMapCreateMap.putString(string, "disk");
                }
            }
            this.f3075b.resolve(writableMapCreateMap);
        }
    }

    public ImageLoaderModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mEnqueuedRequestMonitor = new Object();
        this.mEnqueuedRequests = new SparseArray<>();
        this.mImagePipeline = null;
        this.mCallerContext = this;
    }

    private Object getCallerContext() {
        ReactCallerContextFactory reactCallerContextFactory = this.mCallerContextFactory;
        return reactCallerContextFactory != null ? reactCallerContextFactory.getOrCreateCallerContext("", "") : this.mCallerContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public h getImagePipeline() {
        h hVar = this.mImagePipeline;
        return hVar != null ? hVar : com.facebook.drawee.backends.pipeline.c.a();
    }

    private void registerRequest(int i, com.facebook.datasource.b<Void> bVar) {
        synchronized (this.mEnqueuedRequestMonitor) {
            this.mEnqueuedRequests.put(i, bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.facebook.datasource.b<Void> removeRequest(int i) {
        com.facebook.datasource.b<Void> bVar;
        synchronized (this.mEnqueuedRequestMonitor) {
            bVar = this.mEnqueuedRequests.get(i);
            this.mEnqueuedRequests.remove(i);
        }
        return bVar;
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    public void abortRequest(double d3) {
        com.facebook.datasource.b<Void> bVarRemoveRequest = removeRequest((int) d3);
        if (bVarRemoveRequest != null) {
            bVarRemoveRequest.close();
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void getSize(String str, Promise promise) {
        if (str == null || str.isEmpty()) {
            promise.reject(ERROR_INVALID_URI, "Cannot get the size of an image for an empty URI");
        } else {
            getImagePipeline().d(ImageRequestBuilder.s(new ImageSource(getReactApplicationContext(), str).getUri()).a(), getCallerContext()).f(new a(this, promise), p1.b.d.b.a.a());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void getSizeWithHeaders(String str, ReadableMap readableMap, Promise promise) {
        if (str == null || str.isEmpty()) {
            promise.reject(ERROR_INVALID_URI, "Cannot get the size of an image for an empty URI");
        } else {
            getImagePipeline().d(com.facebook.react.modules.fresco.a.x(ImageRequestBuilder.s(new ImageSource(getReactApplicationContext(), str).getUri()), readableMap), getCallerContext()).f(new b(this, promise), p1.b.d.b.a.a());
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        synchronized (this.mEnqueuedRequestMonitor) {
            int size = this.mEnqueuedRequests.size();
            for (int i = 0; i < size; i++) {
                com.facebook.datasource.b<Void> bVarValueAt = this.mEnqueuedRequests.valueAt(i);
                if (bVarValueAt != null) {
                    bVarValueAt.close();
                }
            }
            this.mEnqueuedRequests.clear();
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    public void prefetchImage(String str, double d3, Promise promise) {
        int i = (int) d3;
        if (str == null || str.isEmpty()) {
            promise.reject(ERROR_INVALID_URI, "Cannot prefetch an image for an empty URI");
            return;
        }
        com.facebook.datasource.b<Void> bVarS = getImagePipeline().s(ImageRequestBuilder.s(Uri.parse(str)).a(), getCallerContext());
        c cVar = new c(i, promise);
        registerRequest(i, bVarS);
        bVarS.f(cVar, p1.b.d.b.a.a());
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void queryCache(ReadableArray readableArray, Promise promise) {
        new d(getReactApplicationContext(), readableArray, promise).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public ImageLoaderModule(ReactApplicationContext reactApplicationContext, Object obj) {
        super(reactApplicationContext);
        this.mEnqueuedRequestMonitor = new Object();
        this.mEnqueuedRequests = new SparseArray<>();
        this.mImagePipeline = null;
        this.mCallerContext = obj;
    }

    public ImageLoaderModule(ReactApplicationContext reactApplicationContext, h hVar, ReactCallerContextFactory reactCallerContextFactory) {
        super(reactApplicationContext);
        this.mEnqueuedRequestMonitor = new Object();
        this.mEnqueuedRequests = new SparseArray<>();
        this.mImagePipeline = null;
        this.mCallerContextFactory = reactCallerContextFactory;
        this.mImagePipeline = hVar;
        this.mCallerContext = null;
    }
}
