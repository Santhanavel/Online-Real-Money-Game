package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(Task<?> task) {
        String strConcat;
        if (!task.q()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excM = task.m();
        if (excM != null) {
            strConcat = "failure";
        } else if (task.r()) {
            String strValueOf = String.valueOf(task.n());
            String.valueOf(strValueOf).length();
            strConcat = "result ".concat(String.valueOf(strValueOf));
        } else {
            strConcat = task.p() ? "cancellation" : "unknown issue";
        }
        return new DuplicateTaskCompletionException(strConcat.length() != 0 ? "Complete with: ".concat(strConcat) : new String("Complete with: "), excM);
    }
}
