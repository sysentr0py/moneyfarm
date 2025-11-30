package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InvestmentAllocation.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InvestmentAllocationKt {
    public static final ComposableSingletons$InvestmentAllocationKt INSTANCE = new ComposableSingletons$InvestmentAllocationKt();
    private static Function2<Composer, Integer, Unit> lambda$243417700 = ComposableLambdaKt.composableLambdaInstance(243417700, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentAllocationKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_243417700$lambda$0;
            lambda_243417700$lambda$0 = ComposableSingletons$InvestmentAllocationKt.lambda_243417700$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_243417700$lambda$0;
        }
    });

    /* renamed from: lambda$-1978128021, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f773lambda$1978128021 = ComposableLambdaKt.composableLambdaInstance(-1978128021, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentAllocationKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1978128021$lambda$1;
            lambda__1978128021$lambda$1 = ComposableSingletons$InvestmentAllocationKt.lambda__1978128021$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1978128021$lambda$1;
        }
    });

    /* renamed from: getLambda$-1978128021$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20675getLambda$1978128021$app_playStoreRelease() {
        return f773lambda$1978128021;
    }

    public final Function2<Composer, Integer, Unit> getLambda$243417700$app_playStoreRelease() {
        return lambda$243417700;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_243417700$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C122@4620L36:InvestmentAllocation.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(243417700, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentAllocationKt.lambda$243417700.<anonymous> (InvestmentAllocation.kt:122)");
            }
            InvestmentAllocationKt.InvestmentAllocationCheckedContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1978128021$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C142@5102L38:InvestmentAllocation.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1978128021, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentAllocationKt.lambda$-1978128021.<anonymous> (InvestmentAllocation.kt:142)");
            }
            InvestmentAllocationKt.InvestmentAllocationUncheckedContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
