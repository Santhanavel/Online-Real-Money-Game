package com.xiaomi.push;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes3.dex */
public class co extends Exception {
    private cx a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private cy f273a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Throwable f274a;

    public co() {
        this.a = null;
        this.f273a = null;
        this.f274a = null;
    }

    public co(cx cxVar) {
        this.a = null;
        this.f273a = null;
        this.f274a = null;
        this.a = cxVar;
    }

    public co(String str) {
        super(str);
        this.a = null;
        this.f273a = null;
        this.f274a = null;
    }

    public co(String str, Throwable th) {
        super(str);
        this.a = null;
        this.f273a = null;
        this.f274a = null;
        this.f274a = th;
    }

    public co(Throwable th) {
        this.a = null;
        this.f273a = null;
        this.f274a = null;
        this.f274a = th;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        cx cxVar;
        cy cyVar;
        String message = super.getMessage();
        if (message != null || (cyVar = this.f273a) == null) {
            return (message != null || (cxVar = this.a) == null) ? message : cxVar.toString();
        }
        return cyVar.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (this.f274a != null) {
            printStream.println("Nested Exception: ");
            this.f274a.printStackTrace(printStream);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (this.f274a != null) {
            printWriter.println("Nested Exception: ");
            this.f274a.printStackTrace(printWriter);
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String message = super.getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(": ");
        }
        cy cyVar = this.f273a;
        if (cyVar != null) {
            sb.append(cyVar);
        }
        cx cxVar = this.a;
        if (cxVar != null) {
            sb.append(cxVar);
        }
        if (this.f274a != null) {
            sb.append("\n  -- caused by: ");
            sb.append(this.f274a);
        }
        return sb.toString();
    }
}
