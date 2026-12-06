.class final Lcom/appsflyer/internal/ab$e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/appsflyer/internal/ab;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "e"
.end annotation


# instance fields
.field private final AFInAppEventParameterName:Lcom/appsflyer/internal/h;

.field private synthetic valueOf:Lcom/appsflyer/internal/ab;


# direct methods
.method private constructor <init>(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/appsflyer/internal/ab$e;->valueOf:Lcom/appsflyer/internal/ab;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Lcom/appsflyer/internal/ab$e;->AFInAppEventParameterName:Lcom/appsflyer/internal/h;

    return-void
.end method

.method synthetic constructor <init>(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;B)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/appsflyer/internal/ab$e;-><init>(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;)V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/appsflyer/internal/ab$e;->valueOf:Lcom/appsflyer/internal/ab;

    iget-object v1, p0, Lcom/appsflyer/internal/ab$e;->AFInAppEventParameterName:Lcom/appsflyer/internal/h;

    invoke-static {v0, v1}, Lcom/appsflyer/internal/ab;->valueOf(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;)V

    return-void
.end method
