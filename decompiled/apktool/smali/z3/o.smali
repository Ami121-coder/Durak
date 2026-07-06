.class public final Lz3/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz3/n;


# instance fields
.field private final a:Landroidx/room/RoomDatabase;

.field private final b:Lf3/a;

.field private final c:Lf3/d;

.field private final d:Lf3/d;


# direct methods
.method public constructor <init>(Landroidx/room/RoomDatabase;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    new-instance v0, Lz3/o$a;

    invoke-direct {v0, p0, p1}, Lz3/o$a;-><init>(Lz3/o;Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Lz3/o;->b:Lf3/a;

    new-instance v0, Lz3/o$b;

    invoke-direct {v0, p0, p1}, Lz3/o$b;-><init>(Lz3/o;Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Lz3/o;->c:Lf3/d;

    new-instance v0, Lz3/o$c;

    invoke-direct {v0, p0, p1}, Lz3/o$c;-><init>(Lz3/o;Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Lz3/o;->d:Lf3/d;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 2

    .prologue
    iget-object v0, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->b()V

    iget-object v0, p0, Lz3/o;->c:Lf3/d;

    invoke-virtual {v0}, Lf3/d;->a()Lj3/f;

    move-result-object v0

    const/4 v1, 0x1

    if-nez p1, :cond_0

    invoke-interface {v0, v1}, Lj3/d;->T(I)V

    goto :goto_0

    :cond_0
    invoke-interface {v0, v1, p1}, Lj3/d;->F(ILjava/lang/String;)V

    :goto_0
    iget-object p1, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->c()V

    :try_start_0
    invoke-interface {v0}, Lj3/f;->i()I

    iget-object p1, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->r()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->g()V

    iget-object p1, p0, Lz3/o;->c:Lf3/d;

    invoke-virtual {p1, v0}, Lf3/d;->f(Lj3/f;)V

    return-void

    :catchall_0
    move-exception p1

    iget-object v1, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->g()V

    iget-object v1, p0, Lz3/o;->c:Lf3/d;

    invoke-virtual {v1, v0}, Lf3/d;->f(Lj3/f;)V

    throw p1
.end method

.method public b()V
    .locals 3

    .prologue
    iget-object v0, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->b()V

    iget-object v0, p0, Lz3/o;->d:Lf3/d;

    invoke-virtual {v0}, Lf3/d;->a()Lj3/f;

    move-result-object v0

    iget-object v1, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->c()V

    :try_start_0
    invoke-interface {v0}, Lj3/f;->i()I

    iget-object v1, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->r()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->g()V

    iget-object v1, p0, Lz3/o;->d:Lf3/d;

    invoke-virtual {v1, v0}, Lf3/d;->f(Lj3/f;)V

    return-void

    :catchall_0
    move-exception v1

    iget-object v2, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v2}, Landroidx/room/RoomDatabase;->g()V

    iget-object v2, p0, Lz3/o;->d:Lf3/d;

    invoke-virtual {v2, v0}, Lf3/d;->f(Lj3/f;)V

    throw v1
.end method

.method public c(Lz3/m;)V
    .locals 1

    .prologue
    iget-object v0, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->b()V

    iget-object v0, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->c()V

    :try_start_0
    iget-object v0, p0, Lz3/o;->b:Lf3/a;

    invoke-virtual {v0, p1}, Lf3/a;->h(Ljava/lang/Object;)V

    iget-object p1, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->r()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->g()V

    return-void

    :catchall_0
    move-exception p1

    iget-object v0, p0, Lz3/o;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->g()V

    throw p1
.end method
