package com.dylanvann.fastimage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.load.j.h;
import com.bumptech.glide.load.j.j;
import com.bumptech.glide.request.g;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FastImageViewConverter.java */
/* JADX INFO: loaded from: classes.dex */
class a {
    private static final Drawable a = new ColorDrawable(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, FastImageCacheControl> f2676b = new C0160a();
    private static final Map<String, Priority> c = new b();
    private static final Map<String, ImageView.ScaleType> d = new c();

    /* JADX INFO: renamed from: com.dylanvann.fastimage.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FastImageViewConverter.java */
    static class C0160a extends HashMap<String, FastImageCacheControl> {
        C0160a() {
            put("immutable", FastImageCacheControl.IMMUTABLE);
            put("web", FastImageCacheControl.WEB);
            put("cacheOnly", FastImageCacheControl.CACHE_ONLY);
        }
    }

    /* JADX INFO: compiled from: FastImageViewConverter.java */
    static class b extends HashMap<String, Priority> {
        b() {
            put("low", Priority.LOW);
            put("normal", Priority.NORMAL);
            put("high", Priority.HIGH);
        }
    }

    /* JADX INFO: compiled from: FastImageViewConverter.java */
    static class c extends HashMap<String, ImageView.ScaleType> {
        c() {
            put("contain", ImageView.ScaleType.FIT_CENTER);
            put("cover", ImageView.ScaleType.CENTER_CROP);
            put("stretch", ImageView.ScaleType.FIT_XY);
            put("center", ImageView.ScaleType.CENTER_INSIDE);
        }
    }

    /* JADX INFO: compiled from: FastImageViewConverter.java */
    static /* synthetic */ class d {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FastImageCacheControl.values().length];
            a = iArr;
            try {
                iArr[FastImageCacheControl.WEB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[FastImageCacheControl.CACHE_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[FastImageCacheControl.IMMUTABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static FastImageCacheControl a(ReadableMap readableMap) {
        return (FastImageCacheControl) h("cache", "immutable", f2676b, readableMap);
    }

    static h b(ReadableMap readableMap) {
        h hVar = h.a;
        if (!readableMap.hasKey("headers")) {
            return hVar;
        }
        ReadableMap map = readableMap.getMap("headers");
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
        j.a aVar = new j.a();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            aVar.b(strNextKey, map.getString(strNextKey));
        }
        return aVar.c();
    }

    static FastImageSource c(Context context, ReadableMap readableMap) {
        return new FastImageSource(context, readableMap.getString("uri"), b(readableMap));
    }

    static g d(Context context, FastImageSource fastImageSource, ReadableMap readableMap) {
        Boolean bool;
        Priority priorityE = e(readableMap);
        FastImageCacheControl fastImageCacheControlA = a(readableMap);
        i iVar = i.c;
        Boolean bool2 = Boolean.FALSE;
        int i = d.a[fastImageCacheControlA.ordinal()];
        if (i == 1) {
            iVar = i.a;
            bool = Boolean.TRUE;
        } else if (i != 2) {
            bool = bool2;
        } else {
            bool2 = Boolean.TRUE;
            bool = bool2;
        }
        g gVarPlaceholder = new g().diskCacheStrategy(iVar).onlyRetrieveFromCache(bool2.booleanValue()).skipMemoryCache(bool.booleanValue()).priority(priorityE).placeholder(a);
        return fastImageSource.isResource() ? gVarPlaceholder.apply(g.signatureOf(com.bumptech.glide.o.b.c(context))) : gVarPlaceholder;
    }

    private static Priority e(ReadableMap readableMap) {
        return (Priority) h("priority", "normal", c, readableMap);
    }

    static ImageView.ScaleType f(String str) {
        return (ImageView.ScaleType) g("resizeMode", "cover", d, str);
    }

    private static <T> T g(String str, String str2, Map<String, T> map, String str3) {
        if (str3 != null) {
            str2 = str3;
        }
        T t2 = map.get(str2);
        if (t2 != null) {
            return t2;
        }
        throw new JSApplicationIllegalArgumentException("FastImage, invalid " + str + " : " + str2);
    }

    private static <T> T h(String str, String str2, Map<String, T> map, ReadableMap readableMap) {
        String string = null;
        if (readableMap != null) {
            try {
                string = readableMap.getString(str);
            } catch (NoSuchKeyException unused) {
            }
        }
        return (T) g(str, str2, map, string);
    }
}
