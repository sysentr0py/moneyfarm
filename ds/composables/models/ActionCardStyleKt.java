package com.moneyfarm.ds.composables.models;

import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.ActionCardStyle;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActionCardStyle.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0001¢\u0006\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0001¢\u0006\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0006*\u00020\u0002H\u0001¢\u0006\u0002\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0006*\u00020\u0002H\u0001¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"background", "Landroidx/compose/ui/graphics/Color;", "Lcom/moneyfarm/ds/composables/models/ActionCardStyle;", "(Lcom/moneyfarm/ds/composables/models/ActionCardStyle;Landroidx/compose/runtime/Composer;I)J", "selectedBackground", OutlinedTextFieldKt.BorderId, "Lcom/moneyfarm/ds/composables/models/CardBorder;", "(Lcom/moneyfarm/ds/composables/models/ActionCardStyle;Landroidx/compose/runtime/Composer;I)Lcom/moneyfarm/ds/composables/models/CardBorder;", "selectedBorder", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ActionCardStyleKt {
    public static final long background(ActionCardStyle actionCardStyle, Composer composer, int i) {
        long m12638getRegular0d7_KjU;
        Intrinsics.checkNotNullParameter(actionCardStyle, "<this>");
        ComposerKt.sourceInformationMarkerStart(composer, 1229597997, "C(background):ActionCardStyle.kt#513gic");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1229597997, i, -1, "com.moneyfarm.ds.composables.models.background (ActionCardStyle.kt:20)");
        }
        if (Intrinsics.areEqual(actionCardStyle, ActionCardStyle.Primary.INSTANCE)) {
            composer.startReplaceGroup(527673108);
            ComposerKt.sourceInformation(composer, "21@600L6");
            m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSurface().m12638getRegular0d7_KjU();
            composer.endReplaceGroup();
        } else if (Intrinsics.areEqual(actionCardStyle, ActionCardStyle.Secondary.INSTANCE)) {
            composer.startReplaceGroup(527675604);
            ComposerKt.sourceInformation(composer, "22@677L6");
            m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getTertiary().m12646getRegular0d7_KjU();
            composer.endReplaceGroup();
        } else {
            if (!Intrinsics.areEqual(actionCardStyle, ActionCardStyle.ListItem.INSTANCE)) {
                composer.startReplaceGroup(527670753);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(527678036);
            ComposerKt.sourceInformation(composer, "23@754L6");
            m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSurface().m12638getRegular0d7_KjU();
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m12638getRegular0d7_KjU;
    }

    public static final long selectedBackground(ActionCardStyle actionCardStyle, Composer composer, int i) {
        long m12638getRegular0d7_KjU;
        Intrinsics.checkNotNullParameter(actionCardStyle, "<this>");
        ComposerKt.sourceInformationMarkerStart(composer, 164019410, "C(selectedBackground):ActionCardStyle.kt#513gic");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(164019410, i, -1, "com.moneyfarm.ds.composables.models.selectedBackground (ActionCardStyle.kt:27)");
        }
        if (Intrinsics.areEqual(actionCardStyle, ActionCardStyle.Primary.INSTANCE)) {
            composer.startReplaceGroup(-1291132102);
            ComposerKt.sourceInformation(composer, "28@910L6");
            m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12586getLightest0d7_KjU();
            composer.endReplaceGroup();
        } else if (Intrinsics.areEqual(actionCardStyle, ActionCardStyle.Secondary.INSTANCE)) {
            composer.startReplaceGroup(-1291129575);
            ComposerKt.sourceInformation(composer, "29@994L6");
            m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getTertiary().m12646getRegular0d7_KjU();
            composer.endReplaceGroup();
        } else {
            if (!Intrinsics.areEqual(actionCardStyle, ActionCardStyle.ListItem.INSTANCE)) {
                composer.startReplaceGroup(-1291134643);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(-1291127143);
            ComposerKt.sourceInformation(composer, "30@1071L6");
            m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSurface().m12638getRegular0d7_KjU();
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m12638getRegular0d7_KjU;
    }

    public static final CardBorder border(ActionCardStyle actionCardStyle, Composer composer, int i) {
        CardBorder.Default r3;
        Intrinsics.checkNotNullParameter(actionCardStyle, "<this>");
        ComposerKt.sourceInformationMarkerStart(composer, 2009888996, "C(border):ActionCardStyle.kt#513gic");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2009888996, i, -1, "com.moneyfarm.ds.composables.models.border (ActionCardStyle.kt:34)");
        }
        if (Intrinsics.areEqual(actionCardStyle, ActionCardStyle.ListItem.INSTANCE)) {
            r3 = CardBorder.None.INSTANCE;
        } else if (Intrinsics.areEqual(actionCardStyle, ActionCardStyle.Primary.INSTANCE)) {
            r3 = CardBorder.Default.INSTANCE;
        } else {
            if (!Intrinsics.areEqual(actionCardStyle, ActionCardStyle.Secondary.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            r3 = CardBorder.Default.INSTANCE;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return r3;
    }

    public static final CardBorder selectedBorder(ActionCardStyle actionCardStyle, Composer composer, int i) {
        CardBorder.Custom custom;
        Intrinsics.checkNotNullParameter(actionCardStyle, "<this>");
        ComposerKt.sourceInformationMarkerStart(composer, -958276129, "C(selectedBorder):ActionCardStyle.kt#513gic");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-958276129, i, -1, "com.moneyfarm.ds.composables.models.selectedBorder (ActionCardStyle.kt:41)");
        }
        if (Intrinsics.areEqual(actionCardStyle, ActionCardStyle.ListItem.INSTANCE)) {
            composer.startReplaceGroup(-1780355218);
            composer.endReplaceGroup();
            custom = CardBorder.None.INSTANCE;
        } else if (Intrinsics.areEqual(actionCardStyle, ActionCardStyle.Primary.INSTANCE)) {
            composer.startReplaceGroup(-1780353298);
            ComposerKt.sourceInformation(composer, "44@1525L6");
            CardBorder.Custom custom2 = new CardBorder.Custom(MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), 0.0f, 2, null);
            composer.endReplaceGroup();
            custom = custom2;
        } else {
            if (!Intrinsics.areEqual(actionCardStyle, ActionCardStyle.Secondary.INSTANCE)) {
                composer.startReplaceGroup(-1780356396);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(-1780349330);
            ComposerKt.sourceInformation(composer, "47@1649L6");
            CardBorder.Custom custom3 = new CardBorder.Custom(MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), 0.0f, 2, null);
            composer.endReplaceGroup();
            custom = custom3;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return custom;
    }
}
