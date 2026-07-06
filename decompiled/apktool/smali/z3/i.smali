.class public final Lz3/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz3/h;


# instance fields
.field private final a:Landroidx/room/RoomDatabase;

.field private final b:Lf3/a;

.field private final c:Lf3/d;


# direct methods
.method public constructor <init>(Landroidx/room/RoomDatabase;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz3/i;->a:Landroidx/room/RoomDatabase;

    new-instance v0, Lz3/i$a;

    invoke-direct {v0, p0, p1}, Lz3/i$a;-><init>(Lz3/i;Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Lz3/i;->b:Lf3/a;

    new-instance v0, Lz3/i$b;

    invoke-direct {v0, p0, p1}, Lz3/i$b;-><init>(Lz3/i;Landroidx/room/RoomDatabase;)V

    iput-object v0, p0, Lz3/i;->c:Lf3/d;

    return-void
.end method


# virtual methods
.method public a(Lz3/g;)V
    .locals 1

    .prologue
    iget-object v0, p0, Lz3/i;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->b()V

    iget-object v0, p0, Lz3/i;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->c()V

    :try_start_0
    iget-object v0, p0, Lz3/i;->b:Lf3/a;

    invoke-virtual {v0, p1}, Lf3/a;->h(Ljava/lang/Object;)V

    iget-object p1, p0, Lz3/i;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->r()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lz3/i;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->g()V

    return-void

    :catchall_0
    move-exception p1

    iget-object v0, p0, Lz3/i;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->g()V

    throw p1
.end method

.method public b(Ljava/lang/String;)Lz3/g;
    .locals 5

    .prologue
    const-string v0, "SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lf3/c;->c(Ljava/lang/String;I)Lf3/c;

    move-result-object v0

    if-nez p1, :cond_0

    invoke-virtual {v0, v1}, Lf3/c;->T(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1, p1}, Lf3/c;->F(ILjava/lang/String;)V

    :goto_0
    iget-object p1, p0, Lz3/i;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->b()V

    iget-object p1, p0, Lz3/i;->a:Landroidx/room/RoomDatabase;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {p1, v0, v1, v2}, Lh3/c;->b(Landroidx/room/RoomDatabase;Lj3/e;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object p1

    :try_start_0
    const-string v1, "work_spec_id"

    invoke-static {p1, v1}, Lh3/b;->b(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1

    const-string v3, "system_id"

    invoke-static {p1, v3}, Lh3/b;->b(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v2

    new-instance v3, Lz3/g;

    invoke-direct {v3, v1, v2}, Lz3/g;-><init>(Ljava/lang/String;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v2, v3

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_2

    :cond_1
    :goto_1
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v0}, Lf3/c;->release()V

    return-object v2

    :goto_2
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v0}, Lf3/c;->release()V

    throw v1
.end method

.method public c()Ljava/util/List;
    .locals 5

    .prologue
    const-string v0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo"

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lf3/c;->c(Ljava/lang/String;I)Lf3/c;

    move-result-object v0

    iget-object v2, p0, Lz3/i;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v2}, Landroidx/room/RoomDatabase;->b()V

    iget-object v2, p0, Lz3/i;->a:Landroidx/room/RoomDatabase;

    const/4 v3, 0x0

    invoke-static {v2, v0, v1, v3}, Lh3/c;->b(Landroidx/room/RoomDatabase;Lj3/e;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object v2

    :try_start_0
    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    invoke-virtual {v0}, Lf3/c;->release()V

    return-object v3

    :goto_1
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    invoke-virtual {v0}, Lf3/c;->release()V

    throw v1
.end method

.method public d(Ljava/lang/String;)V
    .locals 2

    .prologue
    iget-object v0, p0, Lz3/i;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->b()V

    iget-object v0, p0, Lz3/i;->c:Lf3/d;

    invoke-virtual {v0}, Lf3/d;->a()Lj3/f;

    move-result-object v0

    const/4 v1, 0x1

    if-nez p1, :cond_0

    invoke-interface {v0, v1}, Lj3/d;->T(I)V

    goto :goto_0

    :cond_0
    invoke-interface {v0, v1, p1}, Lj3/d;->F(ILjava/lang/String;)V

    :goto_0
    iget-object p1, p0, Lz3/i;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->c()V

    :try_start_0
    invoke-interface {v0}, Lj3/f;->i()I

    iget-object p1, p0, Lz3/i;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->r()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lz3/i;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->g()V

    iget-object p1, p0, Lz3/i;->c:Lf3/d;

    invoke-virtual {p1, v0}, Lf3/d;->f(Lj3/f;)V

    return-void

    :catchall_0
    move-exception p1

    iget-object v1, p0, Lz3/i;->a:Landroidx/room/RoomDatabase;

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->g()V

    iget-object v1, p0, Lz3/i;->c:Lf3/d;

    invoke-virtual {v1, v0}, Lf3/d;->f(Lj3/f;)V

    throw p1
.end method
