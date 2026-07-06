.class public final Lm2/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/q0;


# static fields
.field public static final b:Lm2/i;

.field public static final c:Lm2/i;


# instance fields
.field public final a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lm2/i;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lm2/i;-><init>(Z)V

    sput-object v0, Lm2/i;->b:Lm2/i;

    new-instance v0, Lm2/i;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lm2/i;-><init>(Z)V

    sput-object v0, Lm2/i;->c:Lm2/i;

    return-void
.end method

.method private constructor <init>(Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lm2/i;->a:Z

    return-void
.end method
