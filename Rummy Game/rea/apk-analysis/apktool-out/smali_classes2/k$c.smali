.class Lk$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "c"
.end annotation


# instance fields
.field private final a:Ls1;

.field private b:Landroid/os/IInterface;

.field private c:Lj;

.field private d:Landroid/content/Intent;

.field private final e:Landroid/content/pm/ResolveInfo;


# direct methods
.method public constructor <init>(Lk;Ls1;Landroid/os/IInterface;Lj;ZLandroid/content/pm/ResolveInfo;Landroid/content/Intent;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lk$c;->a:Ls1;

    iput-object p3, p0, Lk$c;->b:Landroid/os/IInterface;

    invoke-direct {p0, p4}, Lk$c;->g(Lj;)V

    iput-object p6, p0, Lk$c;->e:Landroid/content/pm/ResolveInfo;

    iput-object p7, p0, Lk$c;->d:Landroid/content/Intent;

    return-void
.end method

.method private c()Landroid/content/pm/ResolveInfo;
    .locals 1

    iget-object v0, p0, Lk$c;->e:Landroid/content/pm/ResolveInfo;

    return-object v0
.end method

.method static synthetic d(Lk$c;)Landroid/content/pm/ResolveInfo;
    .locals 0

    iget-object p0, p0, Lk$c;->e:Landroid/content/pm/ResolveInfo;

    return-object p0
.end method

.method private g(Lj;)V
    .locals 0

    iput-object p1, p0, Lk$c;->c:Lj;

    return-void
.end method

.method static synthetic h(Lk$c;Lj;)V
    .locals 0

    invoke-direct {p0, p1}, Lk$c;->g(Lj;)V

    return-void
.end method

.method static synthetic k(Lk$c;)Landroid/content/pm/ResolveInfo;
    .locals 0

    invoke-direct {p0}, Lk$c;->c()Landroid/content/pm/ResolveInfo;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public a()Lj;
    .locals 1

    iget-object v0, p0, Lk$c;->c:Lj;

    return-object v0
.end method

.method public b()Landroid/content/Intent;
    .locals 1

    iget-object v0, p0, Lk$c;->d:Landroid/content/Intent;

    return-object v0
.end method

.method public e()Landroid/os/IInterface;
    .locals 1

    iget-object v0, p0, Lk$c;->b:Landroid/os/IInterface;

    return-object v0
.end method

.method public f()Ls1;
    .locals 1

    iget-object v0, p0, Lk$c;->a:Ls1;

    return-object v0
.end method

.method public i(Landroid/content/Intent;)V
    .locals 0

    iput-object p1, p0, Lk$c;->d:Landroid/content/Intent;

    return-void
.end method

.method public j(Landroid/os/IInterface;)V
    .locals 0

    iput-object p1, p0, Lk$c;->b:Landroid/os/IInterface;

    return-void
.end method
