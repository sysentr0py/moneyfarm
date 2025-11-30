package com.moneyfarm.sections.instrument.trading.common;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.TradingBreakdownSliceKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingPageCommonUI.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TradingPageCommonUIKt {
    public static final ComposableSingletons$TradingPageCommonUIKt INSTANCE = new ComposableSingletons$TradingPageCommonUIKt();

    /* renamed from: lambda$-2055228995, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f650lambda$2055228995 = ComposableLambdaKt.composableLambdaInstance(-2055228995, false, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.common.ComposableSingletons$TradingPageCommonUIKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__2055228995$lambda$0;
            lambda__2055228995$lambda$0 = ComposableSingletons$TradingPageCommonUIKt.lambda__2055228995$lambda$0((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__2055228995$lambda$0;
        }
    });

    /* renamed from: getLambda$-2055228995$app_playStoreRelease, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m19515getLambda$2055228995$app_playStoreRelease() {
        return f650lambda$2055228995;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2055228995$lambda$0(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C68@2839L30:TradingPageCommonUI.kt#8diipo");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2055228995, i, -1, "com.moneyfarm.sections.instrument.trading.common.ComposableSingletons$TradingPageCommonUIKt.lambda$-2055228995.<anonymous> (TradingPageCommonUI.kt:68)");
            }
            TradingBreakdownSliceKt.TradingBreakdownSliceDivider(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
