package com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire.LifeInsuranceQuestionnaireFormFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: LifeInsuranceQuestionnaireFormFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$LifeInsuranceQuestionnaireFormFragmentKt {
    public static final ComposableSingletons$LifeInsuranceQuestionnaireFormFragmentKt INSTANCE = new ComposableSingletons$LifeInsuranceQuestionnaireFormFragmentKt();
    private static Function2<Composer, Integer, Unit> lambda$1615149719 = ComposableLambdaKt.composableLambdaInstance(1615149719, false, new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire.ComposableSingletons$LifeInsuranceQuestionnaireFormFragmentKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1615149719$lambda$4;
            lambda_1615149719$lambda$4 = ComposableSingletons$LifeInsuranceQuestionnaireFormFragmentKt.lambda_1615149719$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1615149719$lambda$4;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1877775735 = ComposableLambdaKt.composableLambdaInstance(1877775735, false, new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire.ComposableSingletons$LifeInsuranceQuestionnaireFormFragmentKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1877775735$lambda$5;
            lambda_1877775735$lambda$5 = ComposableSingletons$LifeInsuranceQuestionnaireFormFragmentKt.lambda_1877775735$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1877775735$lambda$5;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1615149719$app_playStoreRelease() {
        return lambda$1615149719;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1877775735$app_playStoreRelease() {
        return lambda$1877775735;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1877775735$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C146@6518L85:LifeInsuranceQuestionnaireFormFragment.kt#g5a1oo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1877775735, i, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire.ComposableSingletons$LifeInsuranceQuestionnaireFormFragmentKt.lambda$1877775735.<anonymous> (LifeInsuranceQuestionnaireFormFragment.kt:146)");
            }
            SmithersContextKt.SmithersContext(null, lambda$1615149719, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1615149719$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C147@6570L2,147@6594L2,147@6544L53:LifeInsuranceQuestionnaireFormFragment.kt#g5a1oo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1615149719, i, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire.ComposableSingletons$LifeInsuranceQuestionnaireFormFragmentKt.lambda$1615149719.<anonymous> (LifeInsuranceQuestionnaireFormFragment.kt:147)");
            }
            LifeInsuranceQuestionnaireFormFragment.Companion companion = LifeInsuranceQuestionnaireFormFragment.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1675687257, "CC(remember):LifeInsuranceQuestionnaireFormFragment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire.ComposableSingletons$LifeInsuranceQuestionnaireFormFragmentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0<Unit> function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1675688025, "CC(remember):LifeInsuranceQuestionnaireFormFragment.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire.ComposableSingletons$LifeInsuranceQuestionnaireFormFragmentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            companion.PageContent(function0, (Function0) rememberedValue2, composer, 438);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
