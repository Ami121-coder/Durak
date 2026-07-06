.class La4/a$a;
.super La4/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = La4/a;->b(Ljava/util/UUID;Ls3/j;)La4/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic c:Ls3/j;

.field final synthetic d:Ljava/util/UUID;


# direct methods
.method constructor <init>(Ls3/j;Ljava/util/UUID;)V
    .locals 0

    iput-object p1, p0, La4/a$a;->c:Ls3/j;

    iput-object p2, p0, La4/a$a;->d:Ljava/util/UUID;

    invoke-direct {p0}, La4/a;-><init>()V

    return-void
.end method


# virtual methods
.method h()V
    .locals 3

    .prologue
    iget-object v0, p0, La4/a$a;->c:Ls3/j;

    invoke-virtual {v0}, Ls3/j;->o()Landroidx/work/impl/WorkDatabase;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->c()V

    :try_start_0
    iget-object v1, p0, La4/a$a;->c:Ls3/j;

    iget-object v2, p0, La4/a$a;->d:Ljava/util/UUID;

    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v1, v2}, La4/a;->a(Ls3/j;Ljava/lang/String;)V

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->r()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->g()V

    iget-object v0, p0, La4/a$a;->c:Ls3/j;

    invoke-virtual {p0, v0}, La4/a;->g(Ls3/j;)V

    return-void

    :catchall_0
    move-exception v1

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->g()V

    throw v1
.end method
