package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.recommendations.TimeHorizonEntity;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimeHorizon.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TimeHorizonKt {
    public static final ComposableSingletons$TimeHorizonKt INSTANCE = new ComposableSingletons$TimeHorizonKt();

    /* renamed from: lambda$-1930345816, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f786lambda$1930345816 = ComposableLambdaKt.composableLambdaInstance(-1930345816, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1930345816$lambda$2;
            lambda__1930345816$lambda$2 = ComposableSingletons$TimeHorizonKt.lambda__1930345816$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1930345816$lambda$2;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1314732239 = ComposableLambdaKt.composableLambdaInstance(1314732239, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1314732239$lambda$5;
            lambda_1314732239$lambda$5 = ComposableSingletons$TimeHorizonKt.lambda_1314732239$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1314732239$lambda$5;
        }
    });

    /* renamed from: lambda$-946053925, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f788lambda$946053925 = ComposableLambdaKt.composableLambdaInstance(-946053925, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__946053925$lambda$8;
            lambda__946053925$lambda$8 = ComposableSingletons$TimeHorizonKt.lambda__946053925$lambda$8((Composer) obj, ((Integer) obj2).intValue());
            return lambda__946053925$lambda$8;
        }
    });

    /* renamed from: lambda$-462912419, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f787lambda$462912419 = ComposableLambdaKt.composableLambdaInstance(-462912419, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__462912419$lambda$11;
            lambda__462912419$lambda$11 = ComposableSingletons$TimeHorizonKt.lambda__462912419$lambda$11((Composer) obj, ((Integer) obj2).intValue());
            return lambda__462912419$lambda$11;
        }
    });

    /* renamed from: getLambda$-1930345816$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20701getLambda$1930345816$app_playStoreRelease() {
        return f786lambda$1930345816;
    }

    /* renamed from: getLambda$-462912419$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20702getLambda$462912419$app_playStoreRelease() {
        return f787lambda$462912419;
    }

    /* renamed from: getLambda$-946053925$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20703getLambda$946053925$app_playStoreRelease() {
        return f788lambda$946053925;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1314732239$app_playStoreRelease() {
        return lambda$1314732239;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1930345816$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C142@6059L2,139@5941L120:TimeHorizon.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1930345816, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonKt.lambda$-1930345816.<anonymous> (TimeHorizon.kt:139)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            RecommendationReviewUiState.TimeHorizon timeHorizonDefaultContent = TimeHorizonKt.timeHorizonDefaultContent();
            ComposerKt.sourceInformationMarkerStart(composer, 363546794, "CC(remember):TimeHorizon.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1930345816$lambda$2$lambda$1$lambda$0;
                        lambda__1930345816$lambda$2$lambda$1$lambda$0 = ComposableSingletons$TimeHorizonKt.lambda__1930345816$lambda$2$lambda$1$lambda$0((TimeHorizonEntity) obj);
                        return lambda__1930345816$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TimeHorizonKt.TimeHorizon(fillMaxWidth$default, timeHorizonDefaultContent, (Function1) rememberedValue, composer, 390, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1930345816$lambda$2$lambda$1$lambda$0(TimeHorizonEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1314732239$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C161@6748L2,158@6622L128:TimeHorizon.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1314732239, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonKt.lambda$1314732239.<anonymous> (TimeHorizon.kt:158)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            RecommendationReviewUiState.TimeHorizon timeHorizonWithoutVeryLongContent = TimeHorizonKt.timeHorizonWithoutVeryLongContent();
            ComposerKt.sourceInformationMarkerStart(composer, 737301009, "CC(remember):TimeHorizon.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1314732239$lambda$5$lambda$4$lambda$3;
                        lambda_1314732239$lambda$5$lambda$4$lambda$3 = ComposableSingletons$TimeHorizonKt.lambda_1314732239$lambda$5$lambda$4$lambda$3((TimeHorizonEntity) obj);
                        return lambda_1314732239$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TimeHorizonKt.TimeHorizon(fillMaxWidth$default, timeHorizonWithoutVeryLongContent, (Function1) rememberedValue, composer, 390, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1314732239$lambda$5$lambda$4$lambda$3(TimeHorizonEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__946053925$lambda$8(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C180@7452L2,177@7321L133:TimeHorizon.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-946053925, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonKt.lambda$-946053925.<anonymous> (TimeHorizon.kt:177)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            RecommendationReviewUiState.TimeHorizon timeHorizonWithVeryLongDisabledContent = TimeHorizonKt.timeHorizonWithVeryLongDisabledContent();
            ComposerKt.sourceInformationMarkerStart(composer, 1375249341, "CC(remember):TimeHorizon.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__946053925$lambda$8$lambda$7$lambda$6;
                        lambda__946053925$lambda$8$lambda$7$lambda$6 = ComposableSingletons$TimeHorizonKt.lambda__946053925$lambda$8$lambda$7$lambda$6((TimeHorizonEntity) obj);
                        return lambda__946053925$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TimeHorizonKt.TimeHorizon(fillMaxWidth$default, timeHorizonWithVeryLongDisabledContent, (Function1) rememberedValue, composer, 390, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__946053925$lambda$8$lambda$7$lambda$6(TimeHorizonEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__462912419$lambda$11(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C201@8388L2,198@8264L126:TimeHorizon.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-462912419, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonKt.lambda$-462912419.<anonymous> (TimeHorizon.kt:198)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            RecommendationReviewUiState.TimeHorizon timeHorizonLiquidityPlusContent = TimeHorizonKt.timeHorizonLiquidityPlusContent();
            ComposerKt.sourceInformationMarkerStart(composer, 1817768415, "CC(remember):TimeHorizon.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__462912419$lambda$11$lambda$10$lambda$9;
                        lambda__462912419$lambda$11$lambda$10$lambda$9 = ComposableSingletons$TimeHorizonKt.lambda__462912419$lambda$11$lambda$10$lambda$9((TimeHorizonEntity) obj);
                        return lambda__462912419$lambda$11$lambda$10$lambda$9;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TimeHorizonKt.TimeHorizon(fillMaxWidth$default, timeHorizonLiquidityPlusContent, (Function1) rememberedValue, composer, 390, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__462912419$lambda$11$lambda$10$lambda$9(TimeHorizonEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
