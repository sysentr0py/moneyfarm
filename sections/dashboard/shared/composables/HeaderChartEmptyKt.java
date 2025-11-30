package com.moneyfarm.sections.dashboard.shared.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeaderChartEmpty.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"HeaderChartEmpty", "", "data", "Lcom/moneyfarm/ds/composables/EmptyStateData;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/ds/composables/EmptyStateData;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "HeaderChartEmptyPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class HeaderChartEmptyKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderChartEmpty$lambda$0(EmptyStateData emptyStateData, Modifier modifier, int i, int i2, Composer composer, int i3) {
        HeaderChartEmpty(emptyStateData, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderChartEmptyPreview$lambda$1(int i, Composer composer, int i2) {
        HeaderChartEmptyPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void HeaderChartEmpty(EmptyStateData data, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final EmptyStateData emptyStateData;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(267820545);
        ComposerKt.sourceInformation(startRestartGroup, "C(HeaderChartEmpty)N(data,modifier)15@626L66:HeaderChartEmpty.kt#9fyham");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(data) : startRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            emptyStateData = data;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(267820545, i3, -1, "com.moneyfarm.sections.dashboard.shared.composables.HeaderChartEmpty (HeaderChartEmpty.kt:14)");
            }
            emptyStateData = data;
            EmptyStateKt.m12026EmptyState8iNrtrE(emptyStateData, modifier2, 0, startRestartGroup, EmptyStateData.$stable | (i3 & 14) | (i3 & b.p), 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.composables.HeaderChartEmptyKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit HeaderChartEmpty$lambda$0;
                    HeaderChartEmpty$lambda$0 = HeaderChartEmptyKt.HeaderChartEmpty$lambda$0(EmptyStateData.this, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return HeaderChartEmpty$lambda$0;
                }
            });
        }
    }

    public static final void HeaderChartEmptyPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1355370164);
        ComposerKt.sourceInformation(startRestartGroup, "C(HeaderChartEmptyPreview)24@771L526:HeaderChartEmpty.kt#9fyham");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1355370164, i, -1, "com.moneyfarm.sections.dashboard.shared.composables.HeaderChartEmptyPreview (HeaderChartEmpty.kt:23)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$HeaderChartEmptyKt.INSTANCE.getLambda$473481585$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.composables.HeaderChartEmptyKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit HeaderChartEmptyPreview$lambda$1;
                    HeaderChartEmptyPreview$lambda$1 = HeaderChartEmptyKt.HeaderChartEmptyPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                    return HeaderChartEmptyPreview$lambda$1;
                }
            });
        }
    }
}
