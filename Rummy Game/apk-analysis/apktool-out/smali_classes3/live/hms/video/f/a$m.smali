.class final synthetic Llive/hms/video/f/a$m;
.super Lkotlin/u/d/j;
.source "HMSTransport.kt"

# interfaces
.implements Lkotlin/u/c/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/f/a;->Y(Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1000
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/j;",
        "Lkotlin/u/c/l<",
        "Llive/hms/video/media/tracks/d;",
        "Lkotlin/q;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>(Llive/hms/video/f/c;)V
    .locals 7

    const-class v3, Llive/hms/video/f/c;

    const/4 v1, 0x1

    const-string v4, "onTrackMuteChange"

    const-string v5, "onTrackMuteChange(Llive/hms/video/media/tracks/HMSLocalTrack;)V"

    const/4 v6, 0x0

    move-object v0, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v6}, Lkotlin/u/d/j;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Llive/hms/video/media/tracks/d;

    invoke-virtual {p0, p1}, Llive/hms/video/f/a$m;->m(Llive/hms/video/media/tracks/d;)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public final m(Llive/hms/video/media/tracks/d;)V
    .locals 1

    const-string v0, "p0"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lkotlin/u/d/c;->b:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/f/c;

    invoke-interface {v0, p1}, Llive/hms/video/f/c;->c(Llive/hms/video/media/tracks/d;)V

    return-void
.end method
