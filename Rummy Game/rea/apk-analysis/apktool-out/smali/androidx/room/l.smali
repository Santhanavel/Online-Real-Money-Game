.class public final synthetic Landroidx/room/l;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/room/m0;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroidx/room/m0;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/room/l;->a:Landroidx/room/m0;

    iput-object p2, p0, Landroidx/room/l;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Landroidx/room/l;->a:Landroidx/room/m0;

    iget-object v1, p0, Landroidx/room/l;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroidx/room/m0;->f(Ljava/lang/String;)V

    return-void
.end method
