.class public final synthetic Lio/sentry/b;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/util/concurrent/Callable;


# static fields
.field public static final synthetic a:Lio/sentry/b;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/sentry/b;

    invoke-direct {v0}, Lio/sentry/b;-><init>()V

    sput-object v0, Lio/sentry/b;->a:Lio/sentry/b;

    return-void
.end method

.method private synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1

    invoke-static {}, Lio/sentry/HostnameCache;->a()Ljava/net/InetAddress;

    move-result-object v0

    return-object v0
.end method
