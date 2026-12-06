.class public final synthetic Lc2$b/a/a/a/a/a/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Landroid/content/Intent;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc2$b/a/a/a/a/a/a;->a:Landroid/content/Context;

    iput-object p2, p0, Lc2$b/a/a/a/a/a/a;->b:Landroid/content/Intent;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc2$b/a/a/a/a/a/a;->a:Landroid/content/Context;

    iget-object v1, p0, Lc2$b/a/a/a/a/a/a;->b:Landroid/content/Intent;

    invoke-static {v0, v1}, Lc2$b/a/a/a/a/a/h;->e(Landroid/content/Context;Landroid/content/Intent;)V

    return-void
.end method
