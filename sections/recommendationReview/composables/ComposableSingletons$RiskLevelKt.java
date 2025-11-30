package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RiskLevel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$RiskLevelKt {
    public static final ComposableSingletons$RiskLevelKt INSTANCE = new ComposableSingletons$RiskLevelKt();
    private static Function2<Composer, Integer, Unit> lambda$567183093 = ComposableLambdaKt.composableLambdaInstance(567183093, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$RiskLevelKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_567183093$lambda$4;
            lambda_567183093$lambda$4 = ComposableSingletons$RiskLevelKt.lambda_567183093$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda_567183093$lambda$4;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1243425224 = ComposableLambdaKt.composableLambdaInstance(1243425224, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$RiskLevelKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1243425224$lambda$9;
            lambda_1243425224$lambda$9 = ComposableSingletons$RiskLevelKt.lambda_1243425224$lambda$9((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1243425224$lambda$9;
        }
    });

    /* renamed from: lambda$-1639987820, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f782lambda$1639987820 = ComposableLambdaKt.composableLambdaInstance(-1639987820, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$RiskLevelKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1639987820$lambda$14;
            lambda__1639987820$lambda$14 = ComposableSingletons$RiskLevelKt.lambda__1639987820$lambda$14((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1639987820$lambda$14;
        }
    });

    /* renamed from: getLambda$-1639987820$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20690getLambda$1639987820$app_playStoreRelease() {
        return f782lambda$1639987820;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1243425224$app_playStoreRelease() {
        return lambda$1243425224;
    }

    public final Function2<Composer, Integer, Unit> getLambda$567183093$app_playStoreRelease() {
        return lambda$567183093;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_567183093$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C420@14107L11,421@14151L2,417@13985L178:RiskLevel.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(567183093, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$RiskLevelKt.lambda$567183093.<anonymous> (RiskLevel.kt:417)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            RecommendationReviewUiState.RiskLevel defaultContent = RiskLevelKt.defaultContent();
            ComposerKt.sourceInformationMarkerStart(composer, -397889984, "CC(remember):RiskLevel.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$RiskLevelKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit lambda_567183093$lambda$4$lambda$1$lambda$0;
                        lambda_567183093$lambda$4$lambda$1$lambda$0 = ComposableSingletons$RiskLevelKt.lambda_567183093$lambda$4$lambda$1$lambda$0((String) obj, (String) obj2);
                        return lambda_567183093$lambda$4$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function2 function2 = (Function2) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -397888585, "CC(remember):RiskLevel.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$RiskLevelKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_567183093$lambda$4$lambda$3$lambda$2;
                        lambda_567183093$lambda$4$lambda$3$lambda$2 = ComposableSingletons$RiskLevelKt.lambda_567183093$lambda$4$lambda$3$lambda$2(((Integer) obj).intValue());
                        return lambda_567183093$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RiskLevelKt.RiskLevel(fillMaxWidth$default, defaultContent, function2, (Function1) rememberedValue2, composer, 3462, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_567183093$lambda$4$lambda$1$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_567183093$lambda$4$lambda$3$lambda$2(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1243425224$lambda$9(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C477@16235L11,478@16279L2,474@16113L178:RiskLevel.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1243425224, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$RiskLevelKt.lambda$1243425224.<anonymous> (RiskLevel.kt:474)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            RecommendationReviewUiState.RiskLevel pensionContent = RiskLevelKt.pensionContent();
            ComposerKt.sourceInformationMarkerStart(composer, 930736211, "CC(remember):RiskLevel.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$RiskLevelKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit lambda_1243425224$lambda$9$lambda$6$lambda$5;
                        lambda_1243425224$lambda$9$lambda$6$lambda$5 = ComposableSingletons$RiskLevelKt.lambda_1243425224$lambda$9$lambda$6$lambda$5((String) obj, (String) obj2);
                        return lambda_1243425224$lambda$9$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function2 function2 = (Function2) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 930737610, "CC(remember):RiskLevel.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$RiskLevelKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1243425224$lambda$9$lambda$8$lambda$7;
                        lambda_1243425224$lambda$9$lambda$8$lambda$7 = ComposableSingletons$RiskLevelKt.lambda_1243425224$lambda$9$lambda$8$lambda$7(((Integer) obj).intValue());
                        return lambda_1243425224$lambda$9$lambda$8$lambda$7;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RiskLevelKt.RiskLevel(fillMaxWidth$default, pensionContent, function2, (Function1) rememberedValue2, composer, 3462, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1243425224$lambda$9$lambda$6$lambda$5(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1243425224$lambda$9$lambda$8$lambda$7(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1639987820$lambda$14(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C522@17757L11,523@17801L2,519@17640L173:RiskLevel.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1639987820, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$RiskLevelKt.lambda$-1639987820.<anonymous> (RiskLevel.kt:519)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            RecommendationReviewUiState.RiskLevel p0Content = RiskLevelKt.p0Content();
            ComposerKt.sourceInformationMarkerStart(composer, 224706687, "CC(remember):RiskLevel.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$RiskLevelKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit lambda__1639987820$lambda$14$lambda$11$lambda$10;
                        lambda__1639987820$lambda$14$lambda$11$lambda$10 = ComposableSingletons$RiskLevelKt.lambda__1639987820$lambda$14$lambda$11$lambda$10((String) obj, (String) obj2);
                        return lambda__1639987820$lambda$14$lambda$11$lambda$10;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function2 function2 = (Function2) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 224708086, "CC(remember):RiskLevel.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$RiskLevelKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1639987820$lambda$14$lambda$13$lambda$12;
                        lambda__1639987820$lambda$14$lambda$13$lambda$12 = ComposableSingletons$RiskLevelKt.lambda__1639987820$lambda$14$lambda$13$lambda$12(((Integer) obj).intValue());
                        return lambda__1639987820$lambda$14$lambda$13$lambda$12;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RiskLevelKt.RiskLevel(fillMaxWidth$default, p0Content, function2, (Function1) rememberedValue2, composer, 3462, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1639987820$lambda$14$lambda$11$lambda$10(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1639987820$lambda$14$lambda$13$lambda$12(int i) {
        return Unit.INSTANCE;
    }
}
