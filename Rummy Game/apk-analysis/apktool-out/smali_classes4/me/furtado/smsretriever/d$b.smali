.class Lme/furtado/smsretriever/d$b;
.super Ljava/lang/Object;
.source "SmsHelper.java"

# interfaces
.implements Lcom/google/android/gms/tasks/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lme/furtado/smsretriever/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lme/furtado/smsretriever/d;


# direct methods
.method constructor <init>(Lme/furtado/smsretriever/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lme/furtado/smsretriever/d$b;->a:Lme/furtado/smsretriever/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFailure(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lme/furtado/smsretriever/d$b;->a:Lme/furtado/smsretriever/d;

    invoke-static {p1}, Lme/furtado/smsretriever/d;->c(Lme/furtado/smsretriever/d;)V

    .line 2
    iget-object p1, p0, Lme/furtado/smsretriever/d$b;->a:Lme/furtado/smsretriever/d;

    const-string v0, "TASK_FAILURE_ERROR_TYPE"

    const-string v1, "Task failed."

    invoke-static {p1, v0, v1}, Lme/furtado/smsretriever/d;->d(Lme/furtado/smsretriever/d;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
