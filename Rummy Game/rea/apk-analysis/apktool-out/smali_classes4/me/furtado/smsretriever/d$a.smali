.class Lme/furtado/smsretriever/d$a;
.super Ljava/lang/Object;
.source "SmsHelper.java"

# interfaces
.implements Lcom/google/android/gms/tasks/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lme/furtado/smsretriever/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/google/android/gms/tasks/d<",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lme/furtado/smsretriever/d;


# direct methods
.method constructor <init>(Lme/furtado/smsretriever/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lme/furtado/smsretriever/d$a;->a:Lme/furtado/smsretriever/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Void;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lme/furtado/smsretriever/d$a;->a:Lme/furtado/smsretriever/d;

    invoke-static {p1}, Lme/furtado/smsretriever/d;->a(Lme/furtado/smsretriever/d;)Z

    move-result p1

    .line 2
    iget-object v0, p0, Lme/furtado/smsretriever/d$a;->a:Lme/furtado/smsretriever/d;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {v0, p1}, Lme/furtado/smsretriever/d;->b(Lme/furtado/smsretriever/d;Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lme/furtado/smsretriever/d$a;->a(Ljava/lang/Void;)V

    return-void
.end method
