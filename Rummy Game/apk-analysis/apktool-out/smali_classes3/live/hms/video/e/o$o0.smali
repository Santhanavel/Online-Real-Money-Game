.class final Llive/hms/video/e/o$o0;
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
        "Llive/hms/video/f/a;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/e/o;

.field final synthetic b:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/e/o$o0;->a:Llive/hms/video/e/o;

    iput-object p2, p0, Llive/hms/video/e/o$o0;->b:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/f/a;
    .locals 7

    .line 1
    new-instance v6, Llive/hms/video/f/a;

    .line 2
    iget-object v0, p0, Llive/hms/video/e/o$o0;->a:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->d(Llive/hms/video/e/o;)Landroid/content/Context;

    move-result-object v1

    .line 3
    iget-object v0, p0, Llive/hms/video/e/o$o0;->a:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->Q(Llive/hms/video/e/o;)Llive/hms/video/e/o$p0;

    move-result-object v2

    .line 4
    iget-object v3, p0, Llive/hms/video/e/o$o0;->b:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 5
    iget-object v0, p0, Llive/hms/video/e/o$o0;->a:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->k(Llive/hms/video/e/o;)Llive/hms/video/media/settings/e;

    move-result-object v4

    .line 6
    iget-object v0, p0, Llive/hms/video/e/o$o0;->a:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->O(Llive/hms/video/e/o;)Llive/hms/video/a/h/c;

    move-result-object v5

    move-object v0, v6

    .line 7
    invoke-direct/range {v0 .. v5}, Llive/hms/video/f/a;-><init>(Landroid/content/Context;Llive/hms/video/f/c;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;Llive/hms/video/media/settings/e;Llive/hms/video/a/h/c;)V

    return-object v6
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/e/o$o0;->a()Llive/hms/video/f/a;

    move-result-object v0

    return-object v0
.end method
