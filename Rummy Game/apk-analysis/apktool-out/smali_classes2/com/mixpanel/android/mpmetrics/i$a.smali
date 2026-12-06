.class Lcom/mixpanel/android/mpmetrics/i$a;
.super Ljava/lang/Object;
.source "PersistentIdentity.java"

# interfaces
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/mixpanel/android/mpmetrics/i;-><init>(Ljava/util/concurrent/Future;Ljava/util/concurrent/Future;Ljava/util/concurrent/Future;Ljava/util/concurrent/Future;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/mixpanel/android/mpmetrics/i;


# direct methods
.method constructor <init>(Lcom/mixpanel/android/mpmetrics/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/mixpanel/android/mpmetrics/i$a;->a:Lcom/mixpanel/android/mpmetrics/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/mixpanel/android/mpmetrics/i;->a()Ljava/lang/Object;

    move-result-object p1

    monitor-enter p1

    .line 2
    :try_start_0
    iget-object p2, p0, Lcom/mixpanel/android/mpmetrics/i$a;->a:Lcom/mixpanel/android/mpmetrics/i;

    invoke-static {p2}, Lcom/mixpanel/android/mpmetrics/i;->b(Lcom/mixpanel/android/mpmetrics/i;)V

    const/4 p2, 0x0

    .line 3
    invoke-static {p2}, Lcom/mixpanel/android/mpmetrics/i;->c(Z)Z

    .line 4
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method
