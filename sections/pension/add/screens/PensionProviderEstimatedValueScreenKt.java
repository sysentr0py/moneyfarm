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
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import coil3.disk.DiskLruCache;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.MonetaryValue;
import com.moneyfarm.core.utils.MonetaryVisualTransformation;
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
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PensionProviderEstimatedValueScreen.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a!\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u008e\u0002"}, d2 = {"PensionProviderEstimatedValueScreen", "", "viewModel", "Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;", "defaultValue", "Ljava/math/BigDecimal;", "(Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;Ljava/math/BigDecimal;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease", "text", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PensionProviderEstimatedValueScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionProviderEstimatedValueScreen$lambda$20(AddPensionViewModel addPensionViewModel, BigDecimal bigDecimal, int i, int i2, Composer composer, int i3) {
        PensionProviderEstimatedValueScreen(addPensionViewModel, bigDecimal, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PensionProviderEstimatedValueScreen(final AddPensionViewModel viewModel, BigDecimal bigDecimal, Composer composer, final int i, final int i2) {
        int i3;
        BigDecimal bigDecimal2;
        final BigDecimal bigDecimal3;
        ScopeUpdateScope endRestartGroup;
        String str;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(-578898473);
        ComposerKt.sourceInformation(startRestartGroup, "C(PensionProviderEstimatedValueScreen)N(viewModel,defaultValue)37@1717L7,38@1749L151,43@1917L601,62@2545L29,63@2615L7,64@2674L7,69@2931L2057,115@5007L1030,66@2687L3356,140@6075L45,140@6049L71:PensionProviderEstimatedValueScreen.kt#ig31en");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            bigDecimal2 = bigDecimal;
            i3 |= startRestartGroup.changedInstance(bigDecimal2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                bigDecimal3 = bigDecimal2;
            } else {
                bigDecimal3 = i4 != 0 ? null : bigDecimal2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-578898473, i3, -1, "com.moneyfarm.sections.pension.add.screens.PensionProviderEstimatedValueScreen (PensionProviderEstimatedValueScreen.kt:36)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2024322094, "CC(remember):PensionProviderEstimatedValueScreen.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                Object obj = rememberedValue;
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    MonetaryValue monetaryValue = new MonetaryValue(smithersContext.currentPlatform(), 0);
                    BigDecimal bigDecimal4 = bigDecimal3 == null ? BigDecimal.ZERO : bigDecimal3;
                    Intrinsics.checkNotNull(bigDecimal4);
                    monetaryValue.setValue(bigDecimal4);
                    startRestartGroup.updateRememberedValue(monetaryValue);
                    obj = monetaryValue;
                }
                final MonetaryValue monetaryValue2 = (MonetaryValue) obj;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2024327920, "CC(remember):PensionProviderEstimatedValueScreen.kt#9igjgp");
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    if (bigDecimal3 == null || Intrinsics.areEqual(bigDecimal3, BigDecimal.ZERO)) {
                        str = "";
                    } else {
                        str = monetaryValue2.get_formattedValueWithoutCurrency();
                    }
                    rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(str, TextRangeKt.TextRange((bigDecimal3 == null || Intrinsics.areEqual(bigDecimal3, BigDecimal.ZERO)) ? 0 : monetaryValue2.get_formattedValueWithoutCurrency().length()), (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                final MutableState mutableState = (MutableState) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2024347444, "CC(remember):PensionProviderEstimatedValueScreen.kt#9igjgp");
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new FocusRequester();
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                final FocusRequester focusRequester = (FocusRequester) rememberedValue3;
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
                BaseAddPensionComposablesKt.BaseAddPensionScreen(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14586getPensionTransferFindCheckTransferPageAmountHeaderTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14585xe0a9780(), new MfSParam[0]), ComposableLambdaKt.rememberComposableLambda(704491902, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderEstimatedValueScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit PensionProviderEstimatedValueScreen$lambda$12;
                        PensionProviderEstimatedValueScreen$lambda$12 = PensionProviderEstimatedValueScreenKt.PensionProviderEstimatedValueScreen$lambda$12(MonetaryValue.this, smithersContext, focusRequester, focusManager, mutableState, (Composer) obj2, ((Integer) obj3).intValue());
                        return PensionProviderEstimatedValueScreen$lambda$12;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1479784035, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderEstimatedValueScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit PensionProviderEstimatedValueScreen$lambda$18;
                        PensionProviderEstimatedValueScreen$lambda$18 = PensionProviderEstimatedValueScreenKt.PensionProviderEstimatedValueScreen$lambda$18(SmithersContext.this, monetaryValue2, viewModel, mutableState, (Composer) obj2, ((Integer) obj3).intValue());
                        return PensionProviderEstimatedValueScreen$lambda$18;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3456);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2024460420, "CC(remember):PensionProviderEstimatedValueScreen.kt#9igjgp");
                PensionProviderEstimatedValueScreenKt$PensionProviderEstimatedValueScreen$3$1 rememberedValue4 = startRestartGroup.rememberedValue();
                if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new PensionProviderEstimatedValueScreenKt$PensionProviderEstimatedValueScreen$3$1(focusRequester, null);
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(lifecycle, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, startRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderEstimatedValueScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit PensionProviderEstimatedValueScreen$lambda$20;
                        PensionProviderEstimatedValueScreen$lambda$20 = PensionProviderEstimatedValueScreenKt.PensionProviderEstimatedValueScreen$lambda$20(AddPensionViewModel.this, bigDecimal3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        return PensionProviderEstimatedValueScreen$lambda$20;
                    }
                });
                return;
            }
            return;
        }
        bigDecimal2 = bigDecimal;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final TextFieldValue PensionProviderEstimatedValueScreen$lambda$3(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionProviderEstimatedValueScreen$lambda$12(final MonetaryValue monetaryValue, SmithersContext smithersContext, FocusRequester focusRequester, final FocusManager focusManager, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C79@3453L10,80@3507L6,76@3221L325,84@3634L736,110@4899L65,82@3559L1419:PensionProviderEstimatedValueScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(704491902, i, -1, "com.moneyfarm.sections.pension.add.screens.PensionProviderEstimatedValueScreen.<anonymous> (PensionProviderEstimatedValueScreen.kt:70)");
            }
            final String mo10998smithersCeaDx_A = (StringsKt.isBlank(PensionProviderEstimatedValueScreen$lambda$3(mutableState).getText()) || monetaryValue.get_value().compareTo(new BigDecimal(DiskLruCache.VERSION)) >= 0) ? null : smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14583xcb6c17d(), new MfSParam[0]);
            ComposableLambda composableLambda = null;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14584xc558eea(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            TextFieldValue PensionProviderEstimatedValueScreen$lambda$3 = PensionProviderEstimatedValueScreen$lambda$3(mutableState);
            MonetaryVisualTransformation monetaryVisualTransformation = new MonetaryVisualTransformation(monetaryValue, false, 2, null);
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            String formatAmount$default = MonetaryValue.formatAmount$default(monetaryValue, ZERO, 0, 2, null);
            boolean z = mo10998smithersCeaDx_A != null;
            if (mo10998smithersCeaDx_A == null) {
                composer.startReplaceGroup(-1985219061);
            } else {
                composer.startReplaceGroup(-1985219060);
                ComposerKt.sourceInformation(composer, "*105@4673L12");
                composableLambda = ComposableLambdaKt.rememberComposableLambda(975661107, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderEstimatedValueScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PensionProviderEstimatedValueScreen$lambda$12$lambda$7$lambda$6;
                        PensionProviderEstimatedValueScreen$lambda$12$lambda$7$lambda$6 = PensionProviderEstimatedValueScreenKt.PensionProviderEstimatedValueScreen$lambda$12$lambda$7$lambda$6(mo10998smithersCeaDx_A, (Composer) obj, ((Integer) obj2).intValue());
                        return PensionProviderEstimatedValueScreen$lambda$12$lambda$7$lambda$6;
                    }
                }, composer, 54);
            }
            composer.endReplaceGroup();
            ComposableLambda composableLambda2 = composableLambda;
            int m8521getNumberPjHm6EE = KeyboardType.INSTANCE.m8521getNumberPjHm6EE();
            Modifier focusRequester2 = FocusRequesterModifierKt.focusRequester(Modifier.INSTANCE, focusRequester);
            int m8467getNexteUduSuo = ImeAction.INSTANCE.m8467getNexteUduSuo();
            ComposerKt.sourceInformationMarkerStart(composer, -1588091714, "CC(remember):PensionProviderEstimatedValueScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(monetaryValue);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderEstimatedValueScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PensionProviderEstimatedValueScreen$lambda$12$lambda$9$lambda$8;
                        PensionProviderEstimatedValueScreen$lambda$12$lambda$9$lambda$8 = PensionProviderEstimatedValueScreenKt.PensionProviderEstimatedValueScreen$lambda$12$lambda$9$lambda$8(MonetaryValue.this, mutableState, (TextFieldValue) obj);
                        return PensionProviderEstimatedValueScreen$lambda$12$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            MonetaryVisualTransformation monetaryVisualTransformation2 = monetaryVisualTransformation;
            ComposerKt.sourceInformationMarkerStart(composer, -1588051905, "CC(remember):PensionProviderEstimatedValueScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(focusManager);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderEstimatedValueScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionProviderEstimatedValueScreen$lambda$12$lambda$11$lambda$10;
                        PensionProviderEstimatedValueScreen$lambda$12$lambda$11$lambda$10 = PensionProviderEstimatedValueScreenKt.PensionProviderEstimatedValueScreen$lambda$12$lambda$11$lambda$10(FocusManager.this);
                        return PensionProviderEstimatedValueScreen$lambda$12$lambda$11$lambda$10;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextFieldKt.m12201MfTextFielduWq5Gpg(PensionProviderEstimatedValueScreen$lambda$3, function1, focusRequester2, 1, m8521getNumberPjHm6EE, m8467getNexteUduSuo, monetaryVisualTransformation2, formatAmount$default, z, composableLambda2, (Function0) rememberedValue2, null, null, composer, 224256, 0, 6144);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionProviderEstimatedValueScreen$lambda$12$lambda$9$lambda$8(MonetaryValue monetaryValue, MutableState mutableState, TextFieldValue newInput) {
        TextFieldValue m8529copy3r_uNRQ$default;
        Intrinsics.checkNotNullParameter(newInput, "newInput");
        if (newInput.getText().length() != 0) {
            if (!StringsKt.isBlank(newInput.getText())) {
                monetaryValue.parseMonetaryValue(newInput.getText());
                String str = monetaryValue.get_formattedValueWithoutCurrency();
                if (!Intrinsics.areEqual(newInput.getText(), PensionProviderEstimatedValueScreen$lambda$3(mutableState).getText())) {
                    m8529copy3r_uNRQ$default = TextFieldValue.m8529copy3r_uNRQ$default(newInput, str, TextRangeKt.TextRange(str.length()), (TextRange) null, 4, (Object) null);
                } else {
                    m8529copy3r_uNRQ$default = TextFieldValue.m8529copy3r_uNRQ$default(newInput, str, 0L, (TextRange) null, 6, (Object) null);
                }
                mutableState.setValue(m8529copy3r_uNRQ$default);
            }
        } else {
            mutableState.setValue(newInput);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionProviderEstimatedValueScreen$lambda$12$lambda$7$lambda$6(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C105@4675L8:PensionProviderEstimatedValueScreen.kt#ig31en");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(975661107, i, -1, "com.moneyfarm.sections.pension.add.screens.PensionProviderEstimatedValueScreen.<anonymous>.<anonymous>.<anonymous> (PensionProviderEstimatedValueScreen.kt:105)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionProviderEstimatedValueScreen$lambda$12$lambda$11$lambda$10(FocusManager focusManager) {
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionProviderEstimatedValueScreen$lambda$18(SmithersContext smithersContext, final MonetaryValue monetaryValue, final AddPensionViewModel addPensionViewModel, MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C116@5021L1006:PensionProviderEstimatedValueScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1479784035, i, -1, "com.moneyfarm.sections.pension.add.screens.PensionProviderEstimatedValueScreen.<anonymous> (PensionProviderEstimatedValueScreen.kt:116)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1356341310, "C124@5437L215,119@5123L529,128@5669L9,133@5911L102,129@5695L318:PensionProviderEstimatedValueScreen.kt#ig31en");
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
            boolean z = PensionProviderEstimatedValueScreen$lambda$3(mutableState).getText().length() > 0 && monetaryValue.get_value().compareTo(new BigDecimal(DiskLruCache.VERSION)) >= 0;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1567764226, "CC(remember):PensionProviderEstimatedValueScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(monetaryValue) | composer.changedInstance(addPensionViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderEstimatedValueScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionProviderEstimatedValueScreen$lambda$18$lambda$17$lambda$14$lambda$13;
                        PensionProviderEstimatedValueScreen$lambda$18$lambda$17$lambda$14$lambda$13 = PensionProviderEstimatedValueScreenKt.PensionProviderEstimatedValueScreen$lambda$18$lambda$17$lambda$14$lambda$13(MonetaryValue.this, addPensionViewModel);
                        return PensionProviderEstimatedValueScreen$lambda$18$lambda$17$lambda$14$lambda$13;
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
            ComposerKt.sourceInformationMarkerStart(composer, -1567749171, "CC(remember):PensionProviderEstimatedValueScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(addPensionViewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.PensionProviderEstimatedValueScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionProviderEstimatedValueScreen$lambda$18$lambda$17$lambda$16$lambda$15;
                        PensionProviderEstimatedValueScreen$lambda$18$lambda$17$lambda$16$lambda$15 = PensionProviderEstimatedValueScreenKt.PensionProviderEstimatedValueScreen$lambda$18$lambda$17$lambda$16$lambda$15(AddPensionViewModel.this);
                        return PensionProviderEstimatedValueScreen$lambda$18$lambda$17$lambda$16$lambda$15;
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
    public static final Unit PensionProviderEstimatedValueScreen$lambda$18$lambda$17$lambda$14$lambda$13(MonetaryValue monetaryValue, AddPensionViewModel addPensionViewModel) {
        addPensionViewModel.onIntent(new AddPensionIntent.PensionEstimatedValueSave(Intrinsics.areEqual(monetaryValue.get_value(), BigDecimal.ZERO) ? null : monetaryValue.get_value()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionProviderEstimatedValueScreen$lambda$18$lambda$17$lambda$16$lambda$15(AddPensionViewModel addPensionViewModel) {
        addPensionViewModel.onIntent(AddPensionIntent.PensionEstimatedValueSkip.INSTANCE);
        return Unit.INSTANCE;
    }
}
