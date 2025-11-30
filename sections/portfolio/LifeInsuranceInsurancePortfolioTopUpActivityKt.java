package com.moneyfarm.sections.portfolio;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: LifeInsuranceInsurancePortfolioTopUpActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"PageContentPreview", "", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceInsurancePortfolioTopUpActivityKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageContentPreview$lambda$4(int i, Composer composer, int i2) {
        PageContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PageContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1653238486);
        ComposerKt.sourceInformation(startRestartGroup, "C(PageContentPreview)156@6637L2,156@6655L2,156@6616L42:LifeInsuranceInsurancePortfolioTopUpActivity.kt#6p8zil");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1653238486, i, -1, "com.moneyfarm.sections.portfolio.PageContentPreview (LifeInsuranceInsurancePortfolioTopUpActivity.kt:156)");
            }
            LifeInsuranceInsurancePortfolioTopUpActivity.Companion companion = LifeInsuranceInsurancePortfolioTopUpActivity.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -375710568, "CC(remember):LifeInsuranceInsurancePortfolioTopUpActivity.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivityKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function0<Unit> function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -375709992, "CC(remember):LifeInsuranceInsurancePortfolioTopUpActivity.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivityKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            companion.PageContent(function0, (Function0) rememberedValue2, startRestartGroup, 438);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivityKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PageContentPreview$lambda$4;
                    PageContentPreview$lambda$4 = LifeInsuranceInsurancePortfolioTopUpActivityKt.PageContentPreview$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PageContentPreview$lambda$4;
                }
            });
        }
    }
}
