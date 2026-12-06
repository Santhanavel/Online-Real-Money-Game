package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.p.k;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.SingleRequest;
import com.bumptech.glide.request.j.j;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<com.bumptech.glide.g<TranscodeType>>] */
/* JADX INFO: compiled from: RequestBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class g<TranscodeType> extends com.bumptech.glide.request.a<g<TranscodeType>> implements Cloneable {
    protected static final com.bumptech.glide.request.g DOWNLOAD_ONLY_OPTIONS = new com.bumptech.glide.request.g().diskCacheStrategy(com.bumptech.glide.load.engine.i.f2259b).priority(Priority.LOW).skipMemoryCache(true);
    private final Context context;
    private g<TranscodeType> errorBuilder;
    private final c glide;
    private final e glideContext;
    private boolean isDefaultTransitionOptionsSet;
    private boolean isModelSet;
    private boolean isThumbnailBuilt;
    private Object model;
    private List<com.bumptech.glide.request.f<TranscodeType>> requestListeners;
    private final h requestManager;
    private Float thumbSizeMultiplier;
    private g<TranscodeType> thumbnailBuilder;
    private final Class<TranscodeType> transcodeClass;
    private i<?, ? super TranscodeType> transitionOptions;

    /* JADX INFO: compiled from: RequestBuilder.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f2181b;

        static {
            int[] iArr = new int[Priority.values().length];
            f2181b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2181b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2181b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2181b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    protected g(c cVar, h hVar, Class<TranscodeType> cls, Context context) {
        this.isDefaultTransitionOptionsSet = true;
        this.glide = cVar;
        this.requestManager = hVar;
        this.transcodeClass = cls;
        this.context = context;
        this.transitionOptions = hVar.getDefaultTransitionOptions(cls);
        this.glideContext = cVar.k();
        initRequestListeners(hVar.getDefaultRequestListeners());
        apply((com.bumptech.glide.request.a<?>) hVar.getDefaultRequestOptions());
    }

    private com.bumptech.glide.request.d buildRequest(j<TranscodeType> jVar, com.bumptech.glide.request.f<TranscodeType> fVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        return buildRequestRecursive(new Object(), jVar, fVar, null, this.transitionOptions, aVar.getPriority(), aVar.getOverrideWidth(), aVar.getOverrideHeight(), aVar, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.bumptech.glide.request.d buildRequestRecursive(Object obj, j<TranscodeType> jVar, com.bumptech.glide.request.f<TranscodeType> fVar, RequestCoordinator requestCoordinator, i<?, ? super TranscodeType> iVar, Priority priority, int i, int i2, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        RequestCoordinator requestCoordinator2;
        RequestCoordinator bVar;
        if (this.errorBuilder != null) {
            bVar = new com.bumptech.glide.request.b(obj, requestCoordinator);
            requestCoordinator2 = bVar;
        } else {
            requestCoordinator2 = null;
            bVar = requestCoordinator;
        }
        com.bumptech.glide.request.d dVarBuildThumbnailRequestRecursive = buildThumbnailRequestRecursive(obj, jVar, fVar, bVar, iVar, priority, i, i2, aVar, executor);
        if (requestCoordinator2 == null) {
            return dVarBuildThumbnailRequestRecursive;
        }
        int overrideWidth = this.errorBuilder.getOverrideWidth();
        int overrideHeight = this.errorBuilder.getOverrideHeight();
        if (k.t(i, i2) && !this.errorBuilder.isValidOverride()) {
            overrideWidth = aVar.getOverrideWidth();
            overrideHeight = aVar.getOverrideHeight();
        }
        g<TranscodeType> gVar = this.errorBuilder;
        com.bumptech.glide.request.b bVar2 = requestCoordinator2;
        bVar2.q(dVarBuildThumbnailRequestRecursive, gVar.buildRequestRecursive(obj, jVar, fVar, bVar2, gVar.transitionOptions, gVar.getPriority(), overrideWidth, overrideHeight, this.errorBuilder, executor));
        return bVar2;
    }

    private com.bumptech.glide.request.d buildThumbnailRequestRecursive(Object obj, j<TranscodeType> jVar, com.bumptech.glide.request.f<TranscodeType> fVar, RequestCoordinator requestCoordinator, i<?, ? super TranscodeType> iVar, Priority priority, int i, int i2, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        g<TranscodeType> gVar = this.thumbnailBuilder;
        if (gVar == null) {
            if (this.thumbSizeMultiplier == null) {
                return obtainRequest(obj, jVar, fVar, aVar, requestCoordinator, iVar, priority, i, i2, executor);
            }
            com.bumptech.glide.request.i iVar2 = new com.bumptech.glide.request.i(obj, requestCoordinator);
            iVar2.p(obtainRequest(obj, jVar, fVar, aVar, iVar2, iVar, priority, i, i2, executor), obtainRequest(obj, jVar, fVar, aVar.mo0clone().sizeMultiplier(this.thumbSizeMultiplier.floatValue()), iVar2, iVar, getThumbnailPriority(priority), i, i2, executor));
            return iVar2;
        }
        if (this.isThumbnailBuilt) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        i<?, ? super TranscodeType> iVar3 = gVar.isDefaultTransitionOptionsSet ? iVar : gVar.transitionOptions;
        Priority priority2 = this.thumbnailBuilder.isPrioritySet() ? this.thumbnailBuilder.getPriority() : getThumbnailPriority(priority);
        int overrideWidth = this.thumbnailBuilder.getOverrideWidth();
        int overrideHeight = this.thumbnailBuilder.getOverrideHeight();
        if (k.t(i, i2) && !this.thumbnailBuilder.isValidOverride()) {
            overrideWidth = aVar.getOverrideWidth();
            overrideHeight = aVar.getOverrideHeight();
        }
        com.bumptech.glide.request.i iVar4 = new com.bumptech.glide.request.i(obj, requestCoordinator);
        com.bumptech.glide.request.d dVarObtainRequest = obtainRequest(obj, jVar, fVar, aVar, iVar4, iVar, priority, i, i2, executor);
        this.isThumbnailBuilt = true;
        g<TranscodeType> gVar2 = this.thumbnailBuilder;
        com.bumptech.glide.request.d dVarBuildRequestRecursive = gVar2.buildRequestRecursive(obj, jVar, fVar, iVar4, iVar3, priority2, overrideWidth, overrideHeight, gVar2, executor);
        this.isThumbnailBuilt = false;
        iVar4.p(dVarObtainRequest, dVarBuildRequestRecursive);
        return iVar4;
    }

    private g<TranscodeType> cloneWithNullErrorAndThumbnail() {
        return mo0clone().error((g) null).thumbnail((g) null);
    }

    private Priority getThumbnailPriority(Priority priority) {
        int i = a.f2181b[priority.ordinal()];
        if (i == 1) {
            return Priority.NORMAL;
        }
        if (i == 2) {
            return Priority.HIGH;
        }
        if (i == 3 || i == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + getPriority());
    }

    @SuppressLint({"CheckResult"})
    private void initRequestListeners(List<com.bumptech.glide.request.f<Object>> list) {
        Iterator<com.bumptech.glide.request.f<Object>> it = list.iterator();
        while (it.hasNext()) {
            addListener((com.bumptech.glide.request.f) it.next());
        }
    }

    private boolean isSkipMemoryCacheWithCompletePreviousRequest(com.bumptech.glide.request.a<?> aVar, com.bumptech.glide.request.d dVar) {
        return !aVar.isMemoryCacheable() && dVar.k();
    }

    private g<TranscodeType> loadGeneric(Object obj) {
        if (isAutoCloneEnabled()) {
            return mo0clone().loadGeneric(obj);
        }
        this.model = obj;
        this.isModelSet = true;
        return selfOrThrowIfLocked();
    }

    private com.bumptech.glide.request.d obtainRequest(Object obj, j<TranscodeType> jVar, com.bumptech.glide.request.f<TranscodeType> fVar, com.bumptech.glide.request.a<?> aVar, RequestCoordinator requestCoordinator, i<?, ? super TranscodeType> iVar, Priority priority, int i, int i2, Executor executor) {
        Context context = this.context;
        e eVar = this.glideContext;
        return SingleRequest.y(context, eVar, obj, this.model, this.transcodeClass, aVar, i, i2, priority, jVar, fVar, this.requestListeners, requestCoordinator, eVar.f(), iVar.b(), executor);
    }

    public g<TranscodeType> addListener(com.bumptech.glide.request.f<TranscodeType> fVar) {
        if (isAutoCloneEnabled()) {
            return mo0clone().addListener(fVar);
        }
        if (fVar != null) {
            if (this.requestListeners == null) {
                this.requestListeners = new ArrayList();
            }
            this.requestListeners.add(fVar);
        }
        return selfOrThrowIfLocked();
    }

    @Override // com.bumptech.glide.request.a
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a apply(com.bumptech.glide.request.a aVar) {
        return apply((com.bumptech.glide.request.a<?>) aVar);
    }

    @Deprecated
    public <Y extends j<File>> Y downloadOnly(Y y) {
        return (Y) getDownloadOnlyRequest().into(y);
    }

    public g<TranscodeType> error(g<TranscodeType> gVar) {
        if (isAutoCloneEnabled()) {
            return mo0clone().error((g) gVar);
        }
        this.errorBuilder = gVar;
        return selfOrThrowIfLocked();
    }

    protected g<File> getDownloadOnlyRequest() {
        return new g(File.class, this).apply((com.bumptech.glide.request.a<?>) DOWNLOAD_ONLY_OPTIONS);
    }

    public <Y extends j<TranscodeType>> Y into(Y y) {
        return (Y) into(y, null, com.bumptech.glide.p.e.b());
    }

    public g<TranscodeType> listener(com.bumptech.glide.request.f<TranscodeType> fVar) {
        if (isAutoCloneEnabled()) {
            return mo0clone().listener(fVar);
        }
        this.requestListeners = null;
        return addListener(fVar);
    }

    public j<TranscodeType> preload(int i, int i2) {
        return into(com.bumptech.glide.request.j.h.i(this.requestManager, i, i2));
    }

    public com.bumptech.glide.request.c<TranscodeType> submit() {
        return submit(RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION);
    }

    public g<TranscodeType> thumbnail(g<TranscodeType> gVar) {
        if (isAutoCloneEnabled()) {
            return mo0clone().thumbnail(gVar);
        }
        this.thumbnailBuilder = gVar;
        return selfOrThrowIfLocked();
    }

    public g<TranscodeType> transition(i<?, ? super TranscodeType> iVar) {
        if (isAutoCloneEnabled()) {
            return mo0clone().transition(iVar);
        }
        com.bumptech.glide.p.j.d(iVar);
        this.transitionOptions = iVar;
        this.isDefaultTransitionOptionsSet = false;
        return selfOrThrowIfLocked();
    }

    @Override // com.bumptech.glide.request.a
    public g<TranscodeType> apply(com.bumptech.glide.request.a<?> aVar) {
        com.bumptech.glide.p.j.d(aVar);
        return (g) super.apply(aVar);
    }

    @Deprecated
    public com.bumptech.glide.request.c<File> downloadOnly(int i, int i2) {
        return getDownloadOnlyRequest().submit(i, i2);
    }

    <Y extends j<TranscodeType>> Y into(Y y, com.bumptech.glide.request.f<TranscodeType> fVar, Executor executor) {
        return (Y) into(y, fVar, this, executor);
    }

    public com.bumptech.glide.request.c<TranscodeType> submit(int i, int i2) {
        com.bumptech.glide.request.e eVar = new com.bumptech.glide.request.e(i, i2);
        return (com.bumptech.glide.request.c) into(eVar, eVar, com.bumptech.glide.p.e.a());
    }

    private <Y extends j<TranscodeType>> Y into(Y y, com.bumptech.glide.request.f<TranscodeType> fVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        com.bumptech.glide.p.j.d(y);
        if (this.isModelSet) {
            com.bumptech.glide.request.d dVarBuildRequest = buildRequest(y, fVar, aVar, executor);
            com.bumptech.glide.request.d request = y.getRequest();
            if (dVarBuildRequest.d(request) && !isSkipMemoryCacheWithCompletePreviousRequest(aVar, request)) {
                com.bumptech.glide.p.j.d(request);
                if (!request.isRunning()) {
                    request.i();
                }
                return y;
            }
            this.requestManager.clear((j<?>) y);
            y.c(dVarBuildRequest);
            this.requestManager.track(y, dVarBuildRequest);
            return y;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    @Override // com.bumptech.glide.request.a
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public g<TranscodeType> mo0clone() {
        g<TranscodeType> gVar = (g) super.mo0clone();
        gVar.transitionOptions = gVar.transitionOptions.clone();
        if (gVar.requestListeners != null) {
            gVar.requestListeners = new ArrayList(gVar.requestListeners);
        }
        g<TranscodeType> gVar2 = gVar.thumbnailBuilder;
        if (gVar2 != null) {
            gVar.thumbnailBuilder = gVar2.mo0clone();
        }
        g<TranscodeType> gVar3 = gVar.errorBuilder;
        if (gVar3 != null) {
            gVar.errorBuilder = gVar3.mo0clone();
        }
        return gVar;
    }

    public j<TranscodeType> preload() {
        return preload(RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION);
    }

    public g<TranscodeType> error(Object obj) {
        if (obj == null) {
            return error((g) null);
        }
        return error((g) cloneWithNullErrorAndThumbnail().mo6load(obj));
    }

    public g<TranscodeType> thumbnail(g<TranscodeType>... gVarArr) {
        if (gVarArr != null && gVarArr.length != 0) {
            return thumbnail(Arrays.asList(gVarArr));
        }
        return thumbnail((g) null);
    }

    public g<TranscodeType> thumbnail(List<g<TranscodeType>> list) {
        g<TranscodeType> gVarThumbnail = null;
        if (list != null && !list.isEmpty()) {
            for (int size = list.size() - 1; size >= 0; size--) {
                g<TranscodeType> gVar = list.get(size);
                if (gVar != null) {
                    gVarThumbnail = gVarThumbnail == null ? gVar : gVar.thumbnail(gVarThumbnail);
                }
            }
            return thumbnail(gVarThumbnail);
        }
        return thumbnail((g) null);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public g<TranscodeType> mo6load(Object obj) {
        return loadGeneric(obj);
    }

    @SuppressLint({"CheckResult"})
    protected g(Class<TranscodeType> cls, g<?> gVar) {
        this(gVar.glide, gVar.requestManager, cls, gVar.context);
        this.model = gVar.model;
        this.isModelSet = gVar.isModelSet;
        apply((com.bumptech.glide.request.a<?>) gVar);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public g<TranscodeType> mo1load(Bitmap bitmap) {
        return loadGeneric(bitmap).apply((com.bumptech.glide.request.a<?>) com.bumptech.glide.request.g.diskCacheStrategyOf(com.bumptech.glide.load.engine.i.a));
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public g<TranscodeType> mo2load(Drawable drawable) {
        return loadGeneric(drawable).apply((com.bumptech.glide.request.a<?>) com.bumptech.glide.request.g.diskCacheStrategyOf(com.bumptech.glide.load.engine.i.a));
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public g<TranscodeType> mo7load(String str) {
        return loadGeneric(str);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public g<TranscodeType> mo3load(Uri uri) {
        return loadGeneric(uri);
    }

    public g<TranscodeType> thumbnail(float f) {
        if (isAutoCloneEnabled()) {
            return mo0clone().thumbnail(f);
        }
        if (f >= 0.0f && f <= 1.0f) {
            this.thumbSizeMultiplier = Float.valueOf(f);
            return selfOrThrowIfLocked();
        }
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    public com.bumptech.glide.request.j.k<ImageView, TranscodeType> into(ImageView imageView) {
        com.bumptech.glide.request.a aVarOptionalCenterCrop;
        k.b();
        com.bumptech.glide.p.j.d(imageView);
        if (!isTransformationSet() && isTransformationAllowed() && imageView.getScaleType() != null) {
            switch (a.a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarOptionalCenterCrop = mo0clone().optionalCenterCrop();
                    break;
                case 2:
                    aVarOptionalCenterCrop = mo0clone().optionalCenterInside();
                    break;
                case 3:
                case 4:
                case 5:
                    aVarOptionalCenterCrop = mo0clone().optionalFitCenter();
                    break;
                case 6:
                    aVarOptionalCenterCrop = mo0clone().optionalCenterInside();
                    break;
                default:
                    aVarOptionalCenterCrop = this;
                    break;
            }
        } else {
            aVarOptionalCenterCrop = this;
        }
        return (com.bumptech.glide.request.j.k) into(this.glideContext.a(imageView, this.transcodeClass), null, aVarOptionalCenterCrop, com.bumptech.glide.p.e.b());
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public g<TranscodeType> mo4load(File file) {
        return loadGeneric(file);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public g<TranscodeType> mo5load(Integer num) {
        return loadGeneric(num).apply((com.bumptech.glide.request.a<?>) com.bumptech.glide.request.g.signatureOf(com.bumptech.glide.o.a.c(this.context)));
    }

    @Override // 
    @Deprecated
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public g<TranscodeType> mo8load(URL url) {
        return loadGeneric(url);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public g<TranscodeType> mo9load(byte[] bArr) {
        g<TranscodeType> gVarLoadGeneric = loadGeneric(bArr);
        if (!gVarLoadGeneric.isDiskCacheStrategySet()) {
            gVarLoadGeneric = gVarLoadGeneric.apply((com.bumptech.glide.request.a<?>) com.bumptech.glide.request.g.diskCacheStrategyOf(com.bumptech.glide.load.engine.i.a));
        }
        return !gVarLoadGeneric.isSkipMemoryCacheSet() ? gVarLoadGeneric.apply((com.bumptech.glide.request.a<?>) com.bumptech.glide.request.g.skipMemoryCacheOf(true)) : gVarLoadGeneric;
    }

    @Deprecated
    public com.bumptech.glide.request.c<TranscodeType> into(int i, int i2) {
        return submit(i, i2);
    }
}
