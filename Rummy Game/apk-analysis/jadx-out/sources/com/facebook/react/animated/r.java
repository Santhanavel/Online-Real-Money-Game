package com.facebook.react.animated;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TransformAnimatedNode.java */
/* JADX INFO: loaded from: classes2.dex */
class r extends com.facebook.react.animated.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f3006e;
    private final List<d> f;

    /* JADX INFO: compiled from: TransformAnimatedNode.java */
    private class b extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3007b;

        private b(r rVar) {
            super();
        }
    }

    /* JADX INFO: compiled from: TransformAnimatedNode.java */
    private class c extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f3008b;

        private c(r rVar) {
            super();
        }
    }

    /* JADX INFO: compiled from: TransformAnimatedNode.java */
    private class d {
        public String a;

        private d(r rVar) {
        }
    }

    r(ReadableMap readableMap, l lVar) {
        ReadableArray array = readableMap.getArray("transforms");
        this.f = new ArrayList(array.size());
        for (int i = 0; i < array.size(); i++) {
            ReadableMap map = array.getMap(i);
            String string = map.getString("property");
            if (map.getString("type").equals("animated")) {
                b bVar = new b();
                bVar.a = string;
                bVar.f3007b = map.getInt("nodeTag");
                this.f.add(bVar);
            } else {
                c cVar = new c();
                cVar.a = string;
                cVar.f3008b = map.getDouble("value");
                this.f.add(cVar);
            }
        }
        this.f3006e = lVar;
    }

    @Override // com.facebook.react.animated.b
    public String d() {
        StringBuilder sb = new StringBuilder();
        sb.append("TransformAnimatedNode[");
        sb.append(this.d);
        sb.append("]: mTransformConfigs: ");
        List<d> list = this.f;
        sb.append(list != null ? list.toString() : "null");
        return sb.toString();
    }

    public void h(JavaOnlyMap javaOnlyMap) {
        double dK;
        ArrayList arrayList = new ArrayList(this.f.size());
        for (d dVar : this.f) {
            if (dVar instanceof b) {
                com.facebook.react.animated.b bVarO = this.f3006e.o(((b) dVar).f3007b);
                if (bVarO == null) {
                    throw new IllegalArgumentException("Mapped style node does not exists");
                }
                if (!(bVarO instanceof s)) {
                    throw new IllegalArgumentException("Unsupported type of node used as a transform child node " + bVarO.getClass());
                }
                dK = ((s) bVarO).k();
            } else {
                dK = ((c) dVar).f3008b;
            }
            arrayList.add(JavaOnlyMap.of(dVar.a, Double.valueOf(dK)));
        }
        javaOnlyMap.putArray("transform", JavaOnlyArray.from(arrayList));
    }
}
