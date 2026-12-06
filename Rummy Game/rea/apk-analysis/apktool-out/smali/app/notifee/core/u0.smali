.class public final synthetic Lapp/notifee/core/u0;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/android/gms/tasks/a;


# static fields
.field public static final synthetic a:Lapp/notifee/core/u0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lapp/notifee/core/u0;

    invoke-direct {v0}, Lapp/notifee/core/u0;-><init>()V

    sput-object v0, Lapp/notifee/core/u0;->a:Lapp/notifee/core/u0;

    return-void
.end method

.method private synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;
    .locals 0

    invoke-static {p1}, Lapp/notifee/core/c1;->d(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
