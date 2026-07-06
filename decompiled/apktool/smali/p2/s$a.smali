.class public interface abstract Lp2/s$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp2/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "a"
.end annotation


# static fields
.field public static final a:Lp2/s$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lp2/s$a$a;

    invoke-direct {v0}, Lp2/s$a$a;-><init>()V

    sput-object v0, Lp2/s$a;->a:Lp2/s$a;

    return-void
.end method


# virtual methods
.method public abstract a(Landroidx/media3/common/a;)Z
.end method

.method public abstract b(Landroidx/media3/common/a;)I
.end method

.method public abstract c(Landroidx/media3/common/a;)Lp2/s;
.end method
