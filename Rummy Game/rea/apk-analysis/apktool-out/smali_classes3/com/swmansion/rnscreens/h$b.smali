.class final Lcom/swmansion/rnscreens/h$b;
.super Ljava/lang/Object;
.source "ScreenStack.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/swmansion/rnscreens/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field private a:Landroid/graphics/Canvas;

.field private b:Landroid/view/View;

.field private c:J

.field final synthetic d:Lcom/swmansion/rnscreens/h;


# direct methods
.method public constructor <init>(Lcom/swmansion/rnscreens/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/h$b;->d:Lcom/swmansion/rnscreens/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/h$b;->d:Lcom/swmansion/rnscreens/h;

    invoke-static {v0, p0}, Lcom/swmansion/rnscreens/h;->t(Lcom/swmansion/rnscreens/h;Lcom/swmansion/rnscreens/h$b;)V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/swmansion/rnscreens/h$b;->a:Landroid/graphics/Canvas;

    .line 3
    iput-object v0, p0, Lcom/swmansion/rnscreens/h$b;->b:Landroid/view/View;

    const-wide/16 v0, 0x0

    .line 4
    iput-wide v0, p0, Lcom/swmansion/rnscreens/h$b;->c:J

    return-void
.end method

.method public final b()Landroid/graphics/Canvas;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/h$b;->a:Landroid/graphics/Canvas;

    return-object v0
.end method

.method public final c()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/h$b;->b:Landroid/view/View;

    return-object v0
.end method

.method public final d()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/swmansion/rnscreens/h$b;->c:J

    return-wide v0
.end method

.method public final e(Landroid/graphics/Canvas;Landroid/view/View;J)Lcom/swmansion/rnscreens/h$b;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/h$b;->a:Landroid/graphics/Canvas;

    .line 2
    iput-object p2, p0, Lcom/swmansion/rnscreens/h$b;->b:Landroid/view/View;

    .line 3
    iput-wide p3, p0, Lcom/swmansion/rnscreens/h$b;->c:J

    return-object p0
.end method
