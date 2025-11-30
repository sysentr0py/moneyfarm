package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ContentColorKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.TradingBreakdownSliceTextStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingBreakdownSlice.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a+\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\t\u001a(\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00010\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001aw\u0010\u0011\u001a\u00020\u00012\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00010\u000e¢\u0006\u0002\b\u000f2\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00010\u000e¢\u0006\u0002\b\u000f2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0019\u001a\r\u0010\u001a\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0019\u001a\u0017\u0010\u001b\u001a\u00020\u00012\b\b\u0001\u0010\u0015\u001a\u00020\fH\u0001¢\u0006\u0002\u0010\u001c\u001a\u0017\u0010\u001d\u001a\u00020\u00012\b\b\u0001\u0010\u0016\u001a\u00020\fH\u0001¢\u0006\u0002\u0010\u001c\u001a\u0017\u0010\u001e\u001a\u00020\u00012\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\u0010\u001c¨\u0006\u001f"}, d2 = {"TradingBreakdownSliceDivider", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "TradingBreakdownSliceSpacer", "isTop", "", "isBottom", "(Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/Composer;II)V", "TradingBreakdownSliceTextStyleProvider", "style", "Lcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "TradingBreakdownSlice", "title", "value", "onClick", "titleStyle", "valueStyle", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZZLcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle;Lcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle;Landroidx/compose/runtime/Composer;II)V", "TradingBreakdownSliceDividerPreview", "(Landroidx/compose/runtime/Composer;I)V", "TradingBreakdownSliceCenterPreview", "TradingBreakdownSliceTopPreview", "(Lcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle;Landroidx/compose/runtime/Composer;I)V", "TradingBreakdownSliceBottomPreview", "TradingBreakdownSliceSinglePreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingBreakdownSliceKt {

    /* compiled from: TradingBreakdownSlice.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TradingBreakdownSliceTextStyle.Color.values().length];
            try {
                iArr[TradingBreakdownSliceTextStyle.Color.Regular.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TradingBreakdownSliceTextStyle.Color.Positive.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TradingBreakdownSliceTextStyle.Color.Negative.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSlice$lambda$11(Function2 function2, Function2 function22, Modifier modifier, Function0 function0, boolean z, boolean z2, TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle2, int i, int i2, Composer composer, int i3) {
        TradingBreakdownSlice(function2, function22, modifier, function0, z, z2, tradingBreakdownSliceTextStyle, tradingBreakdownSliceTextStyle2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSliceBottomPreview$lambda$19(TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, int i, Composer composer, int i2) {
        TradingBreakdownSliceBottomPreview(tradingBreakdownSliceTextStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSliceCenterPreview$lambda$13(int i, Composer composer, int i2) {
        TradingBreakdownSliceCenterPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSliceDivider$lambda$0(Modifier modifier, int i, int i2, Composer composer, int i3) {
        TradingBreakdownSliceDivider(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSliceDividerPreview$lambda$12(int i, Composer composer, int i2) {
        TradingBreakdownSliceDividerPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSliceSinglePreview$lambda$22(TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, int i, Composer composer, int i2) {
        TradingBreakdownSliceSinglePreview(tradingBreakdownSliceTextStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSliceSpacer$lambda$1(Modifier modifier, boolean z, boolean z2, int i, int i2, Composer composer, int i3) {
        TradingBreakdownSliceSpacer(modifier, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSliceTextStyleProvider$lambda$3(TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, Function2 function2, int i, Composer composer, int i2) {
        TradingBreakdownSliceTextStyleProvider(tradingBreakdownSliceTextStyle, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSliceTopPreview$lambda$16(TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, int i, Composer composer, int i2) {
        TradingBreakdownSliceTopPreview(tradingBreakdownSliceTextStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TradingBreakdownSliceDivider(Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier.Companion companion;
        Composer startRestartGroup = composer.startRestartGroup(-1819787712);
        ComposerKt.sourceInformation(startRestartGroup, "C(TradingBreakdownSliceDivider)N(modifier)34@1526L48,39@1723L12,41@1806L12,32@1488L339:TradingBreakdownSlice.kt#o4hur0");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            companion = modifier2;
        } else {
            companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1819787712, i3, -1, "com.moneyfarm.ds.composables.TradingBreakdownSliceDivider (TradingBreakdownSlice.kt:32)");
            }
            BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxWidth$default(SizeKt.m1259height3ABfNKs(PaddingKt.m1222paddingVpY3zN4(SliceModifierKt.m12157sliceBackground83Szm6w(companion, false, false, 0.0f, 0L, 0L, null, startRestartGroup, (i3 & 14) | 432, 60), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM()), CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6).getWidth()), 0.0f, 1, null), CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6).getBrush(), null, 0.0f, 6, null), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingBreakdownSliceDivider$lambda$0;
                    TradingBreakdownSliceDivider$lambda$0 = TradingBreakdownSliceKt.TradingBreakdownSliceDivider$lambda$0(Modifier.this, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingBreakdownSliceDivider$lambda$0;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TradingBreakdownSliceSpacer(Modifier modifier, boolean z, boolean z2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        final Modifier modifier3;
        final boolean z5;
        ScopeUpdateScope endRestartGroup;
        int i5;
        Modifier modifier4;
        Composer startRestartGroup = composer.startRestartGroup(-678370563);
        ComposerKt.sourceInformation(startRestartGroup, "C(TradingBreakdownSliceSpacer)N(modifier,isTop,isBottom)47@1995L51,45@1957L185:TradingBreakdownSlice.kt#o4hur0");
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            z3 = z;
            i3 |= startRestartGroup.changed(z3) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                z4 = z2;
                i3 |= startRestartGroup.changed(z4) ? 256 : 128;
                if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z5 = z4;
                } else {
                    if (i6 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i5 = i7;
                    } else {
                        i5 = i7;
                        modifier4 = modifier2;
                    }
                    if (i5 != 0) {
                        z3 = false;
                    }
                    boolean z6 = i4 != 0 ? false : z4;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-678370563, i3, -1, "com.moneyfarm.ds.composables.TradingBreakdownSliceSpacer (TradingBreakdownSlice.kt:45)");
                    }
                    BoxKt.Box(SizeKt.fillMaxWidth$default(PaddingKt.m1223paddingVpY3zN4$default(SliceModifierKt.m12157sliceBackground83Szm6w(modifier4, z3, z6, 0.0f, 0L, 0L, null, startRestartGroup, i3 & 1022, 60), 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), 0.0f, 1, null), startRestartGroup, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    z5 = z6;
                }
                final boolean z7 = z3;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit TradingBreakdownSliceSpacer$lambda$1;
                            TradingBreakdownSliceSpacer$lambda$1 = TradingBreakdownSliceKt.TradingBreakdownSliceSpacer$lambda$1(Modifier.this, z7, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return TradingBreakdownSliceSpacer$lambda$1;
                        }
                    });
                    return;
                }
                return;
            }
            z4 = z2;
            if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            }
            final boolean z72 = z3;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z3 = z;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z4 = z2;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
        }
        final boolean z722 = z3;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    public static final void TradingBreakdownSliceTextStyleProvider(final TradingBreakdownSliceTextStyle style, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(1928735710);
        ComposerKt.sourceInformation(startRestartGroup, "C(TradingBreakdownSliceTextStyleProvider)N(style,content)68@2835L66:TradingBreakdownSlice.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(style) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(content) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1928735710, i2, -1, "com.moneyfarm.ds.composables.TradingBreakdownSliceTextStyleProvider (TradingBreakdownSlice.kt:55)");
            }
            startRestartGroup.startReplaceGroup(-1910848932);
            ComposerKt.sourceInformation(startRestartGroup, "");
            List createListBuilder = CollectionsKt.createListBuilder();
            if (style.getBold()) {
                startRestartGroup.startReplaceGroup(-259906750);
                ComposerKt.sourceInformation(startRestartGroup, "57@2383L10");
                createListBuilder.add(TextKt.getLocalTextStyle().provides(MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getLabel2()));
            } else {
                startRestartGroup.startReplaceGroup(530501181);
            }
            startRestartGroup.endReplaceGroup();
            int i3 = WhenMappings.$EnumSwitchMapping$0[style.getColor().ordinal()];
            if (i3 == 1) {
                startRestartGroup.startReplaceGroup(-259901975);
                startRestartGroup.endReplaceGroup();
            } else if (i3 == 2) {
                startRestartGroup.startReplaceGroup(-259899282);
                ComposerKt.sourceInformation(startRestartGroup, "61@2619L6");
                createListBuilder.add(ContentColorKt.getLocalContentColor().provides(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12664getPositive0d7_KjU())));
                startRestartGroup.endReplaceGroup();
            } else {
                if (i3 != 3) {
                    startRestartGroup.startReplaceGroup(-259904173);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(-259894418);
                ComposerKt.sourceInformation(startRestartGroup, "64@2771L6");
                createListBuilder.add(ContentColorKt.getLocalContentColor().provides(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12663getNegative0d7_KjU())));
                startRestartGroup.endReplaceGroup();
            }
            List build = CollectionsKt.build(createListBuilder);
            startRestartGroup.endReplaceGroup();
            ProvidedValue[] providedValueArr = (ProvidedValue[]) build.toArray(new ProvidedValue[0]);
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) Arrays.copyOf(providedValueArr, providedValueArr.length), content, startRestartGroup, (i2 & b.p) | ProvidedValue.$stable);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingBreakdownSliceTextStyleProvider$lambda$3;
                    TradingBreakdownSliceTextStyleProvider$lambda$3 = TradingBreakdownSliceKt.TradingBreakdownSliceTextStyleProvider$lambda$3(TradingBreakdownSliceTextStyle.this, content, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingBreakdownSliceTextStyleProvider$lambda$3;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TradingBreakdownSlice(final Function2<? super Composer, ? super Integer, Unit> title, final Function2<? super Composer, ? super Integer, Unit> value, Modifier modifier, Function0<Unit> function0, boolean z, boolean z2, TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle2, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        final Function0<Unit> function02;
        int i5;
        boolean z3;
        int i6;
        int i7;
        int i8;
        int i9;
        Composer composer2;
        final TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle3;
        final Modifier modifier3;
        final Function0<Unit> function03;
        final boolean z4;
        final boolean z5;
        final TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle4;
        ScopeUpdateScope endRestartGroup;
        int i10;
        Modifier modifier4;
        Function0<Unit> function04;
        float m8848constructorimpl;
        float m8848constructorimpl2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(value, "value");
        Composer startRestartGroup = composer.startRestartGroup(-2118247465);
        ComposerKt.sourceInformation(startRestartGroup, "C(TradingBreakdownSlice)N(title,value,modifier,onClick,isTop,isBottom,titleStyle,valueStyle)83@3346L827,104@4216L51,110@4530L61,82@3320L1277:TradingBreakdownSlice.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(title) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(value) ? 32 : 16;
        }
        int i11 = i2 & 4;
        if (i11 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                function02 = function0;
                i3 |= startRestartGroup.changedInstance(function02) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    z3 = z;
                    i3 |= startRestartGroup.changed(z3) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((196608 & i) == 0) {
                        i3 |= startRestartGroup.changed(z2) ? 131072 : 65536;
                        i7 = i2 & 64;
                        if (i7 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            i3 |= startRestartGroup.changed(tradingBreakdownSliceTextStyle) ? 1048576 : 524288;
                        }
                        i8 = i2 & 128;
                        if (i8 != 0) {
                            i3 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            i9 = i8;
                            i3 |= startRestartGroup.changed(tradingBreakdownSliceTextStyle2) ? 8388608 : 4194304;
                            if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
                                composer2 = startRestartGroup;
                                composer2.skipToGroupEnd();
                                tradingBreakdownSliceTextStyle3 = tradingBreakdownSliceTextStyle;
                                modifier3 = modifier2;
                                function03 = function02;
                                z4 = z3;
                                z5 = z2;
                                tradingBreakdownSliceTextStyle4 = tradingBreakdownSliceTextStyle2;
                            } else {
                                if (i11 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                    i10 = i5;
                                } else {
                                    i10 = i5;
                                    modifier4 = modifier2;
                                }
                                if (i4 != 0) {
                                    function02 = null;
                                }
                                if (i10 != 0) {
                                    z3 = false;
                                }
                                boolean z6 = i6 != 0 ? false : z2;
                                final TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle5 = i7 != 0 ? new TradingBreakdownSliceTextStyle(false, null, 3, null) : tradingBreakdownSliceTextStyle;
                                final TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle6 = i9 != 0 ? new TradingBreakdownSliceTextStyle(false, null, 3, null) : tradingBreakdownSliceTextStyle2;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2118247465, i3, -1, "com.moneyfarm.ds.composables.TradingBreakdownSlice (TradingBreakdownSlice.kt:81)");
                                }
                                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1451048519, true, new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda14
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit TradingBreakdownSlice$lambda$8;
                                        TradingBreakdownSlice$lambda$8 = TradingBreakdownSliceKt.TradingBreakdownSlice$lambda$8(TradingBreakdownSliceTextStyle.this, function02, title, (Composer) obj, ((Integer) obj2).intValue());
                                        return TradingBreakdownSlice$lambda$8;
                                    }
                                }, startRestartGroup, 54);
                                int i12 = (i3 >> 6) & 14;
                                int i13 = i3 >> 9;
                                Modifier m12157sliceBackground83Szm6w = SliceModifierKt.m12157sliceBackground83Szm6w(modifier4, z3, z6, 0.0f, 0L, 0L, null, startRestartGroup, i12 | (i13 & b.p) | (i13 & 896), 60);
                                Modifier modifier5 = modifier4;
                                boolean z7 = z3;
                                boolean z8 = z6;
                                if (function02 == null) {
                                    function04 = function02;
                                } else {
                                    function04 = function02;
                                    m12157sliceBackground83Szm6w = ClickableKt.m687clickableoSLSa3U$default(m12157sliceBackground83Szm6w, false, null, null, null, function04, 15, null);
                                }
                                if (z7) {
                                    m8848constructorimpl = Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM();
                                } else {
                                    m8848constructorimpl = Dp.m8848constructorimpl(0);
                                }
                                if (z8) {
                                    m8848constructorimpl2 = Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM();
                                } else {
                                    m8848constructorimpl2 = Dp.m8848constructorimpl(0);
                                }
                                ListItemKt.ListItem(rememberComposableLambda, PaddingKt.m1225paddingqDBjuR0$default(m12157sliceBackground83Szm6w, 0.0f, m8848constructorimpl, 0.0f, m8848constructorimpl2, 5, null), null, ComposableLambdaKt.rememberComposableLambda(-59964010, true, new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda15
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit TradingBreakdownSlice$lambda$10;
                                        TradingBreakdownSlice$lambda$10 = TradingBreakdownSliceKt.TradingBreakdownSlice$lambda$10(TradingBreakdownSliceTextStyle.this, value, (Composer) obj, ((Integer) obj2).intValue());
                                        return TradingBreakdownSlice$lambda$10;
                                    }
                                }, startRestartGroup, 54), null, null, null, false, startRestartGroup, 3078, 244);
                                composer2 = startRestartGroup;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                tradingBreakdownSliceTextStyle4 = tradingBreakdownSliceTextStyle6;
                                function03 = function04;
                                modifier3 = modifier5;
                                z4 = z7;
                                tradingBreakdownSliceTextStyle3 = tradingBreakdownSliceTextStyle5;
                                z5 = z8;
                            }
                            endRestartGroup = composer2.endRestartGroup();
                            if (endRestartGroup == null) {
                                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda16
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit TradingBreakdownSlice$lambda$11;
                                        TradingBreakdownSlice$lambda$11 = TradingBreakdownSliceKt.TradingBreakdownSlice$lambda$11(Function2.this, value, modifier3, function03, z4, z5, tradingBreakdownSliceTextStyle3, tradingBreakdownSliceTextStyle4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                        return TradingBreakdownSlice$lambda$11;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i9 = i8;
                        if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    i7 = i2 & 64;
                    if (i7 != 0) {
                    }
                    i8 = i2 & 128;
                    if (i8 != 0) {
                    }
                    i9 = i8;
                    if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                z3 = z;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                i7 = i2 & 64;
                if (i7 != 0) {
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                }
                i9 = i8;
                if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            function02 = function0;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            z3 = z;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            i7 = i2 & 64;
            if (i7 != 0) {
            }
            i8 = i2 & 128;
            if (i8 != 0) {
            }
            i9 = i8;
            if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        function02 = function0;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        z3 = z;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        i7 = i2 & 64;
        if (i7 != 0) {
        }
        i8 = i2 & 128;
        if (i8 != 0) {
        }
        i9 = i8;
        if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSlice$lambda$8(TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, final Function0 function0, final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C84@3411L752,84@3360L803:TradingBreakdownSlice.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1451048519, i, -1, "com.moneyfarm.ds.composables.TradingBreakdownSlice.<anonymous> (TradingBreakdownSlice.kt:84)");
            }
            TradingBreakdownSliceTextStyleProvider(tradingBreakdownSliceTextStyle, ComposableLambdaKt.rememberComposableLambda(-1449251960, true, new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingBreakdownSlice$lambda$8$lambda$7;
                    TradingBreakdownSlice$lambda$8$lambda$7 = TradingBreakdownSliceKt.TradingBreakdownSlice$lambda$8$lambda$7(Function0.this, function2, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingBreakdownSlice$lambda$8$lambda$7;
                }
            }, composer, 54), composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSlice$lambda$8$lambda$7(Function0 function0, Function2 function2, Composer composer, int i) {
        Composer composer2;
        ComposerKt.sourceInformation(composer, "C85@3429L720:TradingBreakdownSlice.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1449251960, i, -1, "com.moneyfarm.ds.composables.TradingBreakdownSlice.<anonymous>.<anonymous> (TradingBreakdownSlice.kt:85)");
            }
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -776906457, "C89@3627L98:TradingBreakdownSlice.kt#o4hur0");
            Modifier weight = rowScopeInstance.weight(Modifier.INSTANCE, 1.0f, false);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, weight);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -615611010, "C90@3696L7:TradingBreakdownSlice.kt#o4hur0");
            function2.invoke(composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (function0 == null) {
                composer.startReplaceGroup(-776783451);
                composer.endReplaceGroup();
                composer2 = composer;
            } else {
                composer.startReplaceGroup(-776783450);
                ComposerKt.sourceInformation(composer, "*97@4050L6,93@3785L324");
                composer2 = composer;
                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("information-circle"), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer2, 432, 48);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSlice$lambda$10(TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C110@4532L57:TradingBreakdownSlice.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-59964010, i, -1, "com.moneyfarm.ds.composables.TradingBreakdownSlice.<anonymous> (TradingBreakdownSlice.kt:110)");
            }
            TradingBreakdownSliceTextStyleProvider(tradingBreakdownSliceTextStyle, function2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public static final void TradingBreakdownSliceDividerPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1628072853);
        ComposerKt.sourceInformation(startRestartGroup, "C(TradingBreakdownSliceDividerPreview)117@4792L144:TradingBreakdownSlice.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1628072853, i, -1, "com.moneyfarm.ds.composables.TradingBreakdownSliceDividerPreview (TradingBreakdownSlice.kt:117)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TradingBreakdownSliceKt.INSTANCE.getLambda$583567335$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingBreakdownSliceDividerPreview$lambda$12;
                    TradingBreakdownSliceDividerPreview$lambda$12 = TradingBreakdownSliceKt.TradingBreakdownSliceDividerPreview$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingBreakdownSliceDividerPreview$lambda$12;
                }
            });
        }
    }

    public static final void TradingBreakdownSliceCenterPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(787642479);
        ComposerKt.sourceInformation(startRestartGroup, "C(TradingBreakdownSliceCenterPreview)128@5114L277:TradingBreakdownSlice.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(787642479, i, -1, "com.moneyfarm.ds.composables.TradingBreakdownSliceCenterPreview (TradingBreakdownSlice.kt:128)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TradingBreakdownSliceKt.INSTANCE.getLambda$997533043$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingBreakdownSliceCenterPreview$lambda$13;
                    TradingBreakdownSliceCenterPreview$lambda$13 = TradingBreakdownSliceKt.TradingBreakdownSliceCenterPreview$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingBreakdownSliceCenterPreview$lambda$13;
                }
            });
        }
    }

    public static final void TradingBreakdownSliceTopPreview(@PreviewParameter(provider = TradingBreakdownSliceTextStylePreviewParamProvider.class) final TradingBreakdownSliceTextStyle titleStyle, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(titleStyle, "titleStyle");
        Composer startRestartGroup = composer.startRestartGroup(-1066585287);
        ComposerKt.sourceInformation(startRestartGroup, "C(TradingBreakdownSliceTopPreview)N(titleStyle)150@6077L263,150@6062L278:TradingBreakdownSlice.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(titleStyle) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1066585287, i2, -1, "com.moneyfarm.ds.composables.TradingBreakdownSliceTopPreview (TradingBreakdownSlice.kt:150)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-135625803, true, new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingBreakdownSliceTopPreview$lambda$15;
                    TradingBreakdownSliceTopPreview$lambda$15 = TradingBreakdownSliceKt.TradingBreakdownSliceTopPreview$lambda$15(TradingBreakdownSliceTextStyle.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingBreakdownSliceTopPreview$lambda$15;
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingBreakdownSliceTopPreview$lambda$16;
                    TradingBreakdownSliceTopPreview$lambda$16 = TradingBreakdownSliceKt.TradingBreakdownSliceTopPreview$lambda$16(TradingBreakdownSliceTextStyle.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingBreakdownSliceTopPreview$lambda$16;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSliceTopPreview$lambda$15(final TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C151@6091L247,151@6083L255:TradingBreakdownSlice.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-135625803, i, -1, "com.moneyfarm.ds.composables.TradingBreakdownSliceTopPreview.<anonymous> (TradingBreakdownSlice.kt:151)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1164463353, true, new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingBreakdownSliceTopPreview$lambda$15$lambda$14;
                    TradingBreakdownSliceTopPreview$lambda$15$lambda$14 = TradingBreakdownSliceKt.TradingBreakdownSliceTopPreview$lambda$15$lambda$14(TradingBreakdownSliceTextStyle.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingBreakdownSliceTopPreview$lambda$15$lambda$14;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSliceTopPreview$lambda$15$lambda$14(TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C152@6101L231:TradingBreakdownSlice.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1164463353, i, -1, "com.moneyfarm.ds.composables.TradingBreakdownSliceTopPreview.<anonymous>.<anonymous> (TradingBreakdownSlice.kt:152)");
            }
            TradingBreakdownSlice(ComposableSingletons$TradingBreakdownSliceKt.INSTANCE.m11961getLambda$673128896$designSystem_playStoreRelease(), ComposableSingletons$TradingBreakdownSliceKt.INSTANCE.m11962getLambda$809156193$designSystem_playStoreRelease(), PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), null, true, false, tradingBreakdownSliceTextStyle, null, composer, 25014, 168);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void TradingBreakdownSliceBottomPreview(@PreviewParameter(provider = TradingBreakdownSliceTextStylePreviewParamProvider.class) final TradingBreakdownSliceTextStyle valueStyle, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(valueStyle, "valueStyle");
        Composer startRestartGroup = composer.startRestartGroup(-284059305);
        ComposerKt.sourceInformation(startRestartGroup, "C(TradingBreakdownSliceBottomPreview)N(valueStyle)165@6652L266,165@6637L281:TradingBreakdownSlice.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(valueStyle) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-284059305, i2, -1, "com.moneyfarm.ds.composables.TradingBreakdownSliceBottomPreview (TradingBreakdownSlice.kt:165)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1326098267, true, new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingBreakdownSliceBottomPreview$lambda$18;
                    TradingBreakdownSliceBottomPreview$lambda$18 = TradingBreakdownSliceKt.TradingBreakdownSliceBottomPreview$lambda$18(TradingBreakdownSliceTextStyle.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingBreakdownSliceBottomPreview$lambda$18;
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingBreakdownSliceBottomPreview$lambda$19;
                    TradingBreakdownSliceBottomPreview$lambda$19 = TradingBreakdownSliceKt.TradingBreakdownSliceBottomPreview$lambda$19(TradingBreakdownSliceTextStyle.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingBreakdownSliceBottomPreview$lambda$19;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSliceBottomPreview$lambda$18(final TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C166@6666L250,166@6658L258:TradingBreakdownSlice.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1326098267, i, -1, "com.moneyfarm.ds.composables.TradingBreakdownSliceBottomPreview.<anonymous> (TradingBreakdownSlice.kt:166)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(267069335, true, new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingBreakdownSliceBottomPreview$lambda$18$lambda$17;
                    TradingBreakdownSliceBottomPreview$lambda$18$lambda$17 = TradingBreakdownSliceKt.TradingBreakdownSliceBottomPreview$lambda$18$lambda$17(TradingBreakdownSliceTextStyle.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingBreakdownSliceBottomPreview$lambda$18$lambda$17;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSliceBottomPreview$lambda$18$lambda$17(TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C167@6676L234:TradingBreakdownSlice.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(267069335, i, -1, "com.moneyfarm.ds.composables.TradingBreakdownSliceBottomPreview.<anonymous>.<anonymous> (TradingBreakdownSlice.kt:167)");
            }
            TradingBreakdownSlice(ComposableSingletons$TradingBreakdownSliceKt.INSTANCE.getLambda$209534192$designSystem_playStoreRelease(), ComposableSingletons$TradingBreakdownSliceKt.INSTANCE.m11958getLambda$2025510607$designSystem_playStoreRelease(), PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), null, false, true, null, tradingBreakdownSliceTextStyle, composer, 197046, 88);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void TradingBreakdownSliceSinglePreview(@PreviewParameter(provider = TradingBreakdownSliceTextStylePreviewParamProvider.class) final TradingBreakdownSliceTextStyle style, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(style, "style");
        Composer startRestartGroup = composer.startRestartGroup(-1023137996);
        ComposerKt.sourceInformation(startRestartGroup, "C(TradingBreakdownSliceSinglePreview)N(style)183@7235L319,183@7220L334:TradingBreakdownSlice.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(style) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1023137996, i2, -1, "com.moneyfarm.ds.composables.TradingBreakdownSliceSinglePreview (TradingBreakdownSlice.kt:183)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(587019576, true, new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingBreakdownSliceSinglePreview$lambda$21;
                    TradingBreakdownSliceSinglePreview$lambda$21 = TradingBreakdownSliceKt.TradingBreakdownSliceSinglePreview$lambda$21(TradingBreakdownSliceTextStyle.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingBreakdownSliceSinglePreview$lambda$21;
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingBreakdownSliceSinglePreview$lambda$22;
                    TradingBreakdownSliceSinglePreview$lambda$22 = TradingBreakdownSliceKt.TradingBreakdownSliceSinglePreview$lambda$22(TradingBreakdownSliceTextStyle.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingBreakdownSliceSinglePreview$lambda$22;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSliceSinglePreview$lambda$21(final TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C184@7249L303,184@7241L311:TradingBreakdownSlice.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(587019576, i, -1, "com.moneyfarm.ds.composables.TradingBreakdownSliceSinglePreview.<anonymous> (TradingBreakdownSlice.kt:184)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-472009356, true, new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingBreakdownSliceSinglePreview$lambda$21$lambda$20;
                    TradingBreakdownSliceSinglePreview$lambda$21$lambda$20 = TradingBreakdownSliceKt.TradingBreakdownSliceSinglePreview$lambda$21$lambda$20(TradingBreakdownSliceTextStyle.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingBreakdownSliceSinglePreview$lambda$21$lambda$20;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSliceSinglePreview$lambda$21$lambda$20(TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C185@7259L287:TradingBreakdownSlice.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-472009356, i, -1, "com.moneyfarm.ds.composables.TradingBreakdownSliceSinglePreview.<anonymous>.<anonymous> (TradingBreakdownSlice.kt:185)");
            }
            TradingBreakdownSlice(ComposableSingletons$TradingBreakdownSliceKt.INSTANCE.m11959getLambda$529544499$designSystem_playStoreRelease(), ComposableSingletons$TradingBreakdownSliceKt.INSTANCE.getLambda$1530377998$designSystem_playStoreRelease(), PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), null, true, true, tradingBreakdownSliceTextStyle, tradingBreakdownSliceTextStyle, composer, 221622, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
