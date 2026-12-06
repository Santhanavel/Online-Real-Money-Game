.class final Lcom/appsflyer/internal/e$c;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/appsflyer/internal/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "c"
.end annotation


# instance fields
.field final AFInAppEventParameterName:Ljava/lang/String;

.field final valueOf:F


# direct methods
.method constructor <init>(FLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lcom/appsflyer/internal/e$c;->valueOf:F

    .line 3
    iput-object p2, p0, Lcom/appsflyer/internal/e$c;->AFInAppEventParameterName:Ljava/lang/String;

    return-void
.end method
