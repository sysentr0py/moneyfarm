package com.moneyfarm.ds.accompanist.placeholder;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.RepeatMode;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: Placeholder.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/ds/accompanist/placeholder/PlaceholderDefaults;", "", "<init>", "()V", "fadeAnimationSpec", "Landroidx/compose/animation/core/InfiniteRepeatableSpec;", "", "getFadeAnimationSpec", "()Landroidx/compose/animation/core/InfiniteRepeatableSpec;", "fadeAnimationSpec$delegate", "Lkotlin/Lazy;", "shimmerAnimationSpec", "getShimmerAnimationSpec", "shimmerAnimationSpec$delegate", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PlaceholderDefaults {
    public static final PlaceholderDefaults INSTANCE = new PlaceholderDefaults();

    /* renamed from: fadeAnimationSpec$delegate, reason: from kotlin metadata */
    private static final Lazy fadeAnimationSpec = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.ds.accompanist.placeholder.PlaceholderDefaults$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            InfiniteRepeatableSpec fadeAnimationSpec_delegate$lambda$0;
            fadeAnimationSpec_delegate$lambda$0 = PlaceholderDefaults.fadeAnimationSpec_delegate$lambda$0();
            return fadeAnimationSpec_delegate$lambda$0;
        }
    });

    /* renamed from: shimmerAnimationSpec$delegate, reason: from kotlin metadata */
    private static final Lazy shimmerAnimationSpec = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.ds.accompanist.placeholder.PlaceholderDefaults$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            InfiniteRepeatableSpec shimmerAnimationSpec_delegate$lambda$1;
            shimmerAnimationSpec_delegate$lambda$1 = PlaceholderDefaults.shimmerAnimationSpec_delegate$lambda$1();
            return shimmerAnimationSpec_delegate$lambda$1;
        }
    });
    public static final int $stable = 8;

    private PlaceholderDefaults() {
    }

    public final InfiniteRepeatableSpec<Float> getFadeAnimationSpec() {
        return (InfiniteRepeatableSpec) fadeAnimationSpec.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InfiniteRepeatableSpec fadeAnimationSpec_delegate$lambda$0() {
        return AnimationSpecKt.m536infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(600, 200, null, 4, null), RepeatMode.Reverse, 0L, 4, null);
    }

    public final InfiniteRepeatableSpec<Float> getShimmerAnimationSpec() {
        return (InfiniteRepeatableSpec) shimmerAnimationSpec.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InfiniteRepeatableSpec shimmerAnimationSpec_delegate$lambda$1() {
        return AnimationSpecKt.m536infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(1700, 200, null, 4, null), RepeatMode.Restart, 0L, 4, null);
    }
}
