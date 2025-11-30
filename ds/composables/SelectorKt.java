package com.moneyfarm.ds.composables;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.CardStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.rudderstack.android.sdk.core.ReportManager;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Selector.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aA\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\f\u001a \u0010\r\u001a\u00020\u00012\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u000fH\u0003¢\u0006\u0002\u0010\u0010\u001a!\u0010\u0011\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u0015\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u0016\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u0017\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0014¨\u0006\u001a"}, d2 = {"Selector", "", "text", "", "withChevron", "Lcom/moneyfarm/ds/composables/SelectorChevron;", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Lcom/moneyfarm/ds/composables/SelectorChevron;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Preview", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SelectorContent", "(Lcom/moneyfarm/ds/composables/SelectorChevron;ZLandroidx/compose/runtime/Composer;II)V", "SelectorEnabledWithChevronPreview", "(Landroidx/compose/runtime/Composer;I)V", "SelectorDisabledWithChevronPreview", "SelectorEnabledWithChevronDownPreview", "SelectorDisabledWithChevronDownPreview", "SelectorEnabledWithoutChevronPreview", "SelectorDisabledWithoutChevronPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SelectorKt {

    /* compiled from: Selector.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SelectorChevron.values().length];
            try {
                iArr[SelectorChevron.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelectorChevron.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelectorChevron.Down.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$7(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Selector$lambda$3(String str, SelectorChevron selectorChevron, boolean z, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Selector(str, selectorChevron, z, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectorContent$lambda$10(SelectorChevron selectorChevron, boolean z, int i, int i2, Composer composer, int i3) {
        SelectorContent(selectorChevron, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectorDisabledWithChevronDownPreview$lambda$14(int i, Composer composer, int i2) {
        SelectorDisabledWithChevronDownPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectorDisabledWithChevronPreview$lambda$12(int i, Composer composer, int i2) {
        SelectorDisabledWithChevronPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectorDisabledWithoutChevronPreview$lambda$16(int i, Composer composer, int i2) {
        SelectorDisabledWithoutChevronPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectorEnabledWithChevronDownPreview$lambda$13(int i, Composer composer, int i2) {
        SelectorEnabledWithChevronDownPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectorEnabledWithChevronPreview$lambda$11(int i, Composer composer, int i2) {
        SelectorEnabledWithChevronPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectorEnabledWithoutChevronPreview$lambda$15(int i, Composer composer, int i2) {
        SelectorEnabledWithoutChevronPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Selector(final String text, SelectorChevron selectorChevron, boolean z, final Function0<Unit> onClick, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        Modifier modifier2;
        final SelectorChevron selectorChevron2;
        final boolean z3;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(2112865608);
        ComposerKt.sourceInformation(startRestartGroup, "C(Selector)N(text,withChevron,enabled,onClick,modifier)30@1235L1292,26@1117L1410:Selector.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(selectorChevron == null ? -1 : selectorChevron.ordinal()) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            z2 = z;
            i3 |= startRestartGroup.changed(z2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(onClick) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                modifier2 = modifier;
                i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
                if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    selectorChevron2 = selectorChevron;
                    z3 = z2;
                    modifier3 = modifier2;
                } else {
                    final SelectorChevron selectorChevron3 = i5 != 0 ? SelectorChevron.Right : selectorChevron;
                    final boolean z4 = i6 != 0 ? true : z2;
                    Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2112865608, i3, -1, "com.moneyfarm.ds.composables.Selector (Selector.kt:25)");
                    }
                    CardSimpleKt.CardSimple(companion, CardBorder.Default.INSTANCE, CardStyle.Surface.INSTANCE, ComposableLambdaKt.rememberComposableLambda(-285960390, true, new Function2() { // from class: com.moneyfarm.ds.composables.SelectorKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Selector$lambda$2;
                            Selector$lambda$2 = SelectorKt.Selector$lambda$2(z4, onClick, text, selectorChevron3, (Composer) obj, ((Integer) obj2).intValue());
                            return Selector$lambda$2;
                        }
                    }, startRestartGroup, 54), startRestartGroup, ((i3 >> 12) & 14) | 3504, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    selectorChevron2 = selectorChevron3;
                    modifier3 = companion;
                    z3 = z4;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectorKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Selector$lambda$3;
                            Selector$lambda$3 = SelectorKt.Selector$lambda$3(text, selectorChevron2, z3, onClick, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return Selector$lambda$3;
                        }
                    });
                    return;
                }
                return;
            }
            modifier2 = modifier;
            if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        modifier2 = modifier;
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Selector$lambda$2(boolean z, Function0 function0, String str, SelectorChevron selectorChevron, Composer composer, int i) {
        Modifier.Companion m687clickableoSLSa3U$default;
        ComposerKt.sourceInformation(composer, "C31@1245L1276:Selector.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-285960390, i, -1, "com.moneyfarm.ds.composables.Selector.<anonymous> (Selector.kt:31)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            if (!z) {
                m687clickableoSLSa3U$default = companion;
            } else {
                m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(companion, false, null, null, null, function0, 15, null);
            }
            Modifier alpha = AlphaKt.alpha(PaddingKt.m1222paddingVpY3zN4(m687clickableoSLSa3U$default, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM()), z ? 1.0f : 0.5f);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, alpha);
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
            ComposerKt.sourceInformationMarkerStart(composer, 539598599, "C50@1963L6,51@2029L10,47@1841L218:Selector.kt#o4hur0");
            TextKt.m2626Text4IGK_g(str, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getBody1(), composer, 0, 0, 65528);
            Composer composer2 = composer;
            int i2 = WhenMappings.$EnumSwitchMapping$0[selectorChevron.ordinal()];
            if (i2 == 1) {
                composer2.startReplaceGroup(1818530434);
                composer2.endReplaceGroup();
            } else if (i2 == 2) {
                composer2.startReplaceGroup(1818531936);
                ComposerKt.sourceInformation(composer2, "56@2180L34");
                ChevronKt.m11403ChevronFNF3uiM(null, null, 0L, composer2, 6, 6);
                composer2.endReplaceGroup();
            } else {
                if (i2 != 3) {
                    composer2.startReplaceGroup(1818528916);
                    composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer2.startReplaceGroup(1818534544);
                ComposerKt.sourceInformation(composer2, "61@2446L6,57@2255L242");
                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("arrow-down-01"), null, AccessibilityUtilsKt.autoRtl(Modifier.INSTANCE), MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer, 432, 48);
                composer2 = composer;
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

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1758758486);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)70@2617L140,70@2602L155:Selector.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1758758486, i2, -1, "com.moneyfarm.ds.composables.Preview (Selector.kt:69)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1163014694, true, new Function2() { // from class: com.moneyfarm.ds.composables.SelectorKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$6;
                    Preview$lambda$6 = SelectorKt.Preview$lambda$6(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$6;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectorKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$7;
                    Preview$lambda$7 = SelectorKt.Preview$lambda$7(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$7;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$6(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@2635L116,71@2627L124:Selector.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1163014694, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous> (Selector.kt:71)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-2048322710, true, new Function2() { // from class: com.moneyfarm.ds.composables.SelectorKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$6$lambda$5;
                    Preview$lambda$6$lambda$5 = SelectorKt.Preview$lambda$6$lambda$5(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$6$lambda$5(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C72@2649L92:Selector.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2048322710, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous>.<anonymous> (Selector.kt:72)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 474990826, "C73@2718L9:Selector.kt#o4hur0");
            function2.invoke(composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void SelectorContent(final SelectorChevron selectorChevron, final boolean z, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(-958994165);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectorContent)N(withChevron,enabled)86@3019L2,82@2897L130:Selector.kt#o4hur0");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(selectorChevron == null ? -1 : selectorChevron.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                selectorChevron = SelectorChevron.Right;
            }
            boolean z2 = i5 != 0 ? true : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-958994165, i3, -1, "com.moneyfarm.ds.composables.SelectorContent (Selector.kt:81)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1824584333, "CC(remember):Selector.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.SelectorKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i6 = i3 << 3;
            SelectorChevron selectorChevron2 = selectorChevron;
            Selector("Selector text", selectorChevron2, z2, function0, null, startRestartGroup, (i6 & b.p) | 3078 | (i6 & 896), 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            selectorChevron = selectorChevron2;
            z = z2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectorKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectorContent$lambda$10;
                    SelectorContent$lambda$10 = SelectorKt.SelectorContent$lambda$10(SelectorChevron.this, z, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectorContent$lambda$10;
                }
            });
        }
    }

    public static final void SelectorEnabledWithChevronPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(456180870);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectorEnabledWithChevronPreview)94@3184L41:Selector.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(456180870, i, -1, "com.moneyfarm.ds.composables.SelectorEnabledWithChevronPreview (Selector.kt:93)");
            }
            Preview(ComposableSingletons$SelectorKt.INSTANCE.m11831getLambda$490705821$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectorKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectorEnabledWithChevronPreview$lambda$11;
                    SelectorEnabledWithChevronPreview$lambda$11 = SelectorKt.SelectorEnabledWithChevronPreview$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectorEnabledWithChevronPreview$lambda$11;
                }
            });
        }
    }

    public static final void SelectorDisabledWithChevronPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(602218107);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectorDisabledWithChevronPreview)103@3383L78:Selector.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(602218107, i, -1, "com.moneyfarm.ds.composables.SelectorDisabledWithChevronPreview (Selector.kt:102)");
            }
            Preview(ComposableSingletons$SelectorKt.INSTANCE.getLambda$1313501758$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectorKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectorDisabledWithChevronPreview$lambda$12;
                    SelectorDisabledWithChevronPreview$lambda$12 = SelectorKt.SelectorDisabledWithChevronPreview$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectorDisabledWithChevronPreview$lambda$12;
                }
            });
        }
    }

    public static final void SelectorEnabledWithChevronDownPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-388951036);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectorEnabledWithChevronDownPreview)114@3622L97:Selector.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-388951036, i, -1, "com.moneyfarm.ds.composables.SelectorEnabledWithChevronDownPreview (Selector.kt:113)");
            }
            Preview(ComposableSingletons$SelectorKt.INSTANCE.m11829getLambda$1906342559$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectorKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectorEnabledWithChevronDownPreview$lambda$13;
                    SelectorEnabledWithChevronDownPreview$lambda$13 = SelectorKt.SelectorEnabledWithChevronDownPreview$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectorEnabledWithChevronDownPreview$lambda$13;
                }
            });
        }
    }

    public static final void SelectorDisabledWithChevronDownPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1798138745);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectorDisabledWithChevronDownPreview)125@3881L126:Selector.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1798138745, i, -1, "com.moneyfarm.ds.composables.SelectorDisabledWithChevronDownPreview (Selector.kt:124)");
            }
            Preview(ComposableSingletons$SelectorKt.INSTANCE.getLambda$2003641788$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectorKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectorDisabledWithChevronDownPreview$lambda$14;
                    SelectorDisabledWithChevronDownPreview$lambda$14 = SelectorKt.SelectorDisabledWithChevronDownPreview$lambda$14(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectorDisabledWithChevronDownPreview$lambda$14;
                }
            });
        }
    }

    public static final void SelectorEnabledWithoutChevronPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1628676192);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectorEnabledWithoutChevronPreview)137@4167L97:Selector.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1628676192, i, -1, "com.moneyfarm.ds.composables.SelectorEnabledWithoutChevronPreview (Selector.kt:136)");
            }
            Preview(ComposableSingletons$SelectorKt.INSTANCE.m11830getLambda$2022502557$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectorKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectorEnabledWithoutChevronPreview$lambda$15;
                    SelectorEnabledWithoutChevronPreview$lambda$15 = SelectorKt.SelectorEnabledWithoutChevronPreview$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectorEnabledWithoutChevronPreview$lambda$15;
                }
            });
        }
    }

    public static final void SelectorDisabledWithoutChevronPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1422132811);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectorDisabledWithoutChevronPreview)148@4425L126:Selector.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1422132811, i, -1, "com.moneyfarm.ds.composables.SelectorDisabledWithoutChevronPreview (Selector.kt:147)");
            }
            Preview(ComposableSingletons$SelectorKt.INSTANCE.m11832getLambda$95258712$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectorKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectorDisabledWithoutChevronPreview$lambda$16;
                    SelectorDisabledWithoutChevronPreview$lambda$16 = SelectorKt.SelectorDisabledWithoutChevronPreview$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectorDisabledWithoutChevronPreview$lambda$16;
                }
            });
        }
    }
}
