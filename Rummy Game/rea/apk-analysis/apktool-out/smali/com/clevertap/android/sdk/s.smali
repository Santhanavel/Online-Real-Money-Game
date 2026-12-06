.class public Lcom/clevertap/android/sdk/s;
.super Lcom/clevertap/android/sdk/o;
.source "CoreMetaData.java"


# static fields
.field private static w:Z = false

.field private static x:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation
.end field

.field private static y:I

.field private static z:I


# instance fields
.field private a:J

.field private b:Z

.field private final c:Ljava/lang/Object;

.field private d:Ljava/lang/String;

.field private e:I

.field private f:Z

.field private g:Z

.field private h:Z

.field private i:I

.field private j:Z

.field private k:Z

.field private l:Z

.field private m:Z

.field private n:I

.field private o:Landroid/location/Location;

.field private p:Z

.field private final q:Ljava/lang/Object;

.field private r:J

.field private s:Ljava/lang/String;

.field private t:Ljava/lang/String;

.field private u:Ljava/lang/String;

.field private v:Lorg/json/JSONObject;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/o;-><init>()V

    const-wide/16 v0, 0x0

    .line 2
    iput-wide v0, p0, Lcom/clevertap/android/sdk/s;->a:J

    const/4 v2, 0x0

    .line 3
    iput-boolean v2, p0, Lcom/clevertap/android/sdk/s;->b:Z

    .line 4
    new-instance v3, Ljava/lang/Object;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-object v3, p0, Lcom/clevertap/android/sdk/s;->c:Ljava/lang/Object;

    const/4 v3, 0x0

    .line 5
    iput-object v3, p0, Lcom/clevertap/android/sdk/s;->d:Ljava/lang/String;

    .line 6
    iput v2, p0, Lcom/clevertap/android/sdk/s;->e:I

    .line 7
    iput-boolean v2, p0, Lcom/clevertap/android/sdk/s;->f:Z

    .line 8
    iput-boolean v2, p0, Lcom/clevertap/android/sdk/s;->g:Z

    .line 9
    iput-boolean v2, p0, Lcom/clevertap/android/sdk/s;->h:Z

    .line 10
    iput v2, p0, Lcom/clevertap/android/sdk/s;->i:I

    .line 11
    iput-boolean v2, p0, Lcom/clevertap/android/sdk/s;->j:Z

    .line 12
    iput-boolean v2, p0, Lcom/clevertap/android/sdk/s;->k:Z

    .line 13
    iput-boolean v2, p0, Lcom/clevertap/android/sdk/s;->l:Z

    .line 14
    iput v2, p0, Lcom/clevertap/android/sdk/s;->n:I

    .line 15
    iput-object v3, p0, Lcom/clevertap/android/sdk/s;->o:Landroid/location/Location;

    .line 16
    new-instance v2, Ljava/lang/Object;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v2, p0, Lcom/clevertap/android/sdk/s;->q:Ljava/lang/Object;

    .line 17
    iput-wide v0, p0, Lcom/clevertap/android/sdk/s;->r:J

    .line 18
    iput-object v3, p0, Lcom/clevertap/android/sdk/s;->s:Ljava/lang/String;

    iput-object v3, p0, Lcom/clevertap/android/sdk/s;->t:Ljava/lang/String;

    iput-object v3, p0, Lcom/clevertap/android/sdk/s;->u:Ljava/lang/String;

    .line 19
    iput-object v3, p0, Lcom/clevertap/android/sdk/s;->v:Lorg/json/JSONObject;

    return-void
.end method

.method public static F(I)V
    .locals 0

    .line 1
    sput p0, Lcom/clevertap/android/sdk/s;->y:I

    return-void
.end method

.method public static G(Z)V
    .locals 0

    .line 1
    sput-boolean p0, Lcom/clevertap/android/sdk/s;->w:Z

    return-void
.end method

.method public static L(Landroid/app/Activity;)V
    .locals 2

    if-nez p0, :cond_0

    const/4 p0, 0x0

    .line 1
    sput-object p0, Lcom/clevertap/android/sdk/s;->x:Ljava/lang/ref/WeakReference;

    return-void

    .line 2
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getLocalClassName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "InAppNotificationActivity"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 3
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lcom/clevertap/android/sdk/s;->x:Ljava/lang/ref/WeakReference;

    :cond_1
    return-void
.end method

.method static S(I)V
    .locals 0

    .line 1
    sput p0, Lcom/clevertap/android/sdk/s;->z:I

    return-void
.end method

.method public static e()I
    .locals 1

    .line 1
    sget v0, Lcom/clevertap/android/sdk/s;->y:I

    return v0
.end method

.method public static h()Landroid/app/Activity;
    .locals 1

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/s;->x:Ljava/lang/ref/WeakReference;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Activity;

    :goto_0
    return-object v0
.end method

.method public static i()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/clevertap/android/sdk/s;->h()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Landroid/app/Activity;->getLocalClassName()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method static l()I
    .locals 1

    .line 1
    sget v0, Lcom/clevertap/android/sdk/s;->z:I

    return v0
.end method

