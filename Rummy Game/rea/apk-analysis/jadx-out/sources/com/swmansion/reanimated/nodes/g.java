package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.ReadableMap;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: compiled from: ConcatNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final NumberFormat f5283b;
    private final int[] a;

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.ENGLISH);
        f5283b = numberFormat;
        numberFormat.setMinimumFractionDigits(0);
        f5283b.setGroupingUsed(false);
    }

    public g(int i, ReadableMap readableMap, com.swmansion.reanimated.b bVar) {
        super(i, readableMap, bVar);
        this.a = com.swmansion.reanimated.e.a(readableMap.getArray("input"));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.swmansion.reanimated.nodes.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String evaluate() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                return sb.toString();
            }
            Object objValue = this.mNodesManager.o(iArr[i], m.class).value();
            if (objValue instanceof Double) {
                objValue = f5283b.format((Double) objValue);
            }
            sb.append(objValue);
            i++;
        }
    }
}
