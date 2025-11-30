package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvestmentStyle.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InvestmentStyleKt {
    public static final ComposableSingletons$InvestmentStyleKt INSTANCE = new ComposableSingletons$InvestmentStyleKt();

    /* renamed from: lambda$-1880362584, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f776lambda$1880362584 = ComposableLambdaKt.composableLambdaInstance(-1880362584, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1880362584$lambda$2;
            lambda__1880362584$lambda$2 = ComposableSingletons$InvestmentStyleKt.lambda__1880362584$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1880362584$lambda$2;
        }
    });

    /* renamed from: lambda$-1831797894, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f775lambda$1831797894 = ComposableLambdaKt.composableLambdaInstance(-1831797894, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1831797894$lambda$5;
            lambda__1831797894$lambda$5 = ComposableSingletons$InvestmentStyleKt.lambda__1831797894$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1831797894$lambda$5;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1678536846 = ComposableLambdaKt.composableLambdaInstance(1678536846, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1678536846$lambda$8;
            lambda_1678536846$lambda$8 = ComposableSingletons$InvestmentStyleKt.lambda_1678536846$lambda$8((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1678536846$lambda$8;
        }
    });

    /* renamed from: getLambda$-1831797894$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20678getLambda$1831797894$app_playStoreRelease() {
        return f775lambda$1831797894;
    }

    /* renamed from: getLambda$-1880362584$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20679getLambda$1880362584$app_playStoreRelease() {
        return f776lambda$1880362584;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1678536846$app_playStoreRelease() {
        return lambda$1678536846;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1880362584$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C142@5690L2,139@5564L128:InvestmentStyle.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1880362584, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleKt.lambda$-1880362584.<anonymous> (InvestmentStyle.kt:139)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            RecommendationReviewUiState.InvestmentStyle investmentStyleDefaultContent = InvestmentStyleKt.investmentStyleDefaultContent();
            ComposerKt.sourceInformationMarkerStart(composer, 1152792746, "CC(remember):InvestmentStyle.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1880362584$lambda$2$lambda$1$lambda$0;
                        lambda__1880362584$lambda$2$lambda$1$lambda$0 = ComposableSingletons$InvestmentStyleKt.lambda__1880362584$lambda$2$lambda$1$lambda$0((InvestmentStyleEntity) obj);
                        return lambda__1880362584$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InvestmentStyleKt.InvestmentStyle(fillMaxWidth$default, investmentStyleDefaultContent, (Function1) rememberedValue, composer, 390, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1880362584$lambda$2$lambda$1$lambda$0(InvestmentStyleEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1831797894$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C161@6411L2,158@6276L137:InvestmentStyle.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1831797894, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleKt.lambda$-1831797894.<anonymous> (InvestmentStyle.kt:158)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            RecommendationReviewUiState.InvestmentStyle investmentStyleWithCashDisabledContent = InvestmentStyleKt.investmentStyleWithCashDisabledContent();
            ComposerKt.sourceInformationMarkerStart(composer, 578819868, "CC(remember):InvestmentStyle.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1831797894$lambda$5$lambda$4$lambda$3;
                        lambda__1831797894$lambda$5$lambda$4$lambda$3 = ComposableSingletons$InvestmentStyleKt.lambda__1831797894$lambda$5$lambda$4$lambda$3((InvestmentStyleEntity) obj);
                        return lambda__1831797894$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InvestmentStyleKt.InvestmentStyle(fillMaxWidth$default, investmentStyleWithCashDisabledContent, (Function1) rememberedValue, composer, 390, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1831797894$lambda$5$lambda$4$lambda$3(InvestmentStyleEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1678536846$lambda$8(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C180@7089L2,177@6959L132:InvestmentStyle.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1678536846, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleKt.lambda$1678536846.<anonymous> (InvestmentStyle.kt:177)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            RecommendationReviewUiState.InvestmentStyle investmentStyleWithoutCashContent = InvestmentStyleKt.investmentStyleWithoutCashContent();
            ComposerKt.sourceInformationMarkerStart(composer, -1833789808, "CC(remember):InvestmentStyle.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1678536846$lambda$8$lambda$7$lambda$6;
                        lambda_1678536846$lambda$8$lambda$7$lambda$6 = ComposableSingletons$InvestmentStyleKt.lambda_1678536846$lambda$8$lambda$7$lambda$6((InvestmentStyleEntity) obj);
                        return lambda_1678536846$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InvestmentStyleKt.InvestmentStyle(fillMaxWidth$default, investmentStyleWithoutCashContent, (Function1) rememberedValue, composer, 390, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1678536846$lambda$8$lambda$7$lambda$6(InvestmentStyleEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
