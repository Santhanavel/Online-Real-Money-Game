package com.facebook.imagepipeline.producers;

import android.net.Uri;
import android.util.Base64;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: DataFetchProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends d0 {
    public m(com.facebook.common.memory.g gVar) {
        super(p1.b.d.b.a.a(), gVar);
    }

    static byte[] g(String str) {
        p1.b.d.c.k.b(Boolean.valueOf(str.substring(0, 5).equals("data:")));
        int iIndexOf = str.indexOf(44);
        String strSubstring = str.substring(iIndexOf + 1, str.length());
        if (h(str.substring(0, iIndexOf))) {
            return Base64.decode(strSubstring, 0);
        }
        String strDecode = Uri.decode(strSubstring);
        p1.b.d.c.k.g(strDecode);
        return strDecode.getBytes();
    }

    static boolean h(String str) {
        if (!str.contains(";")) {
            return false;
        }
        String[] strArrSplit = str.split(";");
        return strArrSplit[strArrSplit.length - 1].equals("base64");
    }

    @Override // com.facebook.imagepipeline.producers.d0
    protected com.facebook.imagepipeline.image.d d(ImageRequest imageRequest) throws IOException {
        byte[] bArrG = g(imageRequest.r().toString());
        return c(new ByteArrayInputStream(bArrG), bArrG.length);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    protected String f() {
        return "DataFetchProducer";
    }
}
