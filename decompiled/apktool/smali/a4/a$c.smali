.class La4/a$c;
.super La4/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = La4/a;->c(Ljava/lang/String;Ls3/j;Z)La4/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic c:Ls3/j;

.field final synthetic d:Ljava/lang/String;

.field final synthetic e:Z


# direct methods
.method constructor <init>(Ls3/j;Ljava/lang/String;Z)V
    .locals 0

    iput-object p1, p0, La4/a$c;->c:Ls3/j;

    iput-object p2, p0, La4/a$c;->d:Ljava/lang/String;

    iput-boolean p3, p0, La4/a$c;->e:Z

    invoke-direct {p0}, La4/a;-><init>()V

    return-void
.end method


# virtual methods
.method h()V
    .locals 4

    .prologue
    iget-object v0, p0, La4/a$c;->c:Ls3/j;

    invoke-virtual {v0}, Ls3/j;->o()Landroidx/work/impl/WorkDatabase;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->c()V

    :try_start_0
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->B()Lz3/q;

    move-result-object v1

    iget-object v2, p0, La4/a$c;->d:Ljava/lang/String;

    invoke-interface {v1, v2}, Lz3/q;->e(Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, La4/a$c;->c:Ls3/j;

    invoke-virtual {p0, v3, v2}, La4/a;->a(Ls3/j;Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->r()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->g()V

    iget-boolean v0, p0, La4/a$c;->e:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, La4/a$c;->c:Ls3/j;

    invoke-virtual {p0, v0}, La4/a;->g(Ls3/j;)V

    :cond_1
    return-void

    :goto_1
    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->g()V

    throw v1
.end method
