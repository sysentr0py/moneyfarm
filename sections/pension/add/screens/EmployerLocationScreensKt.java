package com.moneyfarm.sections.pension.add.screens;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.TextFieldKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.add.AddPensionIntent;
import com.moneyfarm.sections.pension.add.AddPensionViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EmployerLocationScreens.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a!\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"EmployerLocationScreen", "", "viewModel", "Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;", "defaultValue", "", "(Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease", "text"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class EmployerLocationScreensKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerLocationScreen$lambda$13(AddPensionViewModel addPensionViewModel, String str, int i, int i2, Composer composer, int i3) {
        EmployerLocationScreen(addPensionViewModel, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void EmployerLocationScreen(final AddPensionViewModel viewModel, String str, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        final String str3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(2080109576);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmployerLocationScreen)N(viewModel,defaultValue)29@1326L7,30@1350L47,31@1423L29,32@1493L7,33@1552L7,38@1833L808,60@2660L450,35@1565L1551,75@3148L45,75@3122L71:EmployerLocationScreens.kt#ig31en");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            str2 = str;
            i3 |= startRestartGroup.changed(str2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                str3 = str2;
            } else {
                str3 = i4 != 0 ? null : str2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2080109576, i3, -1, "com.moneyfarm.sections.pension.add.screens.EmployerLocationScreen (EmployerLocationScreens.kt:28)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1825515159, "CC(remember):EmployerLocationScreens.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str3 == null ? "" : str3, null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final MutableState mutableState = (MutableState) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1825517477, "CC(remember):EmployerLocationScreens.kt#9igjgp");
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new FocusRequester();
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                final FocusRequester focusRequester = (FocusRequester) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = startRestartGroup.consume(localLifecycleOwner);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Lifecycle lifecycle = ((LifecycleOwner) consume2).getLifecycle();
                ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume3 = startRestartGroup.consume(localFocusManager);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final FocusManager focusManager = (FocusManager) consume3;
                BaseAddPensionComposablesKt.BaseAddPensionScreen(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14618x42486dea(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14617xece12529(), new MfSParam[0]), ComposableLambdaKt.rememberComposableLambda(-2087377151, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerLocationScreensKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit EmployerLocationScreen$lambda$8;
                        EmployerLocationScreen$lambda$8 = EmployerLocationScreensKt.EmployerLocationScreen$lambda$8(SmithersContext.this, focusRequester, focusManager, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        return EmployerLocationScreen$lambda$8;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1245964930, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerLocationScreensKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit EmployerLocationScreen$lambda$11;
                        EmployerLocationScreen$lambda$11 = EmployerLocationScreensKt.EmployerLocationScreen$lambda$11(SmithersContext.this, viewModel, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        return EmployerLocationScreen$lambda$11;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3456);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1825572693, "CC(remember):EmployerLocationScreens.kt#9igjgp");
                EmployerLocationScreensKt$EmployerLocationScreen$3$1 rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new EmployerLocationScreensKt$EmployerLocationScreen$3$1(focusRequester, null);
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(lifecycle, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, startRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerLocationScreensKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit EmployerLocationScreen$lambda$13;
                        EmployerLocationScreen$lambda$13 = EmployerLocationScreensKt.EmployerLocationScreen$lambda$13(AddPensionViewModel.this, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return EmployerLocationScreen$lambda$13;
                    }
                });
                return;
            }
            return;
        }
        str2 = str;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final String EmployerLocationScreen$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerLocationScreen$lambda$8(SmithersContext smithersContext, FocusRequester focusRequester, final FocusManager focusManager, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C44@2130L10,45@2184L6,39@1847L376,49@2311L67,55@2552L65,47@2236L395:EmployerLocationScreens.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2087377151, i, -1, "com.moneyfarm.sections.pension.add.screens.EmployerLocationScreen.<anonymous> (EmployerLocationScreens.kt:39)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14616x1688c6d6(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            String EmployerLocationScreen$lambda$1 = EmployerLocationScreen$lambda$1(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -219699516, "CC(remember):EmployerLocationScreens.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerLocationScreensKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit EmployerLocationScreen$lambda$8$lambda$5$lambda$4;
                        EmployerLocationScreen$lambda$8$lambda$5$lambda$4 = EmployerLocationScreensKt.EmployerLocationScreen$lambda$8$lambda$5$lambda$4(MutableState.this, (String) obj);
                        return EmployerLocationScreen$lambda$8$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier focusRequester2 = FocusRequesterModifierKt.focusRequester(Modifier.INSTANCE, focusRequester);
            int m8467getNexteUduSuo = ImeAction.INSTANCE.m8467getNexteUduSuo();
            ComposerKt.sourceInformationMarkerStart(composer, -219691806, "CC(remember):EmployerLocationScreens.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(focusManager);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerLocationScreensKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit EmployerLocationScreen$lambda$8$lambda$7$lambda$6;
                        EmployerLocationScreen$lambda$8$lambda$7$lambda$6 = EmployerLocationScreensKt.EmployerLocationScreen$lambda$8$lambda$7$lambda$6(FocusManager.this);
                        return EmployerLocationScreen$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextFieldKt.m12200MfTextFieldWwzLCwM(EmployerLocationScreen$lambda$1, function1, focusRequester2, 1, 0, m8467getNexteUduSuo, null, null, false, null, (Function0) rememberedValue2, null, null, null, composer, 199728, 0, 15312);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerLocationScreen$lambda$8$lambda$5$lambda$4(MutableState mutableState, String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        mutableState.setValue(newValue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerLocationScreen$lambda$8$lambda$7$lambda$6(FocusManager focusManager) {
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerLocationScreen$lambda$11(SmithersContext smithersContext, final AddPensionViewModel addPensionViewModel, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C69@3005L95,61@2674L426:EmployerLocationScreens.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1245964930, i, -1, "com.moneyfarm.sections.pension.add.screens.EmployerLocationScreen.<anonymous> (EmployerLocationScreens.kt:61)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
            boolean z = EmployerLocationScreen$lambda$1(mutableState).length() > 0;
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -923566719, "CC(remember):EmployerLocationScreens.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(addPensionViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerLocationScreensKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit EmployerLocationScreen$lambda$11$lambda$10$lambda$9;
                        EmployerLocationScreen$lambda$11$lambda$10$lambda$9 = EmployerLocationScreensKt.EmployerLocationScreen$lambda$11$lambda$10$lambda$9(AddPensionViewModel.this, mutableState);
                        return EmployerLocationScreen$lambda$11$lambda$10$lambda$9;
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
    public static final Unit EmployerLocationScreen$lambda$11$lambda$10$lambda$9(AddPensionViewModel addPensionViewModel, MutableState mutableState) {
        addPensionViewModel.onIntent(new AddPensionIntent.EmployerLocationSave(EmployerLocationScreen$lambda$1(mutableState)));
        return Unit.INSTANCE;
    }
}
