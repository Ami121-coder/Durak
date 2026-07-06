.class public Lx3/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static e:Lx3/h;


# instance fields
.field private a:Lx3/a;

.field private b:Lx3/b;

.field private c:Lx3/f;

.field private d:Lx3/g;


# direct methods
.method private constructor <init>(Landroid/content/Context;Lb4/a;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    new-instance v0, Lx3/a;

    invoke-direct {v0, p1, p2}, Lx3/a;-><init>(Landroid/content/Context;Lb4/a;)V

    iput-object v0, p0, Lx3/h;->a:Lx3/a;

    new-instance v0, Lx3/b;

    invoke-direct {v0, p1, p2}, Lx3/b;-><init>(Landroid/content/Context;Lb4/a;)V

    iput-object v0, p0, Lx3/h;->b:Lx3/b;

    new-instance v0, Lx3/f;

    invoke-direct {v0, p1, p2}, Lx3/f;-><init>(Landroid/content/Context;Lb4/a;)V

    iput-object v0, p0, Lx3/h;->c:Lx3/f;

    new-instance v0, Lx3/g;

    invoke-direct {v0, p1, p2}, Lx3/g;-><init>(Landroid/content/Context;Lb4/a;)V

    iput-object v0, p0, Lx3/h;->d:Lx3/g;

    return-void
.end method

.method public static declared-synchronized c(Landroid/content/Context;Lb4/a;)Lx3/h;
    .locals 2

    .prologue
    const-class v0, Lx3/h;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lx3/h;->e:Lx3/h;

    if-nez v1, :cond_0

    new-instance v1, Lx3/h;

    invoke-direct {v1, p0, p1}, Lx3/h;-><init>(Landroid/content/Context;Lb4/a;)V

    sput-object v1, Lx3/h;->e:Lx3/h;

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    sget-object p0, Lx3/h;->e:Lx3/h;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method


# virtual methods
.method public a()Lx3/a;
    .locals 1

    iget-object v0, p0, Lx3/h;->a:Lx3/a;

    return-object v0
.end method

.method public b()Lx3/b;
    .locals 1

    iget-object v0, p0, Lx3/h;->b:Lx3/b;

    return-object v0
.end method

.method public d()Lx3/f;
    .locals 1

    iget-object v0, p0, Lx3/h;->c:Lx3/f;

    return-object v0
.end method

.method public e()Lx3/g;
    .locals 1

    iget-object v0, p0, Lx3/h;->d:Lx3/g;

    return-object v0
.end method
