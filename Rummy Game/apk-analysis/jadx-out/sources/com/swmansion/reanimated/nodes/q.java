package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.k0;
import com.facebook.react.uimanager.y;
import java.util.Map;

/* JADX INFO: compiled from: PropsNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class q extends m implements j {
    private final Map<String, Integer> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k0 f5291b;
    private int c;
    private final JavaOnlyMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y f5292e;

    /* JADX INFO: compiled from: PropsNode.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            a = iArr;
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ReadableType.Array.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public q(int i, ReadableMap readableMap, com.swmansion.reanimated.b bVar, k0 k0Var) {
        super(i, readableMap, bVar);
        this.c = -1;
        this.a = com.swmansion.reanimated.e.b(readableMap.getMap("props"));
        this.f5291b = k0Var;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        this.d = javaOnlyMap;
        this.f5292e = new y(javaOnlyMap);
    }

    private static void c(WritableMap writableMap, String str, Object obj) {
        if (obj == null) {
            writableMap.putNull(str);
            return;
        }
        if (obj instanceof Double) {
            writableMap.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Integer) {
            writableMap.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Number) {
            writableMap.putDouble(str, ((Number) obj).doubleValue());
            return;
        }
        if (obj instanceof Boolean) {
            writableMap.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof String) {
            writableMap.putString(str, (String) obj);
        } else if (obj instanceof WritableArray) {
            writableMap.putArray(str, (WritableArray) obj);
        } else {
            if (!(obj instanceof WritableMap)) {
                throw new IllegalStateException("Unknown type of animated value");
            }
            writableMap.putMap(str, (WritableMap) obj);
        }
    }

    @Override // com.swmansion.reanimated.nodes.j
    public void a() {
        if (this.c == -1) {
            return;
        }
        value();
    }

    public void d(int i) {
        this.c = i;
        dangerouslyRescheduleEvaluate();
    }

    public void e(int i) {
        this.c = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.swmansion.reanimated.nodes.m
    public Double evaluate() {
        boolean z;
        boolean z2;
        boolean z3;
        WritableMap writableMap;
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        for (Map.Entry<String, Integer> entry : this.a.entrySet()) {
            m mVarO = this.mNodesManager.o(entry.getValue().intValue(), m.class);
            if (mVarO instanceof s) {
                WritableMap writableMap2 = (WritableMap) mVarO.value();
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = writableMap2.keySetIterator();
                while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                    String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                    if (this.mNodesManager.q.contains(strNextKey)) {
                        writableMap = this.d;
                        z2 = z6;
                        z = z5;
                        z3 = true;
                    } else if (this.mNodesManager.r.contains(strNextKey)) {
                        z3 = z4;
                        z2 = z6;
                        z = true;
                        writableMap = writableMapCreateMap2;
                    } else {
                        z = z5;
                        z2 = true;
                        z3 = z4;
                        writableMap = writableMapCreateMap;
                    }
                    ReadableType type = writableMap2.getType(strNextKey);
                    int i = a.a[type.ordinal()];
                    if (i == 1) {
                        writableMap.putDouble(strNextKey, writableMap2.getDouble(strNextKey));
                    } else if (i == 2) {
                        writableMap.putString(strNextKey, writableMap2.getString(strNextKey));
                    } else {
                        if (i != 3) {
                            throw new IllegalArgumentException("Unexpected type " + type);
                        }
                        writableMap.putArray(strNextKey, (WritableArray) writableMap2.getArray(strNextKey));
                    }
                    z4 = z3;
                    z5 = z;
                    z6 = z2;
                }
            } else {
                String key = entry.getKey();
                Object objValue = mVarO.value();
                if (this.mNodesManager.q.contains(key)) {
                    c(this.d, key, objValue);
                    z4 = true;
                } else {
                    c(writableMapCreateMap2, key, objValue);
                    z5 = true;
                }
            }
        }
        int i2 = this.c;
        if (i2 != -1) {
            if (z4) {
                this.f5291b.a0(i2, this.f5292e);
            }
            if (z5) {
                this.mNodesManager.n(this.c, writableMapCreateMap2);
            }
            if (z6) {
                WritableMap writableMapCreateMap3 = Arguments.createMap();
                writableMapCreateMap3.putInt("viewTag", this.c);
                writableMapCreateMap3.putMap("props", writableMapCreateMap);
                this.mNodesManager.x("onReanimatedPropsChange", writableMapCreateMap3);
            }
        }
        return m.ZERO;
    }
}
