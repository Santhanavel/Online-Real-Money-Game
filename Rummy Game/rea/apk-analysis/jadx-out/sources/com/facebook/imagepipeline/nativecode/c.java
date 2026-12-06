package com.facebook.imagepipeline.nativecode;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: NativeImageTranscoderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static com.facebook.imagepipeline.k.d a(int i, boolean z, boolean z2) {
        try {
            return (com.facebook.imagepipeline.k.d) Class.forName("com.facebook.imagepipeline.nativecode.NativeJpegTranscoderFactory").getConstructor(Integer.TYPE, Boolean.TYPE, Boolean.TYPE).newInstance(Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z2));
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException e2) {
            throw new RuntimeException("Dependency ':native-imagetranscoder' is needed to use the default native image transcoder.", e2);
        }
    }
}
