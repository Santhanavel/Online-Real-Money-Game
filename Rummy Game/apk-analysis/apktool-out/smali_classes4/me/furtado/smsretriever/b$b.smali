.class Lme/furtado/smsretriever/b$b;
.super Lcom/facebook/react/bridge/BaseActivityEventListener;
.source "PhoneNumberHelper.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lme/furtado/smsretriever/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lme/furtado/smsretriever/b;


# direct methods
.method constructor <init>(Lme/furtado/smsretriever/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lme/furtado/smsretriever/b$b;->a:Lme/furtado/smsretriever/b;

    invoke-direct {p0}, Lcom/facebook/react/bridge/BaseActivityEventListener;-><init>()V

    return-void
.end method


# virtual methods
.method public onActivityResult(Landroid/app/Activity;IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/facebook/react/bridge/BaseActivityEventListener;->onActivityResult(Landroid/app/Activity;IILandroid/content/Intent;)V

    const/4 p1, 0x1

    if-ne p2, p1, :cond_0

    const/4 p1, -0x1

    if-ne p3, p1, :cond_0

    const-string p1, "com.google.android.gms.credentials.Credential"

    .line 2
    invoke-virtual {p4, p1}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/auth/api/credentials/Credential;

    .line 3
    invoke-virtual {p1}, Lcom/google/android/gms/auth/api/credentials/Credential;->T()Ljava/lang/String;

    move-result-object p1

    .line 4
    iget-object p2, p0, Lme/furtado/smsretriever/b$b;->a:Lme/furtado/smsretriever/b;

    invoke-static {p2, p1}, Lme/furtado/smsretriever/b;->c(Lme/furtado/smsretriever/b;Ljava/lang/Object;)V

    .line 5
    iget-object p1, p0, Lme/furtado/smsretriever/b$b;->a:Lme/furtado/smsretriever/b;

    invoke-static {p1}, Lme/furtado/smsretriever/b;->b(Lme/furtado/smsretriever/b;)V

    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Lme/furtado/smsretriever/b$b;->a:Lme/furtado/smsretriever/b;

    const-string p2, "ACTIVITY_RESULT_NOOK_ERROR_TYPE"

    const-string p3, "There was an error trying to get the phone number."

    invoke-static {p1, p2, p3}, Lme/furtado/smsretriever/b;->a(Lme/furtado/smsretriever/b;Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    iget-object p1, p0, Lme/furtado/smsretriever/b$b;->a:Lme/furtado/smsretriever/b;

    invoke-static {p1}, Lme/furtado/smsretriever/b;->b(Lme/furtado/smsretriever/b;)V

    return-void
.end method
