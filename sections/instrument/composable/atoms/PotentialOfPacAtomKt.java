package com.moneyfarm.sections.instrument.composable.atoms;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.ListItemKt;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.SliceModifierKt;
import com.moneyfarm.ds.composables.models.ButtonIcon;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PotentialOfPacAtom.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"PotentialOfPacAtom", "", "modifier", "Landroidx/compose/ui/Modifier;", "projectionValue", "", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PotentialOfPacAtomPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PotentialOfPacAtomKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPacAtom$lambda$8(Modifier modifier, String str, Function0 function0, int i, int i2, Composer composer, int i3) {
        PotentialOfPacAtom(modifier, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPacAtomPreview$lambda$9(int i, Composer composer, int i2) {
        PotentialOfPacAtomPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PotentialOfPacAtom(Modifier modifier, final String projectionValue, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Intrinsics.checkNotNullParameter(projectionValue, "projectionValue");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(783934769);
        ComposerKt.sourceInformation(startRestartGroup, "C(PotentialOfPacAtom)N(modifier,projectionValue,onClick)30@1353L7,31@1394L1964,31@1365L1993:PotentialOfPacAtom.kt#4ltmz1");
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
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(projectionValue) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onClick) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(783934769, i3, -1, "com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtom (PotentialOfPacAtom.kt:29)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            SurfaceKt.m2553SurfaceFjzlyU(modifier2, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(16723053, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtomKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PotentialOfPacAtom$lambda$7;
                    PotentialOfPacAtom$lambda$7 = PotentialOfPacAtomKt.PotentialOfPacAtom$lambda$7(Function0.this, smithersContext, projectionValue, (Composer) obj, ((Integer) obj2).intValue());
                    return PotentialOfPacAtom$lambda$7;
                }
            }, startRestartGroup, 54), startRestartGroup, (i3 & 14) | 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier3 = modifier2;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtomKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PotentialOfPacAtom$lambda$8;
                    PotentialOfPacAtom$lambda$8 = PotentialOfPacAtomKt.PotentialOfPacAtom$lambda$8(Modifier.this, projectionValue, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return PotentialOfPacAtom$lambda$8;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPacAtom$lambda$7(final Function0 function0, final SmithersContext smithersContext, final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C32@1404L1948:PotentialOfPacAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(16723053, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtom.<anonymous> (PotentialOfPacAtom.kt:32)");
            }
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 0);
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
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2051754255, "C35@1556L46,46@2068L489,38@1713L329,56@2589L643,33@1489L1757,69@3259L83:PotentialOfPacAtom.kt#4ltmz1");
            ListItemKt.ListItem(ComposableLambdaKt.rememberComposableLambda(-943405927, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtomKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PotentialOfPacAtom$lambda$7$lambda$6$lambda$1;
                    PotentialOfPacAtom$lambda$7$lambda$6$lambda$1 = PotentialOfPacAtomKt.PotentialOfPacAtom$lambda$7$lambda$6$lambda$1(SmithersContext.this, str, (Composer) obj, ((Integer) obj2).intValue());
                    return PotentialOfPacAtom$lambda$7$lambda$6$lambda$1;
                }
            }, composer, 54), ClickableKt.m687clickableoSLSa3U$default(SizeKt.fillMaxWidth$default(SliceModifierKt.m12157sliceBackground83Szm6w(Modifier.INSTANCE, true, true, 0.0f, 0L, 0L, null, composer, 438, 60), 0.0f, 1, null), false, null, null, null, function0, 15, null), null, null, ComposableLambdaKt.rememberComposableLambda(1724809581, true, new Function3() { // from class: com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtomKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PotentialOfPacAtom$lambda$7$lambda$6$lambda$3;
                    PotentialOfPacAtom$lambda$7$lambda$6$lambda$3 = PotentialOfPacAtomKt.PotentialOfPacAtom$lambda$7$lambda$6$lambda$3(SmithersContext.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PotentialOfPacAtom$lambda$7$lambda$6$lambda$3;
                }
            }, composer, 54), ComposableLambdaKt.rememberComposableLambda(1553970124, true, new Function3() { // from class: com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtomKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PotentialOfPacAtom$lambda$7$lambda$6$lambda$5;
                    PotentialOfPacAtom$lambda$7$lambda$6$lambda$5 = PotentialOfPacAtomKt.PotentialOfPacAtom$lambda$7$lambda$6$lambda$5(SmithersContext.this, function0, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PotentialOfPacAtom$lambda$7$lambda$6$lambda$5;
                }
            }, composer, 54), null, false, composer, 221190, 204);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15245getPortfolioAssetsInstrumentPotentialPacTermsJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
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
    public static final Unit PotentialOfPacAtom$lambda$7$lambda$6$lambda$3(final SmithersContext smithersContext, RowScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C42@1900L124,39@1741L283:PotentialOfPacAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1724809581, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtom.<anonymous>.<anonymous>.<anonymous> (PotentialOfPacAtom.kt:39)");
            }
            MfTag.INSTANCE.WithText(MfTag.Style.Info, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), null, ComposableLambdaKt.rememberComposableLambda(-624379440, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtomKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PotentialOfPacAtom$lambda$7$lambda$6$lambda$3$lambda$2;
                    PotentialOfPacAtom$lambda$7$lambda$6$lambda$3$lambda$2 = PotentialOfPacAtomKt.PotentialOfPacAtom$lambda$7$lambda$6$lambda$3$lambda$2(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PotentialOfPacAtom$lambda$7$lambda$6$lambda$3$lambda$2;
                }
            }, composer, 54), composer, (MfTag.$stable << 12) | 3078, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPacAtom$lambda$7$lambda$6$lambda$3$lambda$2(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C43@1926L76:PotentialOfPacAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-624379440, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtom.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PotentialOfPacAtom.kt:43)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15246getPortfolioAssetsInstrumentPotentialPacTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPacAtom$lambda$7$lambda$6$lambda$1(final SmithersContext smithersContext, final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C48@2179L10,49@2219L320,47@2090L449:PotentialOfPacAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-943405927, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtom.<anonymous>.<anonymous>.<anonymous> (PotentialOfPacAtom.kt:47)");
            }
            CompositionLocalKt.CompositionLocalProvider(TextKt.getLocalTextStyle().provides(MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2()), ComposableLambdaKt.rememberComposableLambda(390875097, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtomKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PotentialOfPacAtom$lambda$7$lambda$6$lambda$1$lambda$0;
                    PotentialOfPacAtom$lambda$7$lambda$6$lambda$1$lambda$0 = PotentialOfPacAtomKt.PotentialOfPacAtom$lambda$7$lambda$6$lambda$1$lambda$0(SmithersContext.this, str, (Composer) obj, ((Integer) obj2).intValue());
                    return PotentialOfPacAtom$lambda$7$lambda$6$lambda$1$lambda$0;
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPacAtom$lambda$7$lambda$6$lambda$1$lambda$0(SmithersContext smithersContext, String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C50@2245L272:PotentialOfPacAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(390875097, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtom.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PotentialOfPacAtom.kt:50)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15243getPortfolioAssetsInstrumentPotentialPacDescriptionJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, str)), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPacAtom$lambda$7$lambda$6$lambda$5(SmithersContext smithersContext, Function0 function0, RowScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C57@2611L603:PotentialOfPacAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1553970124, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtom.<anonymous>.<anonymous>.<anonymous> (PotentialOfPacAtom.kt:57)");
            }
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 5, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1225paddingqDBjuR0$default);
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
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1743625915, "C64@2940L78,65@3043L149:PotentialOfPacAtom.kt#4ltmz1");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15242getPortfolioAssetsInstrumentPotentialPacContentJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            LinkSimpleKt.m12065LinkSimple64BRcE(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15244getPortfolioAssetsInstrumentPotentialPacLinkJxLJQgU(), new MfSParam[0]), null, 0, null, null, null, new ButtonIcon.Right(HugeIcons.INSTANCE.getIcon("arrow-right-02")), false, function0, composer, ButtonIcon.Right.$stable << 18, 190);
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

    public static final void PotentialOfPacAtomPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1382831525);
        ComposerKt.sourceInformation(startRestartGroup, "C(PotentialOfPacAtomPreview)77@3445L102:PotentialOfPacAtom.kt#4ltmz1");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1382831525, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtomPreview (PotentialOfPacAtom.kt:77)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$PotentialOfPacAtomKt.INSTANCE.getLambda$1609884255$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.PotentialOfPacAtomKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PotentialOfPacAtomPreview$lambda$9;
                    PotentialOfPacAtomPreview$lambda$9 = PotentialOfPacAtomKt.PotentialOfPacAtomPreview$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PotentialOfPacAtomPreview$lambda$9;
                }
            });
        }
    }
}
