.class final Llive/hms/video/e/o$k;
.super Lkotlin/u/d/m;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;-><init>(Landroid/content/Context;Llive/hms/video/media/settings/e;Llive/hms/video/media/settings/c;Llive/hms/video/e/p;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/a<",
        "Llive/hms/video/e/k;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/e/o;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/e/o$k;->a:Llive/hms/video/e/o;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/e/k;
    .locals 3

    .line 1
    new-instance v0, Llive/hms/video/e/k;

    .line 2
    iget-object v1, p0, Llive/hms/video/e/o$k;->a:Llive/hms/video/e/o;

    invoke-static {v1}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object v1

    invoke-interface {v1}, Llive/hms/video/f/b;->v()Llive/hms/video/b/c;

    move-result-object v1

    .line 3
    iget-object v2, p0, Llive/hms/video/e/o$k;->a:Llive/hms/video/e/o;

    invoke-static {v2}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object v2

    .line 4
    invoke-direct {v0, v1, v2}, Llive/hms/video/e/k;-><init>(Llive/hms/video/b/c;Llive/hms/video/e/p;)V

    return-object v0
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/e/o$k;->a()Llive/hms/video/e/k;

    move-result-object v0

    return-object v0
.end method
