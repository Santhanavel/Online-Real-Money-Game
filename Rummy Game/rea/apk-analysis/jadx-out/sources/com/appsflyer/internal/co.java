package com.appsflyer.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class co extends h {
    public boolean AFLogger$LogLevel;
    private final boolean AFVersionDeclaration;
    private final boolean getLevel;

    co() {
        this(null, null, null, null, null, null);
    }

    public final boolean afDebugLog() {
        return this.AFVersionDeclaration;
    }

    public final boolean afInfoLog() {
        return this.getLevel;
    }

    public final boolean afRDLog() {
        return this.AFLogger$LogLevel;
    }

    public co(String str, String str2, Boolean bool, Boolean bool2, Boolean bool3, Context context) {
        super(str, str2, Boolean.valueOf(bool3 != null ? bool3.booleanValue() : false), context);
        this.AFVersionDeclaration = bool != null ? bool.booleanValue() : true;
        this.getLevel = bool2 != null ? bool2.booleanValue() : true;
    }
}
