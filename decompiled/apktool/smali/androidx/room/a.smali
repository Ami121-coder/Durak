.class public Landroidx/room/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lj3/c$c;

.field public final b:Landroid/content/Context;

.field public final c:Ljava/lang/String;

.field public final d:Landroidx/room/RoomDatabase$c;

.field public final e:Ljava/util/List;

.field public final f:Z

.field public final g:Landroidx/room/RoomDatabase$JournalMode;

.field public final h:Ljava/util/concurrent/Executor;

.field public final i:Ljava/util/concurrent/Executor;

.field public final j:Z

.field public final k:Z

.field public final l:Z

.field private final m:Ljava/util/Set;

.field public final n:Ljava/lang/String;

.field public final o:Ljava/io/File;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lj3/c$c;Landroidx/room/RoomDatabase$c;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;)V
    .locals 2

    move-object v0, p0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object v1, p3

    iput-object v1, v0, Landroidx/room/a;->a:Lj3/c$c;

    move-object v1, p1

    iput-object v1, v0, Landroidx/room/a;->b:Landroid/content/Context;

    move-object v1, p2

    iput-object v1, v0, Landroidx/room/a;->c:Ljava/lang/String;

    move-object v1, p4

    iput-object v1, v0, Landroidx/room/a;->d:Landroidx/room/RoomDatabase$c;

    move-object v1, p5

    iput-object v1, v0, Landroidx/room/a;->e:Ljava/util/List;

    move v1, p6

    iput-boolean v1, v0, Landroidx/room/a;->f:Z

    move-object v1, p7

    iput-object v1, v0, Landroidx/room/a;->g:Landroidx/room/RoomDatabase$JournalMode;

    move-object v1, p8

    iput-object v1, v0, Landroidx/room/a;->h:Ljava/util/concurrent/Executor;

    move-object v1, p9

    iput-object v1, v0, Landroidx/room/a;->i:Ljava/util/concurrent/Executor;

    move v1, p10

    iput-boolean v1, v0, Landroidx/room/a;->j:Z

    move v1, p11

    iput-boolean v1, v0, Landroidx/room/a;->k:Z

    move v1, p12

    iput-boolean v1, v0, Landroidx/room/a;->l:Z

    move-object v1, p13

    iput-object v1, v0, Landroidx/room/a;->m:Ljava/util/Set;

    move-object/from16 v1, p14

    iput-object v1, v0, Landroidx/room/a;->n:Ljava/lang/String;

    move-object/from16 v1, p15

    iput-object v1, v0, Landroidx/room/a;->o:Ljava/io/File;

    return-void
.end method


# virtual methods
.method public a(II)Z
    .locals 1

    .prologue
    const/4 v0, 0x0

    if-le p1, p2, :cond_0

    iget-boolean p2, p0, Landroidx/room/a;->l:Z

    if-eqz p2, :cond_0

    return v0

    :cond_0
    iget-boolean p2, p0, Landroidx/room/a;->k:Z

    if-eqz p2, :cond_2

    iget-object p2, p0, Landroidx/room/a;->m:Ljava/util/Set;

    if-eqz p2, :cond_1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    :cond_1
    const/4 v0, 0x1

    :cond_2
    return v0
.end method
