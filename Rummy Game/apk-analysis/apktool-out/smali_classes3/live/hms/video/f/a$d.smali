.class final synthetic Llive/hms/video/f/a$d;
.super Lkotlin/u/d/j;
.source "HMSTransport.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/f/a;->t(Landroid/content/Context;Llive/hms/video/media/settings/e;Landroid/content/Intent;Landroid/app/Notification;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1000
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/j;",
        "Lkotlin/u/c/a<",
        "Lkotlin/q;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>(Llive/hms/video/f/c;)V
    .locals 7

    const-class v3, Llive/hms/video/f/c;

    const/4 v1, 0x0

    const-string v4, "onStopScreenshare"

    const-string v5, "onStopScreenshare()V"

    const/4 v6, 0x0

    move-object v0, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v6}, Lkotlin/u/d/j;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/f/a$d;->m()V

    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    return-object v0
.end method

.method public final m()V
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlin/u/d/c;->b:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/f/c;

    invoke-interface {v0}, Llive/hms/video/f/c;->b()V

    return-void
.end method
