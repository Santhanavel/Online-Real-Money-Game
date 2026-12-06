package com.horcrux.svg;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: GlyphPathBag.java */
/* JADX INFO: loaded from: classes2.dex */
class i {
    private final ArrayList<Path> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[][] f4992b;
    private final Paint c;

    i(Paint paint) {
        ArrayList<Path> arrayList = new ArrayList<>();
        this.a = arrayList;
        this.f4992b = new int[256][];
        this.c = paint;
        arrayList.add(new Path());
    }

    private int a(char c) {
        int[] iArr = this.f4992b[c >> '\b'];
        if (iArr == null) {
            return 0;
        }
        return iArr[c & 255];
    }

    Path b(char c, String str) {
        Path path;
        int iA = a(c);
        if (iA != 0) {
            path = this.a.get(iA);
        } else {
            Path path2 = new Path();
            this.c.getTextPath(str, 0, 1, 0.0f, 0.0f, path2);
            int[][] iArr = this.f4992b;
            int i = c >> '\b';
            int[] iArr2 = iArr[i];
            if (iArr2 == null) {
                iArr2 = new int[256];
                iArr[i] = iArr2;
            }
            iArr2[c & 255] = this.a.size();
            this.a.add(path2);
            path = path2;
        }
        Path path3 = new Path();
        path3.addPath(path);
        return path3;
    }
}
