.class public final Lcom/appsflyer/internal/am;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public AFKeystoreWrapper:Lcom/appsflyer/internal/da;

.field private values:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(ZLcom/appsflyer/internal/da;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Lcom/appsflyer/internal/am;->values:Z

    .line 4
    iput-object p2, p0, Lcom/appsflyer/internal/am;->AFKeystoreWrapper:Lcom/appsflyer/internal/da;

    return-void
.end method


# virtual methods
.method public final AFInAppEventType()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/appsflyer/internal/am;->values:Z

    return v0
.end method
