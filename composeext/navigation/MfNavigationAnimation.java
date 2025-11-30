package com.moneyfarm.composeext.navigation;

import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.PathEasing;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.unit.IntOffset;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavBackStackEntry;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: MfNavigationAnimation.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000eR(\u0010\u0014\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0004\u0012\u00020\u00180\u0015¢\u0006\u0002\b\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR(\u0010\u001c\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0004\u0012\u00020\u001d0\u0015¢\u0006\u0002\b\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR(\u0010\u001f\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0004\u0012\u00020\u00180\u0015¢\u0006\u0002\b\u0019¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR(\u0010!\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0004\u0012\u00020\u001d0\u0015¢\u0006\u0002\b\u0019¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001b¨\u0006#"}, d2 = {"Lcom/moneyfarm/composeext/navigation/MfNavigationAnimation;", "", "<init>", "()V", "SLIDE_ANIMATION_DURATION", "", "easingEmphasizedInterpolator", "Landroidx/compose/animation/core/PathEasing;", "getEasingEmphasizedInterpolator", "()Landroidx/compose/animation/core/PathEasing;", "slideAnimationSpec", "Landroidx/compose/animation/core/TweenSpec;", "Landroidx/compose/ui/unit/IntOffset;", "getSlideAnimationSpec", "()Landroidx/compose/animation/core/TweenSpec;", "fadeTopLayerAnimationSpec", "", "getFadeTopLayerAnimationSpec", "fadeBottomLayerAnimationSpec", "getFadeBottomLayerAnimationSpec", "enterTransition", "Lkotlin/Function1;", "Landroidx/compose/animation/AnimatedContentTransitionScope;", "Landroidx/navigation/NavBackStackEntry;", "Landroidx/compose/animation/EnterTransition;", "Lkotlin/ExtensionFunctionType;", "getEnterTransition", "()Lkotlin/jvm/functions/Function1;", "exitTransition", "Landroidx/compose/animation/ExitTransition;", "getExitTransition", "popEnterTransition", "getPopEnterTransition", "popExitTransition", "getPopExitTransition", "compose-ext_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes8.dex */
public final class MfNavigationAnimation {
    public static final int $stable = 0;
    private static final int SLIDE_ANIMATION_DURATION = 450;
    public static final MfNavigationAnimation INSTANCE = new MfNavigationAnimation();
    private static final Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition> enterTransition = new Function1() { // from class: com.moneyfarm.composeext.navigation.MfNavigationAnimation$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            EnterTransition enterTransition$lambda$2;
            enterTransition$lambda$2 = MfNavigationAnimation.enterTransition$lambda$2((AnimatedContentTransitionScope) obj);
            return enterTransition$lambda$2;
        }
    };
    private static final Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition> exitTransition = new Function1() { // from class: com.moneyfarm.composeext.navigation.MfNavigationAnimation$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ExitTransition exitTransition$lambda$4;
            exitTransition$lambda$4 = MfNavigationAnimation.exitTransition$lambda$4((AnimatedContentTransitionScope) obj);
            return exitTransition$lambda$4;
        }
    };
    private static final Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition> popEnterTransition = new Function1() { // from class: com.moneyfarm.composeext.navigation.MfNavigationAnimation$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            EnterTransition popEnterTransition$lambda$6;
            popEnterTransition$lambda$6 = MfNavigationAnimation.popEnterTransition$lambda$6((AnimatedContentTransitionScope) obj);
            return popEnterTransition$lambda$6;
        }
    };
    private static final Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition> popExitTransition = new Function1() { // from class: com.moneyfarm.composeext.navigation.MfNavigationAnimation$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ExitTransition popExitTransition$lambda$8;
            popExitTransition$lambda$8 = MfNavigationAnimation.popExitTransition$lambda$8((AnimatedContentTransitionScope) obj);
            return popExitTransition$lambda$8;
        }
    };

    private MfNavigationAnimation() {
    }

    private final PathEasing getEasingEmphasizedInterpolator() {
        Path Path = AndroidPath_androidKt.Path();
        Path.moveTo(0.0f, 0.0f);
        Path.cubicTo(0.05f, 0.0f, 0.133333f, 0.06f, 0.166666f, 0.4f);
        Path.cubicTo(0.208333f, 0.82f, 0.25f, 1.0f, 1.0f, 1.0f);
        return new PathEasing(Path);
    }

    private final TweenSpec<IntOffset> getSlideAnimationSpec() {
        return AnimationSpecKt.tween$default(SLIDE_ANIMATION_DURATION, 0, getEasingEmphasizedInterpolator(), 2, null);
    }

    private final TweenSpec<Float> getFadeTopLayerAnimationSpec() {
        return AnimationSpecKt.tween(83, 50, EasingKt.getLinearEasing());
    }

    private final TweenSpec<Float> getFadeBottomLayerAnimationSpec() {
        return AnimationSpecKt.tween(83, 50, EasingKt.getLinearEasing());
    }

    public final Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition> getEnterTransition() {
        return enterTransition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnterTransition enterTransition$lambda$2(AnimatedContentTransitionScope animatedContentTransitionScope) {
        Intrinsics.checkNotNullParameter(animatedContentTransitionScope, "<this>");
        MfNavigationAnimation mfNavigationAnimation = INSTANCE;
        return EnterExitTransitionKt.slideInHorizontally(mfNavigationAnimation.getSlideAnimationSpec(), new Function1() { // from class: com.moneyfarm.composeext.navigation.MfNavigationAnimation$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int enterTransition$lambda$2$lambda$1;
                enterTransition$lambda$2$lambda$1 = MfNavigationAnimation.enterTransition$lambda$2$lambda$1(((Integer) obj).intValue());
                return Integer.valueOf(enterTransition$lambda$2$lambda$1);
            }
        }).plus(EnterExitTransitionKt.fadeIn$default(mfNavigationAnimation.getFadeTopLayerAnimationSpec(), 0.0f, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int enterTransition$lambda$2$lambda$1(int i) {
        return MathKt.roundToInt(i * 0.1f);
    }

    public final Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition> getExitTransition() {
        return exitTransition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExitTransition exitTransition$lambda$4(AnimatedContentTransitionScope animatedContentTransitionScope) {
        Intrinsics.checkNotNullParameter(animatedContentTransitionScope, "<this>");
        MfNavigationAnimation mfNavigationAnimation = INSTANCE;
        return EnterExitTransitionKt.slideOutHorizontally(mfNavigationAnimation.getSlideAnimationSpec(), new Function1() { // from class: com.moneyfarm.composeext.navigation.MfNavigationAnimation$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int exitTransition$lambda$4$lambda$3;
                exitTransition$lambda$4$lambda$3 = MfNavigationAnimation.exitTransition$lambda$4$lambda$3(((Integer) obj).intValue());
                return Integer.valueOf(exitTransition$lambda$4$lambda$3);
            }
        }).plus(EnterExitTransitionKt.fadeOut$default(mfNavigationAnimation.getFadeBottomLayerAnimationSpec(), 0.0f, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int exitTransition$lambda$4$lambda$3(int i) {
        return MathKt.roundToInt(i * (-0.1f));
    }

    public final Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition> getPopEnterTransition() {
        return popEnterTransition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnterTransition popEnterTransition$lambda$6(AnimatedContentTransitionScope animatedContentTransitionScope) {
        Intrinsics.checkNotNullParameter(animatedContentTransitionScope, "<this>");
        MfNavigationAnimation mfNavigationAnimation = INSTANCE;
        return EnterExitTransitionKt.slideInHorizontally(mfNavigationAnimation.getSlideAnimationSpec(), new Function1() { // from class: com.moneyfarm.composeext.navigation.MfNavigationAnimation$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int popEnterTransition$lambda$6$lambda$5;
                popEnterTransition$lambda$6$lambda$5 = MfNavigationAnimation.popEnterTransition$lambda$6$lambda$5(((Integer) obj).intValue());
                return Integer.valueOf(popEnterTransition$lambda$6$lambda$5);
            }
        }).plus(EnterExitTransitionKt.fadeIn$default(mfNavigationAnimation.getFadeBottomLayerAnimationSpec(), 0.0f, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int popEnterTransition$lambda$6$lambda$5(int i) {
        return MathKt.roundToInt(i * (-0.1f));
    }

    public final Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition> getPopExitTransition() {
        return popExitTransition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExitTransition popExitTransition$lambda$8(AnimatedContentTransitionScope animatedContentTransitionScope) {
        Intrinsics.checkNotNullParameter(animatedContentTransitionScope, "<this>");
        MfNavigationAnimation mfNavigationAnimation = INSTANCE;
        return EnterExitTransitionKt.slideOutHorizontally(mfNavigationAnimation.getSlideAnimationSpec(), new Function1() { // from class: com.moneyfarm.composeext.navigation.MfNavigationAnimation$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int popExitTransition$lambda$8$lambda$7;
                popExitTransition$lambda$8$lambda$7 = MfNavigationAnimation.popExitTransition$lambda$8$lambda$7(((Integer) obj).intValue());
                return Integer.valueOf(popExitTransition$lambda$8$lambda$7);
            }
        }).plus(EnterExitTransitionKt.fadeOut$default(mfNavigationAnimation.getFadeTopLayerAnimationSpec(), 0.0f, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int popExitTransition$lambda$8$lambda$7(int i) {
        return MathKt.roundToInt(i * 0.1f);
    }
}
