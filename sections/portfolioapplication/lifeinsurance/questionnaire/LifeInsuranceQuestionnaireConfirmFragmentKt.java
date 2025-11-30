package com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: LifeInsuranceQuestionnaireConfirmFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"PageContentPreview", "", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceQuestionnaireConfirmFragmentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageContentPreview$lambda$0(int i, Composer composer, int i2) {
        PageContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PageContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1965648681);
        ComposerKt.sourceInformation(startRestartGroup, "C(PageContentPreview)123@5755L251:LifeInsuranceQuestionnaireConfirmFragment.kt#g5a1oo");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1965648681, i, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire.PageContentPreview (LifeInsuranceQuestionnaireConfirmFragment.kt:123)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$LifeInsuranceQuestionnaireConfirmFragmentKt.INSTANCE.getLambda$144887635$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire.LifeInsuranceQuestionnaireConfirmFragmentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PageContentPreview$lambda$0;
                    PageContentPreview$lambda$0 = LifeInsuranceQuestionnaireConfirmFragmentKt.PageContentPreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PageContentPreview$lambda$0;
                }
            });
        }
    }
}
