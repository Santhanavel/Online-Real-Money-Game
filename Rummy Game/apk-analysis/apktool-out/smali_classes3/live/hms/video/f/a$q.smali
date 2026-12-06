.class final Llive/hms/video/f/a$q;
.super Lkotlin/u/d/m;
.source "HMSTransport.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/f/a;-><init>(Landroid/content/Context;Llive/hms/video/f/c;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;Llive/hms/video/media/settings/e;Llive/hms/video/a/h/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/p<",
        "Llive/hms/video/transport/models/TransportState;",
        "Llive/hms/video/error/HMSException;",
        "Lkotlin/q;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/f/a;


# direct methods
.method constructor <init>(Llive/hms/video/f/a;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/f/a$q;->a:Llive/hms/video/f/a;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/transport/models/TransportState;Llive/hms/video/error/HMSException;)V
    .locals 1

    const-string v0, "state"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a$q;->a:Llive/hms/video/f/a;

    invoke-static {v0, p1}, Llive/hms/video/f/a;->Q(Llive/hms/video/f/a;Llive/hms/video/transport/models/TransportState;)V

    .line 2
    iget-object v0, p0, Llive/hms/video/f/a$q;->a:Llive/hms/video/f/a;

    invoke-static {v0}, Llive/hms/video/f/a;->D(Llive/hms/video/f/a;)Llive/hms/video/f/c;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Llive/hms/video/f/c;->e(Llive/hms/video/transport/models/TransportState;Llive/hms/video/error/HMSException;)V

    return-void
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Llive/hms/video/transport/models/TransportState;

    check-cast p2, Llive/hms/video/error/HMSException;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/f/a$q;->a(Llive/hms/video/transport/models/TransportState;Llive/hms/video/error/HMSException;)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
