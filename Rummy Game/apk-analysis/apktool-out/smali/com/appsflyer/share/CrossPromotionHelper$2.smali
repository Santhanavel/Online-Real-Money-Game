.class final Lcom/appsflyer/share/CrossPromotionHelper$2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/appsflyer/share/CrossPromotionHelper;->valueOf(Ljava/lang/String;Landroid/content/Context;Lcom/appsflyer/internal/al;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private synthetic values:Lcom/appsflyer/internal/bs;


# direct methods
.method constructor <init>(Lcom/appsflyer/internal/bs;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/appsflyer/share/CrossPromotionHelper$2;->values:Lcom/appsflyer/internal/bs;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/share/CrossPromotionHelper$2;->values:Lcom/appsflyer/internal/bs;

    invoke-virtual {v0}, Lcom/appsflyer/internal/bq;->valueOf()Lcom/appsflyer/internal/bj;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method
