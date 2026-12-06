.class public Lc2$b/a/a/a/a/a/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Lc2$b/a/a/a/a/a/f;


# instance fields
.field public a:Lorg/greenrobot/eventbus/c;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lc2$b/a/a/a/a/a/f;

    invoke-direct {v0}, Lc2$b/a/a/a/a/a/f;-><init>()V

    sput-object v0, Lc2$b/a/a/a/a/a/f;->b:Lc2$b/a/a/a/a/a/f;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {}, Lorg/greenrobot/eventbus/c;->b()Lorg/greenrobot/eventbus/d;

    move-result-object v0

    invoke-virtual {v0}, Lorg/greenrobot/eventbus/d;->a()Lorg/greenrobot/eventbus/c;

    move-result-object v0

    iput-object v0, p0, Lc2$b/a/a/a/a/a/f;->a:Lorg/greenrobot/eventbus/c;

    return-void
.end method

.method public static a(Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget-object v0, Lc2$b/a/a/a/a/a/f;->b:Lc2$b/a/a/a/a/a/f;

    .line 2
    iget-object v0, v0, Lc2$b/a/a/a/a/a/f;->a:Lorg/greenrobot/eventbus/c;

    .line 3
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/c;->k(Ljava/lang/Object;)V

    return-void
.end method

.method public static b(Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget-object v0, Lc2$b/a/a/a/a/a/f;->b:Lc2$b/a/a/a/a/a/f;

    .line 2
    iget-object v0, v0, Lc2$b/a/a/a/a/a/f;->a:Lorg/greenrobot/eventbus/c;

    .line 3
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/c;->n(Ljava/lang/Object;)V

    return-void
.end method

.method public static c(Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget-object v0, Lc2$b/a/a/a/a/a/f;->b:Lc2$b/a/a/a/a/a/f;

    .line 2
    iget-object v0, v0, Lc2$b/a/a/a/a/a/f;->a:Lorg/greenrobot/eventbus/c;

    .line 3
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/c;->p(Ljava/lang/Object;)V

    return-void
.end method
