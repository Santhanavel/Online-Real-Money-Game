.class final synthetic Lcom/google/firebase/crash/component/a;
.super Ljava/lang/Object;

# interfaces
.implements Lcom/google/firebase/components/q;


# static fields
.field static final a:Lcom/google/firebase/components/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/firebase/crash/component/a;

    invoke-direct {v0}, Lcom/google/firebase/crash/component/a;-><init>()V

    sput-object v0, Lcom/google/firebase/crash/component/a;->a:Lcom/google/firebase/components/q;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/google/firebase/components/o;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Lcom/google/firebase/crash/FirebaseCrash;

    const-class v1, Lcom/google/firebase/h;

    .line 2
    invoke-interface {p1, v1}, Lcom/google/firebase/components/o;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/firebase/h;

    const-class v2, Lcom/google/firebase/l/d;

    invoke-interface {p1, v2}, Lcom/google/firebase/components/o;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/firebase/l/d;

    invoke-direct {v0, v1, p1}, Lcom/google/firebase/crash/FirebaseCrash;-><init>(Lcom/google/firebase/h;Lcom/google/firebase/l/d;)V

    return-object v0
.end method
