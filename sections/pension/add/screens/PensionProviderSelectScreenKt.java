package com.moneyfarm.sections.pension.add.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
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
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.DropdownButtonKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.add.AddPensionIntent;
import com.moneyfarm.sections.pension.add.AddPensionViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PensionProviderSelectScreen.kt */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u001a\u0087\u0001\u0010\u0000\u001a\u00020\u00012A\u0010\u0002\u001a=\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u00032!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0002\u0010\u0010\"\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0004X\u008a\u008e\u0002"}, d2 = {"PensionProviderSelectScreen", "", "showBottomSheet", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "content", "hideBottomSheet", "Lkotlin/Function1;", "viewModel", "Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;", "defaultValue", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "pensionProviders", "", "app_playStoreRelease", "selectedOption"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PensionProviderSelectScreenKt {
    private static final List<String> pensionProviders = CollectionsKt.listOf((Object[]) new String[]{"Abbey Life", "Aegon", "AJ Bell", "AON", "Asda Pension Plan", "Atlas Master Trust", "Aviva", "AXA (Aviva)", "B&CE (Building & Civil Engineering)", "Barclays", "Bestinvest", "Blackrock (Aegon)", "Canada Life", "Capita", "Clerical Medical", "Co-operative Insurance Society (CIS)", "Countrywide Assured", "Creative Pension Trust", "Curtis Banks", "Cushon", "Embark Pensions", "Equitable Life (Utmost)", "Fidelity", "Foresters Financial (Foresters Life)", "Freetrade", "Friends Life", "Friends Provident", "Halifax Life (Halifax Financial Services)", "Hargreaves Lansdown", "HFC", "Interactive Investor", "James Hay", "Legal & General (Now ReAssure)", "LV (Liverpool Victoria)", "Moneybox Personal Pension", "NEST", "NFU Mutual", "Novia", "Now Pensions", "Nucleus", "Nutmeg", "Old Mutual Wealth", "Options Workplace Pension", "Penfold Pensions", "PensionBee", "Phoenix Life", "Prudential", "Quilter", "ReAssure", "Reliance Mutual (Utmost)", "Royal London", "Sanlam", "Scottish Friendly", "Scottish Widows", "Skandia", "Smart Pension", "St James's Place (SJP)", "Standard Life", "Sun Life Financial of Canada (SLOC)", "Tesco", "The People's Pension", "The Telegraph", "Transact SIPP", "True Potential", "Utmost", "Vanguard", "Virgin Money", "Wealthify", "Wealthsimple", "Wesleyan", "Willis Towers Watson", "Workers Pension Trust", "Zurich"});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionProviderSelectScreen$lambda$17(Function2 function2, Function1 function1, AddPensionViewModel addPensionViewModel, String str, int i, int i2, Composer composer, int i3) {
        PensionProviderSelectScreen(function2, function1, addPensionViewModel, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PensionProviderSelectScreen(final Function2<? super String, ? super Function2<? super Composer, ? super Integer, Unit>, Unit> showBottomSheet, final Function1<? super String, Unit> hideBottomSheet, final AddPensionViewModel viewModel, String str, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        Composer composer2;
        final String str3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(showBottomSheet, "showBottomSheet");
        Intrinsics.checkNotNullParameter(hideBottomSheet, "hideBottomSheet");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(478194478);
        ComposerKt.sourceInformation(startRestartGroup, "C(PensionProviderSelectScreen)N(showBottomSheet,hideBottomSheet,viewModel,defaultValue)33@1402L7,35@1560L54,40@1882L989,62@2890L1022,37@1620L2298:PensionProviderSelectScreen.kt#ig31en");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(showBottomSheet) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(hideBottomSheet) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(viewModel) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            str2 = str;
            i3 |= startRestartGroup.changed(str2) ? 2048 : 1024;
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                str3 = str2;
            } else {
                String str4 = i4 != 0 ? null : str2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(478194478, i3, -1, "com.moneyfarm.sections.pension.add.screens.PensionProviderSelectScreen (PensionProviderSelectScreen.kt:31)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                final String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14627x1a7b9d07(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -16591772, "CC(remember):PensionProviderSelectScreen.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str4 == null ? mo10998smithersCeaDx_A : str4, null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final MutableState mutableState = (MutableState) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final String str5 = "PensionProviderSelectSheet";
                BaseAddPensionComposablesKt.BaseAddPensionScreen(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14630xe46298d8(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14629xf00aeb7b(), new MfSParam[0]), ComposableLambdaKt.rememberComposableLambda(1761584853, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderSelectScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PensionProviderSelectScreen$lambda$10;
                        PensionProviderSelectScreen$lambda$10 = PensionProviderSelectScreenKt.PensionProviderSelectScreen$lambda$10(SmithersContext.this, showBottomSheet, hideBottomSheet, viewModel, mutableState, str5, (Composer) obj, ((Integer) obj2).intValue());
                        return PensionProviderSelectScreen$lambda$10;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-422691084, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderSelectScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PensionProviderSelectScreen$lambda$16;
                        PensionProviderSelectScreen$lambda$16 = PensionProviderSelectScreenKt.PensionProviderSelectScreen$lambda$16(SmithersContext.this, mo10998smithersCeaDx_A, viewModel, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        return PensionProviderSelectScreen$lambda$16;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3456);
                composer2 = startRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str4;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderSelectScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PensionProviderSelectScreen$lambda$17;
                        PensionProviderSelectScreen$lambda$17 = PensionProviderSelectScreenKt.PensionProviderSelectScreen$lambda$17(Function2.this, hideBottomSheet, viewModel, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return PensionProviderSelectScreen$lambda$17;
                    }
                });
                return;
            }
            return;
        }
        str2 = str;
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final String PensionProviderSelectScreen$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionProviderSelectScreen$lambda$10(SmithersContext smithersContext, final Function2 function2, final Function1 function1, final AddPensionViewModel addPensionViewModel, final MutableState mutableState, final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C46@2176L10,47@2230L6,41@1896L373,49@2320L310,49@2282L348,57@2643L10,58@2773L88,58@2666L195:PensionProviderSelectScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1761584853, i, -1, "com.moneyfarm.sections.pension.add.screens.PensionProviderSelectScreen.<anonymous> (PensionProviderSelectScreen.kt:41)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14628x1adfaf6c(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            String PensionProviderSelectScreen$lambda$1 = PensionProviderSelectScreen$lambda$1(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 665943435, "CC(remember):PensionProviderSelectScreen.kt#9igjgp");
            boolean changed = composer.changed(function2) | composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderSelectScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionProviderSelectScreen$lambda$10$lambda$7$lambda$6;
                        PensionProviderSelectScreen$lambda$10$lambda$7$lambda$6 = PensionProviderSelectScreenKt.PensionProviderSelectScreen$lambda$10$lambda$7$lambda$6(Function2.this, str, function1, mutableState);
                        return PensionProviderSelectScreen$lambda$10$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DropdownButtonKt.DropdownButton(PensionProviderSelectScreen$lambda$1, null, null, (Function0) rememberedValue, composer, 0, 6);
            SpacersKt.Spacer16(composer, 0);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14626x3f66743c(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, 665957709, "CC(remember):PensionProviderSelectScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(addPensionViewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderSelectScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionProviderSelectScreen$lambda$10$lambda$9$lambda$8;
                        PensionProviderSelectScreen$lambda$10$lambda$9$lambda$8 = PensionProviderSelectScreenKt.PensionProviderSelectScreen$lambda$10$lambda$9$lambda$8(AddPensionViewModel.this);
                        return PensionProviderSelectScreen$lambda$10$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A, null, 0, null, null, null, null, false, (Function0) rememberedValue2, composer, 0, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionProviderSelectScreen$lambda$10$lambda$7$lambda$6(Function2 function2, final String str, final Function1 function1, final MutableState mutableState) {
        function2.invoke(str, ComposableLambdaKt.composableLambdaInstance(1763325532, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderSelectScreenKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit PensionProviderSelectScreen$lambda$10$lambda$7$lambda$6$lambda$5;
                PensionProviderSelectScreen$lambda$10$lambda$7$lambda$6$lambda$5 = PensionProviderSelectScreenKt.PensionProviderSelectScreen$lambda$10$lambda$7$lambda$6$lambda$5(Function1.this, mutableState, str, (Composer) obj, ((Integer) obj2).intValue());
                return PensionProviderSelectScreen$lambda$10$lambda$7$lambda$6$lambda$5;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionProviderSelectScreen$lambda$10$lambda$7$lambda$6$lambda$5(final Function1 function1, final MutableState mutableState, final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C51@2451L147,51@2391L207:PensionProviderSelectScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1763325532, i, -1, "com.moneyfarm.sections.pension.add.screens.PensionProviderSelectScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PensionProviderSelectScreen.kt:51)");
            }
            List<String> list = pensionProviders;
            String PensionProviderSelectScreen$lambda$1 = PensionProviderSelectScreen$lambda$1(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -1956242897, "CC(remember):PensionProviderSelectScreen.kt#9igjgp");
            boolean changed = composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderSelectScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PensionProviderSelectScreen$lambda$10$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                        PensionProviderSelectScreen$lambda$10$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3 = PensionProviderSelectScreenKt.PensionProviderSelectScreen$lambda$10$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(Function1.this, str, mutableState, (String) obj);
                        return PensionProviderSelectScreen$lambda$10$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BaseAddPensionComposablesKt.SelectableListBottomSheet(list, PensionProviderSelectScreen$lambda$1, (Function1) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionProviderSelectScreen$lambda$10$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(Function1 function1, String str, MutableState mutableState, String selected) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        mutableState.setValue(selected);
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionProviderSelectScreen$lambda$10$lambda$9$lambda$8(AddPensionViewModel addPensionViewModel) {
        addPensionViewModel.onIntent(AddPensionIntent.PensionProviderSkip.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionProviderSelectScreen$lambda$16(SmithersContext smithersContext, String str, final AddPensionViewModel addPensionViewModel, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C63@2904L998:PensionProviderSelectScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-422691084, i, -1, "com.moneyfarm.sections.pension.add.screens.PensionProviderSelectScreen.<anonymous> (PensionProviderSelectScreen.kt:63)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer, -200452589, "C73@3328L112,66@3006L434,76@3457L9,83@3790L98,77@3483L405:PensionProviderSelectScreen.kt#ig31en");
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
            boolean z = !Intrinsics.areEqual(PensionProviderSelectScreen$lambda$1(mutableState), str);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 686279982, "CC(remember):PensionProviderSelectScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(addPensionViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderSelectScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionProviderSelectScreen$lambda$16$lambda$15$lambda$12$lambda$11;
                        PensionProviderSelectScreen$lambda$16$lambda$15$lambda$12$lambda$11 = PensionProviderSelectScreenKt.PensionProviderSelectScreen$lambda$16$lambda$15$lambda$12$lambda$11(AddPensionViewModel.this, mutableState);
                        return PensionProviderSelectScreen$lambda$16$lambda$15$lambda$12$lambda$11;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, primary, null, null, null, z, false, (Function0) rememberedValue, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 184);
            SpacersKt.Spacer8(composer, 0);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14625x37a175c3(), new MfSParam[0]);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 686294752, "CC(remember):PensionProviderSelectScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(addPensionViewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderSelectScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionProviderSelectScreen$lambda$16$lambda$15$lambda$14$lambda$13;
                        PensionProviderSelectScreen$lambda$16$lambda$15$lambda$14$lambda$13 = PensionProviderSelectScreenKt.PensionProviderSelectScreen$lambda$16$lambda$15$lambda$14$lambda$13(AddPensionViewModel.this);
                        return PensionProviderSelectScreen$lambda$16$lambda$15$lambda$14$lambda$13;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A2, fillMaxWidth$default2, secondary, null, null, null, false, false, (Function0) rememberedValue2, composer, (ButtonSimpleStyle.Secondary.$stable << 6) | 48, 248);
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
    public static final Unit PensionProviderSelectScreen$lambda$16$lambda$15$lambda$12$lambda$11(AddPensionViewModel addPensionViewModel, MutableState mutableState) {
        addPensionViewModel.onIntent(new AddPensionIntent.PensionProviderSave(PensionProviderSelectScreen$lambda$1(mutableState)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionProviderSelectScreen$lambda$16$lambda$15$lambda$14$lambda$13(AddPensionViewModel addPensionViewModel) {
        addPensionViewModel.onIntent(AddPensionIntent.PensionProviderManual.INSTANCE);
        return Unit.INSTANCE;
    }
}
