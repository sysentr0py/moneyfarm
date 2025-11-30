package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TOEmptyScreen.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a)\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0005\u001a\r\u0010\u0006\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"TOEmptyScreen", "", "addNewTransfer", "Lkotlin/Function0;", "goToDashboard", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TOEmptyScreen_Preview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOEmptyScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOEmptyScreen$lambda$6(Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        TOEmptyScreen(function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOEmptyScreen_Preview$lambda$7(int i, Composer composer, int i2) {
        TOEmptyScreen_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TOEmptyScreen(final Function0<Unit> addNewTransfer, final Function0<Unit> goToDashboard, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(addNewTransfer, "addNewTransfer");
        Intrinsics.checkNotNullParameter(goToDashboard, "goToDashboard");
        Composer startRestartGroup = composer.startRestartGroup(47831703);
        ComposerKt.sourceInformation(startRestartGroup, "C(TOEmptyScreen)N(addNewTransfer,goToDashboard)22@933L7,24@946L1164:TOEmptyScreen.kt#mooe5n");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(addNewTransfer) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(goToDashboard) ? 32 : 16;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(47831703, i3, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOEmptyScreen (TOEmptyScreen.kt:21)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1082594440, "C28@1054L1050:TOEmptyScreen.kt#mooe5n");
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 190455393, "C39@1808L72,29@1127L807,45@2047L47,45@1947L147:TOEmptyScreen.kt#mooe5n");
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14818getPensionTransferTransferOnlyPageReviewEmptyTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14817getPensionTransferTransferOnlyPageReviewEmptyMarkdownJxLJQgU(), new MfSParam[0]);
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("arrow-data-transfer-horizontal");
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14816getPensionTransferTransferOnlyPageReviewEmptyCtaJxLJQgU(), new MfSParam[0]);
            EmptyStateData.Cta.Style style = EmptyStateData.Cta.Style.ButtonPrimary;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -270930045, "CC(remember):TOEmptyScreen.kt#9igjgp");
            boolean z = (i3 & 14) == 4;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOEmptyScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TOEmptyScreen$lambda$5$lambda$4$lambda$1$lambda$0;
                        TOEmptyScreen$lambda$5$lambda$4$lambda$1$lambda$0 = TOEmptyScreenKt.TOEmptyScreen$lambda$5$lambda$4$lambda$1$lambda$0(Function0.this);
                        return TOEmptyScreen$lambda$5$lambda$4$lambda$1$lambda$0;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Generic(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, icon, new EmptyStateData.Cta(mo10998smithersCeaDx_A3, style, (Function0) rememberedValue), 1, null), m1221padding3ABfNKs, 0, startRestartGroup, EmptyStateData.Generic.$stable, 4);
            String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14600x27f9bb17(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -270922422, "CC(remember):TOEmptyScreen.kt#9igjgp");
            boolean z2 = (i3 & b.p) == 32;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOEmptyScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TOEmptyScreen$lambda$5$lambda$4$lambda$3$lambda$2;
                        TOEmptyScreen$lambda$5$lambda$4$lambda$3$lambda$2 = TOEmptyScreenKt.TOEmptyScreen$lambda$5$lambda$4$lambda$3$lambda$2(Function0.this);
                        return TOEmptyScreen$lambda$5$lambda$4$lambda$3$lambda$2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A4, null, 0, null, null, null, null, false, (Function0) rememberedValue2, startRestartGroup, 0, 254);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOEmptyScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TOEmptyScreen$lambda$6;
                    TOEmptyScreen$lambda$6 = TOEmptyScreenKt.TOEmptyScreen$lambda$6(Function0.this, goToDashboard, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TOEmptyScreen$lambda$6;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOEmptyScreen$lambda$5$lambda$4$lambda$1$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOEmptyScreen$lambda$5$lambda$4$lambda$3$lambda$2(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void TOEmptyScreen_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-645790956);
        ComposerKt.sourceInformation(startRestartGroup, "C(TOEmptyScreen_Preview)56@2219L119:TOEmptyScreen.kt#mooe5n");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-645790956, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOEmptyScreen_Preview (TOEmptyScreen.kt:55)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$TOEmptyScreenKt.INSTANCE.m20149getLambda$356839881$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOEmptyScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TOEmptyScreen_Preview$lambda$7;
                    TOEmptyScreen_Preview$lambda$7 = TOEmptyScreenKt.TOEmptyScreen_Preview$lambda$7(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TOEmptyScreen_Preview$lambda$7;
                }
            });
        }
    }
}
