.class public Lcom/clevertap/android/sdk/f0;
.super Lcom/clevertap/android/sdk/f;
.source "SessionManager.java"


# instance fields
.field private a:J

.field private b:I

.field private final c:Lcom/clevertap/android/sdk/s;

.field private final d:Lcom/clevertap/android/sdk/n;

.field private final e:Lcom/clevertap/android/sdk/b0;

.field private final f:Lcom/clevertap/android/sdk/validation/Validator;


# direct methods
.method public constructor <init>(Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/validation/Validator;Lcom/clevertap/android/sdk/b0;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/f;-><init>()V

    const-wide/16 v0, 0x0

    .line 2
    iput-wide v0, p0, Lcom/clevertap/android/sdk/f0;->a:J

    .line 3
    iput-object p1, p0, Lcom/clevertap/android/sdk/f0;->d:Lcom/clevertap/android/sdk/n;

    .line 4
    iput-object p2, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    .line 5
    iput-object p3, p0, Lcom/clevertap/android/sdk/f0;->f:Lcom/clevertap/android/sdk/validation/Validator;

    .line 6
    iput-object p4, p0, Lcom/clevertap/android/sdk/f0;->e:Lcom/clevertap/android/sdk/b0;

    return-void
.end method

.method private b(Landroid/content/Context;)V
    .locals 6

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    div-long/2addr v0, v2

    long-to-int v1, v0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/s;->N(I)V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/f0;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Session created with ID: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    .line 4
    invoke-virtual {v3}, Lcom/clevertap/android/sdk/s;->j()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 5
    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-static {p1}, Lcom/clevertap/android/sdk/g0;->g(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/clevertap/android/sdk/f0;->d:Lcom/clevertap/android/sdk/n;

    const-string v2, "lastSessionId"

    const/4 v3, 0x0

    invoke-static {p1, v1, v2, v3}, Lcom/clevertap/android/sdk/g0;->d(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;I)I

    move-result v1

    .line 8
    iget-object v4, p0, Lcom/clevertap/android/sdk/f0;->d:Lcom/clevertap/android/sdk/n;

    const-string v5, "sexe"

    invoke-static {p1, v4, v5, v3}, Lcom/clevertap/android/sdk/g0;->d(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;I)I

    move-result p1

    if-lez p1, :cond_0

    .line 9
    iget-object v3, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    sub-int/2addr p1, v1

    invoke-virtual {v3, p1}, Lcom/clevertap/android/sdk/s;->U(I)V

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/f0;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iget-object v3, p0, Lcom/clevertap/android/sdk/f0;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Last session length: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    .line 11
    invoke-virtual {v5}, Lcom/clevertap/android/sdk/s;->m()I

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, " seconds"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 12
    invoke-virtual {p1, v3, v4}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    if-nez v1, :cond_1

    .line 13
    iget-object p1, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    const/4 v1, 0x1

    invoke-virtual {p1, v1}, Lcom/clevertap/android/sdk/s;->Q(Z)V

    .line 14
    :cond_1
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->d:Lcom/clevertap/android/sdk/n;

    .line 15
    invoke-static {v0, v2}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    .line 16
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/s;->j()I

    move-result v1

    .line 17
    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/clevertap/android/sdk/g0;->l(Landroid/content/SharedPreferences$Editor;)V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/clevertap/android/sdk/f0;->a:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-gtz v4, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 3
    iget-wide v2, p0, Lcom/clevertap/android/sdk/f0;->a:J

    sub-long/2addr v0, v2

    const-wide/32 v2, 0x124f80

    cmp-long v4, v0, v2

    if-lez v4, :cond_1

    .line 4
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/f0;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Session Timed Out"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/f0;->c()V

    const/4 v0, 0x0

    .line 6
    invoke-static {v0}, Lcom/clevertap/android/sdk/s;->L(Landroid/app/Activity;)V

    :cond_1
    return-void
.end method

.method public c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/s;->N(I)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/s;->I(Z)V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->A()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/s;->Q(Z)V

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/f0;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Session destroyed; Session ID is now 0"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->c()V

    .line 7
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->b()V

    .line 8
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->a()V

    .line 9
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->d()V

    return-void
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/clevertap/android/sdk/f0;->b:I

    return v0
.end method

.method public e(Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->t()Z

    move-result v0

    if-nez v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->c:Lcom/clevertap/android/sdk/s;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/s;->P(Z)V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->f:Lcom/clevertap/android/sdk/validation/Validator;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/validation/Validator;->l(Ljava/util/ArrayList;)V

    .line 5
    :cond_0
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/f0;->b(Landroid/content/Context;)V

    :cond_1
    return-void
.end method

.method public f(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/clevertap/android/sdk/f0;->a:J

    return-void
.end method

.method g()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/f0;->e:Lcom/clevertap/android/sdk/b0;

    const-string v1, "App Launched"

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/b0;->r(Ljava/lang/String;)Lcom/clevertap/android/sdk/events/b;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/clevertap/android/sdk/f0;->b:I

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/events/b;->c()I

    move-result v0

    iput v0, p0, Lcom/clevertap/android/sdk/f0;->b:I

    :goto_0
    return-void
.end method
