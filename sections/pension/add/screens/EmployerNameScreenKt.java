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
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.SpacersKt;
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

/* compiled from: EmployerNameScreen.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\b¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"EmployerNameScreen", "", "viewModel", "Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;", "defaultValue", "", "showLinkUnknown", "", "(Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "app_playStoreRelease", "text"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class EmployerNameScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerNameScreen$lambda$15(AddPensionViewModel addPensionViewModel, String str, boolean z, int i, int i2, Composer composer, int i3) {
        EmployerNameScreen(addPensionViewModel, str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void EmployerNameScreen(final AddPensionViewModel viewModel, String str, final boolean z, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        boolean z2;
        Composer composer2;
        final String str3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(-520430025);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmployerNameScreen)N(viewModel,defaultValue,showLinkUnknown)31@1440L7,32@1464L47,33@1537L29,34@1607L7,35@1666L7,40@1935L1091,68@3045L446,37@1679L1818,83@3529L45,83@3503L71:EmployerNameScreen.kt#ig31en");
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
            if ((i & 384) != 0) {
                z2 = z;
                i3 |= startRestartGroup.changed(z2) ? 256 : 128;
            } else {
                z2 = z;
            }
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                str3 = str2;
            } else {
                String str4 = i4 != 0 ? null : str2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-520430025, i3, -1, "com.moneyfarm.sections.pension.add.screens.EmployerNameScreen (EmployerNameScreen.kt:30)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1917041722, "CC(remember):EmployerNameScreen.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str4 == null ? "" : str4, null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final MutableState mutableState = (MutableState) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1917039404, "CC(remember):EmployerNameScreen.kt#9igjgp");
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
                final boolean z3 = z2;
                BaseAddPensionComposablesKt.BaseAddPensionScreen(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14599xca3f0925(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14598x1fbb7c0e(), new MfSParam[0]), ComposableLambdaKt.rememberComposableLambda(-2040338402, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerNameScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit EmployerNameScreen$lambda$10;
                        EmployerNameScreen$lambda$10 = EmployerNameScreenKt.EmployerNameScreen$lambda$10(SmithersContext.this, focusRequester, focusManager, z3, viewModel, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        return EmployerNameScreen$lambda$10;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1392324733, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerNameScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit EmployerNameScreen$lambda$13;
                        EmployerNameScreen$lambda$13 = EmployerNameScreenKt.EmployerNameScreen$lambda$13(SmithersContext.this, viewModel, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        return EmployerNameScreen$lambda$13;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3456);
                composer2 = startRestartGroup;
                ComposerKt.sourceInformationMarkerStart(composer2, -1916975644, "CC(remember):EmployerNameScreen.kt#9igjgp");
                EmployerNameScreenKt$EmployerNameScreen$3$1 rememberedValue3 = composer2.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new EmployerNameScreenKt$EmployerNameScreen$3$1(focusRequester, null);
                    composer2.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EffectsKt.LaunchedEffect(lifecycle, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str4;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerNameScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit EmployerNameScreen$lambda$15;
                        EmployerNameScreen$lambda$15 = EmployerNameScreenKt.EmployerNameScreen$lambda$15(AddPensionViewModel.this, str3, z, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return EmployerNameScreen$lambda$15;
                    }
                });
                return;
            }
            return;
        }
        str2 = str;
        if ((i & 384) != 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final String EmployerNameScreen$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerNameScreen$lambda$10(SmithersContext smithersContext, FocusRequester focusRequester, final FocusManager focusManager, boolean z, final AddPensionViewModel addPensionViewModel, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C46@2222L10,47@2276L6,41@1949L366,51@2403L67,57@2644L65,49@2328L395:EmployerNameScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2040338402, i, -1, "com.moneyfarm.sections.pension.add.screens.EmployerNameScreen.<anonymous> (EmployerNameScreen.kt:41)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14597x7d7e9d25(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            String EmployerNameScreen$lambda$1 = EmployerNameScreen$lambda$1(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 2034864993, "CC(remember):EmployerNameScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerNameScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit EmployerNameScreen$lambda$10$lambda$5$lambda$4;
                        EmployerNameScreen$lambda$10$lambda$5$lambda$4 = EmployerNameScreenKt.EmployerNameScreen$lambda$10$lambda$5$lambda$4(MutableState.this, (String) obj);
                        return EmployerNameScreen$lambda$10$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier focusRequester2 = FocusRequesterModifierKt.focusRequester(Modifier.INSTANCE, focusRequester);
            int m8467getNexteUduSuo = ImeAction.INSTANCE.m8467getNexteUduSuo();
            ComposerKt.sourceInformationMarkerStart(composer, 2034872703, "CC(remember):EmployerNameScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(focusManager);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerNameScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit EmployerNameScreen$lambda$10$lambda$7$lambda$6;
                        EmployerNameScreen$lambda$10$lambda$7$lambda$6 = EmployerNameScreenKt.EmployerNameScreen$lambda$10$lambda$7$lambda$6(FocusManager.this);
                        return EmployerNameScreen$lambda$10$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextFieldKt.m12200MfTextFieldWwzLCwM(EmployerNameScreen$lambda$1, function1, focusRequester2, 1, 0, m8467getNexteUduSuo, null, null, false, null, (Function0) rememberedValue2, null, null, null, composer, 199728, 0, 15312);
            if (z) {
                composer.startReplaceGroup(-1343337535);
                ComposerKt.sourceInformation(composer, "62@2775L10,63@2906L96,63@2802L200");
                SpacersKt.Spacer16(composer, 0);
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14596x40791309(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(composer, 2034881118, "CC(remember):EmployerNameScreen.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(addPensionViewModel);
                Object rememberedValue3 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerNameScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit EmployerNameScreen$lambda$10$lambda$9$lambda$8;
                            EmployerNameScreen$lambda$10$lambda$9$lambda$8 = EmployerNameScreenKt.EmployerNameScreen$lambda$10$lambda$9$lambda$8(AddPensionViewModel.this);
                            return EmployerNameScreen$lambda$10$lambda$9$lambda$8;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A, null, 0, null, null, null, null, false, (Function0) rememberedValue3, composer, 0, 254);
            } else {
                composer.startReplaceGroup(-1346081500);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerNameScreen$lambda$10$lambda$5$lambda$4(MutableState mutableState, String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        mutableState.setValue(newValue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerNameScreen$lambda$10$lambda$7$lambda$6(FocusManager focusManager) {
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerNameScreen$lambda$10$lambda$9$lambda$8(AddPensionViewModel addPensionViewModel) {
        addPensionViewModel.onIntent(AddPensionIntent.EmployerNameUnknown.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerNameScreen$lambda$13(SmithersContext smithersContext, final AddPensionViewModel addPensionViewModel, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C77@3390L91,69@3059L422:EmployerNameScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1392324733, i, -1, "com.moneyfarm.sections.pension.add.screens.EmployerNameScreen.<anonymous> (EmployerNameScreen.kt:69)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
            boolean z = EmployerNameScreen$lambda$1(mutableState).length() > 0;
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2005716808, "CC(remember):EmployerNameScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(addPensionViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerNameScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit EmployerNameScreen$lambda$13$lambda$12$lambda$11;
                        EmployerNameScreen$lambda$13$lambda$12$lambda$11 = EmployerNameScreenKt.EmployerNameScreen$lambda$13$lambda$12$lambda$11(AddPensionViewModel.this, mutableState);
                        return EmployerNameScreen$lambda$13$lambda$12$lambda$11;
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
    public static final Unit EmployerNameScreen$lambda$13$lambda$12$lambda$11(AddPensionViewModel addPensionViewModel, MutableState mutableState) {
        addPensionViewModel.onIntent(new AddPensionIntent.EmployerNameSave(EmployerNameScreen$lambda$1(mutableState)));
        return Unit.INSTANCE;
    }
}
