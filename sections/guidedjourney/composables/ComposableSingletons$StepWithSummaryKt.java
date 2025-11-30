package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepWithSummary.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepWithSummaryKt {
    public static final ComposableSingletons$StepWithSummaryKt INSTANCE = new ComposableSingletons$StepWithSummaryKt();

    /* renamed from: lambda$-288845523, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f567lambda$288845523 = ComposableLambdaKt.composableLambdaInstance(-288845523, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepWithSummaryKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__288845523$lambda$0;
            lambda__288845523$lambda$0 = ComposableSingletons$StepWithSummaryKt.lambda__288845523$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__288845523$lambda$0;
        }
    });

    /* renamed from: lambda$-572034225, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f568lambda$572034225 = ComposableLambdaKt.composableLambdaInstance(-572034225, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepWithSummaryKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__572034225$lambda$1;
            lambda__572034225$lambda$1 = ComposableSingletons$StepWithSummaryKt.lambda__572034225$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__572034225$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1434370367 = ComposableLambdaKt.composableLambdaInstance(1434370367, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepWithSummaryKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1434370367$lambda$2;
            lambda_1434370367$lambda$2 = ComposableSingletons$StepWithSummaryKt.lambda_1434370367$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1434370367$lambda$2;
        }
    });

    /* renamed from: getLambda$-288845523$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18842getLambda$288845523$app_playStoreRelease() {
        return f567lambda$288845523;
    }

    /* renamed from: getLambda$-572034225$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18843getLambda$572034225$app_playStoreRelease() {
        return f568lambda$572034225;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1434370367$app_playStoreRelease() {
        return lambda$1434370367;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__288845523$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C233@7514L20:StepWithSummary.kt#6rgw39");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-288845523, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepWithSummaryKt.lambda$-288845523.<anonymous> (StepWithSummary.kt:233)");
            }
            StepWithSummaryKt.StepSummaryContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__572034225$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C266@8453L32:StepWithSummary.kt#6rgw39");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-572034225, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepWithSummaryKt.lambda$-572034225.<anonymous> (StepWithSummary.kt:266)");
            }
            StepWithSummaryKt.StepSummaryWithSubtitleContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1434370367$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C299@9401L31:StepWithSummary.kt#6rgw39");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1434370367, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepWithSummaryKt.lambda$1434370367.<anonymous> (StepWithSummary.kt:299)");
            }
            StepWithSummaryKt.StepSummaryWithCaptionContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
