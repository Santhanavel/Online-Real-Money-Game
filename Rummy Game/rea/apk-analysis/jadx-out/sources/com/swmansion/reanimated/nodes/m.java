package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: compiled from: Node.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m {
    private List<m> mChildren;
    private final Map<String, Long> mLastLoopID = new HashMap();
    private final Map<String, Object> mMemoizedValue = new HashMap();
    protected final int mNodeID;
    protected final com.swmansion.reanimated.b mNodesManager;
    protected final com.swmansion.reanimated.d mUpdateContext;
    public static final Double ZERO = Double.valueOf(0.0d);
    public static final Double ONE = Double.valueOf(1.0d);

    public m(int i, ReadableMap readableMap, com.swmansion.reanimated.b bVar) {
        this.mLastLoopID.put("", -1L);
        this.mNodeID = i;
        this.mNodesManager = bVar;
        this.mUpdateContext = bVar.p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void findAndUpdateNodes(m mVar, Set<m> set, Stack<j> stack) {
        if (set.contains(mVar)) {
            return;
        }
        set.add(mVar);
        List<m> list = mVar.mChildren;
        if (list != null) {
            Iterator<m> it = list.iterator();
            while (it.hasNext()) {
                findAndUpdateNodes(it.next(), set, stack);
            }
        }
        if (mVar instanceof j) {
            stack.push((j) mVar);
        }
    }

    public static void runUpdates(com.swmansion.reanimated.d dVar) {
        UiThreadUtil.assertOnUiThread();
        ArrayList<m> arrayList = dVar.c;
        HashSet hashSet = new HashSet();
        Stack stack = new Stack();
        for (int i = 0; i < arrayList.size(); i++) {
            findAndUpdateNodes(arrayList.get(i), hashSet, stack);
            if (i == arrayList.size() - 1) {
                while (!stack.isEmpty()) {
                    ((j) stack.pop()).a();
                }
            }
        }
        arrayList.clear();
        dVar.a++;
    }

    public void addChild(m mVar) {
        if (this.mChildren == null) {
            this.mChildren = new ArrayList();
        }
        this.mChildren.add(mVar);
        mVar.dangerouslyRescheduleEvaluate();
    }

    protected final void dangerouslyRescheduleEvaluate() {
        this.mLastLoopID.put(this.mUpdateContext.f5275b, -1L);
        markUpdated();
    }

    public final Double doubleValue() {
        Object objValue = value();
        if (objValue == null) {
            return ZERO;
        }
        if (objValue instanceof Double) {
            return (Double) objValue;
        }
        if (objValue instanceof Number) {
            return Double.valueOf(((Number) objValue).doubleValue());
        }
        if (objValue instanceof Boolean) {
            return ((Boolean) objValue).booleanValue() ? ONE : ZERO;
        }
        throw new IllegalStateException("Value of node " + this + " cannot be cast to a number");
    }

    protected abstract Object evaluate();

    protected final void forceUpdateMemoizedValue(Object obj) {
        this.mMemoizedValue.put(this.mUpdateContext.f5275b, obj);
        markUpdated();
    }

    protected void markUpdated() {
        UiThreadUtil.assertOnUiThread();
        this.mUpdateContext.c.add(this);
        this.mNodesManager.w();
    }

    public void removeChild(m mVar) {
        List<m> list = this.mChildren;
        if (list != null) {
            list.remove(mVar);
        }
    }

    public final Object value() {
        if (this.mLastLoopID.containsKey(this.mUpdateContext.f5275b)) {
            long jLongValue = this.mLastLoopID.get(this.mUpdateContext.f5275b).longValue();
            com.swmansion.reanimated.d dVar = this.mUpdateContext;
            if (jLongValue >= dVar.a) {
                return this.mMemoizedValue.get(dVar.f5275b);
            }
        }
        Map<String, Long> map = this.mLastLoopID;
        com.swmansion.reanimated.d dVar2 = this.mUpdateContext;
        map.put(dVar2.f5275b, Long.valueOf(dVar2.a));
        Object objEvaluate = evaluate();
        this.mMemoizedValue.put(this.mUpdateContext.f5275b, objEvaluate);
        return objEvaluate;
    }
}
