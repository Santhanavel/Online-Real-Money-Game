.class public final Lp1/c/a/c/b/c/g;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-auth@@20.2.0"


# direct methods
.method public static a(Landroid/content/Context;Lcom/google/android/gms/auth/api/a$a;Lcom/google/android/gms/auth/api/credentials/HintRequest;Ljava/lang/String;)Landroid/app/PendingIntent;
    .locals 2

    const-string p1, "context must not be null"

    .line 1
    invoke-static {p0, p1}, Lcom/google/android/gms/common/internal/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "request must not be null"

    .line 2
    invoke-static {p2, p1}, Lcom/google/android/gms/common/internal/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 4
    invoke-static {}, Lp1/c/a/c/b/c/c;->a()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p3}, Lcom/google/android/gms/common/internal/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-object p1, p3

    check-cast p1, Ljava/lang/String;

    .line 6
    :goto_0
    new-instance p3, Landroid/content/Intent;

    const-string v0, "com.google.android.gms.auth.api.credentials.PICKER"

    .line 7
    invoke-direct {p3, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/4 v0, 0x0

    const-string v1, "claimedCallingPackage"

    .line 8
    invoke-virtual {p3, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p3

    const-string v0, "logSessionId"

    .line 9
    invoke-virtual {p3, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string p1, "com.google.android.gms.credentials.HintRequest"

    .line 10
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/common/internal/safeparcel/d;->d(Lcom/google/android/gms/common/internal/safeparcel/c;Landroid/content/Intent;Ljava/lang/String;)V

    const/16 p1, 0x7d0

    sget p2, Lp1/c/a/c/b/c/d;->a:I

    const/high16 v0, 0x8000000

    or-int/2addr p2, v0

    .line 11
    invoke-static {p0, p1, p3, p2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0

    return-object p0
.end method
