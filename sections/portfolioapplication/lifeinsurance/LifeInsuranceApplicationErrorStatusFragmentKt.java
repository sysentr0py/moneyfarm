package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragment;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceApplicationErrorStatusFragment.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"PageContentPreview", "", "reason", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$ErrorStatus$Reason;", "(Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$ErrorStatus$Reason;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceApplicationErrorStatusFragmentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageContentPreview$lambda$4(LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason reason, int i, Composer composer, int i2) {
        PageContentPreview(reason, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PageContentPreview(@PreviewParameter(provider = PageContentProvider.class) final LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason reason, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(124172241);
        ComposerKt.sourceInformation(startRestartGroup, "C(PageContentPreview)N(reason)202@10016L168,202@10001L183:LifeInsuranceApplicationErrorStatusFragment.kt#v51kwj");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(reason.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(124172241, i2, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.PageContentPreview (LifeInsuranceApplicationErrorStatusFragment.kt:202)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-140542131, true, new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragmentKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PageContentPreview$lambda$3;
                    PageContentPreview$lambda$3 = LifeInsuranceApplicationErrorStatusFragmentKt.PageContentPreview$lambda$3(LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PageContentPreview$lambda$3;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragmentKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PageContentPreview$lambda$4;
                    PageContentPreview$lambda$4 = LifeInsuranceApplicationErrorStatusFragmentKt.PageContentPreview$lambda$4(LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PageContentPreview$lambda$4;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageContentPreview$lambda$3(final LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason reason, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C203@10038L144,203@10022L160:LifeInsuranceApplicationErrorStatusFragment.kt#v51kwj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-140542131, i, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.PageContentPreview.<anonymous> (LifeInsuranceApplicationErrorStatusFragment.kt:203)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1324215853, true, new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragmentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PageContentPreview$lambda$3$lambda$2;
                    PageContentPreview$lambda$3$lambda$2 = LifeInsuranceApplicationErrorStatusFragmentKt.PageContentPreview$lambda$3$lambda$2(LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PageContentPreview$lambda$3$lambda$2;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageContentPreview$lambda$3$lambda$2(LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason reason, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C206@10164L2,204@10092L84:LifeInsuranceApplicationErrorStatusFragment.kt#v51kwj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1324215853, i, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.PageContentPreview.<anonymous>.<anonymous> (LifeInsuranceApplicationErrorStatusFragment.kt:204)");
            }
            LifeInsuranceApplicationErrorStatusFragment.Companion companion = LifeInsuranceApplicationErrorStatusFragment.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1261119151, "CC(remember):LifeInsuranceApplicationErrorStatusFragment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragmentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PageContentPreview$lambda$3$lambda$2$lambda$1$lambda$0;
                        PageContentPreview$lambda$3$lambda$2$lambda$1$lambda$0 = LifeInsuranceApplicationErrorStatusFragmentKt.PageContentPreview$lambda$3$lambda$2$lambda$1$lambda$0((LifeInsuranceApplicationErrorStatusFragment.Action) obj);
                        return PageContentPreview$lambda$3$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            companion.PageContent(reason, (Function1) rememberedValue, composer, 432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageContentPreview$lambda$3$lambda$2$lambda$1$lambda$0(LifeInsuranceApplicationErrorStatusFragment.Action it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
