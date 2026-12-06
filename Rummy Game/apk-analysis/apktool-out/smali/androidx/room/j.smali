.class public final synthetic Landroidx/room/j;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/room/m0;

.field public final synthetic b:Lu/g/a/e;

.field public final synthetic c:Landroidx/room/p0;


# direct methods
.method public synthetic constructor <init>(Landroidx/room/m0;Lu/g/a/e;Landroidx/room/p0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/room/j;->a:Landroidx/room/m0;

    iput-object p2, p0, Landroidx/room/j;->b:Lu/g/a/e;

    iput-object p3, p0, Landroidx/room/j;->c:Landroidx/room/p0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Landroidx/room/j;->a:Landroidx/room/m0;

    iget-object v1, p0, Landroidx/room/j;->b:Lu/g/a/e;

    iget-object v2, p0, Landroidx/room/j;->c:Landroidx/room/p0;

    invoke-virtual {v0, v1, v2}, Landroidx/room/m0;->p(Lu/g/a/e;Landroidx/room/p0;)V

    return-void
.end method
