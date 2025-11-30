package com.moneyfarm.sections.account.fundingdetails.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.MenuListItemKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.Platform;
import com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsIntent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FundingDetailsMenuScreen.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\r\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"FundingDetailsMenuScreen", "", "viewModel", "Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsViewModel;", "(Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsViewModel;Landroidx/compose/runtime/Composer;I)V", "FundingDetailsMenuScreenPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FundingDetailsMenuScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsMenuScreen$lambda$15(FundingDetailsViewModel fundingDetailsViewModel, int i, Composer composer, int i2) {
        FundingDetailsMenuScreen(fundingDetailsViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsMenuScreenPreview$lambda$16(int i, Composer composer, int i2) {
        FundingDetailsMenuScreenPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FundingDetailsMenuScreen(final FundingDetailsViewModel fundingDetailsViewModel, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(2111695331);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsMenuScreen)N(viewModel)22@1027L2090:FundingDetailsMenuScreen.kt#13vzuu");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(fundingDetailsViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2111695331, i2, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsMenuScreen (FundingDetailsMenuScreen.kt:22)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1955563333, "C23@1063L7,28@1197L964,24@1075L1086:FundingDetailsMenuScreen.kt#13vzuu");
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            CardSimpleKt.CardSimple(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-2141895813, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsMenuScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsMenuScreen$lambda$14$lambda$7;
                    FundingDetailsMenuScreen$lambda$14$lambda$7 = FundingDetailsMenuScreenKt.FundingDetailsMenuScreen$lambda$14$lambda$7(SmithersContext.this, fundingDetailsViewModel, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsMenuScreen$lambda$14$lambda$7;
                }
            }, startRestartGroup, 54), startRestartGroup, 3120, 4);
            if (smithersContext.currentPlatform() != Platform.UK) {
                startRestartGroup.startReplaceGroup(-1956660331);
            } else {
                startRestartGroup.startReplaceGroup(-1954441847);
                ComposerKt.sourceInformation(startRestartGroup, "59@2420L689,54@2217L892");
                CardSimpleKt.CardSimple(PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(368969152, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsMenuScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit FundingDetailsMenuScreen$lambda$14$lambda$13;
                        FundingDetailsMenuScreen$lambda$14$lambda$13 = FundingDetailsMenuScreenKt.FundingDetailsMenuScreen$lambda$14$lambda$13(SmithersContext.this, fundingDetailsViewModel, (Composer) obj, ((Integer) obj2).intValue());
                        return FundingDetailsMenuScreen$lambda$14$lambda$13;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3120, 4);
            }
            startRestartGroup.endReplaceGroup();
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsMenuScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsMenuScreen$lambda$15;
                    FundingDetailsMenuScreen$lambda$15 = FundingDetailsMenuScreenKt.FundingDetailsMenuScreen$lambda$15(FundingDetailsViewModel.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsMenuScreen$lambda$15;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsMenuScreen$lambda$14$lambda$7(SmithersContext smithersContext, final FundingDetailsViewModel fundingDetailsViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C29@1207L948:FundingDetailsMenuScreen.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2141895813, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsMenuScreen.<anonymous>.<anonymous> (FundingDetailsMenuScreen.kt:29)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1527307543, "C34@1460L99,30@1228L331,41@1757L89,38@1573L273,48@2057L88,45@1860L285:FundingDetailsMenuScreen.kt#13vzuu");
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13880getFundingDetailsSelectionSectionRecurringContributionsJxLJQgU(), new MfSParam[0]);
            Illustration.Icon m11298boximpl = Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("calendar-03")));
            ComposerKt.sourceInformationMarkerStart(composer, -741998040, "CC(remember):FundingDetailsMenuScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(fundingDetailsViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsMenuScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsMenuScreen$lambda$14$lambda$7$lambda$6$lambda$1$lambda$0;
                        FundingDetailsMenuScreen$lambda$14$lambda$7$lambda$6$lambda$1$lambda$0 = FundingDetailsMenuScreenKt.FundingDetailsMenuScreen$lambda$14$lambda$7$lambda$6$lambda$1$lambda$0(FundingDetailsViewModel.this);
                        return FundingDetailsMenuScreen$lambda$14$lambda$7$lambda$6$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MenuListItemKt.MenuListItem(null, m11298boximpl, mo10998smithersCeaDx_A, null, true, (Function0) rememberedValue, composer, 24576, 9);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13878getFundingDetailsSelectionSectionBankAccountsJxLJQgU(), new MfSParam[0]);
            Illustration.Icon m11298boximpl2 = Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("bank")));
            ComposerKt.sourceInformationMarkerStart(composer, -741988546, "CC(remember):FundingDetailsMenuScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(fundingDetailsViewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsMenuScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsMenuScreen$lambda$14$lambda$7$lambda$6$lambda$3$lambda$2;
                        FundingDetailsMenuScreen$lambda$14$lambda$7$lambda$6$lambda$3$lambda$2 = FundingDetailsMenuScreenKt.FundingDetailsMenuScreen$lambda$14$lambda$7$lambda$6$lambda$3$lambda$2(FundingDetailsViewModel.this);
                        return FundingDetailsMenuScreen$lambda$14$lambda$7$lambda$6$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MenuListItemKt.MenuListItem(null, m11298boximpl2, mo10998smithersCeaDx_A2, null, false, (Function0) rememberedValue2, composer, 0, 25);
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13882getFundingDetailsSelectionSectionWithdrawalJxLJQgU(), new MfSParam[0]);
            Illustration.Icon m11298boximpl3 = Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("reverse-withdrawal-01")));
            ComposerKt.sourceInformationMarkerStart(composer, -741978947, "CC(remember):FundingDetailsMenuScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(fundingDetailsViewModel);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsMenuScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsMenuScreen$lambda$14$lambda$7$lambda$6$lambda$5$lambda$4;
                        FundingDetailsMenuScreen$lambda$14$lambda$7$lambda$6$lambda$5$lambda$4 = FundingDetailsMenuScreenKt.FundingDetailsMenuScreen$lambda$14$lambda$7$lambda$6$lambda$5$lambda$4(FundingDetailsViewModel.this);
                        return FundingDetailsMenuScreen$lambda$14$lambda$7$lambda$6$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MenuListItemKt.MenuListItem(null, m11298boximpl3, mo10998smithersCeaDx_A3, null, false, (Function0) rememberedValue3, composer, 0, 25);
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
    public static final Unit FundingDetailsMenuScreen$lambda$14$lambda$7$lambda$6$lambda$1$lambda$0(FundingDetailsViewModel fundingDetailsViewModel) {
        if (fundingDetailsViewModel != null) {
            fundingDetailsViewModel.onIntent(FundingDetailsIntent.GetRecurringContributions.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsMenuScreen$lambda$14$lambda$7$lambda$6$lambda$3$lambda$2(FundingDetailsViewModel fundingDetailsViewModel) {
        if (fundingDetailsViewModel != null) {
            fundingDetailsViewModel.onIntent(FundingDetailsIntent.GetBankAccounts.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsMenuScreen$lambda$14$lambda$7$lambda$6$lambda$5$lambda$4(FundingDetailsViewModel fundingDetailsViewModel) {
        if (fundingDetailsViewModel != null) {
            fundingDetailsViewModel.onIntent(FundingDetailsIntent.GetWithdrawals.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsMenuScreen$lambda$14$lambda$13(SmithersContext smithersContext, final FundingDetailsViewModel fundingDetailsViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C60@2434L665:FundingDetailsMenuScreen.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(368969152, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsMenuScreen.<anonymous>.<anonymous> (FundingDetailsMenuScreen.kt:60)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer, 2079764295, "C64@2658L101,61@2459L300,70@2979L106,67@2776L309:FundingDetailsMenuScreen.kt#13vzuu");
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13881getFundingDetailsSelectionSectionTransfersJxLJQgU(), new MfSParam[0]);
            Illustration.Icon m11298boximpl = Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("file-import")));
            ComposerKt.sourceInformationMarkerStart(composer, 1452568335, "CC(remember):FundingDetailsMenuScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(fundingDetailsViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsMenuScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsMenuScreen$lambda$14$lambda$13$lambda$12$lambda$9$lambda$8;
                        FundingDetailsMenuScreen$lambda$14$lambda$13$lambda$12$lambda$9$lambda$8 = FundingDetailsMenuScreenKt.FundingDetailsMenuScreen$lambda$14$lambda$13$lambda$12$lambda$9$lambda$8(FundingDetailsViewModel.this);
                        return FundingDetailsMenuScreen$lambda$14$lambda$13$lambda$12$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MenuListItemKt.MenuListItem(null, m11298boximpl, mo10998smithersCeaDx_A, null, false, (Function0) rememberedValue, composer, 0, 25);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13879getFundingDetailsSelectionSectionIsaTransfersJxLJQgU(), new MfSParam[0]);
            Illustration.Icon m11298boximpl2 = Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("arrow-down-02")));
            ComposerKt.sourceInformationMarkerStart(composer, 1452578612, "CC(remember):FundingDetailsMenuScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(fundingDetailsViewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsMenuScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsMenuScreen$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10;
                        FundingDetailsMenuScreen$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10 = FundingDetailsMenuScreenKt.FundingDetailsMenuScreen$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10(FundingDetailsViewModel.this);
                        return FundingDetailsMenuScreen$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MenuListItemKt.MenuListItem(null, m11298boximpl2, mo10998smithersCeaDx_A2, null, false, (Function0) rememberedValue2, composer, 0, 25);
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
    public static final Unit FundingDetailsMenuScreen$lambda$14$lambda$13$lambda$12$lambda$9$lambda$8(FundingDetailsViewModel fundingDetailsViewModel) {
        if (fundingDetailsViewModel != null) {
            fundingDetailsViewModel.onIntent(FundingDetailsIntent.GetPensionTransfers.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsMenuScreen$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10(FundingDetailsViewModel fundingDetailsViewModel) {
        if (fundingDetailsViewModel != null) {
            fundingDetailsViewModel.onIntent(FundingDetailsIntent.GetRequestedISATransfers.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    public static final void FundingDetailsMenuScreenPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1560603604);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsMenuScreenPreview)80@3180L85:FundingDetailsMenuScreen.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1560603604, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsMenuScreenPreview (FundingDetailsMenuScreen.kt:80)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsMenuScreenKt.INSTANCE.getLambda$826954664$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsMenuScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsMenuScreenPreview$lambda$16;
                    FundingDetailsMenuScreenPreview$lambda$16 = FundingDetailsMenuScreenKt.FundingDetailsMenuScreenPreview$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsMenuScreenPreview$lambda$16;
                }
            });
        }
    }
}
