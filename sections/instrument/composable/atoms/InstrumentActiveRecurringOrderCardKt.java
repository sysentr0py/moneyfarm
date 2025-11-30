package com.moneyfarm.sections.instrument.composable.atoms;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.ListItemKt;
import com.moneyfarm.ds.composables.SliceModifierKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentActiveRecurringOrderCard.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"InstrumentActiveRecurringOrderCard", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "nextDate", "Ljava/util/Date;", "modifier", "Landroidx/compose/ui/Modifier;", "(DLjava/util/Date;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "InstrumentActiveRecurringOrderCardPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentActiveRecurringOrderCardKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentActiveRecurringOrderCard$lambda$3(double d, Date date, Modifier modifier, int i, int i2, Composer composer, int i3) {
        InstrumentActiveRecurringOrderCard(d, date, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentActiveRecurringOrderCardPreview$lambda$4(int i, Composer composer, int i2) {
        InstrumentActiveRecurringOrderCardPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InstrumentActiveRecurringOrderCard(final double d, final Date date, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-167650799);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentActiveRecurringOrderCard)N(amount,nextDate,modifier)26@1109L7,28@1147L247,36@1437L46,47@1925L357,27@1121L1191:InstrumentActiveRecurringOrderCard.kt#4ltmz1");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(d) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(date) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-167650799, i3, -1, "com.moneyfarm.sections.instrument.composable.atoms.InstrumentActiveRecurringOrderCard (InstrumentActiveRecurringOrderCard.kt:25)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                Modifier modifier4 = companion;
                ListItemKt.ListItem(ComposableLambdaKt.rememberComposableLambda(1122029811, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InstrumentActiveRecurringOrderCardKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InstrumentActiveRecurringOrderCard$lambda$1;
                        InstrumentActiveRecurringOrderCard$lambda$1 = InstrumentActiveRecurringOrderCardKt.InstrumentActiveRecurringOrderCard$lambda$1(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return InstrumentActiveRecurringOrderCard$lambda$1;
                    }
                }, startRestartGroup, 54), PaddingKt.m1223paddingVpY3zN4$default(SliceModifierKt.m12157sliceBackground83Szm6w(companion, true, true, 0.0f, 0L, 0L, null, startRestartGroup, ((i3 >> 6) & 14) | 432, 60), 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 1, null), ComposableSingletons$InstrumentActiveRecurringOrderCardKt.INSTANCE.m18999getLambda$1857922886$app_playStoreRelease(), null, null, ComposableLambdaKt.rememberComposableLambda(-2072180506, true, new Function3() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InstrumentActiveRecurringOrderCardKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit InstrumentActiveRecurringOrderCard$lambda$2;
                        InstrumentActiveRecurringOrderCard$lambda$2 = InstrumentActiveRecurringOrderCardKt.InstrumentActiveRecurringOrderCard$lambda$2(SmithersContext.this, d, date, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return InstrumentActiveRecurringOrderCard$lambda$2;
                    }
                }, startRestartGroup, 54), null, true, startRestartGroup, 12779910, 88);
                composer2 = startRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InstrumentActiveRecurringOrderCardKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InstrumentActiveRecurringOrderCard$lambda$3;
                        InstrumentActiveRecurringOrderCard$lambda$3 = InstrumentActiveRecurringOrderCardKt.InstrumentActiveRecurringOrderCard$lambda$3(d, date, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return InstrumentActiveRecurringOrderCard$lambda$3;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentActiveRecurringOrderCard$lambda$1(final SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C30@1242L10,31@1274L110,29@1161L223:InstrumentActiveRecurringOrderCard.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1122029811, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.InstrumentActiveRecurringOrderCard.<anonymous> (InstrumentActiveRecurringOrderCard.kt:29)");
            }
            CompositionLocalKt.CompositionLocalProvider(TextKt.getLocalTextStyle().provides(MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2()), ComposableLambdaKt.rememberComposableLambda(489301043, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InstrumentActiveRecurringOrderCardKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentActiveRecurringOrderCard$lambda$1$lambda$0;
                    InstrumentActiveRecurringOrderCard$lambda$1$lambda$0 = InstrumentActiveRecurringOrderCardKt.InstrumentActiveRecurringOrderCard$lambda$1$lambda$0(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentActiveRecurringOrderCard$lambda$1$lambda$0;
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentActiveRecurringOrderCard$lambda$1$lambda$0(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C32@1292L78:InstrumentActiveRecurringOrderCard.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(489301043, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.InstrumentActiveRecurringOrderCard.<anonymous>.<anonymous> (InstrumentActiveRecurringOrderCard.kt:32)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15255getPortfolioAssetsInstrumentRecurringOrderTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentActiveRecurringOrderCard$lambda$2(SmithersContext smithersContext, double d, Date date, RowScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C48@1939L333:InstrumentActiveRecurringOrderCard.kt#4ltmz1");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2072180506, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.InstrumentActiveRecurringOrderCard.<anonymous> (InstrumentActiveRecurringOrderCard.kt:48)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15254getPortfolioAssetsInstrumentRecurringOrderSubtitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d, false, false, (String) null, false, 30, (Object) null)), new MfSParam(MfSParam.Key.Date.INSTANCE, MfStringUtils.INSTANCE.formatDateShortDayMonth(date))), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void InstrumentActiveRecurringOrderCardPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(700311579);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentActiveRecurringOrderCardPreview)63@2406L328:InstrumentActiveRecurringOrderCard.kt#4ltmz1");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(700311579, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.InstrumentActiveRecurringOrderCardPreview (InstrumentActiveRecurringOrderCard.kt:63)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentActiveRecurringOrderCardKt.INSTANCE.getLambda$1084100639$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InstrumentActiveRecurringOrderCardKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentActiveRecurringOrderCardPreview$lambda$4;
                    InstrumentActiveRecurringOrderCardPreview$lambda$4 = InstrumentActiveRecurringOrderCardKt.InstrumentActiveRecurringOrderCardPreview$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentActiveRecurringOrderCardPreview$lambda$4;
                }
            });
        }
    }
}
