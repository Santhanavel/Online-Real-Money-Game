.class final Lcom/appsflyer/internal/dc$1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/Observer;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/appsflyer/internal/dc;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private synthetic valueOf:Lcom/appsflyer/internal/dc;


# direct methods
.method constructor <init>(Lcom/appsflyer/internal/dc;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/appsflyer/internal/dc$1;->valueOf:Lcom/appsflyer/internal/dc;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final update(Ljava/util/Observable;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/appsflyer/internal/dc$1;->valueOf:Lcom/appsflyer/internal/dc;

    .line 2
    iget-object p1, p1, Lcom/appsflyer/internal/dc;->valueOf:Ljava/lang/Runnable;

    .line 3
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    return-void
.end method
