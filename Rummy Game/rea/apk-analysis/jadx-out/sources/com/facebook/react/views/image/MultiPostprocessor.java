package com.facebook.react.views.image;

import android.graphics.Bitmap;
import com.facebook.cache.common.d;
import com.facebook.common.references.a;
import com.facebook.imagepipeline.b.f;
import com.facebook.imagepipeline.request.b;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MultiPostprocessor implements b {
    private final List<b> mPostprocessors;

    private MultiPostprocessor(List<b> list) {
        this.mPostprocessors = new LinkedList(list);
    }

    public static b from(List<b> list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? new MultiPostprocessor(list) : list.get(0);
        }
        return null;
    }

    @Override // com.facebook.imagepipeline.request.b
    public String getName() {
        StringBuilder sb = new StringBuilder();
        for (b bVar : this.mPostprocessors) {
            if (sb.length() > 0) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(bVar.getName());
        }
        sb.insert(0, "MultiPostProcessor (");
        sb.append(")");
        return sb.toString();
    }

    @Override // com.facebook.imagepipeline.request.b
    public com.facebook.cache.common.b getPostprocessorCacheKey() {
        LinkedList linkedList = new LinkedList();
        Iterator<b> it = this.mPostprocessors.iterator();
        while (it.hasNext()) {
            linkedList.push(it.next().getPostprocessorCacheKey());
        }
        return new d(linkedList);
    }

    @Override // com.facebook.imagepipeline.request.b
    public a<Bitmap> process(Bitmap bitmap, f fVar) {
        a<Bitmap> aVarProcess = null;
        try {
            Iterator<b> it = this.mPostprocessors.iterator();
            a<Bitmap> aVarClone = null;
            while (it.hasNext()) {
                aVarProcess = it.next().process(aVarClone != null ? aVarClone.l() : bitmap, fVar);
                a.g(aVarClone);
                aVarClone = aVarProcess.clone();
            }
            return aVarProcess.clone();
        } finally {
            a.g(aVarProcess);
        }
    }
}
