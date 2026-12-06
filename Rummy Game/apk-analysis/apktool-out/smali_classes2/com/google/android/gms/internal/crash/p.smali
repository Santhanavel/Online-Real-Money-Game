.class public final Lcom/google/android/gms/internal/crash/p;
.super Ljava/lang/Object;


# static fields
.field public static final a:Lp1/c/a/c/a/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/c/a/c/a/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 v1, 0x0

    const-string v2, "crash:enabled"

    invoke-static {v1, v2, v0}, Lp1/c/a/c/a/a;->a(ILjava/lang/String;Ljava/lang/Boolean;)Lp1/c/a/c/a/a$a;

    move-result-object v0

    sput-object v0, Lcom/google/android/gms/internal/crash/p;->a:Lp1/c/a/c/a/a;

    const-string v0, "crash:gateway_url"

    const-string v2, "https://mobilecrashreporting.googleapis.com/v1/crashes:batchCreate?key="

    .line 2
    invoke-static {v1, v0, v2}, Lp1/c/a/c/a/a;->d(ILjava/lang/String;Ljava/lang/String;)Lp1/c/a/c/a/a$d;

    const-string v0, "crash:log_buffer_capacity"

    const/16 v2, 0x64

    .line 3
    invoke-static {v1, v0, v2}, Lp1/c/a/c/a/a;->b(ILjava/lang/String;I)Lp1/c/a/c/a/a$b;

    const-string v0, "crash:log_buffer_max_total_size"

    const v3, 0x8000

    .line 4
    invoke-static {v1, v0, v3}, Lp1/c/a/c/a/a;->b(ILjava/lang/String;I)Lp1/c/a/c/a/a$b;

    const-string v0, "crash:crash_backlog_capacity"

    const/4 v3, 0x5

    .line 5
    invoke-static {v1, v0, v3}, Lp1/c/a/c/a/a;->b(ILjava/lang/String;I)Lp1/c/a/c/a/a$b;

    const-string v0, "crash:crash_backlog_max_age"

    const-wide/32 v4, 0x240c8400

    .line 6
    invoke-static {v1, v0, v4, v5}, Lp1/c/a/c/a/a;->c(ILjava/lang/String;J)Lp1/c/a/c/a/a$c;

    .line 7
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v4, 0x1

    .line 8
    invoke-virtual {v0, v4, v5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v4

    const-string v0, "crash:starting_backoff"

    invoke-static {v1, v0, v4, v5}, Lp1/c/a/c/a/a;->c(ILjava/lang/String;J)Lp1/c/a/c/a/a$c;

    .line 9
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v4, 0x3c

    .line 10
    invoke-virtual {v0, v4, v5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v4

    const-string v0, "crash:backoff_limit"

    invoke-static {v1, v0, v4, v5}, Lp1/c/a/c/a/a;->c(ILjava/lang/String;J)Lp1/c/a/c/a/a$c;

    const-string v0, "crash:retry_num_attempts"

    const/16 v4, 0xc

    .line 11
    invoke-static {v1, v0, v4}, Lp1/c/a/c/a/a;->b(ILjava/lang/String;I)Lp1/c/a/c/a/a$b;

    const-string v0, "crash:batch_size"

    .line 12
    invoke-static {v1, v0, v3}, Lp1/c/a/c/a/a;->b(ILjava/lang/String;I)Lp1/c/a/c/a/a$b;

    .line 13
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v3, 0x5

    .line 14
    invoke-virtual {v0, v3, v4}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v3

    const-string v0, "crash:batch_throttle"

    invoke-static {v1, v0, v3, v4}, Lp1/c/a/c/a/a;->c(ILjava/lang/String;J)Lp1/c/a/c/a/a$c;

    const-string v0, "crash:frame_depth"

    const/16 v3, 0x3c

    .line 15
    invoke-static {v1, v0, v3}, Lp1/c/a/c/a/a;->b(ILjava/lang/String;I)Lp1/c/a/c/a/a$b;

    const-string v0, "crash:receiver_delay"

    .line 16
    invoke-static {v1, v0, v2}, Lp1/c/a/c/a/a;->b(ILjava/lang/String;I)Lp1/c/a/c/a/a$b;

    const-string v0, "crash:thread_idle_timeout"

    const/16 v2, 0xa

    .line 17
    invoke-static {v1, v0, v2}, Lp1/c/a/c/a/a;->b(ILjava/lang/String;I)Lp1/c/a/c/a/a$b;

    return-void
.end method

.method public static final a(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {}, Lp1/c/a/c/a/c;->a()Lp1/c/a/c/a/b;

    invoke-static {p0}, Lp1/c/a/c/a/b;->a(Landroid/content/Context;)V

    return-void
.end method
