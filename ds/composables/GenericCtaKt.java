package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.composables.models.CallToActionModel;
import com.moneyfarm.ds.composables.models.LinkSimpleModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GenericCta.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"GenericCta", "", "cta", "Lcom/moneyfarm/ds/composables/models/CallToActionModel;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/ds/composables/models/CallToActionModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GenericCtaKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GenericCta$lambda$0(CallToActionModel callToActionModel, Modifier modifier, int i, int i2, Composer composer, int i3) {
        GenericCta(callToActionModel, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void GenericCta(final CallToActionModel cta, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(cta, "cta");
        Composer startRestartGroup = composer.startRestartGroup(2056173955);
        ComposerKt.sourceInformation(startRestartGroup, "C(GenericCta)N(cta,modifier):GenericCta.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(cta) ? 4 : 2) | i;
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
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2056173955, i3, -1, "com.moneyfarm.ds.composables.GenericCta (GenericCta.kt:12)");
            }
            if (cta instanceof ButtonSimpleModel) {
                startRestartGroup.startReplaceGroup(654860641);
                ComposerKt.sourceInformation(startRestartGroup, "15@556L38");
                modifier2 = modifier3;
                ButtonSimpleKt.m11401ButtonSimpleaezQfng((ButtonSimpleModel) cta, null, modifier2, startRestartGroup, (i3 << 3) & 896, 2);
                startRestartGroup.endReplaceGroup();
            } else {
                modifier2 = modifier3;
                if (!(cta instanceof LinkSimpleModel)) {
                    startRestartGroup.startReplaceGroup(654320063);
                } else {
                    startRestartGroup.startReplaceGroup(654953827);
                    ComposerKt.sourceInformation(startRestartGroup, "19@650L36");
                    LinkSimpleKt.m12066LinkSimpleD30ufTU((LinkSimpleModel) cta, modifier2, 0, null, null, startRestartGroup, i3 & b.p, 28);
                    modifier2 = modifier2;
                    startRestartGroup = startRestartGroup;
                }
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.GenericCtaKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit GenericCta$lambda$0;
                    GenericCta$lambda$0 = GenericCtaKt.GenericCta$lambda$0(CallToActionModel.this, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return GenericCta$lambda$0;
                }
            });
        }
    }
}
