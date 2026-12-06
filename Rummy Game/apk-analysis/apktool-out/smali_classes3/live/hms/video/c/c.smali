.class public final synthetic Llive/hms/video/c/c;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljavax/net/ssl/HostnameVerifier;


# static fields
.field public static final synthetic a:Llive/hms/video/c/c;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Llive/hms/video/c/c;

    invoke-direct {v0}, Llive/hms/video/c/c;-><init>()V

    sput-object v0, Llive/hms/video/c/c;->a:Llive/hms/video/c/c;

    return-void
.end method

.method private synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final verify(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z
    .locals 0

    invoke-static {p1, p2}, Llive/hms/video/c/h;->b(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    move-result p1

    return p1
.end method
