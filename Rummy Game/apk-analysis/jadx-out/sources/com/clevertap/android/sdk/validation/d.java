package com.clevertap.android.sdk.validation;

import java.util.ArrayList;

/* JADX INFO: compiled from: ValidationResultStack.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f2659b = new Object();
    private ArrayList<b> a = new ArrayList<>();

    public b a() {
        b bVarRemove;
        synchronized (f2659b) {
            bVarRemove = null;
            try {
                if (!this.a.isEmpty()) {
                    bVarRemove = this.a.remove(0);
                }
            } catch (Exception unused) {
            }
        }
        return bVarRemove;
    }

    public void b(b bVar) {
        synchronized (f2659b) {
            try {
                int size = this.a.size();
                if (size > 50) {
                    ArrayList<b> arrayList = new ArrayList<>();
                    for (int i = 10; i < size; i++) {
                        arrayList.add(this.a.get(i));
                    }
                    arrayList.add(bVar);
                    this.a = arrayList;
                } else {
                    this.a.add(bVar);
                }
            } catch (Exception unused) {
            }
        }
    }
}
