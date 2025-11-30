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
import androidx.compose.ui.graphics.Color;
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
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.ButtonSimpleBarKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.TextFieldKt;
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

/* compiled from: TransferIsaYtdContribution.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\u001aC\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001a\b\u0010\f\u001a\u00020\u0003H\u0007\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e\u001a\b\u0010\u000f\u001a\u00020\u0003H\u0007\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002"}, d2 = {"TransferIsaYtdContribution", "", "state", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaYtdContributionUiState;", "onContributionsValue", "Lkotlin/Function1;", "Ljava/math/BigDecimal;", "onContinue", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/transferisa/composables/TransferIsaYtdContributionUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "transferIsaYtdContributionContent", "TransferIsaYtdContributionPreview", "(Landroidx/compose/runtime/Composer;I)V", "transferIsaYtdContributionWithErrorContent", "TransferIsaYtdContributionWithErrorPreview", "app_playStoreRelease", "text", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferIsaYtdContributionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaYtdContribution$lambda$15(TransferIsaYtdContributionUiState transferIsaYtdContributionUiState, Function1 function1, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        TransferIsaYtdContribution(transferIsaYtdContributionUiState, function1, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaYtdContributionPreview$lambda$16(int i, Composer composer, int i2) {
        TransferIsaYtdContributionPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaYtdContributionWithErrorPreview$lambda$17(int i, Composer composer, int i2) {
        TransferIsaYtdContributionWithErrorPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TransferIsaYtdContribution(final TransferIsaYtdContributionUiState state, final Function1<? super BigDecimal, Unit> onContributionsValue, final Function0<Unit> onContinue, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        Composer composer2;
        ScopeUpdateScope endRestartGroup;
        long m6114unboximpl;
        Composer composer3;
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onContributionsValue, "onContributionsValue");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        Composer startRestartGroup = composer.startRestartGroup(-1765239947);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaYtdContribution)N(state,onContributionsValue,onContinue,modifier)54@2256L29,56@2311L150,62@2479L577,81@3062L3886,192@6975L284,192@6954L305:TransferIsaYtdContribution.kt#m1fsll");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onContributionsValue) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onContinue) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                composer2 = startRestartGroup;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1765239947, i3, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaYtdContribution (TransferIsaYtdContribution.kt:53)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 116499666, "CC(remember):TransferIsaYtdContribution.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new FocusRequester();
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                FocusRequester focusRequester = (FocusRequester) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 116501547, "CC(remember):TransferIsaYtdContribution.kt#9igjgp");
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                Object obj = rememberedValue2;
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    MonetaryValue monetaryValue = new MonetaryValue(I18n.INSTANCE.getPlatformData().getPlatform(), 2);
                    monetaryValue.setValue(state.getContributionsValue());
                    startRestartGroup.updateRememberedValue(monetaryValue);
                    obj = monetaryValue;
                }
                final MonetaryValue monetaryValue2 = (MonetaryValue) obj;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 116507350, "CC(remember):TransferIsaYtdContribution.kt#9igjgp");
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    if (Intrinsics.areEqual(state.getContributionsValue(), BigDecimal.ZERO)) {
                        str = "";
                    } else {
                        str = monetaryValue2.get_formattedValueWithoutCurrency();
                    }
                    rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(str, TextRangeKt.TextRange(Intrinsics.areEqual(state.getContributionsValue(), BigDecimal.ZERO) ? 0 : monetaryValue2.get_formattedValueWithoutCurrency().length()), (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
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
                int i5 = i3;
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 211464290, "C90@3400L6,91@3462L10,82@3100L385,94@3495L391,113@4190L6,114@4252L10,105@3896L379,122@4489L882,117@4285L1353,161@6019L6,164@6182L10,151@5648L562,179@6597L38,181@6661L281,181@6645L297:TransferIsaYtdContribution.kt#m1fsll");
                Modifier modifier4 = companion;
                TextKt.m2626Text4IGK_g(state.getHeadingTitle(), PaddingKt.m1224paddingqDBjuR0(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, 0, 0, 65528);
                MarkdownViewKt.m12080MarkdownViewG_u8Q3M(state.getHeadingMarkdown(), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 2, null), null, R.style.Body1, R.color.TextTitleRegular, 0, 0, startRestartGroup, 0, 100);
                TextKt.m2626Text4IGK_g(state.getTitle(), PaddingKt.m1224paddingqDBjuR0(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6(), startRestartGroup, 0, 0, 65528);
                Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(FocusRequesterModifierKt.focusRequester(Modifier.INSTANCE, focusRequester), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                TextFieldValue TransferIsaYtdContribution$lambda$4 = TransferIsaYtdContribution$lambda$4(mutableState);
                MonetaryVisualTransformation monetaryVisualTransformation = new MonetaryVisualTransformation(monetaryValue2, false, 2, null);
                BigDecimal ZERO = BigDecimal.ZERO;
                Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
                String formatAmount$default = MonetaryValue.formatAmount$default(monetaryValue2, ZERO, 0, 2, null);
                boolean hasError = state.getHasError();
                int m8521getNumberPjHm6EE = KeyboardType.INSTANCE.m8521getNumberPjHm6EE();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 422504913, "CC(remember):TransferIsaYtdContribution.kt#9igjgp");
                boolean changedInstance = ((i5 & b.p) == 32) | startRestartGroup.changedInstance(monetaryValue2);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaYtdContributionKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit TransferIsaYtdContribution$lambda$13$lambda$8$lambda$7;
                            TransferIsaYtdContribution$lambda$13$lambda$8$lambda$7 = TransferIsaYtdContributionKt.TransferIsaYtdContribution$lambda$13$lambda$8$lambda$7(MonetaryValue.this, onContributionsValue, mutableState, (TextFieldValue) obj2);
                            return TransferIsaYtdContribution$lambda$13$lambda$8$lambda$7;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                TextFieldKt.m12201MfTextFielduWq5Gpg(TransferIsaYtdContribution$lambda$4, (Function1) rememberedValue4, m1223paddingVpY3zN4$default, 1, m8521getNumberPjHm6EE, 0, monetaryVisualTransformation, formatAmount$default, hasError, null, null, null, null, startRestartGroup, 27648, 0, 7712);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier.Companion companion3 = companion2;
                Modifier m1224paddingqDBjuR0 = PaddingKt.m1224paddingqDBjuR0(companion3, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                String subtitle = state.getSubtitle();
                if (state.getHasError()) {
                    subtitle = null;
                }
                if (subtitle == null) {
                    subtitle = state.getError();
                }
                String str2 = subtitle;
                Color m6094boximpl = Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU());
                m6094boximpl.m6114unboximpl();
                if (state.getHasError()) {
                    m6094boximpl = null;
                }
                if (m6094boximpl != null) {
                    startRestartGroup.startReplaceGroup(422552652);
                    startRestartGroup.endReplaceGroup();
                    m6114unboximpl = m6094boximpl.m6114unboximpl();
                } else {
                    startRestartGroup.startReplaceGroup(422556775);
                    ComposerKt.sourceInformation(startRestartGroup, "163@6119L6");
                    m6114unboximpl = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12663getNegative0d7_KjU();
                    startRestartGroup.endReplaceGroup();
                }
                TextKt.m2626Text4IGK_g(str2, m1224paddingqDBjuR0, m6114unboximpl, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getFooter1(), startRestartGroup, 0, 0, 65528);
                Composer composer4 = startRestartGroup;
                String alertMessage = state.getAlertMessage();
                if (alertMessage == null) {
                    composer4.startReplaceGroup(214470854);
                    composer4.endReplaceGroup();
                    composer3 = composer4;
                } else {
                    composer4.startReplaceGroup(214470855);
                    ComposerKt.sourceInformation(composer4, "*168@6258L320");
                    AlertKt.Alert(null, alertMessage, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 2, null), AlertStyle.Info.INSTANCE, null, false, composer4, (AlertStyle.Info.$stable << 9) | 6, 48);
                    Composer composer5 = composer4;
                    Unit unit = Unit.INSTANCE;
                    composer5.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                    composer3 = composer5;
                }
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer3, 0);
                ButtonSimpleBarKt.ButtonSimpleBar(null, null, ComposableLambdaKt.rememberComposableLambda(2133072509, true, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaYtdContributionKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit TransferIsaYtdContribution$lambda$13$lambda$12;
                        TransferIsaYtdContribution$lambda$13$lambda$12 = TransferIsaYtdContributionKt.TransferIsaYtdContribution$lambda$13$lambda$12(TransferIsaYtdContributionUiState.this, onContinue, (Composer) obj2, ((Integer) obj3).intValue());
                        return TransferIsaYtdContribution$lambda$13$lambda$12;
                    }
                }, composer3, 54), composer3, 384, 3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Unit unit3 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 116650929, "CC(remember):TransferIsaYtdContribution.kt#9igjgp");
                TransferIsaYtdContributionKt$TransferIsaYtdContribution$2$1 rememberedValue5 = composer3.rememberedValue();
                if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new TransferIsaYtdContributionKt$TransferIsaYtdContribution$2$1(focusRequester, null);
                    composer3.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                EffectsKt.LaunchedEffect(unit3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, composer3, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
                composer2 = composer3;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaYtdContributionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit TransferIsaYtdContribution$lambda$15;
                        TransferIsaYtdContribution$lambda$15 = TransferIsaYtdContributionKt.TransferIsaYtdContribution$lambda$15(TransferIsaYtdContributionUiState.this, onContributionsValue, onContinue, modifier3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        return TransferIsaYtdContribution$lambda$15;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final TextFieldValue TransferIsaYtdContribution$lambda$4(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit TransferIsaYtdContribution$lambda$13$lambda$8$lambda$7(MonetaryValue monetaryValue, Function1 function1, MutableState mutableState, TextFieldValue newInput) {
        TextFieldValue textFieldValue;
        TextFieldValue m8529copy3r_uNRQ$default;
        Intrinsics.checkNotNullParameter(newInput, "newInput");
        if (newInput.getText().length() != 0) {
            if (!StringsKt.isBlank(newInput.getText())) {
                monetaryValue.parseMonetaryValue(newInput.getText());
                String str = monetaryValue.get_formattedValueWithoutCurrency();
                if (!Intrinsics.areEqual(newInput.getText(), TransferIsaYtdContribution$lambda$4(mutableState).getText())) {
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
    public static final Unit TransferIsaYtdContribution$lambda$13$lambda$12(TransferIsaYtdContributionUiState transferIsaYtdContributionUiState, Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C182@6675L257:TransferIsaYtdContribution.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2133072509, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaYtdContribution.<anonymous>.<anonymous> (TransferIsaYtdContribution.kt:182)");
            }
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(transferIsaYtdContributionUiState.getCtaLabel(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Primary.INSTANCE, null, null, null, transferIsaYtdContributionUiState.getCtaEnabled(), false, function0, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 184);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final TransferIsaYtdContributionUiState transferIsaYtdContributionContent() {
        BigDecimal valueOf = BigDecimal.valueOf(12345.67d);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        return new TransferIsaYtdContributionUiState("Current tax year", "To manage your ISA allowance, we need to know how much you’ve contributed to this ISA in the current tax year, which runs from 6 April 2024 to 5 April 2025.", "Total contributions this tax year", "Only include contributions to your ISA with the provider you're transferring from", "The maximum amount is £20,000.00", "Your current tax year contributions will always be transferred in full", valueOf, false, "Continue", true);
    }

    public static final void TransferIsaYtdContributionPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(194174625);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaYtdContributionPreview)220@8151L240:TransferIsaYtdContribution.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(194174625, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaYtdContributionPreview (TransferIsaYtdContribution.kt:219)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferIsaYtdContributionKt.INSTANCE.m21043getLambda$1746128731$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaYtdContributionKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaYtdContributionPreview$lambda$16;
                    TransferIsaYtdContributionPreview$lambda$16 = TransferIsaYtdContributionKt.TransferIsaYtdContributionPreview$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaYtdContributionPreview$lambda$16;
                }
            });
        }
    }

    public static final TransferIsaYtdContributionUiState transferIsaYtdContributionWithErrorContent() {
        BigDecimal valueOf = BigDecimal.valueOf(123456.78d);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        return new TransferIsaYtdContributionUiState("Current tax year", "To manage your ISA allowance, we need to know how much you’ve contributed to this ISA in the current tax year, which runs from 6 April 2024 to 5 April 2025.", "Total contributions this tax year", "Only include contributions to your ISA with the provider you're transferring from", "The maximum amount is £20,000.00", null, valueOf, true, "Continue", false);
    }

    public static final void TransferIsaYtdContributionWithErrorPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-576284491);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaYtdContributionWithErrorPreview)250@9235L249:TransferIsaYtdContribution.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-576284491, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaYtdContributionWithErrorPreview (TransferIsaYtdContribution.kt:249)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferIsaYtdContributionKt.INSTANCE.getLambda$2093959985$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaYtdContributionKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaYtdContributionWithErrorPreview$lambda$17;
                    TransferIsaYtdContributionWithErrorPreview$lambda$17 = TransferIsaYtdContributionKt.TransferIsaYtdContributionWithErrorPreview$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaYtdContributionWithErrorPreview$lambda$17;
                }
            });
        }
    }
}
