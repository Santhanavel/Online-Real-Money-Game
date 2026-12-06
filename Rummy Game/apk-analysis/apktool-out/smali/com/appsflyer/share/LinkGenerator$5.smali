.class final Lcom/appsflyer/share/LinkGenerator$5;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/appsflyer/share/LinkGenerator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private synthetic AFKeystoreWrapper:Lcom/appsflyer/internal/bn;


# direct methods
.method constructor <init>(Lcom/appsflyer/internal/bn;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/appsflyer/share/LinkGenerator$5;->AFKeystoreWrapper:Lcom/appsflyer/internal/bn;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/share/LinkGenerator$5;->AFKeystoreWrapper:Lcom/appsflyer/internal/bn;

    invoke-virtual {v0}, Lcom/appsflyer/internal/bq;->valueOf()Lcom/appsflyer/internal/bj;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method
