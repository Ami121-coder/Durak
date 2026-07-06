package com.badlogic.gdx.graphics.g3d.utils;

import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.model.Animation;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Pool;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class AnimationController extends BaseAnimationController {
    public boolean allowSameAnimation;
    protected final Pool<AnimationDesc> animationPool;
    public AnimationDesc current;
    public boolean inAction;
    private boolean justChangedAnimation;
    public boolean paused;
    public AnimationDesc previous;
    public AnimationDesc queued;
    public float queuedTransitionTime;
    public float transitionCurrentTime;
    public float transitionTargetTime;

    /* loaded from: classes.dex */
    public static class AnimationDesc {
        public Animation animation;
        public float duration;
        public AnimationListener listener;
        public int loopCount;
        public float offset;
        public float speed;
        public float time;

        protected AnimationDesc() {
        }

        protected float update(float f4) {
            int i4;
            AnimationListener animationListener;
            if (this.loopCount == 0 || this.animation == null) {
                return f4;
            }
            float f5 = this.speed * f4;
            if (MathUtils.isZero(this.duration)) {
                i4 = 1;
            } else {
                float f6 = this.time + f5;
                this.time = f6;
                if (this.speed < 0.0f) {
                    float f7 = this.duration;
                    float f8 = f7 - f6;
                    i4 = (int) Math.abs(f8 / f7);
                    this.time = this.duration - Math.abs(f8 % this.duration);
                } else {
                    i4 = (int) Math.abs(f6 / this.duration);
                    this.time = Math.abs(this.time % this.duration);
                }
            }
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = this.loopCount;
                if (i6 > 0) {
                    this.loopCount = i6 - 1;
                }
                if (this.loopCount != 0 && (animationListener = this.listener) != null) {
                    animationListener.onLoop(this);
                }
                if (this.loopCount == 0) {
                    float f9 = this.duration;
                    float f10 = ((i4 - 1) - i5) * f9;
                    float f11 = this.time;
                    if (f5 < 0.0f) {
                        f11 = f9 - f11;
                    }
                    float f12 = f10 + f11;
                    this.time = f5 >= 0.0f ? f9 : 0.0f;
                    AnimationListener animationListener2 = this.listener;
                    if (animationListener2 != null) {
                        animationListener2.onEnd(this);
                    }
                    return f12;
                }
            }
            return -1.0f;
        }
    }

    /* loaded from: classes.dex */
    public interface AnimationListener {
        void onEnd(AnimationDesc animationDesc);

        void onLoop(AnimationDesc animationDesc);
    }

    public AnimationController(ModelInstance modelInstance) {
        super(modelInstance);
        this.animationPool = new Pool<AnimationDesc>() { // from class: com.badlogic.gdx.graphics.g3d.utils.AnimationController.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.badlogic.gdx.utils.Pool
            public AnimationDesc newObject() {
                return new AnimationDesc();
            }
        };
        this.justChangedAnimation = false;
    }

    private AnimationDesc obtain(Animation animation, float f4, float f5, int i4, float f6, AnimationListener animationListener) {
        if (animation == null) {
            return null;
        }
        AnimationDesc obtain = this.animationPool.obtain();
        obtain.animation = animation;
        obtain.listener = animationListener;
        obtain.loopCount = i4;
        obtain.speed = f6;
        obtain.offset = f4;
        if (f5 < 0.0f) {
            f5 = animation.duration - f4;
        }
        obtain.duration = f5;
        obtain.time = f6 < 0.0f ? f5 : 0.0f;
        return obtain;
    }

    private AnimationDesc obtain(AnimationDesc animationDesc) {
        return obtain(animationDesc.animation, animationDesc.offset, animationDesc.duration, animationDesc.loopCount, animationDesc.speed, animationDesc.listener);
    }

    private AnimationDesc obtain(String str, float f4, float f5, int i4, float f6, AnimationListener animationListener) {
        if (str == null) {
            return null;
        }
        Animation animation = this.target.getAnimation(str);
        if (animation != null) {
            return obtain(animation, f4, f5, i4, f6, animationListener);
        }
        throw new GdxRuntimeException(Application.s("ࣜ") + str);
    }

    protected AnimationDesc action(Animation animation, float f4, float f5, int i4, float f6, AnimationListener animationListener, float f7) {
        return action(obtain(animation, f4, f5, i4, f6, animationListener), f7);
    }

    protected AnimationDesc action(AnimationDesc animationDesc, float f4) {
        if (animationDesc.loopCount < 0) {
            throw new GdxRuntimeException(Application.s("ࣝ"));
        }
        AnimationDesc animationDesc2 = this.current;
        if (animationDesc2 == null || animationDesc2.loopCount == 0) {
            animate(animationDesc, f4);
        } else {
            AnimationDesc obtain = this.inAction ? null : obtain(animationDesc2);
            this.inAction = false;
            animate(animationDesc, f4);
            this.inAction = true;
            if (obtain != null) {
                queue(obtain, f4);
            }
        }
        return animationDesc;
    }

    public AnimationDesc action(String str, float f4, float f5, int i4, float f6, AnimationListener animationListener, float f7) {
        return action(obtain(str, f4, f5, i4, f6, animationListener), f7);
    }

    public AnimationDesc action(String str, int i4, float f4, AnimationListener animationListener, float f5) {
        return action(str, 0.0f, -1.0f, i4, f4, animationListener, f5);
    }

    protected AnimationDesc animate(Animation animation, float f4, float f5, int i4, float f6, AnimationListener animationListener, float f7) {
        return animate(obtain(animation, f4, f5, i4, f6, animationListener), f7);
    }

    protected AnimationDesc animate(AnimationDesc animationDesc, float f4) {
        AnimationDesc animationDesc2 = this.current;
        if (animationDesc2 == null || animationDesc2.loopCount == 0) {
            this.current = animationDesc;
        } else if (this.inAction) {
            queue(animationDesc, f4);
        } else if (this.allowSameAnimation || animationDesc == null || animationDesc2.animation != animationDesc.animation) {
            AnimationDesc animationDesc3 = this.previous;
            if (animationDesc3 != null) {
                removeAnimation(animationDesc3.animation);
                this.animationPool.free(this.previous);
            }
            this.previous = this.current;
            this.current = animationDesc;
            this.transitionCurrentTime = 0.0f;
            this.transitionTargetTime = f4;
        } else {
            animationDesc.time = animationDesc2.time;
            this.animationPool.free(animationDesc2);
            this.current = animationDesc;
        }
        return animationDesc;
    }

    public AnimationDesc animate(String str, float f4) {
        return animate(str, 1, 1.0f, null, f4);
    }

    public AnimationDesc animate(String str, float f4, float f5, int i4, float f6, AnimationListener animationListener, float f7) {
        return animate(obtain(str, f4, f5, i4, f6, animationListener), f7);
    }

    public AnimationDesc animate(String str, int i4, float f4, AnimationListener animationListener, float f5) {
        return animate(str, 0.0f, -1.0f, i4, f4, animationListener, f5);
    }

    public AnimationDesc animate(String str, int i4, AnimationListener animationListener, float f4) {
        return animate(str, i4, 1.0f, animationListener, f4);
    }

    public AnimationDesc animate(String str, AnimationListener animationListener, float f4) {
        return animate(str, 1, 1.0f, animationListener, f4);
    }

    protected AnimationDesc queue(Animation animation, float f4, float f5, int i4, float f6, AnimationListener animationListener, float f7) {
        return queue(obtain(animation, f4, f5, i4, f6, animationListener), f7);
    }

    protected AnimationDesc queue(AnimationDesc animationDesc, float f4) {
        AnimationDesc animationDesc2 = this.current;
        if (animationDesc2 == null || animationDesc2.loopCount == 0) {
            animate(animationDesc, f4);
        } else {
            AnimationDesc animationDesc3 = this.queued;
            if (animationDesc3 != null) {
                this.animationPool.free(animationDesc3);
            }
            this.queued = animationDesc;
            this.queuedTransitionTime = f4;
            AnimationDesc animationDesc4 = this.current;
            if (animationDesc4.loopCount < 0) {
                animationDesc4.loopCount = 1;
            }
        }
        return animationDesc;
    }

    public AnimationDesc queue(String str, float f4, float f5, int i4, float f6, AnimationListener animationListener, float f7) {
        return queue(obtain(str, f4, f5, i4, f6, animationListener), f7);
    }

    public AnimationDesc queue(String str, int i4, float f4, AnimationListener animationListener, float f5) {
        return queue(str, 0.0f, -1.0f, i4, f4, animationListener, f5);
    }

    protected AnimationDesc setAnimation(Animation animation, float f4, float f5, int i4, float f6, AnimationListener animationListener) {
        return setAnimation(obtain(animation, f4, f5, i4, f6, animationListener));
    }

    protected AnimationDesc setAnimation(AnimationDesc animationDesc) {
        AnimationDesc animationDesc2 = this.current;
        if (animationDesc2 == null) {
            this.current = animationDesc;
        } else {
            if (this.allowSameAnimation || animationDesc == null || animationDesc2.animation != animationDesc.animation) {
                removeAnimation(animationDesc2.animation);
            } else {
                animationDesc.time = animationDesc2.time;
            }
            this.animationPool.free(this.current);
            this.current = animationDesc;
        }
        this.justChangedAnimation = true;
        return animationDesc;
    }

    public AnimationDesc setAnimation(String str) {
        return setAnimation(str, 1, 1.0f, null);
    }

    public AnimationDesc setAnimation(String str, float f4, float f5, int i4, float f6, AnimationListener animationListener) {
        return setAnimation(obtain(str, f4, f5, i4, f6, animationListener));
    }

    public AnimationDesc setAnimation(String str, int i4) {
        return setAnimation(str, i4, 1.0f, null);
    }

    public AnimationDesc setAnimation(String str, int i4, float f4, AnimationListener animationListener) {
        return setAnimation(str, 0.0f, -1.0f, i4, f4, animationListener);
    }

    public AnimationDesc setAnimation(String str, int i4, AnimationListener animationListener) {
        return setAnimation(str, i4, 1.0f, animationListener);
    }

    public AnimationDesc setAnimation(String str, AnimationListener animationListener) {
        return setAnimation(str, 1, 1.0f, animationListener);
    }

    public void update(float f4) {
        AnimationDesc animationDesc;
        if (this.paused) {
            return;
        }
        AnimationDesc animationDesc2 = this.previous;
        if (animationDesc2 != null) {
            float f5 = this.transitionCurrentTime + f4;
            this.transitionCurrentTime = f5;
            if (f5 >= this.transitionTargetTime) {
                removeAnimation(animationDesc2.animation);
                this.justChangedAnimation = true;
                this.animationPool.free(this.previous);
                this.previous = null;
            }
        }
        if (this.justChangedAnimation) {
            this.target.calculateTransforms();
            this.justChangedAnimation = false;
        }
        AnimationDesc animationDesc3 = this.current;
        if (animationDesc3 == null || animationDesc3.loopCount == 0 || animationDesc3.animation == null) {
            return;
        }
        float update = animationDesc3.update(f4);
        if (update >= 0.0f && (animationDesc = this.queued) != null) {
            this.inAction = false;
            animate(animationDesc, this.queuedTransitionTime);
            this.queued = null;
            if (update > 0.0f) {
                update(update);
                return;
            }
            return;
        }
        AnimationDesc animationDesc4 = this.previous;
        if (animationDesc4 == null) {
            AnimationDesc animationDesc5 = this.current;
            applyAnimation(animationDesc5.animation, animationDesc5.offset + animationDesc5.time);
        } else {
            Animation animation = animationDesc4.animation;
            float f6 = animationDesc4.offset + animationDesc4.time;
            AnimationDesc animationDesc6 = this.current;
            applyAnimations(animation, f6, animationDesc6.animation, animationDesc6.offset + animationDesc6.time, this.transitionCurrentTime / this.transitionTargetTime);
        }
    }
}
