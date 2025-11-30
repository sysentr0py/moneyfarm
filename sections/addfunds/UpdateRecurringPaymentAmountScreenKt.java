package com.moneyfarm.sections.addfunds;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.MonetaryValue;
import com.moneyfarm.core.utils.MonetaryValueKt;
import com.moneyfarm.core.utils.MonetaryVisualTransformation;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.TextFieldKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: UpdateRecurringPaymentAmountScreen.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\u001a@\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u0010²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002"}, d2 = {"UpdateRecurringPaymentAmountScreen", "", "route", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute$UpdateAmount;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "onContinue", "Lkotlin/Function1;", "Ljava/math/BigDecimal;", "Lkotlin/ParameterName;", "name", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "(Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute$UpdateAmount;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "UpdateRecurringPaymentAmountStartPreview", "(Landroidx/compose/runtime/Composer;I)V", "UpdateRecurringPaymentAmountValidPreview", "app_playStoreRelease", "text", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class UpdateRecurringPaymentAmountScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateRecurringPaymentAmountScreen$lambda$13(UpdateRecurringPaymentOrderRoute.UpdateAmount updateAmount, PaddingValues paddingValues, Function1 function1, int i, Composer composer, int i2) {
        UpdateRecurringPaymentAmountScreen(updateAmount, paddingValues, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateRecurringPaymentAmountStartPreview$lambda$14(int i, Composer composer, int i2) {
        UpdateRecurringPaymentAmountStartPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateRecurringPaymentAmountValidPreview$lambda$15(int i, Composer composer, int i2) {
        UpdateRecurringPaymentAmountValidPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void UpdateRecurringPaymentAmountScreen(final UpdateRecurringPaymentOrderRoute.UpdateAmount route, final PaddingValues contentPadding, final Function1<? super BigDecimal, Unit> onContinue, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        Composer startRestartGroup = composer.startRestartGroup(940133395);
        ComposerKt.sourceInformation(startRestartGroup, "C(UpdateRecurringPaymentAmountScreen)N(route,contentPadding,onContinue)42@1912L7,43@1945L29,44@2000L284,44@1979L305,52@2309L142,57@2482L18,58@2505L2049:UpdateRecurringPaymentAmountScreen.kt#kpo5p4");
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(route) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(contentPadding) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onContinue) ? 256 : 128;
        }
        int i4 = 0;
        if (startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(940133395, i2, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentAmountScreen (UpdateRecurringPaymentAmountScreen.kt:41)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1525068144, "CC(remember):UpdateRecurringPaymentAmountScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new FocusRequester();
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            FocusRequester focusRequester = (FocusRequester) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1525070159, "CC(remember):UpdateRecurringPaymentAmountScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = (Function2) new UpdateRecurringPaymentAmountScreenKt$UpdateRecurringPaymentAmountScreen$1$1(focusRequester, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1525079905, "CC(remember):UpdateRecurringPaymentAmountScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            Object obj = rememberedValue3;
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                MonetaryValue monetaryValue = new MonetaryValue(I18n.INSTANCE.getPlatformData().getPlatform(), i4, i3, defaultConstructorMarker);
                monetaryValue.setValue(new BigDecimal(String.valueOf(route.getPrefillValue())));
                startRestartGroup.updateRememberedValue(monetaryValue);
                obj = monetaryValue;
            }
            final MonetaryValue monetaryValue2 = (MonetaryValue) obj;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState<TextFieldValue> asTextFieldValue = MonetaryValueKt.asTextFieldValue(monetaryValue2, startRestartGroup, 0);
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(PaddingKt.padding(Modifier.INSTANCE, contentPadding), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = i2;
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1023127297, "C65@2756L10,66@2806L6,63@2633L208,68@2850L9,76@3217L10,77@3270L6,69@2868L441,79@3318L10,82@3451L10,83@3504L6,80@3337L202,85@3548L9,90@3805L141,95@3974L242,86@3566L708,104@4283L38,105@4443L55,105@4330L218:UpdateRecurringPaymentAmountScreen.kt#kpo5p4");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16893getRecurringPlanPaymentsEditSubtitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH4(), startRestartGroup, 0, 0, 65530);
            SpacersKt.Spacer8(startRestartGroup, 0);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16892getRecurringPlanPaymentsEditDescriptionJxLJQgU(), new MfSParam(MfSParam.Key.Current.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, route.getPaymentAmount(), false, false, (String) null, false, 30, (Object) null)), new MfSParam(MfSParam.Key.Amount.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, route.getRecurringPlanAmount(), false, false, (String) null, false, 30, (Object) null))), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65530);
            SpacersKt.Spacer16(startRestartGroup, 0);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16891getRecurringPlanPaymentsEditAmountJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65530);
            SpacersKt.Spacer4(startRestartGroup, 0);
            TextFieldValue UpdateRecurringPaymentAmountScreen$lambda$4 = UpdateRecurringPaymentAmountScreen$lambda$4(asTextFieldValue);
            MonetaryVisualTransformation monetaryVisualTransformation = new MonetaryVisualTransformation(monetaryValue2, false);
            Modifier focusRequester2 = FocusRequesterModifierKt.focusRequester(Modifier.INSTANCE, focusRequester);
            int m8521getNumberPjHm6EE = KeyboardType.INSTANCE.m8521getNumberPjHm6EE();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1695536362, "CC(remember):UpdateRecurringPaymentAmountScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(monetaryValue2) | startRestartGroup.changed(asTextFieldValue);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentAmountScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit UpdateRecurringPaymentAmountScreen$lambda$12$lambda$8$lambda$7;
                        UpdateRecurringPaymentAmountScreen$lambda$12$lambda$8$lambda$7 = UpdateRecurringPaymentAmountScreenKt.UpdateRecurringPaymentAmountScreen$lambda$12$lambda$8$lambda$7(MonetaryValue.this, asTextFieldValue, (TextFieldValue) obj2);
                        return UpdateRecurringPaymentAmountScreen$lambda$12$lambda$8$lambda$7;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            TextFieldKt.m12201MfTextFielduWq5Gpg(UpdateRecurringPaymentAmountScreen$lambda$4, (Function1) rememberedValue4, focusRequester2, 0, m8521getNumberPjHm6EE, 0, monetaryVisualTransformation, null, false, null, null, ComposableLambdaKt.rememberComposableLambda(-1500459462, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentAmountScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit UpdateRecurringPaymentAmountScreen$lambda$12$lambda$9;
                    UpdateRecurringPaymentAmountScreen$lambda$12$lambda$9 = UpdateRecurringPaymentAmountScreenKt.UpdateRecurringPaymentAmountScreen$lambda$12$lambda$9(MonetaryValue.this, (Composer) obj2, ((Integer) obj3).intValue());
                    return UpdateRecurringPaymentAmountScreen$lambda$12$lambda$9;
                }
            }, startRestartGroup, 54), null, startRestartGroup, 24576, 48, 6056);
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, 0);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            boolean z = monetaryValue2.get_value().compareTo(BigDecimal.ZERO) > 0;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1695516032, "CC(remember):UpdateRecurringPaymentAmountScreen.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(monetaryValue2) | ((i5 & 896) == 256);
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentAmountScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit UpdateRecurringPaymentAmountScreen$lambda$12$lambda$11$lambda$10;
                        UpdateRecurringPaymentAmountScreen$lambda$12$lambda$11$lambda$10 = UpdateRecurringPaymentAmountScreenKt.UpdateRecurringPaymentAmountScreen$lambda$12$lambda$11$lambda$10(Function1.this, monetaryValue2);
                        return UpdateRecurringPaymentAmountScreen$lambda$12$lambda$11$lambda$10;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, null, null, null, null, z, false, (Function0) rememberedValue5, startRestartGroup, 48, 188);
            composer2 = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentAmountScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit UpdateRecurringPaymentAmountScreen$lambda$13;
                    UpdateRecurringPaymentAmountScreen$lambda$13 = UpdateRecurringPaymentAmountScreenKt.UpdateRecurringPaymentAmountScreen$lambda$13(UpdateRecurringPaymentOrderRoute.UpdateAmount.this, contentPadding, onContinue, i, (Composer) obj2, ((Integer) obj3).intValue());
                    return UpdateRecurringPaymentAmountScreen$lambda$13;
                }
            });
        }
    }

    private static final TextFieldValue UpdateRecurringPaymentAmountScreen$lambda$4(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateRecurringPaymentAmountScreen$lambda$12$lambda$8$lambda$7(MonetaryValue monetaryValue, final MutableState mutableState, TextFieldValue newInput) {
        Intrinsics.checkNotNullParameter(newInput, "newInput");
        MonetaryValueKt.handleInputChange(monetaryValue, newInput, UpdateRecurringPaymentAmountScreen$lambda$4(mutableState), new Function1() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentAmountScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit UpdateRecurringPaymentAmountScreen$lambda$12$lambda$8$lambda$7$lambda$6;
                UpdateRecurringPaymentAmountScreen$lambda$12$lambda$8$lambda$7$lambda$6 = UpdateRecurringPaymentAmountScreenKt.UpdateRecurringPaymentAmountScreen$lambda$12$lambda$8$lambda$7$lambda$6(MutableState.this, (TextFieldValue) obj);
                return UpdateRecurringPaymentAmountScreen$lambda$12$lambda$8$lambda$7$lambda$6;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateRecurringPaymentAmountScreen$lambda$12$lambda$8$lambda$7$lambda$6(MutableState mutableState, TextFieldValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateRecurringPaymentAmountScreen$lambda$12$lambda$9(MonetaryValue monetaryValue, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C98@4098L10,99@4159L6,96@3992L210:UpdateRecurringPaymentAmountScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1500459462, i, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentAmountScreen.<anonymous>.<anonymous> (UpdateRecurringPaymentAmountScreen.kt:96)");
            }
            String currencySymbol$app_playStoreRelease = monetaryValue.getCurrencySymbol$app_playStoreRelease();
            Intrinsics.checkNotNullExpressionValue(currencySymbol$app_playStoreRelease, "<get-currencySymbol>(...)");
            TextKt.m2626Text4IGK_g(currencySymbol$app_playStoreRelease, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12662getLighter0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateRecurringPaymentAmountScreen$lambda$12$lambda$11$lambda$10(Function1 function1, MonetaryValue monetaryValue) {
        function1.invoke(monetaryValue.get_value());
        return Unit.INSTANCE;
    }

    public static final void UpdateRecurringPaymentAmountStartPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(462483716);
        ComposerKt.sourceInformation(startRestartGroup, "C(UpdateRecurringPaymentAmountStartPreview)114@4632L344:UpdateRecurringPaymentAmountScreen.kt#kpo5p4");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(462483716, i, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentAmountStartPreview (UpdateRecurringPaymentAmountScreen.kt:113)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UpdateRecurringPaymentAmountScreenKt.INSTANCE.m18203getLambda$1477819640$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentAmountScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UpdateRecurringPaymentAmountStartPreview$lambda$14;
                    UpdateRecurringPaymentAmountStartPreview$lambda$14 = UpdateRecurringPaymentAmountScreenKt.UpdateRecurringPaymentAmountStartPreview$lambda$14(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UpdateRecurringPaymentAmountStartPreview$lambda$14;
                }
            });
        }
    }

    public static final void UpdateRecurringPaymentAmountValidPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(329376158);
        ComposerKt.sourceInformation(startRestartGroup, "C(UpdateRecurringPaymentAmountValidPreview)130@5054L347:UpdateRecurringPaymentAmountScreen.kt#kpo5p4");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(329376158, i, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentAmountValidPreview (UpdateRecurringPaymentAmountScreen.kt:129)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UpdateRecurringPaymentAmountScreenKt.INSTANCE.m18205getLambda$1610927198$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentAmountScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UpdateRecurringPaymentAmountValidPreview$lambda$15;
                    UpdateRecurringPaymentAmountValidPreview$lambda$15 = UpdateRecurringPaymentAmountScreenKt.UpdateRecurringPaymentAmountValidPreview$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UpdateRecurringPaymentAmountValidPreview$lambda$15;
                }
            });
        }
    }
}
