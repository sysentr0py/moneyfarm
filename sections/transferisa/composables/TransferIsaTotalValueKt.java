package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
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
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.MonetaryValue;
import com.moneyfarm.core.utils.MonetaryVisualTransformation;
import com.moneyfarm.ds.composables.ButtonSimpleBarKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.TextFieldKt;
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.composables.models.CheckboxState;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.I18n;
import com.salesforce.marketingcloud.analytics.stats.b;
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

/* compiled from: TransferIsaTotalValue.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001aW\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001a\b\u0010\u000e\u001a\u00020\u0003H\u0007\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002"}, d2 = {"TransferIsaTotalValue", "", "state", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaTotalValueUiState;", "onTotalValue", "Lkotlin/Function1;", "Ljava/math/BigDecimal;", "onFullTransfer", "", "onContinue", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/transferisa/composables/TransferIsaTotalValueUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "transferIsaTotalValueContent", "TransferIsaTotalValuePreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "text", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferIsaTotalValueKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaTotalValue$lambda$14(TransferIsaTotalValueUiState transferIsaTotalValueUiState, Function1 function1, Function1 function12, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        TransferIsaTotalValue(transferIsaTotalValueUiState, function1, function12, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaTotalValuePreview$lambda$15(int i, Composer composer, int i2) {
        TransferIsaTotalValuePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TransferIsaTotalValue(final TransferIsaTotalValueUiState state, final Function1<? super BigDecimal, Unit> onTotalValue, Function1<? super Boolean, Unit> onFullTransfer, Function0<Unit> onContinue, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Function1<? super Boolean, Unit> function1;
        final Function0<Unit> function0;
        Composer composer2;
        ScopeUpdateScope endRestartGroup;
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onTotalValue, "onTotalValue");
        Intrinsics.checkNotNullParameter(onFullTransfer, "onFullTransfer");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        Composer startRestartGroup = composer.startRestartGroup(2064701064);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaTotalValue)N(state,onTotalValue,onFullTransfer,onContinue,modifier)42@2101L29,44@2156L142,50@2316L561,69@2883L2511,139@5421L284,139@5400L305:TransferIsaTotalValue.kt#m1fsll");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onTotalValue) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onFullTransfer) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onContinue) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
            if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                function1 = onFullTransfer;
                function0 = onContinue;
                startRestartGroup.skipToGroupEnd();
                composer2 = startRestartGroup;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2064701064, i3, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaTotalValue (TransferIsaTotalValue.kt:41)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -97160891, "CC(remember):TransferIsaTotalValue.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new FocusRequester();
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                FocusRequester focusRequester = (FocusRequester) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -97159018, "CC(remember):TransferIsaTotalValue.kt#9igjgp");
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                Object obj = rememberedValue2;
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    MonetaryValue monetaryValue = new MonetaryValue(I18n.INSTANCE.getPlatformData().getPlatform(), 2);
                    monetaryValue.setValue(state.getTotalValue());
                    startRestartGroup.updateRememberedValue(monetaryValue);
                    obj = monetaryValue;
                }
                final MonetaryValue monetaryValue2 = (MonetaryValue) obj;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -97153479, "CC(remember):TransferIsaTotalValue.kt#9igjgp");
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    if (Intrinsics.areEqual(state.getTotalValue(), BigDecimal.ZERO)) {
                        str = "";
                    } else {
                        str = monetaryValue2.get_formattedValueWithoutCurrency();
                    }
                    rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(str, TextRangeKt.TextRange(Intrinsics.areEqual(state.getTotalValue(), BigDecimal.ZERO) ? 0 : monetaryValue2.get_formattedValueWithoutCurrency().length()), (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                final MutableState mutableState = (MutableState) rememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier3 = companion;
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 786526274, "C78@3221L6,79@3283L10,70@2921L385,87@3520L874,82@3316L1306,122@4893L39,115@4632L401,126@5043L38,128@5107L281,128@5091L297:TransferIsaTotalValue.kt#m1fsll");
                TextKt.m2626Text4IGK_g(state.getHeadingTitle(), PaddingKt.m1224paddingqDBjuR0(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, 0, 0, 65528);
                Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(FocusRequesterModifierKt.focusRequester(Modifier.INSTANCE, focusRequester), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                TextFieldValue TransferIsaTotalValue$lambda$4 = TransferIsaTotalValue$lambda$4(mutableState);
                MonetaryVisualTransformation monetaryVisualTransformation = new MonetaryVisualTransformation(monetaryValue2, false, 2, null);
                BigDecimal ZERO = BigDecimal.ZERO;
                Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
                String formatAmount$default = MonetaryValue.formatAmount$default(monetaryValue2, ZERO, 0, 2, null);
                int m8521getNumberPjHm6EE = KeyboardType.INSTANCE.m8521getNumberPjHm6EE();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1965052040, "CC(remember):TransferIsaTotalValue.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(monetaryValue2) | ((i3 & b.p) == 32);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaTotalValueKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit TransferIsaTotalValue$lambda$12$lambda$8$lambda$7;
                            TransferIsaTotalValue$lambda$12$lambda$8$lambda$7 = TransferIsaTotalValueKt.TransferIsaTotalValue$lambda$12$lambda$8$lambda$7(MonetaryValue.this, onTotalValue, mutableState, (TextFieldValue) obj2);
                            return TransferIsaTotalValue$lambda$12$lambda$8$lambda$7;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                TextFieldKt.m12201MfTextFielduWq5Gpg(TransferIsaTotalValue$lambda$4, (Function1) rememberedValue4, m1223paddingVpY3zN4$default, 1, m8521getNumberPjHm6EE, 0, monetaryVisualTransformation, formatAmount$default, false, null, null, null, null, startRestartGroup, 27648, 0, 7968);
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null);
                String transferFullLabel = state.getTransferFullLabel();
                CheckboxState checkboxState = state.getTransferFull() ? CheckboxState.Filled : CheckboxState.Empty;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1965095141, "CC(remember):TransferIsaTotalValue.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(state) | ((i3 & 896) == 256);
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    function1 = onFullTransfer;
                    rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaTotalValueKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit TransferIsaTotalValue$lambda$12$lambda$10$lambda$9;
                            TransferIsaTotalValue$lambda$12$lambda$10$lambda$9 = TransferIsaTotalValueKt.TransferIsaTotalValue$lambda$12$lambda$10$lambda$9(Function1.this, state);
                            return TransferIsaTotalValue$lambda$12$lambda$10$lambda$9;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue5);
                } else {
                    function1 = onFullTransfer;
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                TickersKt.Checkbox(transferFullLabel, (Function0) rememberedValue5, m1225paddingqDBjuR0$default, false, null, checkboxState, startRestartGroup, 0, 24);
                Composer composer3 = startRestartGroup;
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer3, 0);
                function0 = onContinue;
                ButtonSimpleBarKt.ButtonSimpleBar(null, null, ComposableLambdaKt.rememberComposableLambda(-2016474496, true, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaTotalValueKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit TransferIsaTotalValue$lambda$12$lambda$11;
                        TransferIsaTotalValue$lambda$12$lambda$11 = TransferIsaTotalValueKt.TransferIsaTotalValue$lambda$12$lambda$11(TransferIsaTotalValueUiState.this, function0, (Composer) obj2, ((Integer) obj3).intValue());
                        return TransferIsaTotalValue$lambda$12$lambda$11;
                    }
                }, composer3, 54), composer3, 384, 3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -97054396, "CC(remember):TransferIsaTotalValue.kt#9igjgp");
                TransferIsaTotalValueKt$TransferIsaTotalValue$2$1 rememberedValue6 = composer3.rememberedValue();
                if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new TransferIsaTotalValueKt$TransferIsaTotalValue$2$1(focusRequester, null);
                    composer3.updateRememberedValue(rememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, composer3, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
                composer2 = composer3;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                final Function1<? super Boolean, Unit> function12 = function1;
                final Modifier modifier4 = modifier2;
                final Function0<Unit> function02 = function0;
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaTotalValueKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit TransferIsaTotalValue$lambda$14;
                        TransferIsaTotalValue$lambda$14 = TransferIsaTotalValueKt.TransferIsaTotalValue$lambda$14(TransferIsaTotalValueUiState.this, onTotalValue, function12, function02, modifier4, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        return TransferIsaTotalValue$lambda$14;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final TextFieldValue TransferIsaTotalValue$lambda$4(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit TransferIsaTotalValue$lambda$12$lambda$8$lambda$7(MonetaryValue monetaryValue, Function1 function1, MutableState mutableState, TextFieldValue newInput) {
        TextFieldValue textFieldValue;
        TextFieldValue m8529copy3r_uNRQ$default;
        Intrinsics.checkNotNullParameter(newInput, "newInput");
        if (newInput.getText().length() != 0) {
            if (!StringsKt.isBlank(newInput.getText())) {
                monetaryValue.parseMonetaryValue(newInput.getText());
                String str = monetaryValue.get_formattedValueWithoutCurrency();
                if (!Intrinsics.areEqual(newInput.getText(), TransferIsaTotalValue$lambda$4(mutableState).getText())) {
                    textFieldValue = newInput;
                    m8529copy3r_uNRQ$default = TextFieldValue.m8529copy3r_uNRQ$default(textFieldValue, str, TextRangeKt.TextRange(str.length()), (TextRange) null, 4, (Object) null);
                } else {
                    textFieldValue = newInput;
                    m8529copy3r_uNRQ$default = TextFieldValue.m8529copy3r_uNRQ$default(textFieldValue, str, 0L, (TextRange) null, 6, (Object) null);
                }
                mutableState.setValue(m8529copy3r_uNRQ$default);
                BigDecimal bigDecimal = monetaryValue.get_value();
                if (StringsKt.isBlank(textFieldValue.getText())) {
                    bigDecimal = null;
                }
                function1.invoke(bigDecimal);
                return Unit.INSTANCE;
            }
        } else {
            mutableState.setValue(newInput);
        }
        textFieldValue = newInput;
        BigDecimal bigDecimal2 = monetaryValue.get_value();
        if (StringsKt.isBlank(textFieldValue.getText())) {
        }
        function1.invoke(bigDecimal2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaTotalValue$lambda$12$lambda$10$lambda$9(Function1 function1, TransferIsaTotalValueUiState transferIsaTotalValueUiState) {
        function1.invoke(Boolean.valueOf(!transferIsaTotalValueUiState.getTransferFull()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaTotalValue$lambda$12$lambda$11(TransferIsaTotalValueUiState transferIsaTotalValueUiState, Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C129@5121L257:TransferIsaTotalValue.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2016474496, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaTotalValue.<anonymous>.<anonymous> (TransferIsaTotalValue.kt:129)");
            }
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(transferIsaTotalValueUiState.getCtaLabel(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Primary.INSTANCE, null, null, null, transferIsaTotalValueUiState.getCtaEnabled(), false, function0, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 184);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final TransferIsaTotalValueUiState transferIsaTotalValueContent() {
        BigDecimal valueOf = BigDecimal.valueOf(12345.67d);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        return new TransferIsaTotalValueUiState("Total value of your ISA", valueOf, "Transfer my full ISA", true, "Continue", true);
    }

    public static final void TransferIsaTotalValuePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1224082441);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaTotalValuePreview)163@6160L259:TransferIsaTotalValue.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1224082441, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaTotalValuePreview (TransferIsaTotalValue.kt:162)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferIsaTotalValueKt.INSTANCE.getLambda$1442661115$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaTotalValueKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaTotalValuePreview$lambda$15;
                    TransferIsaTotalValuePreview$lambda$15 = TransferIsaTotalValueKt.TransferIsaTotalValuePreview$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaTotalValuePreview$lambda$15;
                }
            });
        }
    }
}
