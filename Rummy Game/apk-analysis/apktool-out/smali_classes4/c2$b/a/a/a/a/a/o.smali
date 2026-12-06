.class public Lc2$b/a/a/a/a/a/o;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Landroid/os/Bundle;

.field public b:I

.field public c:Ljava/util/concurrent/TimeUnit;

.field public d:Ljava/lang/Boolean;

.field public e:Ljava/lang/Boolean;

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/Long;


# direct methods
.method public constructor <init>(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lc2$b/a/a/a/a/a/o;->b:I

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lc2$b/a/a/a/a/a/o;->c:Ljava/util/concurrent/TimeUnit;

    .line 4
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v1, p0, Lc2$b/a/a/a/a/a/o;->d:Ljava/lang/Boolean;

    .line 5
    iput-object v1, p0, Lc2$b/a/a/a/a/a/o;->e:Ljava/lang/Boolean;

    .line 6
    iput-object v0, p0, Lc2$b/a/a/a/a/a/o;->f:Ljava/lang/String;

    .line 7
    iput-object v0, p0, Lc2$b/a/a/a/a/a/o;->g:Ljava/lang/Long;

    .line 8
    iput-object p1, p0, Lc2$b/a/a/a/a/a/o;->a:Landroid/os/Bundle;

    const-string v0, "repeatFrequency"

    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_3

    .line 10
    iget-object p1, p0, Lc2$b/a/a/a/a/a/o;->a:Landroid/os/Bundle;

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    .line 11
    iget-object v0, p0, Lc2$b/a/a/a/a/a/o;->a:Landroid/os/Bundle;

    const-string v1, "timestamp"

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-long v0, v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lc2$b/a/a/a/a/a/o;->g:Ljava/lang/Long;

    .line 12
    invoke-virtual {p1}, Ljava/lang/Double;->intValue()I

    move-result p1

    const/4 v0, 0x1

    if-eqz p1, :cond_2

    if-eq p1, v0, :cond_1

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x7

    .line 13
    iput p1, p0, Lc2$b/a/a/a/a/a/o;->b:I

    .line 14
    sget-object p1, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    iput-object p1, p0, Lc2$b/a/a/a/a/a/o;->c:Ljava/util/concurrent/TimeUnit;

    const-string p1, "WEEKLY"

    .line 15
    iput-object p1, p0, Lc2$b/a/a/a/a/a/o;->f:Ljava/lang/String;

    goto :goto_0

    .line 16
    :cond_1
    iput v0, p0, Lc2$b/a/a/a/a/a/o;->b:I

    .line 17
    sget-object p1, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    iput-object p1, p0, Lc2$b/a/a/a/a/a/o;->c:Ljava/util/concurrent/TimeUnit;

    const-string p1, "DAILY"

    .line 18
    iput-object p1, p0, Lc2$b/a/a/a/a/a/o;->f:Ljava/lang/String;

    goto :goto_0

    .line 19
    :cond_2
    iput v0, p0, Lc2$b/a/a/a/a/a/o;->b:I

    .line 20
    sget-object p1, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    iput-object p1, p0, Lc2$b/a/a/a/a/a/o;->c:Ljava/util/concurrent/TimeUnit;

    const-string p1, "HOURLY"

    .line 21
    iput-object p1, p0, Lc2$b/a/a/a/a/a/o;->f:Ljava/lang/String;

    .line 22
    :cond_3
    :goto_0
    iget-object p1, p0, Lc2$b/a/a/a/a/a/o;->a:Landroid/os/Bundle;

    const-string v0, "alarmManager"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_4

    .line 23
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object p1, p0, Lc2$b/a/a/a/a/a/o;->d:Ljava/lang/Boolean;

    .line 24
    iget-object p1, p0, Lc2$b/a/a/a/a/a/o;->a:Landroid/os/Bundle;

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    const-string v0, "allowWhileIdle"

    .line 25
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 26
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, p0, Lc2$b/a/a/a/a/a/o;->e:Ljava/lang/Boolean;

    :cond_4
    return-void
.end method
