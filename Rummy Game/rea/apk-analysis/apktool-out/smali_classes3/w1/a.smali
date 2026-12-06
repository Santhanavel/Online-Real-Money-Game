.class public Lw1/a;
.super Landroidx/lifecycle/y;
.source "SourceFile"


# instance fields
.field public c:Lb/c;

.field public d:Landroid/app/PendingIntent;

.field public e:Landroid/app/PendingIntent;

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Z

.field public i:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/y;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lw1/a;->h:Z

    .line 3
    iput-boolean v0, p0, Lw1/a;->i:Z

    return-void
.end method


# virtual methods
.method public f()Landroid/app/PendingIntent;
    .locals 1

    .line 1
    iget-object v0, p0, Lw1/a;->e:Landroid/app/PendingIntent;

    return-object v0
.end method

.method public g(Landroid/app/PendingIntent;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw1/a;->e:Landroid/app/PendingIntent;

    return-void
.end method

.method public h(Lb/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw1/a;->c:Lb/c;

    return-void
.end method

.method public i(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw1/a;->g:Ljava/lang/String;

    return-void
.end method

.method public j(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lw1/a;->h:Z

    return-void
.end method

.method public k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lw1/a;->g:Ljava/lang/String;

    return-object v0
.end method

.method public l(Landroid/app/PendingIntent;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw1/a;->d:Landroid/app/PendingIntent;

    return-void
.end method

.method public m(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw1/a;->f:Ljava/lang/String;

    return-void
.end method

.method public n(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lw1/a;->i:Z

    return-void
.end method

.method public o()Landroid/app/PendingIntent;
    .locals 1

    .line 1
    iget-object v0, p0, Lw1/a;->d:Landroid/app/PendingIntent;

    return-object v0
.end method

.method public p()Lb/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lw1/a;->c:Lb/c;

    return-object v0
.end method

.method public q()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lw1/a;->f:Ljava/lang/String;

    return-object v0
.end method

.method public r()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw1/a;->h:Z

    return v0
.end method

.method public s()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw1/a;->i:Z

    return v0
.end method
