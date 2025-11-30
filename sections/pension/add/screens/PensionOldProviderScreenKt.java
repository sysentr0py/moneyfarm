package com.moneyfarm.sections.pension.add.screens;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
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
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.composables.models.CheckboxState;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.add.AddPensionIntent;
import com.moneyfarm.sections.pension.add.AddPensionViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PensionOldProviderScreen.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a!\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\f\u0010\b\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002"}, d2 = {"PensionOldProviderScreen", "", "viewModel", "Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;", "defaultValue", "", "(Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;Ljava/lang/Boolean;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease", "isAnOldEmployer"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PensionOldProviderScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionOldProviderScreen$lambda$11(AddPensionViewModel addPensionViewModel, Boolean bool, int i, int i2, Composer composer, int i3) {
        PensionOldProviderScreen(addPensionViewModel, bool, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PensionOldProviderScreen(final AddPensionViewModel viewModel, final Boolean bool, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(1011333166);
        ComposerKt.sourceInformation(startRestartGroup, "C(PensionOldProviderScreen)N(viewModel,defaultValue)24@1084L7,25@1119L41,30@1434L1141,56@2594L471,27@1166L1905:PensionOldProviderScreen.kt#ig31en");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(bool) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                bool = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1011333166, i3, -1, "com.moneyfarm.sections.pension.add.screens.PensionOldProviderScreen (PensionOldProviderScreen.kt:23)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1228569335, "CC(remember):PensionOldProviderScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BaseAddPensionComposablesKt.BaseAddPensionScreen(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14624x1a35e0df(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14623xa615d214(), new MfSParam[0]), ComposableLambdaKt.rememberComposableLambda(-1649621337, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.PensionOldProviderScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionOldProviderScreen$lambda$7;
                    PensionOldProviderScreen$lambda$7 = PensionOldProviderScreenKt.PensionOldProviderScreen$lambda$7(SmithersContext.this, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionOldProviderScreen$lambda$7;
                }
            }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(542892456, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.PensionOldProviderScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionOldProviderScreen$lambda$10;
                    PensionOldProviderScreen$lambda$10 = PensionOldProviderScreenKt.PensionOldProviderScreen$lambda$10(SmithersContext.this, viewModel, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionOldProviderScreen$lambda$10;
                }
            }, startRestartGroup, 54), startRestartGroup, 3456);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.PensionOldProviderScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionOldProviderScreen$lambda$11;
                    PensionOldProviderScreen$lambda$11 = PensionOldProviderScreenKt.PensionOldProviderScreen$lambda$11(AddPensionViewModel.this, bool, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionOldProviderScreen$lambda$11;
                }
            });
        }
    }

    private static final Boolean PensionOldProviderScreen$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionOldProviderScreen$lambda$7(SmithersContext smithersContext, MutableState mutableState, Composer composer, int i) {
        final MutableState mutableState2;
        ComposerKt.sourceInformation(composer, "C36@1739L10,37@1793L6,31@1448L384,43@2122L63,39@1845L354,51@2489L62,47@2212L353:PensionOldProviderScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1649621337, i, -1, "com.moneyfarm.sections.pension.add.screens.PensionOldProviderScreen.<anonymous> (PensionOldProviderScreen.kt:31)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14622x39eec644(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13916getGenericNoJxLJQgU(), new MfSParam[0]);
            CheckboxState checkboxState = Intrinsics.areEqual((Object) PensionOldProviderScreen$lambda$1(mutableState), (Object) false) ? CheckboxState.Filled : CheckboxState.Empty;
            ComposerKt.sourceInformationMarkerStart(composer, -443150554, "CC(remember):PensionOldProviderScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState;
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.PensionOldProviderScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionOldProviderScreen$lambda$7$lambda$4$lambda$3;
                        PensionOldProviderScreen$lambda$7$lambda$4$lambda$3 = PensionOldProviderScreenKt.PensionOldProviderScreen$lambda$7$lambda$4$lambda$3(MutableState.this);
                        return PensionOldProviderScreen$lambda$7$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            } else {
                mutableState2 = mutableState;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TickersKt.Checkbox(mo10998smithersCeaDx_A, (Function0) rememberedValue, m1225paddingqDBjuR0$default, false, null, checkboxState, composer, 48, 24);
            Modifier m1225paddingqDBjuR0$default2 = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13926getGenericYesJxLJQgU(), new MfSParam[0]);
            CheckboxState checkboxState2 = Intrinsics.areEqual((Object) PensionOldProviderScreen$lambda$1(mutableState2), (Object) true) ? CheckboxState.Filled : CheckboxState.Empty;
            ComposerKt.sourceInformationMarkerStart(composer, -443138811, "CC(remember):PensionOldProviderScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.PensionOldProviderScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionOldProviderScreen$lambda$7$lambda$6$lambda$5;
                        PensionOldProviderScreen$lambda$7$lambda$6$lambda$5 = PensionOldProviderScreenKt.PensionOldProviderScreen$lambda$7$lambda$6$lambda$5(MutableState.this);
                        return PensionOldProviderScreen$lambda$7$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TickersKt.Checkbox(mo10998smithersCeaDx_A2, (Function0) rememberedValue2, m1225paddingqDBjuR0$default2, false, null, checkboxState2, composer, 48, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionOldProviderScreen$lambda$7$lambda$4$lambda$3(MutableState mutableState) {
        mutableState.setValue(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionOldProviderScreen$lambda$7$lambda$6$lambda$5(MutableState mutableState) {
        mutableState.setValue(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionOldProviderScreen$lambda$10(SmithersContext smithersContext, final AddPensionViewModel addPensionViewModel, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C65@2945L110,57@2608L447:PensionOldProviderScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(542892456, i, -1, "com.moneyfarm.sections.pension.add.screens.PensionOldProviderScreen.<anonymous> (PensionOldProviderScreen.kt:57)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
            boolean z = PensionOldProviderScreen$lambda$1(mutableState) != null;
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2028618742, "CC(remember):PensionOldProviderScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(addPensionViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.PensionOldProviderScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionOldProviderScreen$lambda$10$lambda$9$lambda$8;
                        PensionOldProviderScreen$lambda$10$lambda$9$lambda$8 = PensionOldProviderScreenKt.PensionOldProviderScreen$lambda$10$lambda$9$lambda$8(AddPensionViewModel.this, mutableState);
                        return PensionOldProviderScreen$lambda$10$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, m1221padding3ABfNKs, primary, null, null, null, z, false, (Function0) rememberedValue, composer, ButtonSimpleStyle.Primary.$stable << 6, 184);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionOldProviderScreen$lambda$10$lambda$9$lambda$8(AddPensionViewModel addPensionViewModel, MutableState mutableState) {
        Boolean PensionOldProviderScreen$lambda$1 = PensionOldProviderScreen$lambda$1(mutableState);
        Intrinsics.checkNotNull(PensionOldProviderScreen$lambda$1);
        addPensionViewModel.onIntent(new AddPensionIntent.PensionOldProviderSave(PensionOldProviderScreen$lambda$1.booleanValue()));
        return Unit.INSTANCE;
    }
}
