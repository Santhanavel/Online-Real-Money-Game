package com.appsflyer.internal;

import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class bb<ResponseBody> {
    public final AtomicBoolean AFInAppEventParameterName = new AtomicBoolean(false);
    final bd AFInAppEventType;
    public final aa AFKeystoreWrapper;
    public final ExecutorService valueOf;
    final bi<ResponseBody> values;

    /* JADX INFO: renamed from: com.appsflyer.internal.bb$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        private /* synthetic */ bf valueOf;

        public AnonymousClass2(bf bfVar) {
            this.valueOf = bfVar;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            try {
                bl<String> blVarAFInAppEventParameterName = bb.this.AFInAppEventType.AFInAppEventParameterName(bb.this.AFKeystoreWrapper);
                if (this.valueOf != null) {
                    try {
                        this.valueOf.AFInAppEventType(new bl(bb.this.values.AFKeystoreWrapper(blVarAFInAppEventParameterName.getBody()), blVarAFInAppEventParameterName.AFInAppEventType, blVarAFInAppEventParameterName.valueOf, blVarAFInAppEventParameterName.AFInAppEventParameterName, blVarAFInAppEventParameterName.AFKeystoreWrapper));
                    } catch (JSONException e2) {
                        this.valueOf.AFInAppEventParameterName(new ParsingException(e2.getMessage(), e2, blVarAFInAppEventParameterName));
                    }
                }
            } catch (IOException e3) {
                bf bfVar = this.valueOf;
                if (bfVar != null) {
                    bfVar.AFInAppEventParameterName(e3);
                }
            }
        }
    }

    public bb(aa aaVar, ExecutorService executorService, bd bdVar, bi<ResponseBody> biVar) {
        this.AFKeystoreWrapper = aaVar;
        this.valueOf = executorService;
        this.AFInAppEventType = bdVar;
        this.values = biVar;
    }

    public final bl<ResponseBody> AFInAppEventParameterName() throws Throwable {
        if (this.AFInAppEventParameterName.getAndSet(true)) {
            throw new IllegalStateException("Http call is already executed");
        }
        bl<String> blVarAFInAppEventParameterName = this.AFInAppEventType.AFInAppEventParameterName(this.AFKeystoreWrapper);
        try {
            return new bl<>(this.values.AFKeystoreWrapper(blVarAFInAppEventParameterName.getBody()), blVarAFInAppEventParameterName.AFInAppEventType, blVarAFInAppEventParameterName.valueOf, blVarAFInAppEventParameterName.AFInAppEventParameterName, blVarAFInAppEventParameterName.AFKeystoreWrapper);
        } catch (JSONException e2) {
            throw new ParsingException(e2.getMessage(), e2, blVarAFInAppEventParameterName);
        }
    }
}
