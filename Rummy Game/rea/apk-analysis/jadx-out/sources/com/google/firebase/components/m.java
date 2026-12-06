package com.google.firebase.components;

import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: AbstractComponentContainer.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m implements o {
    m() {
    }

    @Override // com.google.firebase.components.o
    public <T> T a(Class<T> cls) {
        com.google.firebase.m.b<T> bVarB = b(cls);
        if (bVarB == null) {
            return null;
        }
        return bVarB.get();
    }

    @Override // com.google.firebase.components.o
    public <T> Set<T> d(Class<T> cls) {
        return c(cls).get();
    }
}