.method static u()V
    .locals 1

    .line 1
    sget v0, Lcom/clevertap/android/sdk/s;->y:I

    add-int/lit8 v0, v0, 0x1

    sput v0, Lcom/clevertap/android/sdk/s;->y:I

    return-void
.end method

.method public static v()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/clevertap/android/sdk/s;->w:Z

    return v0
.end method


# virtual methods
.method public A()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/clevertap/android/sdk/s;->h:Z

    return v0
.end method

.method public B()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/clevertap/android/sdk/s;->j:Z

    return v0
.end method

.method public C()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/clevertap/android/sdk/s;->l:Z

    return v0
.end method

.method public D()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/clevertap/android/sdk/s;->p:Z

    return v0
.end method

.method public E()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/clevertap/android/sdk/s;->m:Z

    return v0
.end method

.method public H(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/clevertap/android/sdk/s;->a:J

    return-void
.end method

.method I(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/s;->c:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iput-boolean p1, p0, Lcom/clevertap/android/sdk/s;->b:Z

    .line 3
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public J(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/clevertap/android/sdk/s;->k:Z

    return-void
.end method

.method declared-synchronized K(Ljava/lang/String;)V
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/s;->u:Ljava/lang/String;

    if-nez v0, :cond_0

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/s;->u:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public M(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/s;->d:Ljava/lang/String;

    return-void
.end method

.method N(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/clevertap/android/sdk/s;->e:I

    return-void
.end method

.method public O(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/s;->q:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iput-boolean p1, p0, Lcom/clevertap/android/sdk/s;->f:Z

    .line 3
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public P(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/clevertap/android/sdk/s;->g:Z

    return-void
.end method

.method Q(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/clevertap/android/sdk/s;->h:Z

    return-void
.end method

.method public R(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/clevertap/android/sdk/s;->i:I

    return-void
.end method

.method T(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/clevertap/android/sdk/s;->j:Z

    return-void
.end method

.method U(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/clevertap/android/sdk/s;->n:I

    return-void
.end method

.method public V(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/clevertap/android/sdk/s;->l:Z

    return-void
.end method

.method public W(Landroid/location/Location;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/s;->o:Landroid/location/Location;

    return-void
.end method

.method declared-synchronized X(Ljava/lang/String;)V
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/s;->t:Ljava/lang/String;

    if-nez v0, :cond_0

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/s;->t:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method Y(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/clevertap/android/sdk/s;->p:Z

    return-void
.end method

.method public Z(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/clevertap/android/sdk/s;->m:Z

    return-void
.end method

.method declared-synchronized a()V
    .locals 1

    monitor-enter p0

    const/4 v0, 0x0

    .line 1
    :try_start_0
    iput-object v0, p0, Lcom/clevertap/android/sdk/s;->u:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method a0(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/clevertap/android/sdk/s;->r:J

    return-void
.end method

.method declared-synchronized b()V
    .locals 1

    monitor-enter p0

    const/4 v0, 0x0

    .line 1
    :try_start_0
    iput-object v0, p0, Lcom/clevertap/android/sdk/s;->t:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method declared-synchronized b0(Ljava/lang/String;)V
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/s;->s:Ljava/lang/String;

    if-nez v0, :cond_0

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/s;->s:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method declared-synchronized c()V
    .locals 1

    monitor-enter p0

    const/4 v0, 0x0

    .line 1
    :try_start_0
    iput-object v0, p0, Lcom/clevertap/android/sdk/s;->s:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized c0(Lorg/json/JSONObject;)V
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/s;->v:Lorg/json/JSONObject;

    if-nez v0, :cond_0

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/s;->v:Lorg/json/JSONObject;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method declared-synchronized d()V
    .locals 1

    monitor-enter p0

    const/4 v0, 0x0

    .line 1
    :try_start_0
    iput-object v0, p0, Lcom/clevertap/android/sdk/s;->v:Lorg/json/JSONObject;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public f()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/clevertap/android/sdk/s;->a:J

    return-wide v0
.end method

.method public declared-synchronized g()Ljava/lang/String;
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/s;->u:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public j()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/clevertap/android/sdk/s;->e:I

    return v0
.end method

.method public k()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/clevertap/android/sdk/s;->i:I

    return v0
.end method

.method public m()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/clevertap/android/sdk/s;->n:I

    return v0
.end method

.method public n()Landroid/location/Location;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/s;->o:Landroid/location/Location;

    return-object v0
.end method

.method public declared-synchronized o()Ljava/lang/String;
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/s;->t:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public p()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/clevertap/android/sdk/s;->r:J

    return-wide v0
.end method

.method public q()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/s;->d:Ljava/lang/String;

    return-object v0
.end method

.method public declared-synchronized r()Ljava/lang/String;
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/s;->s:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized s()Lorg/json/JSONObject;
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/s;->v:Lorg/json/JSONObject;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public t()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/clevertap/android/sdk/s;->e:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public w()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/s;->c:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-boolean v1, p0, Lcom/clevertap/android/sdk/s;->b:Z

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public x()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/clevertap/android/sdk/s;->k:Z

    return v0
.end method

.method public y()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/s;->q:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-boolean v1, p0, Lcom/clevertap/android/sdk/s;->f:Z

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public z()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/clevertap/android/sdk/s;->g:Z

    return v0
.end method
