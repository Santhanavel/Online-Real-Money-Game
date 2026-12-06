package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TransformNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class t extends m {
    private List<d> a;

    /* JADX INFO: compiled from: TransformNode.java */
    private static class b extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5294b;

        private b() {
            super();
        }

        @Override // com.swmansion.reanimated.nodes.t.d
        public Object a(com.swmansion.reanimated.b bVar) {
            return bVar.p(this.f5294b);
        }
    }

    /* JADX INFO: compiled from: TransformNode.java */
    private static class c extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f5295b;

        private c() {
            super();
        }

        @Override // com.swmansion.reanimated.nodes.t.d
        public Object a(com.swmansion.reanimated.b bVar) {
            return this.f5295b;
        }
    }

    /* JADX INFO: compiled from: TransformNode.java */
    private static abstract class d {
        public String a;

        private d() {
        }

        public abstract Object a(com.swmansion.reanimated.b bVar);
    }

    public t(int i, ReadableMap readableMap, com.swmansion.reanimated.b bVar) {
        super(i, readableMap, bVar);
        this.a = d(readableMap.getArray("transform"));
    }

    private static List<d> d(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList(readableArray.size());
        for (int i = 0; i < readableArray.size(); i++) {
            ReadableMap map = readableArray.getMap(i);
            String string = map.getString("property");
            if (map.hasKey("nodeID")) {
                b bVar = new b();
                bVar.a = string;
                bVar.f5294b = map.getInt("nodeID");
                arrayList.add(bVar);
            } else {
                c cVar = new c();
                cVar.a = string;
                ReadableType type = map.getType("value");
                if (type == ReadableType.String) {
                    cVar.f5295b = map.getString("value");
                } else if (type == ReadableType.Array) {
                    cVar.f5295b = map.getArray("value");
                } else {
                    cVar.f5295b = Double.valueOf(map.getDouble("value"));
                }
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.swmansion.reanimated.nodes.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public WritableArray evaluate() {
        ArrayList arrayList = new ArrayList(this.a.size());
        for (d dVar : this.a) {
            arrayList.add(JavaOnlyMap.of(dVar.a, dVar.a(this.mNodesManager)));
        }
        return JavaOnlyArray.from(arrayList);
    }
}
