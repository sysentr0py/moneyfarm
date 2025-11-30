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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardType;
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
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.TextFieldKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.add.AddPensionIntent;
import com.moneyfarm.sections.pension.add.AddPensionViewModel;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EmploymentTimeScreen.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0007\u001a\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0002¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"EmploymentTimeScreen", "", "viewModel", "Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;", "defaultValueFrom", "", "defaultValueTo", "(Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "yearIsNotInRange", "", "year", "app_playStoreRelease", "employedFrom", "employedTo", "employedFromError", "employedToError"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class EmploymentTimeScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmploymentTimeScreen$lambda$31(AddPensionViewModel addPensionViewModel, String str, String str2, int i, int i2, Composer composer, int i3) {
        EmploymentTimeScreen(addPensionViewModel, str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void EmploymentTimeScreen(final AddPensionViewModel viewModel, String str, String str2, Composer composer, final int i, final int i2) {
        int i3;
        String str3;
        int i4;
        String str4;
        Composer composer2;
        final String str5;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(1052185484);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmploymentTimeScreen)N(viewModel,defaultValueFrom,defaultValueTo)33@1526L7,34@1574L7,36@1617L51,37@1691L49,38@1770L31,39@1829L31,41@1891L29,42@1948L29,43@2019L7,48@2294L3484,115@5797L545,45@2032L4316,129@6380L49,129@6354L75:EmploymentTimeScreen.kt#ig31en");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            str3 = str;
            i3 |= startRestartGroup.changed(str3) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                str4 = str2;
                i3 |= startRestartGroup.changed(str4) ? 256 : 128;
                if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    str5 = str3;
                } else {
                    String str6 = i5 != 0 ? null : str3;
                    if (i4 != 0) {
                        str4 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1052185484, i3, -1, "com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreen (EmploymentTimeScreen.kt:32)");
                    }
                    ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localSmithers);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    final SmithersContext smithersContext = (SmithersContext) consume;
                    ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume2 = startRestartGroup.consume(localLifecycleOwner);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Lifecycle lifecycle = ((LifecycleOwner) consume2).getLifecycle();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1832944063, "CC(remember):EmploymentTimeScreen.kt#9igjgp");
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str6 == null ? "" : str6, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    final MutableState mutableState = (MutableState) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1832946429, "CC(remember):EmploymentTimeScreen.kt#9igjgp");
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str4 == null ? "" : str4, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    final MutableState mutableState2 = (MutableState) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1832948939, "CC(remember):EmploymentTimeScreen.kt#9igjgp");
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    final MutableState mutableState3 = (MutableState) rememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1832950827, "CC(remember):EmploymentTimeScreen.kt#9igjgp");
                    Object rememberedValue4 = startRestartGroup.rememberedValue();
                    if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                    }
                    final MutableState mutableState4 = (MutableState) rememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1832952809, "CC(remember):EmploymentTimeScreen.kt#9igjgp");
                    Object rememberedValue5 = startRestartGroup.rememberedValue();
                    if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue5 = new FocusRequester();
                        startRestartGroup.updateRememberedValue(rememberedValue5);
                    }
                    final FocusRequester focusRequester = (FocusRequester) rememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1832954633, "CC(remember):EmploymentTimeScreen.kt#9igjgp");
                    Object rememberedValue6 = startRestartGroup.rememberedValue();
                    if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue6 = new FocusRequester();
                        startRestartGroup.updateRememberedValue(rememberedValue6);
                    }
                    final FocusRequester focusRequester2 = (FocusRequester) rememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume3 = startRestartGroup.consume(localFocusManager);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    final FocusManager focusManager = (FocusManager) consume3;
                    BaseAddPensionComposablesKt.BaseAddPensionScreen(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14609x68755ffe(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14608x75400a95(), new MfSParam[0]), ComposableLambdaKt.rememberComposableLambda(-993039291, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit EmploymentTimeScreen$lambda$26;
                            EmploymentTimeScreen$lambda$26 = EmploymentTimeScreenKt.EmploymentTimeScreen$lambda$26(SmithersContext.this, focusRequester, focusRequester2, focusManager, mutableState, mutableState3, mutableState2, mutableState4, (Composer) obj, ((Integer) obj2).intValue());
                            return EmploymentTimeScreen$lambda$26;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1696902266, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit EmploymentTimeScreen$lambda$29;
                            EmploymentTimeScreen$lambda$29 = EmploymentTimeScreenKt.EmploymentTimeScreen$lambda$29(SmithersContext.this, viewModel, mutableState, mutableState2, mutableState3, mutableState4, (Composer) obj, ((Integer) obj2).intValue());
                            return EmploymentTimeScreen$lambda$29;
                        }
                    }, startRestartGroup, 54), startRestartGroup, 3456);
                    composer2 = startRestartGroup;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833096477, "CC(remember):EmploymentTimeScreen.kt#9igjgp");
                    EmploymentTimeScreenKt$EmploymentTimeScreen$3$1 rememberedValue7 = composer2.rememberedValue();
                    if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue7 = new EmploymentTimeScreenKt$EmploymentTimeScreen$3$1(focusRequester, null);
                        composer2.updateRememberedValue(rememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    EffectsKt.LaunchedEffect(lifecycle, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue7, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str6;
                }
                final String str7 = str4;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit EmploymentTimeScreen$lambda$31;
                            EmploymentTimeScreen$lambda$31 = EmploymentTimeScreenKt.EmploymentTimeScreen$lambda$31(AddPensionViewModel.this, str5, str7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return EmploymentTimeScreen$lambda$31;
                        }
                    });
                    return;
                }
                return;
            }
            str4 = str2;
            if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            }
            final String str72 = str4;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        str3 = str;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        str4 = str2;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
        }
        final String str722 = str4;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final String EmploymentTimeScreen$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String EmploymentTimeScreen$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String EmploymentTimeScreen$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String EmploymentTimeScreen$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmploymentTimeScreen$lambda$26(final SmithersContext smithersContext, FocusRequester focusRequester, final FocusRequester focusRequester2, final FocusManager focusManager, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C52@2547L10,53@2601L6,49@2308L332,57@2736L501,74@3668L78,76@3822L71,55@2653L1254,80@3920L10,84@4180L10,85@4234L6,81@3943L330,89@4367L747,103@5322L74,110@5689L65,87@4286L1482:EmploymentTimeScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-993039291, i, -1, "com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreen.<anonymous> (EmploymentTimeScreen.kt:49)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14604xb0918ed(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            String EmploymentTimeScreen$lambda$1 = EmploymentTimeScreen$lambda$1(mutableState);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14610xabe963a9(), new MfSParam[0]);
            int m8521getNumberPjHm6EE = KeyboardType.INSTANCE.m8521getNumberPjHm6EE();
            Modifier testTag = TestTagKt.testTag(FocusRequesterModifierKt.focusRequester(Modifier.INSTANCE, focusRequester), "FromTextField");
            boolean z = EmploymentTimeScreen$lambda$7(mutableState2).length() > 0;
            int m8467getNexteUduSuo = ImeAction.INSTANCE.m8467getNexteUduSuo();
            ComposerKt.sourceInformationMarkerStart(composer, -828004294, "CC(remember):EmploymentTimeScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(smithersContext);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit EmploymentTimeScreen$lambda$26$lambda$16$lambda$15;
                        EmploymentTimeScreen$lambda$26$lambda$16$lambda$15 = EmploymentTimeScreenKt.EmploymentTimeScreen$lambda$26$lambda$16$lambda$15(SmithersContext.this, mutableState, mutableState2, (String) obj);
                        return EmploymentTimeScreen$lambda$26$lambda$16$lambda$15;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(692719717, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EmploymentTimeScreen$lambda$26$lambda$17;
                    EmploymentTimeScreen$lambda$26$lambda$17 = EmploymentTimeScreenKt.EmploymentTimeScreen$lambda$26$lambda$17(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return EmploymentTimeScreen$lambda$26$lambda$17;
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -827969972, "CC(remember):EmploymentTimeScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit EmploymentTimeScreen$lambda$26$lambda$19$lambda$18;
                        EmploymentTimeScreen$lambda$26$lambda$19$lambda$18 = EmploymentTimeScreenKt.EmploymentTimeScreen$lambda$26$lambda$19$lambda$18(FocusRequester.this);
                        return EmploymentTimeScreen$lambda$26$lambda$19$lambda$18;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextFieldKt.m12200MfTextFieldWwzLCwM(EmploymentTimeScreen$lambda$1, function1, testTag, 1, m8521getNumberPjHm6EE, m8467getNexteUduSuo, null, mo10998smithersCeaDx_A, z, rememberComposableLambda, (Function0) rememberedValue2, null, null, null, composer, 805530624, 6, 14400);
            SpacersKt.Spacer24(composer, 0);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14607xf25a67fc(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            String EmploymentTimeScreen$lambda$4 = EmploymentTimeScreen$lambda$4(mutableState3);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14610xabe963a9(), new MfSParam[0]);
            boolean z2 = EmploymentTimeScreen$lambda$10(mutableState4).length() > 0;
            Modifier testTag2 = TestTagKt.testTag(FocusRequesterModifierKt.focusRequester(Modifier.INSTANCE, focusRequester2), "ToTextField");
            int m8521getNumberPjHm6EE2 = KeyboardType.INSTANCE.m8521getNumberPjHm6EE();
            int m8467getNexteUduSuo2 = ImeAction.INSTANCE.m8467getNexteUduSuo();
            ComposerKt.sourceInformationMarkerStart(composer, -827951856, "CC(remember):EmploymentTimeScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(smithersContext);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit EmploymentTimeScreen$lambda$26$lambda$22$lambda$21;
                        EmploymentTimeScreen$lambda$26$lambda$22$lambda$21 = EmploymentTimeScreenKt.EmploymentTimeScreen$lambda$26$lambda$22$lambda$21(SmithersContext.this, mutableState3, mutableState, mutableState4, (String) obj);
                        return EmploymentTimeScreen$lambda$26$lambda$22$lambda$21;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function1 function12 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(2094767644, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EmploymentTimeScreen$lambda$26$lambda$23;
                    EmploymentTimeScreen$lambda$26$lambda$23 = EmploymentTimeScreenKt.EmploymentTimeScreen$lambda$26$lambda$23(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return EmploymentTimeScreen$lambda$26$lambda$23;
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -827910234, "CC(remember):EmploymentTimeScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(focusManager);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit EmploymentTimeScreen$lambda$26$lambda$25$lambda$24;
                        EmploymentTimeScreen$lambda$26$lambda$25$lambda$24 = EmploymentTimeScreenKt.EmploymentTimeScreen$lambda$26$lambda$25$lambda$24(FocusManager.this);
                        return EmploymentTimeScreen$lambda$26$lambda$25$lambda$24;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextFieldKt.m12200MfTextFieldWwzLCwM(EmploymentTimeScreen$lambda$4, function12, testTag2, 1, m8521getNumberPjHm6EE2, m8467getNexteUduSuo2, null, mo10998smithersCeaDx_A2, z2, rememberComposableLambda2, (Function0) rememberedValue4, null, null, null, composer, 805530624, 0, 14400);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmploymentTimeScreen$lambda$26$lambda$16$lambda$15(SmithersContext smithersContext, MutableState mutableState, MutableState mutableState2, String newValue) {
        String str;
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        if (newValue.length() <= 4) {
            String str2 = newValue;
            int i = 0;
            while (true) {
                if (i < str2.length()) {
                    if (!Character.isDigit(str2.charAt(i))) {
                        break;
                    }
                    i++;
                } else {
                    mutableState.setValue(newValue);
                    break;
                }
            }
        }
        if (EmploymentTimeScreen$lambda$1(mutableState).length() == 4 && yearIsNotInRange(EmploymentTimeScreen$lambda$1(mutableState))) {
            str = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14603x16ddd63a(), new MfSParam[0]);
        } else {
            str = "";
        }
        mutableState2.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmploymentTimeScreen$lambda$26$lambda$17(MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C74@3670L74:EmploymentTimeScreen.kt#ig31en");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(692719717, i, -1, "com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreen.<anonymous>.<anonymous> (EmploymentTimeScreen.kt:74)");
            }
            TextKt.m2626Text4IGK_g(EmploymentTimeScreen$lambda$7(mutableState), TestTagKt.testTag(Modifier.INSTANCE, "FromTextFieldError"), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmploymentTimeScreen$lambda$26$lambda$19$lambda$18(FocusRequester focusRequester) {
        FocusRequester.m5741requestFocus3ESFkO8$default(focusRequester, 0, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmploymentTimeScreen$lambda$26$lambda$22$lambda$21(SmithersContext smithersContext, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, String newValue) {
        String str;
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        if (newValue.length() <= 4) {
            String str2 = newValue;
            int i = 0;
            while (true) {
                if (i < str2.length()) {
                    if (!Character.isDigit(str2.charAt(i))) {
                        break;
                    }
                    i++;
                } else {
                    mutableState.setValue(newValue);
                    break;
                }
            }
        }
        if (EmploymentTimeScreen$lambda$4(mutableState).length() == 4 && yearIsNotInRange(EmploymentTimeScreen$lambda$4(mutableState))) {
            str = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14606x1577484b(), new MfSParam[0]);
        } else if (EmploymentTimeScreen$lambda$1(mutableState2).length() == 4 && EmploymentTimeScreen$lambda$4(mutableState).length() == 4 && Integer.parseInt(EmploymentTimeScreen$lambda$1(mutableState2)) > Integer.parseInt(EmploymentTimeScreen$lambda$4(mutableState))) {
            str = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14605x7601901(), new MfSParam[0]);
        } else {
            str = "";
        }
        mutableState3.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmploymentTimeScreen$lambda$26$lambda$23(MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C103@5324L70:EmploymentTimeScreen.kt#ig31en");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2094767644, i, -1, "com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreen.<anonymous>.<anonymous> (EmploymentTimeScreen.kt:103)");
            }
            TextKt.m2626Text4IGK_g(EmploymentTimeScreen$lambda$10(mutableState), TestTagKt.testTag(Modifier.INSTANCE, "ToTextFieldError"), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmploymentTimeScreen$lambda$26$lambda$25$lambda$24(FocusManager focusManager) {
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmploymentTimeScreen$lambda$29(SmithersContext smithersContext, final AddPensionViewModel addPensionViewModel, final MutableState mutableState, final MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C123@6219L113,116@5811L521:EmploymentTimeScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1696902266, i, -1, "com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreen.<anonymous> (EmploymentTimeScreen.kt:116)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
            boolean z = EmploymentTimeScreen$lambda$1(mutableState).length() == 4 && EmploymentTimeScreen$lambda$4(mutableState2).length() == 4 && EmploymentTimeScreen$lambda$7(mutableState3).length() == 0 && EmploymentTimeScreen$lambda$10(mutableState4).length() == 0;
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1364508471, "CC(remember):EmploymentTimeScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(addPensionViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit EmploymentTimeScreen$lambda$29$lambda$28$lambda$27;
                        EmploymentTimeScreen$lambda$29$lambda$28$lambda$27 = EmploymentTimeScreenKt.EmploymentTimeScreen$lambda$29$lambda$28$lambda$27(AddPensionViewModel.this, mutableState, mutableState2);
                        return EmploymentTimeScreen$lambda$29$lambda$28$lambda$27;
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
    public static final Unit EmploymentTimeScreen$lambda$29$lambda$28$lambda$27(AddPensionViewModel addPensionViewModel, MutableState mutableState, MutableState mutableState2) {
        addPensionViewModel.onIntent(new AddPensionIntent.EmploymentTimeSave(EmploymentTimeScreen$lambda$1(mutableState), EmploymentTimeScreen$lambda$4(mutableState2)));
        return Unit.INSTANCE;
    }

    private static final boolean yearIsNotInRange(String str) {
        int i = Calendar.getInstance().get(1);
        int parseInt = Integer.parseInt(str);
        boolean z = false;
        if (1900 <= parseInt && parseInt <= i) {
            z = true;
        }
        return !z;
    }
}
