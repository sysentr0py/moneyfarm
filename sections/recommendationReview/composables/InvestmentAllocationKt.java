package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.SwitchDefaults;
import androidx.compose.material.SwitchKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvestmentAllocation.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aO\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\u000b\u001a \u0010\f\u001a\u00020\u00012\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u000eH\u0003¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0012\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011¨\u0006\u0015"}, d2 = {"InvestmentAllocation", "", "modifier", "Landroidx/compose/ui/Modifier;", "checked", "", "onInfoClick", "Lkotlin/Function0;", "onCheckedChange", "Lkotlin/Function1;", "onCardClick", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Preview", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "InvestmentAllocationCheckedContent", "(Landroidx/compose/runtime/Composer;I)V", "InvestmentAllocationCheckedPreview", "InvestmentAllocationUncheckedContent", "InvestmentAllocationUncheckedPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InvestmentAllocationKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentAllocation$lambda$6(Modifier modifier, boolean z, Function0 function0, Function1 function1, Function0 function02, int i, int i2, Composer composer, int i3) {
        InvestmentAllocation(modifier, z, function0, function1, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentAllocationCheckedContent$lambda$17(int i, Composer composer, int i2) {
        InvestmentAllocationCheckedContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentAllocationCheckedPreview$lambda$18(int i, Composer composer, int i2) {
        InvestmentAllocationCheckedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentAllocationUncheckedContent$lambda$25(int i, Composer composer, int i2) {
        InvestmentAllocationUncheckedContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentAllocationUncheckedPreview$lambda$26(int i, Composer composer, int i2) {
        InvestmentAllocationUncheckedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$10(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void InvestmentAllocation(Modifier modifier, final boolean z, final Function0<Unit> onInfoClick, final Function1<? super Boolean, Unit> onCheckedChange, final Function0<Unit> onCardClick, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(onInfoClick, "onInfoClick");
        Intrinsics.checkNotNullParameter(onCheckedChange, "onCheckedChange");
        Intrinsics.checkNotNullParameter(onCardClick, "onCardClick");
        Composer startRestartGroup = composer.startRestartGroup(-229417888);
        ComposerKt.sourceInformation(startRestartGroup, "C(InvestmentAllocation)N(modifier,checked,onInfoClick,onCheckedChange,onCardClick)33@1525L2430,33@1509L2446:InvestmentAllocation.kt#y0m8dg");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onInfoClick) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onCheckedChange) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onCardClick) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-229417888, i3, -1, "com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocation (InvestmentAllocation.kt:32)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1127265920, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InvestmentAllocation$lambda$5;
                    InvestmentAllocation$lambda$5 = InvestmentAllocationKt.InvestmentAllocation$lambda$5(Modifier.this, onCardClick, onInfoClick, z, onCheckedChange, (Composer) obj, ((Integer) obj2).intValue());
                    return InvestmentAllocation$lambda$5;
                }
            }, startRestartGroup, 54), startRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InvestmentAllocation$lambda$6;
                    InvestmentAllocation$lambda$6 = InvestmentAllocationKt.InvestmentAllocation$lambda$6(Modifier.this, z, onInfoClick, onCheckedChange, onCardClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return InvestmentAllocation$lambda$6;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentAllocation$lambda$5(Modifier modifier, final Function0 function0, final Function0 function02, final boolean z, final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C34@1558L7,39@1685L2264,36@1575L2374:InvestmentAllocation.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1127265920, i, -1, "com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocation.<anonymous> (InvestmentAllocation.kt:34)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
            CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-2077848114, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InvestmentAllocation$lambda$5$lambda$4;
                    InvestmentAllocation$lambda$5$lambda$4 = InvestmentAllocationKt.InvestmentAllocation$lambda$5$lambda$4(Function0.this, smithersContext, function02, z, function1, (Composer) obj, ((Integer) obj2).intValue());
                    return InvestmentAllocation$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentAllocation$lambda$5$lambda$4(Function0 function0, SmithersContext smithersContext, final Function0 function02, boolean z, Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C40@1699L2240:InvestmentAllocation.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2077848114, i, -1, "com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocation.<anonymous>.<anonymous> (InvestmentAllocation.kt:40)");
            }
            Modifier m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(Modifier.INSTANCE, false, null, null, null, function0, 15, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m687clickableoSLSa3U$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 608235636, "C54@2323L6,55@2393L10,47@1936L488,62@2604L17,58@2442L650,75@3110L27,82@3448L6,83@3546L6,85@3701L6,86@3801L6,81@3381L526,77@3155L770:InvestmentAllocation.kt#y0m8dg");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15921x2ccdc0f7(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 4, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            Modifier clip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape());
            ComposerKt.sourceInformationMarkerStart(composer, -1365833413, "CC(remember):InvestmentAllocation.kt#9igjgp");
            boolean changed = composer.changed(function02);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit InvestmentAllocation$lambda$5$lambda$4$lambda$3$lambda$1$lambda$0;
                        InvestmentAllocation$lambda$5$lambda$4$lambda$3$lambda$1$lambda$0 = InvestmentAllocationKt.InvestmentAllocation$lambda$5$lambda$4$lambda$3$lambda$1$lambda$0(Function0.this);
                        return InvestmentAllocation$lambda$5$lambda$4$lambda$3$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(ClickableKt.m687clickableoSLSa3U$default(clip, false, null, null, null, (Function0) rememberedValue, 15, null), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1690650897, "C70@2967L6,66@2740L334:InvestmentAllocation.kt#y0m8dg");
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("information-circle"), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), false, 0, composer, HugeIcons.$stable | 48, 48);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
            SwitchKt.Switch(z, function1, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 0.0f, 2, null), false, null, SwitchDefaults.INSTANCE.m2573colorsSQMK_m0(MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAccent().getOnToken().getPrimary().m12375getRegular0d7_KjU(), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getPositive().m12557getRegular0d7_KjU(), 1.0f, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAccent().getOnToken().getPrimary().m12375getRegular0d7_KjU(), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12587getRegular0d7_KjU(), 1.0f, 0L, 0L, 0L, 0L, composer, 196992, SwitchDefaults.$stable, IConstantsKt.PREVIEW_IMAGE_MAX_SIZE), composer, 0, 24);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentAllocation$lambda$5$lambda$4$lambda$3$lambda$1$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-758271746);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)97@4045L140,97@4030L155:InvestmentAllocation.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-758271746, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview (InvestmentAllocation.kt:96)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-578247422, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$9;
                    Preview$lambda$9 = InvestmentAllocationKt.Preview$lambda$9(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$9;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$10;
                    Preview$lambda$10 = InvestmentAllocationKt.Preview$lambda$10(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$9(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C98@4063L116,98@4055L124:InvestmentAllocation.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-578247422, i, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview.<anonymous> (InvestmentAllocation.kt:98)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(886742846, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$9$lambda$8;
                    Preview$lambda$9$lambda$8 = InvestmentAllocationKt.Preview$lambda$9$lambda$8(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$9$lambda$8(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C99@4077L92:InvestmentAllocation.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(886742846, i, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview.<anonymous>.<anonymous> (InvestmentAllocation.kt:99)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 827429858, "C100@4146L9:InvestmentAllocation.kt#y0m8dg");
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

    public static final void InvestmentAllocationCheckedContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1449352374);
        ComposerKt.sourceInformation(startRestartGroup, "C(InvestmentAllocationCheckedContent)112@4379L2,113@4409L2,114@4418L2,109@4267L153:InvestmentAllocation.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1449352374, i, -1, "com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationCheckedContent (InvestmentAllocation.kt:108)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1258233592, "CC(remember):InvestmentAllocation.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda15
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1258234552, "CC(remember):InvestmentAllocation.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvestmentAllocationCheckedContent$lambda$14$lambda$13;
                        InvestmentAllocationCheckedContent$lambda$14$lambda$13 = InvestmentAllocationKt.InvestmentAllocationCheckedContent$lambda$14$lambda$13(((Boolean) obj).booleanValue());
                        return InvestmentAllocationCheckedContent$lambda$14$lambda$13;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1258234840, "CC(remember):InvestmentAllocation.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            InvestmentAllocation(fillMaxWidth$default, true, function0, function1, (Function0) rememberedValue3, startRestartGroup, 28086, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InvestmentAllocationCheckedContent$lambda$17;
                    InvestmentAllocationCheckedContent$lambda$17 = InvestmentAllocationKt.InvestmentAllocationCheckedContent$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InvestmentAllocationCheckedContent$lambda$17;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentAllocationCheckedContent$lambda$14$lambda$13(boolean z) {
        return Unit.INSTANCE;
    }

    public static final void InvestmentAllocationCheckedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1604352903);
        ComposerKt.sourceInformation(startRestartGroup, "C(InvestmentAllocationCheckedPreview)121@4602L60:InvestmentAllocation.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1604352903, i, -1, "com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationCheckedPreview (InvestmentAllocation.kt:120)");
            }
            Preview(ComposableSingletons$InvestmentAllocationKt.INSTANCE.getLambda$243417700$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InvestmentAllocationCheckedPreview$lambda$18;
                    InvestmentAllocationCheckedPreview$lambda$18 = InvestmentAllocationKt.InvestmentAllocationCheckedPreview$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InvestmentAllocationCheckedPreview$lambda$18;
                }
            });
        }
    }

    public static final void InvestmentAllocationUncheckedContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(55543549);
        ComposerKt.sourceInformation(startRestartGroup, "C(InvestmentAllocationUncheckedContent)132@4859L2,133@4889L2,134@4898L2,129@4746L154:InvestmentAllocation.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(55543549, i, -1, "com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationUncheckedContent (InvestmentAllocation.kt:128)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1837749215, "CC(remember):InvestmentAllocation.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda0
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1837750175, "CC(remember):InvestmentAllocation.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvestmentAllocationUncheckedContent$lambda$22$lambda$21;
                        InvestmentAllocationUncheckedContent$lambda$22$lambda$21 = InvestmentAllocationKt.InvestmentAllocationUncheckedContent$lambda$22$lambda$21(((Boolean) obj).booleanValue());
                        return InvestmentAllocationUncheckedContent$lambda$22$lambda$21;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1837750463, "CC(remember):InvestmentAllocation.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            InvestmentAllocation(fillMaxWidth$default, false, function0, function1, (Function0) rememberedValue3, startRestartGroup, 28086, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InvestmentAllocationUncheckedContent$lambda$25;
                    InvestmentAllocationUncheckedContent$lambda$25 = InvestmentAllocationKt.InvestmentAllocationUncheckedContent$lambda$25(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InvestmentAllocationUncheckedContent$lambda$25;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentAllocationUncheckedContent$lambda$22$lambda$21(boolean z) {
        return Unit.INSTANCE;
    }

    public static final void InvestmentAllocationUncheckedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(210544078);
        ComposerKt.sourceInformation(startRestartGroup, "C(InvestmentAllocationUncheckedPreview)141@5084L62:InvestmentAllocation.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(210544078, i, -1, "com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationUncheckedPreview (InvestmentAllocation.kt:140)");
            }
            Preview(ComposableSingletons$InvestmentAllocationKt.INSTANCE.m20675getLambda$1978128021$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentAllocationKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InvestmentAllocationUncheckedPreview$lambda$26;
                    InvestmentAllocationUncheckedPreview$lambda$26 = InvestmentAllocationKt.InvestmentAllocationUncheckedPreview$lambda$26(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InvestmentAllocationUncheckedPreview$lambda$26;
                }
            });
        }
    }
}
