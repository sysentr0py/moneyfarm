package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CallToAction.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CallToActionKt {
    public static final ComposableSingletons$CallToActionKt INSTANCE = new ComposableSingletons$CallToActionKt();
    private static Function2<Composer, Integer, Unit> lambda$851043718 = ComposableLambdaKt.composableLambdaInstance(851043718, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CallToActionKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_851043718$lambda$0;
            lambda_851043718$lambda$0 = ComposableSingletons$CallToActionKt.lambda_851043718$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_851043718$lambda$0;
        }
    });

    /* renamed from: lambda$-1785694399, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f763lambda$1785694399 = ComposableLambdaKt.composableLambdaInstance(-1785694399, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CallToActionKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1785694399$lambda$1;
            lambda__1785694399$lambda$1 = ComposableSingletons$CallToActionKt.lambda__1785694399$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1785694399$lambda$1;
        }
    });

    /* renamed from: getLambda$-1785694399$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20659getLambda$1785694399$app_playStoreRelease() {
        return f763lambda$1785694399;
    }

    public final Function2<Composer, Integer, Unit> getLambda$851043718$app_playStoreRelease() {
        return lambda$851043718;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_851043718$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C60@1866L28:CallToAction.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(851043718, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CallToActionKt.lambda$851043718.<anonymous> (CallToAction.kt:60)");
            }
            CallToActionKt.CallToActionEnabledContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1785694399$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C78@2258L29:CallToAction.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1785694399, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CallToActionKt.lambda$-1785694399.<anonymous> (CallToAction.kt:78)");
            }
            CallToActionKt.CallToActionDisabledContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
