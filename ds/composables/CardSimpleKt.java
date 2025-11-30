package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.material.CardKt;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.CardStyle;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardSimple.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a>\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u000b\u001a\r\u0010\u000e\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u000f\"\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {CardSimpleKt.PREVIEW_GROUP_NAME, "", "modifier", "Landroidx/compose/ui/Modifier;", OutlinedTextFieldKt.BorderId, "Lcom/moneyfarm/ds/composables/models/CardBorder;", "style", "Lcom/moneyfarm/ds/composables/models/CardStyle;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/composables/models/CardBorder;Lcom/moneyfarm/ds/composables/models/CardStyle;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "PREVIEW_GROUP_NAME", "", "CardSimplePreview", "(Landroidx/compose/runtime/Composer;I)V", "CardSimpleWithBorderPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CardSimpleKt {
    private static final String PREVIEW_GROUP_NAME = "CardSimple";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardSimple$lambda$0(Modifier modifier, CardBorder cardBorder, CardStyle cardStyle, Function2 function2, int i, int i2, Composer composer, int i3) {
        CardSimple(modifier, cardBorder, cardStyle, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardSimplePreview$lambda$1(int i, Composer composer, int i2) {
        CardSimplePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardSimpleWithBorderPreview$lambda$2(int i, Composer composer, int i2) {
        CardSimpleWithBorderPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CardSimple(Modifier modifier, CardBorder cardBorder, CardStyle cardStyle, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        CardBorder cardBorder2;
        int i4;
        final Modifier modifier3;
        final CardBorder cardBorder3;
        final CardStyle cardStyle2;
        ScopeUpdateScope endRestartGroup;
        BorderStroke borderStroke;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1126612873);
        ComposerKt.sourceInformation(startRestartGroup, "C(CardSimple)N(modifier,border,style,content)26@852L15,27@898L15,23@759L383:CardSimple.kt#o4hur0");
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            cardBorder2 = cardBorder;
            i3 |= startRestartGroup.changed(cardBorder2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= (i & 512) == 0 ? startRestartGroup.changed(cardStyle) : startRestartGroup.changedInstance(cardStyle) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(content) ? 2048 : 1024;
            }
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                cardBorder3 = cardBorder2;
                cardStyle2 = cardStyle;
            } else {
                Modifier modifier4 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                CardBorder cardBorder4 = i6 != 0 ? CardBorder.None.INSTANCE : cardBorder2;
                CardStyle cardStyle3 = i4 != 0 ? CardStyle.Surface.INSTANCE : cardStyle;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1126612873, i3, -1, "com.moneyfarm.ds.composables.CardSimple (CardSimple.kt:22)");
                }
                float m8848constructorimpl = Dp.m8848constructorimpl(0);
                int i7 = (i3 >> 6) & 14;
                long backgroundColor = cardStyle3.getBackgroundColor(startRestartGroup, i7);
                long backgroundColor2 = cardStyle3.getBackgroundColor(startRestartGroup, i7);
                if (cardBorder4 instanceof CardBorder.Custom) {
                    startRestartGroup.startReplaceGroup(-343198525);
                    ComposerKt.sourceInformation(startRestartGroup, "30@1018L12");
                    borderStroke = ((CardBorder.Custom) cardBorder4).getBorderStroke(startRestartGroup, 0);
                    startRestartGroup.endReplaceGroup();
                } else if (cardBorder4 instanceof CardBorder.Default) {
                    startRestartGroup.startReplaceGroup(-343196701);
                    ComposerKt.sourceInformation(startRestartGroup, "31@1075L12");
                    borderStroke = ((CardBorder.Default) cardBorder4).getBorderStroke(startRestartGroup, 0);
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (!(cardBorder4 instanceof CardBorder.None)) {
                        startRestartGroup.startReplaceGroup(-343200248);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(-2049116762);
                    startRestartGroup.endReplaceGroup();
                    borderStroke = null;
                }
                CardKt.m2313CardFjzlyU(modifier4, null, backgroundColor, backgroundColor2, borderStroke, m8848constructorimpl, content, startRestartGroup, (i3 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i3 << 9) & 3670016), 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
                cardBorder3 = cardBorder4;
                cardStyle2 = cardStyle3;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.CardSimpleKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CardSimple$lambda$0;
                        CardSimple$lambda$0 = CardSimpleKt.CardSimple$lambda$0(Modifier.this, cardBorder3, cardStyle2, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return CardSimple$lambda$0;
                    }
                });
                return;
            }
            return;
        }
        cardBorder2 = cardBorder;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        if ((i & 3072) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void CardSimplePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-430538508);
        ComposerKt.sourceInformation(startRestartGroup, "C(CardSimplePreview)46@1354L195:CardSimple.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-430538508, i, -1, "com.moneyfarm.ds.composables.CardSimplePreview (CardSimple.kt:45)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CardSimpleKt.INSTANCE.m11520getLambda$1245701128$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.CardSimpleKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CardSimplePreview$lambda$1;
                    CardSimplePreview$lambda$1 = CardSimpleKt.CardSimplePreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CardSimplePreview$lambda$1;
                }
            });
        }
    }

    public static final void CardSimpleWithBorderPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(462633602);
        ComposerKt.sourceInformation(startRestartGroup, "C(CardSimpleWithBorderPreview)60@1718L195:CardSimple.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(462633602, i, -1, "com.moneyfarm.ds.composables.CardSimpleWithBorderPreview (CardSimple.kt:59)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CardSimpleKt.INSTANCE.getLambda$1200218246$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.CardSimpleKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CardSimpleWithBorderPreview$lambda$2;
                    CardSimpleWithBorderPreview$lambda$2 = CardSimpleKt.CardSimpleWithBorderPreview$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CardSimpleWithBorderPreview$lambda$2;
                }
            });
        }
    }
}
