package com.moneyfarm.sections.pension.add.screens;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.AnimatedIllustrationsKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.pension.add.AddPensionIntent;
import com.moneyfarm.sections.pension.add.AddPensionState;
import com.moneyfarm.sections.pension.add.AddPensionViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferInProgressScreen.kt */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\b¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\f\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"TransferInProgressScreen", "", "viewModel", "Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "addPensionState", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", "(Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;Lcom/moneyfarm/ds/delegators/AppRouter;Lcom/moneyfarm/sections/pension/add/AddPensionState;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "title", "", "subTitle", "ctaLabel"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TransferInProgressScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferInProgressScreen$lambda$15(AddPensionViewModel addPensionViewModel, AppRouter appRouter, AddPensionState addPensionState, int i, Composer composer, int i2) {
        TransferInProgressScreen(addPensionViewModel, appRouter, addPensionState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TransferInProgressScreen(final AddPensionViewModel viewModel, final AppRouter appRouter, AddPensionState addPensionState, Composer composer, final int i) {
        int i2;
        final AddPensionState addPensionState2;
        int numberOfFCTs;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(addPensionState, "addPensionState");
        Composer startRestartGroup = composer.startRestartGroup(-2085359730);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferInProgressScreen)N(viewModel,appRouter,addPensionState)42@1999L7,43@2040L7,50@2326L159,51@2506L113,52@2640L80,60@3213L3734:TransferInProgressScreen.kt#ig31en");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(appRouter) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(addPensionState) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            addPensionState2 = addPensionState;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2085359730, i2, -1, "com.moneyfarm.sections.pension.add.screens.TransferInProgressScreen (TransferInProgressScreen.kt:41)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localActivity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Intrinsics.checkNotNull(consume2, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            final ComponentActivity componentActivity = (ComponentActivity) consume2;
            boolean z = addPensionState instanceof AddPensionState.TransferInProgressSIPP;
            if (z) {
                numberOfFCTs = ((AddPensionState.TransferInProgressSIPP) addPensionState).getNumberOfFCTs();
            } else {
                numberOfFCTs = addPensionState instanceof AddPensionState.TransferInProgressNoSIPP ? ((AddPensionState.TransferInProgressNoSIPP) addPensionState).getNumberOfFCTs() : 0;
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1719042669, "CC(remember):TransferInProgressScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                i3 = 0;
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14592x6d53040d(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, numberOfFCTs)), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            } else {
                i3 = 0;
            }
            MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1719048383, "CC(remember):TransferInProgressScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14591x1f7d12e4(), new MfSParam[i3]), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            MutableState mutableState2 = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1719052638, "CC(remember):TransferInProgressScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                i4 = i2;
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13905getGenericCtaGoToDashboardJxLJQgU(), new MfSParam[0]), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            } else {
                i4 = i2;
            }
            MutableState mutableState3 = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (addPensionState instanceof AddPensionState.TransferInProgressNoSIPP) {
                mutableState.setValue(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14590xb730730c(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, numberOfFCTs)));
                mutableState2.setValue(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14589xbec64805(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, numberOfFCTs)));
                mutableState3.setValue(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14588xef2f908d(), new MfSParam[0]));
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 694913438, "C69@3447L21,64@3292L1244,106@4765L1506,99@4545L1726:TransferInProgressScreen.kt#ig31en");
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(ColumnScope.weight$default(columnScopeInstance, PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, verticalScroll$default);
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
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1205234047, "C71@3494L10,72@3517L196,77@3726L10,84@4006L10,85@4060L6,78@3749L396,88@4158L9,94@4380L10,95@4437L6,89@4180L346:TransferInProgressScreen.kt#ig31en");
            SpacersKt.Spacer64(startRestartGroup, 0);
            AnimatedIllustrationsKt.AnimatedConfirmation(columnScopeInstance2.align(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12333getUniconBgSizeD9Ej5fM()), Alignment.INSTANCE.getCenterHorizontally()), startRestartGroup, 0, 0);
            SpacersKt.Spacer24(startRestartGroup, 0);
            TextKt.m2626Text4IGK_g(TransferInProgressScreen$lambda$1(mutableState), columnScopeInstance2.align(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), Alignment.INSTANCE.getCenterHorizontally()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, 0, 0, 65016);
            SpacersKt.Spacer8(startRestartGroup, 0);
            TextKt.m2626Text4IGK_g(TransferInProgressScreen$lambda$4(mutableState2), columnScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65016);
            startRestartGroup = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            String TransferInProgressScreen$lambda$7 = TransferInProgressScreen$lambda$7(mutableState3);
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1501559098, "CC(remember):TransferInProgressScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(viewModel) | ((i4 & 896) == 256) | startRestartGroup.changedInstance(appRouter) | startRestartGroup.changedInstance(componentActivity);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                addPensionState2 = addPensionState;
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.TransferInProgressScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TransferInProgressScreen$lambda$14$lambda$11$lambda$10;
                        TransferInProgressScreen$lambda$14$lambda$11$lambda$10 = TransferInProgressScreenKt.TransferInProgressScreen$lambda$14$lambda$11$lambda$10(AddPensionState.this, viewModel, appRouter, componentActivity);
                        return TransferInProgressScreen$lambda$14$lambda$11$lambda$10;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            } else {
                addPensionState2 = addPensionState;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(TransferInProgressScreen$lambda$7, m1221padding3ABfNKs, primary, null, null, null, false, false, (Function0) rememberedValue4, startRestartGroup, ButtonSimpleStyle.Primary.$stable << 6, 248);
            if (z) {
                startRestartGroup.startReplaceGroup(697846409);
                ComposerKt.sourceInformation(startRestartGroup, "141@6756L175,134@6358L573");
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14587x97603c8(), new MfSParam[0]);
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 2, null);
                ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1501496717, "CC(remember):TransferInProgressScreen.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(viewModel);
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.TransferInProgressScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit TransferInProgressScreen$lambda$14$lambda$13$lambda$12;
                            TransferInProgressScreen$lambda$14$lambda$13$lambda$12 = TransferInProgressScreenKt.TransferInProgressScreen$lambda$14$lambda$13$lambda$12(AddPensionViewModel.this);
                            return TransferInProgressScreen$lambda$14$lambda$13$lambda$12;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, m1225paddingqDBjuR0$default, secondary, null, null, null, false, false, (Function0) rememberedValue5, startRestartGroup, ButtonSimpleStyle.Secondary.$stable << 6, 248);
            } else {
                startRestartGroup.startReplaceGroup(691533662);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.TransferInProgressScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferInProgressScreen$lambda$15;
                    TransferInProgressScreen$lambda$15 = TransferInProgressScreenKt.TransferInProgressScreen$lambda$15(AddPensionViewModel.this, appRouter, addPensionState2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferInProgressScreen$lambda$15;
                }
            });
        }
    }

    private static final String TransferInProgressScreen$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String TransferInProgressScreen$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String TransferInProgressScreen$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferInProgressScreen$lambda$14$lambda$11$lambda$10(AddPensionState addPensionState, AddPensionViewModel addPensionViewModel, AppRouter appRouter, ComponentActivity componentActivity) {
        if (addPensionState instanceof AddPensionState.TransferInProgressNoSIPP) {
            addPensionViewModel.onIntent(AddPensionIntent.ConfirmedFctRequestGoToSipp.INSTANCE);
            if (FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2())) {
                AddPensionState.TransferInProgressNoSIPP transferInProgressNoSIPP = (AddPensionState.TransferInProgressNoSIPP) addPensionState;
                if (transferInProgressNoSIPP.getApplicationId() != null) {
                    AppRouter.navigateTo$default(appRouter, componentActivity, new AppRoute.RouteToCreateSipp("?applicationId=" + transferInProgressNoSIPP.getApplicationId()), false, 4, null);
                    componentActivity.finish();
                } else {
                    AppRouter.navigateTo$default(appRouter, componentActivity, new AppRoute.RouteToNewProductIntroPage(ProductIntroType.SIPPv2, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null), false, 4, null);
                    componentActivity.finish();
                }
            } else {
                AddPensionState.TransferInProgressNoSIPP transferInProgressNoSIPP2 = (AddPensionState.TransferInProgressNoSIPP) addPensionState;
                if (transferInProgressNoSIPP2.getApplicationId() != null) {
                    AppRouter.navigateTo$default(appRouter, componentActivity, new AppRoute.RouteToOnBoardingCallback("?applicationId=" + transferInProgressNoSIPP2.getApplicationId()), false, 4, null);
                    componentActivity.finish();
                } else {
                    AppRouter.navigateTo$default(appRouter, componentActivity, new AppRoute.RouteToNewProductIntroPage(ProductIntroType.SIPP, AppRoute.RouteToNewProductIntroPage.LaunchMode.SkipToNameIsTransfer, null, null, 12, null), false, 4, null);
                    componentActivity.finish();
                }
            }
        } else {
            AppRouter.navigateTo$default(appRouter, componentActivity, new AppRoute.RouteToDashboard(null, 1, null), false, 4, null);
            componentActivity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferInProgressScreen$lambda$14$lambda$13$lambda$12(AddPensionViewModel addPensionViewModel) {
        addPensionViewModel.onIntent(AddPensionIntent.ConfirmedFctRequestAddNewRequest.INSTANCE);
        addPensionViewModel.onIntent(AddPensionIntent.AddAnotherFctRequest.INSTANCE);
        return Unit.INSTANCE;
    }
}
