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
import com.moneyfarm.domain.entities.transferisa.TransferIsaTransferDetailsEntity;
import com.moneyfarm.ds.composables.ButtonSimpleBarKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.TextFieldKt;
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.sections.transferisa.composables.TransferIsaPreviousYearContributionUiState;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TransferIsaPreviousYearContribution.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\u001aW\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001a\b\u0010\u000e\u001a\u00020\u0003H\u0007\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010\u001a\b\u0010\u0011\u001a\u00020\u0003H\u0007\u001a\r\u0010\u0012\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"TransferIsaPreviousYearContribution", "", "state", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaPreviousYearContributionUiState;", "onEntrySelected", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$PreviousYearContributionToTransfer$Type;", "onContributionsValue", "Ljava/math/BigDecimal;", "onContinue", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/transferisa/composables/TransferIsaPreviousYearContributionUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "transferIsaPreviousYearContributionFullTransferContent", "TransferIsaPreviousYearContributionFullTransferPreview", "(Landroidx/compose/runtime/Composer;I)V", "transferIsaPreviousYearContributionPartialTransferContent", "TransferIsaPreviousYearContributionPartialTransferPreview", "app_playStoreRelease", "text", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferIsaPreviousYearContributionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaPreviousYearContribution$lambda$17(TransferIsaPreviousYearContributionUiState transferIsaPreviousYearContributionUiState, Function1 function1, Function1 function12, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        TransferIsaPreviousYearContribution(transferIsaPreviousYearContributionUiState, function1, function12, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaPreviousYearContributionFullTransferPreview$lambda$18(int i, Composer composer, int i2) {
        TransferIsaPreviousYearContributionFullTransferPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaPreviousYearContributionPartialTransferPreview$lambda$19(int i, Composer composer, int i2) {
        TransferIsaPreviousYearContributionPartialTransferPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TransferIsaPreviousYearContribution(final TransferIsaPreviousYearContributionUiState state, final Function1<? super TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type, Unit> onEntrySelected, final Function1<? super BigDecimal, Unit> onContributionsValue, final Function0<Unit> onContinue, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        DefaultConstructorMarker defaultConstructorMarker;
        Object obj;
        int i4;
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onEntrySelected, "onEntrySelected");
        Intrinsics.checkNotNullParameter(onContributionsValue, "onContributionsValue");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        Composer startRestartGroup = composer.startRestartGroup(1217764959);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaPreviousYearContribution)N(state,onEntrySelected,onContributionsValue,onContinue,modifier)59@2536L5068:TransferIsaPreviousYearContribution.kt#m1fsll");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onEntrySelected) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onContributionsValue) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onContinue) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
            if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1217764959, i3, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaPreviousYearContribution (TransferIsaPreviousYearContribution.kt:58)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 31833646, "C68@2874L6,69@2936L10,60@2574L385,181@7253L38,183@7317L281,183@7301L297:TransferIsaPreviousYearContribution.kt#m1fsll");
                Modifier modifier4 = companion;
                int i6 = 0;
                TextKt.m2626Text4IGK_g(state.getHeadingTitle(), PaddingKt.m1224paddingqDBjuR0(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, 0, 0, 65528);
                Composer composer3 = startRestartGroup;
                composer3.startReplaceGroup(1386510650);
                ComposerKt.sourceInformation(composer3, "*84@3403L38,78@3158L297");
                Iterator<T> it = state.getEntries().iterator();
                int i7 = 0;
                while (true) {
                    defaultConstructorMarker = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final TransferIsaPreviousYearContributionUiState.Entry entry = (TransferIsaPreviousYearContributionUiState.Entry) next;
                    if (i7 > 0) {
                        composer3.startReplaceGroup(-1047496369);
                        ComposerKt.sourceInformation(composer3, "75@3121L9");
                        SpacersKt.Spacer8(composer3, i6);
                    } else {
                        composer3.startReplaceGroup(-1050576808);
                    }
                    composer3.endReplaceGroup();
                    Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                    String label = entry.getLabel();
                    boolean selected = entry.getSelected();
                    ComposerKt.sourceInformationMarkerStart(composer3, 520408720, "CC(remember):TransferIsaPreviousYearContribution.kt#9igjgp");
                    boolean changed = ((i3 & b.p) == 32) | composer3.changed(entry);
                    Object rememberedValue = composer3.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaPreviousYearContributionKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit TransferIsaPreviousYearContribution$lambda$16$lambda$2$lambda$1$lambda$0;
                                TransferIsaPreviousYearContribution$lambda$16$lambda$2$lambda$1$lambda$0 = TransferIsaPreviousYearContributionKt.TransferIsaPreviousYearContribution$lambda$16$lambda$2$lambda$1$lambda$0(Function1.this, entry);
                                return TransferIsaPreviousYearContribution$lambda$16$lambda$2$lambda$1$lambda$0;
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Composer composer4 = composer3;
                    TickersKt.Radiobox(label, (Function0) rememberedValue, m1223paddingVpY3zN4$default, null, selected, composer4, 0, 8);
                    composer3 = composer4;
                    i7 = i8;
                    i6 = 0;
                }
                composer3.endReplaceGroup();
                Iterator<T> it2 = state.getEntries().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it2.next();
                        if (((TransferIsaPreviousYearContributionUiState.Entry) obj).getSelected()) {
                            break;
                        }
                    }
                }
                TransferIsaPreviousYearContributionUiState.Entry entry2 = (TransferIsaPreviousYearContributionUiState.Entry) obj;
                if (entry2 == null || !entry2.getHasAmountInput()) {
                    composer3.startReplaceGroup(29123501);
                } else {
                    composer3.startReplaceGroup(32756732);
                    ComposerKt.sourceInformation(composer3, "97@3892L6,98@3958L10,89@3560L425,101@4020L29,103@4083L182,109@4291L713,133@5242L958,128@5018L1430,171@6893L340,171@6872L361");
                    Composer composer5 = composer3;
                    TextKt.m2626Text4IGK_g(state.getAmountTitle(), PaddingKt.m1224paddingqDBjuR0(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12345getXlD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer3, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer3, MoneyfarmTheme.$stable).getH5(), composer5, 0, 0, 65528);
                    ComposerKt.sourceInformationMarkerStart(composer5, 1386541490, "CC(remember):TransferIsaPreviousYearContribution.kt#9igjgp");
                    Object rememberedValue2 = composer5.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new FocusRequester();
                        composer5.updateRememberedValue(rememberedValue2);
                    }
                    FocusRequester focusRequester = (FocusRequester) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerStart(composer5, 1386543659, "CC(remember):TransferIsaPreviousYearContribution.kt#9igjgp");
                    Object rememberedValue3 = composer5.rememberedValue();
                    Object obj2 = rememberedValue3;
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        MonetaryValue monetaryValue = new MonetaryValue(I18n.INSTANCE.getPlatformData().getPlatform(), 2);
                        monetaryValue.setValue(state.getContributionsValue());
                        composer5.updateRememberedValue(monetaryValue);
                        obj2 = monetaryValue;
                    }
                    final MonetaryValue monetaryValue2 = (MonetaryValue) obj2;
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerStart(composer5, 1386550846, "CC(remember):TransferIsaPreviousYearContribution.kt#9igjgp");
                    Object rememberedValue4 = composer5.rememberedValue();
                    if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        if (Intrinsics.areEqual(state.getContributionsValue(), BigDecimal.ZERO)) {
                            str = "";
                        } else {
                            str = monetaryValue2.get_formattedValueWithoutCurrency();
                        }
                        i4 = 2;
                        rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(str, TextRangeKt.TextRange(Intrinsics.areEqual(state.getContributionsValue(), BigDecimal.ZERO) ? 0 : monetaryValue2.get_formattedValueWithoutCurrency().length()), (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                        composer5.updateRememberedValue(rememberedValue4);
                    } else {
                        i4 = 2;
                    }
                    final MutableState mutableState = (MutableState) rememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    Modifier m1223paddingVpY3zN4$default2 = PaddingKt.m1223paddingVpY3zN4$default(FocusRequesterModifierKt.focusRequester(Modifier.INSTANCE, focusRequester), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, i4, null);
                    TextFieldValue TransferIsaPreviousYearContribution$lambda$16$lambda$8 = TransferIsaPreviousYearContribution$lambda$16$lambda$8(mutableState);
                    MonetaryVisualTransformation monetaryVisualTransformation = new MonetaryVisualTransformation(monetaryValue2, false, i4, defaultConstructorMarker);
                    BigDecimal ZERO = BigDecimal.ZERO;
                    Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
                    String formatAmount$default = MonetaryValue.formatAmount$default(monetaryValue2, ZERO, 0, i4, null);
                    int m8521getNumberPjHm6EE = KeyboardType.INSTANCE.m8521getNumberPjHm6EE();
                    ComposerKt.sourceInformationMarkerStart(composer5, 1386581523, "CC(remember):TransferIsaPreviousYearContribution.kt#9igjgp");
                    boolean changedInstance = composer5.changedInstance(monetaryValue2) | ((i3 & 896) == 256);
                    Object rememberedValue5 = composer5.rememberedValue();
                    if (changedInstance || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaPreviousYearContributionKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                Unit TransferIsaPreviousYearContribution$lambda$16$lambda$12$lambda$11;
                                TransferIsaPreviousYearContribution$lambda$16$lambda$12$lambda$11 = TransferIsaPreviousYearContributionKt.TransferIsaPreviousYearContribution$lambda$16$lambda$12$lambda$11(MonetaryValue.this, onContributionsValue, mutableState, (TextFieldValue) obj3);
                                return TransferIsaPreviousYearContribution$lambda$16$lambda$12$lambda$11;
                            }
                        };
                        composer5.updateRememberedValue(rememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    TextFieldKt.m12201MfTextFielduWq5Gpg(TransferIsaPreviousYearContribution$lambda$16$lambda$8, (Function1) rememberedValue5, m1223paddingVpY3zN4$default2, 1, m8521getNumberPjHm6EE, 0, monetaryVisualTransformation, formatAmount$default, false, null, null, null, null, composer5, 27648, 0, 7968);
                    composer3 = composer5;
                    String contributionsValueLabel = state.getContributionsValueLabel();
                    if (contributionsValueLabel == null) {
                        composer3.startReplaceGroup(35575933);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(35575934);
                        ComposerKt.sourceInformation(composer3, "*166@6740L6,167@6808L10,161@6514L331");
                        TextKt.m2626Text4IGK_g(contributionsValueLabel, PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 0.0f, 13, null), MoneyfarmTheme.INSTANCE.getColors(composer3, MoneyfarmTheme.$stable).getText().getTitle().m12687getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer3, MoneyfarmTheme.$stable).getFooter1(), composer3, 0, 0, 65528);
                        composer3 = composer3;
                        Unit unit = Unit.INSTANCE;
                        composer3.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    Unit unit3 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1386633737, "CC(remember):TransferIsaPreviousYearContribution.kt#9igjgp");
                    Object rememberedValue6 = composer3.rememberedValue();
                    if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue6 = (Function2) new TransferIsaPreviousYearContributionKt$TransferIsaPreviousYearContribution$1$5$1(focusRequester, null);
                        composer3.updateRememberedValue(rememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    EffectsKt.LaunchedEffect(unit3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, composer3, 6);
                }
                composer3.endReplaceGroup();
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer3, 0);
                ButtonSimpleBarKt.ButtonSimpleBar(null, null, ComposableLambdaKt.rememberComposableLambda(-1471718313, true, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaPreviousYearContributionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Unit TransferIsaPreviousYearContribution$lambda$16$lambda$15;
                        TransferIsaPreviousYearContribution$lambda$16$lambda$15 = TransferIsaPreviousYearContributionKt.TransferIsaPreviousYearContribution$lambda$16$lambda$15(TransferIsaPreviousYearContributionUiState.this, onContinue, (Composer) obj3, ((Integer) obj4).intValue());
                        return TransferIsaPreviousYearContribution$lambda$16$lambda$15;
                    }
                }, composer3, 54), composer3, 384, 3);
                composer2 = composer3;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaPreviousYearContributionKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Unit TransferIsaPreviousYearContribution$lambda$17;
                        TransferIsaPreviousYearContribution$lambda$17 = TransferIsaPreviousYearContributionKt.TransferIsaPreviousYearContribution$lambda$17(TransferIsaPreviousYearContributionUiState.this, onEntrySelected, onContributionsValue, onContinue, modifier3, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                        return TransferIsaPreviousYearContribution$lambda$17;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaPreviousYearContribution$lambda$16$lambda$2$lambda$1$lambda$0(Function1 function1, TransferIsaPreviousYearContributionUiState.Entry entry) {
        function1.invoke(entry.getTransferType());
        return Unit.INSTANCE;
    }

    private static final TextFieldValue TransferIsaPreviousYearContribution$lambda$16$lambda$8(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit TransferIsaPreviousYearContribution$lambda$16$lambda$12$lambda$11(MonetaryValue monetaryValue, Function1 function1, MutableState mutableState, TextFieldValue newInput) {
        TextFieldValue textFieldValue;
        TextFieldValue m8529copy3r_uNRQ$default;
        Intrinsics.checkNotNullParameter(newInput, "newInput");
        if (newInput.getText().length() != 0) {
            if (!StringsKt.isBlank(newInput.getText())) {
                monetaryValue.parseMonetaryValue(newInput.getText());
                String str = monetaryValue.get_formattedValueWithoutCurrency();
                if (!Intrinsics.areEqual(newInput.getText(), TransferIsaPreviousYearContribution$lambda$16$lambda$8(mutableState).getText())) {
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
    public static final Unit TransferIsaPreviousYearContribution$lambda$16$lambda$15(TransferIsaPreviousYearContributionUiState transferIsaPreviousYearContributionUiState, Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C184@7331L257:TransferIsaPreviousYearContribution.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1471718313, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaPreviousYearContribution.<anonymous>.<anonymous> (TransferIsaPreviousYearContribution.kt:184)");
            }
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(transferIsaPreviousYearContributionUiState.getCtaLabel(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Primary.INSTANCE, null, null, null, transferIsaPreviousYearContributionUiState.getCtaEnabled(), false, function0, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 184);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final TransferIsaPreviousYearContributionUiState transferIsaPreviousYearContributionFullTransferContent() {
        List listOf = CollectionsKt.listOf((Object[]) new TransferIsaPreviousYearContributionUiState.Entry[]{new TransferIsaPreviousYearContributionUiState.Entry(TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Total, "Transfer all of my previous years’ ISA contributions", true, false), new TransferIsaPreviousYearContributionUiState.Entry(TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Partial, "Transfer part of my previous years’ contributions", false, true)});
        BigDecimal ZERO = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        return new TransferIsaPreviousYearContributionUiState("Previous tax year", "Amount of contributions", "Continue", true, listOf, ZERO, null);
    }

    public static final void TransferIsaPreviousYearContributionFullTransferPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-371849071);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaPreviousYearContributionFullTransferPreview)223@8715L308:TransferIsaPreviousYearContribution.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-371849071, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaPreviousYearContributionFullTransferPreview (TransferIsaPreviousYearContribution.kt:222)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferIsaPreviousYearContributionKt.INSTANCE.m20985getLambda$130614379$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaPreviousYearContributionKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaPreviousYearContributionFullTransferPreview$lambda$18;
                    TransferIsaPreviousYearContributionFullTransferPreview$lambda$18 = TransferIsaPreviousYearContributionKt.TransferIsaPreviousYearContributionFullTransferPreview$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaPreviousYearContributionFullTransferPreview$lambda$18;
                }
            });
        }
    }

    public static final TransferIsaPreviousYearContributionUiState transferIsaPreviousYearContributionPartialTransferContent() {
        List listOf = CollectionsKt.listOf((Object[]) new TransferIsaPreviousYearContributionUiState.Entry[]{new TransferIsaPreviousYearContributionUiState.Entry(TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Total, "Transfer all of my previous years’ ISA contributions", false, false), new TransferIsaPreviousYearContributionUiState.Entry(TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Partial, "Transfer part of my previous years’ contributions", true, true)});
        BigDecimal valueOf = BigDecimal.valueOf(12345.67d);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        return new TransferIsaPreviousYearContributionUiState("Previous tax year", "Amount of contributions", "Continue", true, listOf, valueOf, "We will transfer a total of £15,000.00 from your ISA, including your current tax year contributions.");
    }

    public static final void TransferIsaPreviousYearContributionPartialTransferPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1454423937);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaPreviousYearContributionPartialTransferPreview)264@10252L311:TransferIsaPreviousYearContribution.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1454423937, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaPreviousYearContributionPartialTransferPreview (TransferIsaPreviousYearContribution.kt:263)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferIsaPreviousYearContributionKt.INSTANCE.m20986getLambda$312000773$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaPreviousYearContributionKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaPreviousYearContributionPartialTransferPreview$lambda$19;
                    TransferIsaPreviousYearContributionPartialTransferPreview$lambda$19 = TransferIsaPreviousYearContributionKt.TransferIsaPreviousYearContributionPartialTransferPreview$lambda$19(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaPreviousYearContributionPartialTransferPreview$lambda$19;
                }
            });
        }
    }
}
