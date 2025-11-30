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

/* compiled from: EmployerIndustryScreen.kt */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u001a\u0087\u0001\u0010\u0000\u001a\u00020\u00012A\u0010\u0002\u001a=\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u00032!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0002\u0010\u0010\"\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0004X\u008a\u008e\u0002"}, d2 = {"EmployerIndustryScreen", "", "showBottomSheet", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "content", "hideBottomSheet", "Lkotlin/Function1;", "viewModel", "Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;", "defaultValue", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "employerIndustries", "", "app_playStoreRelease", "selectedOption"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class EmployerIndustryScreenKt {
    private static final List<String> employerIndustries = CollectionsKt.listOf((Object[]) new String[]{"Advertising and marketing", "Aerospace", "Agriculture", "Computer and technology", "Construction", "Education", "Energy", "Entertainment", "Fashion", "Finance and economic", "Food and beverage", "Health care", "Hospitality", "Manufacturing", "Media and news", "Mining", "Pharmaceutical", "Telecommunication", "Transportation", "Other"});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerIndustryScreen$lambda$15(Function2 function2, Function1 function1, AddPensionViewModel addPensionViewModel, String str, int i, int i2, Composer composer, int i3) {
        EmployerIndustryScreen(function2, function1, addPensionViewModel, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void EmployerIndustryScreen(final Function2<? super String, ? super Function2<? super Composer, ? super Integer, Unit>, Unit> showBottomSheet, final Function1<? super String, Unit> hideBottomSheet, final AddPensionViewModel viewModel, String str, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        final String str3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(showBottomSheet, "showBottomSheet");
        Intrinsics.checkNotNullParameter(hideBottomSheet, "hideBottomSheet");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(-900753202);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmployerIndustryScreen)N(showBottomSheet,hideBottomSheet,viewModel,defaultValue)31@1306L7,33@1467L54,38@1795L763,56@2577L976,35@1527L2032:EmployerIndustryScreen.kt#ig31en");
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
                startRestartGroup.skipToGroupEnd();
                str3 = str2;
            } else {
                String str4 = i4 != 0 ? null : str2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-900753202, i3, -1, "com.moneyfarm.sections.pension.add.screens.EmployerIndustryScreen (EmployerIndustryScreen.kt:29)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                final String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14611xdaa52e51(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1959582180, "CC(remember):EmployerIndustryScreen.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str4 == null ? mo10998smithersCeaDx_A : str4, null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final MutableState mutableState = (MutableState) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final String str5 = "EmployerIndustryBottomSheet";
                BaseAddPensionComposablesKt.BaseAddPensionScreen(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14614x6017e121(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14613xfd11d292(), new MfSParam[0]), ComposableLambdaKt.rememberComposableLambda(1784588597, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerIndustryScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit EmployerIndustryScreen$lambda$8;
                        EmployerIndustryScreen$lambda$8 = EmployerIndustryScreenKt.EmployerIndustryScreen$lambda$8(SmithersContext.this, showBottomSheet, hideBottomSheet, mutableState, str5, (Composer) obj, ((Integer) obj2).intValue());
                        return EmployerIndustryScreen$lambda$8;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1748497388, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerIndustryScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit EmployerIndustryScreen$lambda$14;
                        EmployerIndustryScreen$lambda$14 = EmployerIndustryScreenKt.EmployerIndustryScreen$lambda$14(SmithersContext.this, mo10998smithersCeaDx_A, viewModel, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        return EmployerIndustryScreen$lambda$14;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3456);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerIndustryScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit EmployerIndustryScreen$lambda$15;
                        EmployerIndustryScreen$lambda$15 = EmployerIndustryScreenKt.EmployerIndustryScreen$lambda$15(Function2.this, hideBottomSheet, viewModel, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return EmployerIndustryScreen$lambda$15;
                    }
                });
                return;
            }
            return;
        }
        str2 = str;
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final String EmployerIndustryScreen$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerIndustryScreen$lambda$8(SmithersContext smithersContext, final Function2 function2, final Function1 function1, final MutableState mutableState, final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C44@2092L10,45@2146L6,39@1809L376,47@2236L312,47@2198L350:EmployerIndustryScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1784588597, i, -1, "com.moneyfarm.sections.pension.add.screens.EmployerIndustryScreen.<anonymous> (EmployerIndustryScreen.kt:39)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14612x58ba8036(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            String EmployerIndustryScreen$lambda$1 = EmployerIndustryScreen$lambda$1(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 1297705037, "CC(remember):EmployerIndustryScreen.kt#9igjgp");
            boolean changed = composer.changed(function2) | composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerIndustryScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit EmployerIndustryScreen$lambda$8$lambda$7$lambda$6;
                        EmployerIndustryScreen$lambda$8$lambda$7$lambda$6 = EmployerIndustryScreenKt.EmployerIndustryScreen$lambda$8$lambda$7$lambda$6(Function2.this, str, function1, mutableState);
                        return EmployerIndustryScreen$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DropdownButtonKt.DropdownButton(EmployerIndustryScreen$lambda$1, null, null, (Function0) rememberedValue, composer, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerIndustryScreen$lambda$8$lambda$7$lambda$6(Function2 function2, final String str, final Function1 function1, final MutableState mutableState) {
        function2.invoke(str, ComposableLambdaKt.composableLambdaInstance(668378492, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerIndustryScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit EmployerIndustryScreen$lambda$8$lambda$7$lambda$6$lambda$5;
                EmployerIndustryScreen$lambda$8$lambda$7$lambda$6$lambda$5 = EmployerIndustryScreenKt.EmployerIndustryScreen$lambda$8$lambda$7$lambda$6$lambda$5(Function1.this, mutableState, str, (Composer) obj, ((Integer) obj2).intValue());
                return EmployerIndustryScreen$lambda$8$lambda$7$lambda$6$lambda$5;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerIndustryScreen$lambda$8$lambda$7$lambda$6$lambda$5(final Function1 function1, final MutableState mutableState, final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C49@2369L147,49@2307L209:EmployerIndustryScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(668378492, i, -1, "com.moneyfarm.sections.pension.add.screens.EmployerIndustryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EmployerIndustryScreen.kt:49)");
            }
            List<String> list = employerIndustries;
            String EmployerIndustryScreen$lambda$1 = EmployerIndustryScreen$lambda$1(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -1933360753, "CC(remember):EmployerIndustryScreen.kt#9igjgp");
            boolean changed = composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerIndustryScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit EmployerIndustryScreen$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                        EmployerIndustryScreen$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3 = EmployerIndustryScreenKt.EmployerIndustryScreen$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(Function1.this, str, mutableState, (String) obj);
                        return EmployerIndustryScreen$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BaseAddPensionComposablesKt.SelectableListBottomSheet(list, EmployerIndustryScreen$lambda$1, (Function1) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerIndustryScreen$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(Function1 function1, String str, MutableState mutableState, String selected) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        mutableState.setValue(selected);
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerIndustryScreen$lambda$14(SmithersContext smithersContext, String str, final AddPensionViewModel addPensionViewModel, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C57@2591L952:EmployerIndustryScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1748497388, i, -1, "com.moneyfarm.sections.pension.add.screens.EmployerIndustryScreen.<anonymous> (EmployerIndustryScreen.kt:57)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1063357153, "C67@3015L113,60@2693L435,70@3145L9,77@3432L97,71@3171L358:EmployerIndustryScreen.kt#ig31en");
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
            boolean z = !Intrinsics.areEqual(EmployerIndustryScreen$lambda$1(mutableState), str);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1628256561, "CC(remember):EmployerIndustryScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(addPensionViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerIndustryScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit EmployerIndustryScreen$lambda$14$lambda$13$lambda$10$lambda$9;
                        EmployerIndustryScreen$lambda$14$lambda$13$lambda$10$lambda$9 = EmployerIndustryScreenKt.EmployerIndustryScreen$lambda$14$lambda$13$lambda$10$lambda$9(AddPensionViewModel.this, mutableState);
                        return EmployerIndustryScreen$lambda$14$lambda$13$lambda$10$lambda$9;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, primary, null, null, null, z, false, (Function0) rememberedValue, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 184);
            SpacersKt.Spacer8(composer, 0);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13912getGenericCtaSkipJxLJQgU(), new MfSParam[0]);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1628243233, "CC(remember):EmployerIndustryScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(addPensionViewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerIndustryScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit EmployerIndustryScreen$lambda$14$lambda$13$lambda$12$lambda$11;
                        EmployerIndustryScreen$lambda$14$lambda$13$lambda$12$lambda$11 = EmployerIndustryScreenKt.EmployerIndustryScreen$lambda$14$lambda$13$lambda$12$lambda$11(AddPensionViewModel.this);
                        return EmployerIndustryScreen$lambda$14$lambda$13$lambda$12$lambda$11;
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
    public static final Unit EmployerIndustryScreen$lambda$14$lambda$13$lambda$10$lambda$9(AddPensionViewModel addPensionViewModel, MutableState mutableState) {
        addPensionViewModel.onIntent(new AddPensionIntent.EmployerIndustrySave(EmployerIndustryScreen$lambda$1(mutableState)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerIndustryScreen$lambda$14$lambda$13$lambda$12$lambda$11(AddPensionViewModel addPensionViewModel) {
        addPensionViewModel.onIntent(AddPensionIntent.EmployerIndustrySkip.INSTANCE);
        return Unit.INSTANCE;
    }
}
