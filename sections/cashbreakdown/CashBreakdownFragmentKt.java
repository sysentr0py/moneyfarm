package com.moneyfarm.sections.cashbreakdown;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CashBreakdownFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"CashBreakdownFragmentContentPreview", "", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CashBreakdownFragmentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CashBreakdownFragmentContentPreview$lambda$0(int i, Composer composer, int i2) {
        CashBreakdownFragmentContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CashBreakdownFragmentContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-489579622);
        ComposerKt.sourceInformation(startRestartGroup, "C(CashBreakdownFragmentContentPreview)194@8234L430:CashBreakdownFragment.kt#bue53n");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-489579622, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragmentContentPreview (CashBreakdownFragment.kt:194)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CashBreakdownFragmentKt.INSTANCE.getLambda$992432918$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragmentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CashBreakdownFragmentContentPreview$lambda$0;
                    CashBreakdownFragmentContentPreview$lambda$0 = CashBreakdownFragmentKt.CashBreakdownFragmentContentPreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CashBreakdownFragmentContentPreview$lambda$0;
                }
            });
        }
    }
}
