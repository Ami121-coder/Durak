.class public Landroidx/room/h;
.super Lj3/c$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/room/h$b;,
        Landroidx/room/h$a;
    }
.end annotation


# instance fields
.field private b:Landroidx/room/a;

.field private final c:Landroidx/room/h$a;

.field private final d:Ljava/lang/String;

.field private final e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/room/a;Landroidx/room/h$a;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget v0, p2, Landroidx/room/h$a;->a:I

    invoke-direct {p0, v0}, Lj3/c$a;-><init>(I)V

    iput-object p1, p0, Landroidx/room/h;->b:Landroidx/room/a;

    iput-object p2, p0, Landroidx/room/h;->c:Landroidx/room/h$a;

    iput-object p3, p0, Landroidx/room/h;->d:Ljava/lang/String;

    iput-object p4, p0, Landroidx/room/h;->e:Ljava/lang/String;

    return-void
.end method

.method private h(Lj3/b;)V
    .locals 3

    .prologue
    invoke-static {p1}, Landroidx/room/h;->k(Lj3/b;)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Lj3/a;

    const-string v1, "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"

    invoke-direct {v0, v1}, Lj3/a;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, v0}, Lj3/b;->L(Lj3/e;)Landroid/database/Cursor;

    move-result-object p1

    :try_start_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    iget-object p1, p0, Landroidx/room/h;->d:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, Landroidx/room/h;->e:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Room cannot verify the data integrity. Looks like you\'ve changed schema but forgot to update the version number. You can simply fix this by increasing the version number."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :goto_1
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    throw v0

    :cond_2
    iget-object v0, p0, Landroidx/room/h;->c:Landroidx/room/h$a;

    invoke-virtual {v0, p1}, Landroidx/room/h$a;->g(Lj3/b;)Landroidx/room/h$b;

    move-result-object v0

    iget-boolean v1, v0, Landroidx/room/h$b;->a:Z

    if-eqz v1, :cond_4

    iget-object v0, p0, Landroidx/room/h;->c:Landroidx/room/h$a;

    invoke-virtual {v0, p1}, Landroidx/room/h$a;->e(Lj3/b;)V

    invoke-direct {p0, p1}, Landroidx/room/h;->l(Lj3/b;)V

    :cond_3
    :goto_2
    return-void

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Pre-packaged database has an invalid schema: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, v0, Landroidx/room/h$b;->b:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private i(Lj3/b;)V
    .locals 1

    const-string v0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"

    invoke-interface {p1, v0}, Lj3/b;->execSQL(Ljava/lang/String;)V

    return-void
.end method

.method private static j(Lj3/b;)Z
    .locals 2

    .prologue
    const-string v0, "SELECT count(*) FROM sqlite_master WHERE name != \'android_metadata\'"

    invoke-interface {p0, v0}, Lj3/b;->O(Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p0

    :try_start_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    return v1

    :goto_1
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    throw v0
.end method

.method private static k(Lj3/b;)Z
    .locals 2

    .prologue
    const-string v0, "SELECT 1 FROM sqlite_master WHERE type = \'table\' AND name=\'room_master_table\'"

    invoke-interface {p0, v0}, Lj3/b;->O(Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p0

    :try_start_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    return v1

    :goto_1
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    throw v0
.end method

.method private l(Lj3/b;)V
    .locals 1

    invoke-direct {p0, p1}, Landroidx/room/h;->i(Lj3/b;)V

    iget-object v0, p0, Landroidx/room/h;->d:Ljava/lang/String;

    invoke-static {v0}, Lf3/b;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lj3/b;->execSQL(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public b(Lj3/b;)V
    .locals 0

    invoke-super {p0, p1}, Lj3/c$a;->b(Lj3/b;)V

    return-void
.end method

.method public d(Lj3/b;)V
    .locals 3

    .prologue
    invoke-static {p1}, Landroidx/room/h;->j(Lj3/b;)Z

    move-result v0

    iget-object v1, p0, Landroidx/room/h;->c:Landroidx/room/h$a;

    invoke-virtual {v1, p1}, Landroidx/room/h$a;->a(Lj3/b;)V

    if-nez v0, :cond_1

    iget-object v0, p0, Landroidx/room/h;->c:Landroidx/room/h$a;

    invoke-virtual {v0, p1}, Landroidx/room/h$a;->g(Lj3/b;)Landroidx/room/h$b;

    move-result-object v0

    iget-boolean v1, v0, Landroidx/room/h$b;->a:Z

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Pre-packaged database has an invalid schema: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, v0, Landroidx/room/h$b;->b:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    invoke-direct {p0, p1}, Landroidx/room/h;->l(Lj3/b;)V

    iget-object v0, p0, Landroidx/room/h;->c:Landroidx/room/h$a;

    invoke-virtual {v0, p1}, Landroidx/room/h$a;->c(Lj3/b;)V

    return-void
.end method

.method public e(Lj3/b;II)V
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, Landroidx/room/h;->g(Lj3/b;II)V

    return-void
.end method

.method public f(Lj3/b;)V
    .locals 1

    invoke-super {p0, p1}, Lj3/c$a;->f(Lj3/b;)V

    invoke-direct {p0, p1}, Landroidx/room/h;->h(Lj3/b;)V

    iget-object v0, p0, Landroidx/room/h;->c:Landroidx/room/h$a;

    invoke-virtual {v0, p1}, Landroidx/room/h$a;->d(Lj3/b;)V

    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/room/h;->b:Landroidx/room/a;

    return-void
.end method

.method public g(Lj3/b;II)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/room/h;->b:Landroidx/room/a;

    if-eqz v0, :cond_2

    iget-object v0, v0, Landroidx/room/a;->d:Landroidx/room/RoomDatabase$c;

    invoke-virtual {v0, p2, p3}, Landroidx/room/RoomDatabase$c;->c(II)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object p2, p0, Landroidx/room/h;->c:Landroidx/room/h$a;

    invoke-virtual {p2, p1}, Landroidx/room/h$a;->f(Lj3/b;)V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_0

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lg3/a;

    invoke-virtual {p3, p1}, Lg3/a;->a(Lj3/b;)V

    goto :goto_0

    :cond_0
    iget-object p2, p0, Landroidx/room/h;->c:Landroidx/room/h$a;

    invoke-virtual {p2, p1}, Landroidx/room/h$a;->g(Lj3/b;)Landroidx/room/h$b;

    move-result-object p2

    iget-boolean p3, p2, Landroidx/room/h$b;->a:Z

    if-eqz p3, :cond_1

    iget-object p2, p0, Landroidx/room/h;->c:Landroidx/room/h$a;

    invoke-virtual {p2, p1}, Landroidx/room/h$a;->e(Lj3/b;)V

    invoke-direct {p0, p1}, Landroidx/room/h;->l(Lj3/b;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Migration didn\'t properly handle: "

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p2, Landroidx/room/h$b;->b:Ljava/lang/String;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v0, p0, Landroidx/room/h;->b:Landroidx/room/a;

    if-eqz v0, :cond_3

    invoke-virtual {v0, p2, p3}, Landroidx/room/a;->a(II)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object p2, p0, Landroidx/room/h;->c:Landroidx/room/h$a;

    invoke-virtual {p2, p1}, Landroidx/room/h$a;->b(Lj3/b;)V

    iget-object p2, p0, Landroidx/room/h;->c:Landroidx/room/h$a;

    invoke-virtual {p2, p1}, Landroidx/room/h$a;->a(Lj3/b;)V

    :goto_1
    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "A migration from "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " to "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
