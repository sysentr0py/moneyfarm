package com.moneyfarm.sections.instrument.trading.recurring;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InstrumentTradingRecurringScheduleFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"InstrumentTradingRecurringScheduleFragmentContentPreview", "", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingRecurringScheduleFragmentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingRecurringScheduleFragmentContentPreview$lambda$0(int i, Composer composer, int i2) {
        InstrumentTradingRecurringScheduleFragmentContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void InstrumentTradingRecurringScheduleFragmentContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1689590101);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentTradingRecurringScheduleFragmentContentPreview)175@7749L1247:InstrumentTradingRecurringScheduleFragment.kt#76cu58");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1689590101, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragmentContentPreview (InstrumentTradingRecurringScheduleFragment.kt:175)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt.INSTANCE.m19764getLambda$1359723857$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragmentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentTradingRecurringScheduleFragmentContentPreview$lambda$0;
                    InstrumentTradingRecurringScheduleFragmentContentPreview$lambda$0 = InstrumentTradingRecurringScheduleFragmentKt.InstrumentTradingRecurringScheduleFragmentContentPreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentTradingRecurringScheduleFragmentContentPreview$lambda$0;
                }
            });
        }
    }
}
