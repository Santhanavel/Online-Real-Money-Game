package com.google.android.datatransport.runtime.b0;

import android.util.SparseArray;
import com.google.android.datatransport.Priority;
import java.util.HashMap;

/* JADX INFO: compiled from: PriorityMapping.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private static SparseArray<Priority> a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap<Priority, Integer> f3313b;

    static {
        HashMap<Priority, Integer> map = new HashMap<>();
        f3313b = map;
        map.put(Priority.DEFAULT, 0);
        f3313b.put(Priority.VERY_LOW, 1);
        f3313b.put(Priority.HIGHEST, 2);
        for (Priority priority : f3313b.keySet()) {
            a.append(f3313b.get(priority).intValue(), priority);
        }
    }

    public static int a(Priority priority) {
        Integer num = f3313b.get(priority);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + priority);
    }

    public static Priority b(int i) {
        Priority priority = a.get(i);
        if (priority != null) {
            return priority;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i);
    }
}
