.class public abstract Lf3/a;
.super Lf3/d;
.source "SourceFile"


# direct methods
.method public constructor <init>(Landroidx/room/RoomDatabase;)V
    .locals 0

    invoke-direct {p0, p1}, Lf3/d;-><init>(Landroidx/room/RoomDatabase;)V

    return-void
.end method


# virtual methods
.method protected abstract g(Lj3/f;Ljava/lang/Object;)V
.end method

.method public final h(Ljava/lang/Object;)V
    .locals 1

    .prologue
    invoke-virtual {p0}, Lf3/d;->a()Lj3/f;

    move-result-object v0

    :try_start_0
    invoke-virtual {p0, v0, p1}, Lf3/a;->g(Lj3/f;Ljava/lang/Object;)V

    invoke-interface {v0}, Lj3/f;->D()J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v0}, Lf3/d;->f(Lj3/f;)V

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {p0, v0}, Lf3/d;->f(Lj3/f;)V

    throw p1
.end method
