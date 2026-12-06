.class final Llive/hms/video/e/n$a$a$c;
.super Lkotlin/u/d/m;
.source "RtcStatsObserverUseCase.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/n$a$a;->a(Llive/hms/video/a/d/i;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/a<",
        "Llive/hms/video/sdk/models/h;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/e/n;


# direct methods
.method constructor <init>(Llive/hms/video/e/n;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/e/n$a$a$c;->a:Llive/hms/video/e/n;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/sdk/models/h;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/n$a$a$c;->a:Llive/hms/video/e/n;

    invoke-virtual {v0}, Llive/hms/video/e/n;->b()Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/e/n$a$a$c;->a()Llive/hms/video/sdk/models/h;

    move-result-object v0

    return-object v0
.end method
