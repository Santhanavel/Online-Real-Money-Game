package io.sentry;

import java.io.File;

/* JADX INFO: compiled from: SendCachedEnvelopeFireAndForgetIntegration.java */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e0 {
    public static boolean $default$hasValidPath(SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetFactory _this, String str, ILogger iLogger) {
        if (str != null && !str.isEmpty()) {
            return true;
        }
        iLogger.log(SentryLevel.INFO, "No cached dir path is defined in options.", new Object[0]);
        return false;
    }

    public static SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForget $default$processDir(SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetFactory _this, final DirectoryProcessor directoryProcessor, final String str, final ILogger iLogger) {
        final File file = new File(str);
        return new SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForget() { // from class: io.sentry.g
            @Override // io.sentry.SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForget
            public final void send() {
                e0.a(iLogger, str, directoryProcessor, file);
            }
        };
    }

    public static /* synthetic */ void a(ILogger iLogger, String str, DirectoryProcessor directoryProcessor, File file) {
        iLogger.log(SentryLevel.DEBUG, "Started processing cached files from %s", str);
        directoryProcessor.processDirectory(file);
        iLogger.log(SentryLevel.DEBUG, "Finished processing cached files from %s", str);
    }
}
