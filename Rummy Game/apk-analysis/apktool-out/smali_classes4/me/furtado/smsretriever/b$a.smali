.class Lme/furtado/smsretriever/b$a;
.super Ljava/lang/Object;
.source "PhoneNumberHelper.java"

# interfaces
.implements Lcom/google/android/gms/common/api/d$b;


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
    iput-object p1, p0, Lme/furtado/smsretriever/b$a;->a:Lme/furtado/smsretriever/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public j(I)V
    .locals 2

    .line 1
    iget-object p1, p0, Lme/furtado/smsretriever/b$a;->a:Lme/furtado/smsretriever/b;

    const-string v0, "CONNECTION_SUSPENDED_ERROR_TYPE"

    const-string v1, "Client is temporarily in a disconnected state."

    invoke-static {p1, v0, v1}, Lme/furtado/smsretriever/b;->a(Lme/furtado/smsretriever/b;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lme/furtado/smsretriever/b$a;->a:Lme/furtado/smsretriever/b;

    invoke-static {p1}, Lme/furtado/smsretriever/b;->b(Lme/furtado/smsretriever/b;)V

    return-void
.end method

.method public m(Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method
