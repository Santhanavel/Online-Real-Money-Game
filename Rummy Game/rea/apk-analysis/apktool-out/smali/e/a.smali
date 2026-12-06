.class public Le/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Thread$UncaughtExceptionHandler;


# instance fields
.field public final a:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Le/a;->a:Landroid/app/Activity;

    return-void
.end method


# virtual methods
.method public uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 2

    if-eqz p2, :cond_0

    .line 1
    invoke-virtual {p2}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "com.amazon.apay.hardened"

    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    new-array p1, p1, [Ljava/lang/Object;

    const-string v0, "ExceptionHandler:uncaughtException invoked"

    .line 2
    invoke-static {p2, v0, p1}, Ltimber/log/Timber;->e(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 3
    new-instance p1, Ljava/io/StringWriter;

    invoke-direct {p1}, Ljava/io/StringWriter;-><init>()V

    .line 4
    new-instance v0, Ljava/io/PrintWriter;

    invoke-direct {v0, p1}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    invoke-virtual {p2, v0}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintWriter;)V

    const/4 p2, 0x1

    .line 5
    sput-boolean p2, Lc1/b;->a:Z

    .line 6
    new-instance p2, Landroidx/work/n$a;

    const-class v0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;

    invoke-direct {p2, v0}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    new-instance v0, Landroidx/work/d$a;

    invoke-direct {v0}, Landroidx/work/d$a;-><init>()V

    .line 7
    invoke-virtual {p1}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "STACK_TRACE"

    invoke-virtual {v0, v1, p1}, Landroidx/work/d$a;->g(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/d$a;

    .line 8
    invoke-virtual {v0}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object p1

    .line 9
    invoke-virtual {p2, p1}, Landroidx/work/u$a;->g(Landroidx/work/d;)Landroidx/work/u$a;

    move-result-object p1

    check-cast p1, Landroidx/work/n$a;

    .line 10
    invoke-virtual {p1}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object p1

    check-cast p1, Landroidx/work/n;

    .line 11
    sget-object p2, Lc1/b;->c:Landroidx/work/t;

    invoke-virtual {p2, p1}, Landroidx/work/t;->e(Landroidx/work/u;)Landroidx/work/o;

    .line 12
    :cond_0
    iget-object p1, p0, Le/a;->a:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void
.end method
