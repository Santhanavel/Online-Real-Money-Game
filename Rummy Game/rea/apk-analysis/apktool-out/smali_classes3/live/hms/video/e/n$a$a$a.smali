.class final Llive/hms/video/e/n$a$a$a;
.super Lkotlin/u/d/m;
.source "RtcStatsObserverUseCase.kt"

# interfaces
.implements Lkotlin/u/c/l;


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
        "Lkotlin/u/c/l<",
        "Ljava/lang/String;",
        "Llive/hms/video/media/tracks/i;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/e/n;


# direct methods
.method constructor <init>(Llive/hms/video/e/n;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/e/n$a$a$a;->a:Llive/hms/video/e/n;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Llive/hms/video/media/tracks/i;
    .locals 1

    const-string v0, "trackId"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/n$a$a$a;->a:Llive/hms/video/e/n;

    invoke-virtual {v0}, Llive/hms/video/e/n;->b()Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {v0, p1}, Llive/hms/video/e/p;->y(Ljava/lang/String;)Llive/hms/video/media/tracks/i;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Llive/hms/video/e/n$a$a$a;->a(Ljava/lang/String;)Llive/hms/video/media/tracks/i;

    move-result-object p1

    return-object p1
.end method
