.class public final synthetic Landroidx/room/g;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lu/a/a/c/a;


# instance fields
.field public final synthetic a:Landroidx/room/z$b;

.field public final synthetic b:Lu/a/a/c/a;


# direct methods
.method public synthetic constructor <init>(Landroidx/room/z$b;Lu/a/a/c/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/room/g;->a:Landroidx/room/z$b;

    iput-object p2, p0, Landroidx/room/g;->b:Lu/a/a/c/a;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Landroidx/room/g;->a:Landroidx/room/z$b;

    iget-object v1, p0, Landroidx/room/g;->b:Lu/a/a/c/a;

    check-cast p1, Lu/g/a/b;

    invoke-virtual {v0, v1, p1}, Landroidx/room/z$b;->c(Lu/a/a/c/a;Lu/g/a/b;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
