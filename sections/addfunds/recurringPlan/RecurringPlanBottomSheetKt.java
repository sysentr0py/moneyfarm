package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.MenuKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.QuickActionListItemKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.TickerRadioKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUiState;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringPlanBottomSheet.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\n\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\u000e\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\f¨\u0006\u000f"}, d2 = {"RecurringPlanBottomSheet", "", "bottomSheet", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "PickPaymentMethodContent", "state", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet$PickPaymentMethod;", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$BottomSheet$PickPaymentMethod;Landroidx/compose/runtime/Composer;I)V", "PickPaymentMethodPreview", "(Landroidx/compose/runtime/Composer;I)V", "ManagePreview", "CancelPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringPlanBottomSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CancelPreview$lambda$13(int i, Composer composer, int i2) {
        CancelPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManagePreview$lambda$12(int i, Composer composer, int i2) {
        ManagePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PickPaymentMethodContent$lambda$10(RecurringPlanUiState.Success.BottomSheet.PickPaymentMethod pickPaymentMethod, int i, Composer composer, int i2) {
        PickPaymentMethodContent(pickPaymentMethod, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PickPaymentMethodPreview$lambda$11(int i, Composer composer, int i2) {
        PickPaymentMethodPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanBottomSheet$lambda$1(RecurringPlanUiState.Success.BottomSheet bottomSheet, Modifier modifier, int i, int i2, Composer composer, int i3) {
        RecurringPlanBottomSheet(bottomSheet, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void RecurringPlanBottomSheet(final RecurringPlanUiState.Success.BottomSheet bottomSheet, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        Composer startRestartGroup = composer.startRestartGroup(1410905925);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanBottomSheet)N(bottomSheet,modifier)39@1708L7,40@1760L1068,40@1720L1108:RecurringPlanBottomSheet.kt#14zc68");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(bottomSheet) : startRestartGroup.changedInstance(bottomSheet) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1410905925, i3, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheet (RecurringPlanBottomSheet.kt:38)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BottomSheetContentKt.BottomSheetContent(modifier2, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1767784332, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheetKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit RecurringPlanBottomSheet$lambda$0;
                    RecurringPlanBottomSheet$lambda$0 = RecurringPlanBottomSheetKt.RecurringPlanBottomSheet$lambda$0(RecurringPlanUiState.Success.BottomSheet.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return RecurringPlanBottomSheet$lambda$0;
                }
            }, startRestartGroup, 54), startRestartGroup, ((i3 >> 3) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheetKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanBottomSheet$lambda$1;
                    RecurringPlanBottomSheet$lambda$1 = RecurringPlanBottomSheetKt.RecurringPlanBottomSheet$lambda$1(RecurringPlanUiState.Success.BottomSheet.this, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanBottomSheet$lambda$1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanBottomSheet$lambda$0(RecurringPlanUiState.Success.BottomSheet bottomSheet, ColumnScope BottomSheetContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C:RecurringPlanBottomSheet.kt#14zc68");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1767784332, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheet.<anonymous> (RecurringPlanBottomSheet.kt:41)");
            }
            if (bottomSheet instanceof RecurringPlanUiState.Success.BottomSheet.Confirmation) {
                composer.startReplaceGroup(-825821931);
                ComposerKt.sourceInformation(composer, "43@1928L10,43@1966L6,43@1881L111,44@2009L10,45@2036L234,50@2287L10,51@2314L165,52@2496L9,53@2522L128");
                RecurringPlanUiState.Success.BottomSheet.Confirmation confirmation = (RecurringPlanUiState.Success.BottomSheet.Confirmation) bottomSheet;
                TextKt.m2626Text4IGK_g(confirmation.getTitle(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65530);
                SpacersKt.Spacer16(composer, 0);
                MarkdownViewKt.m12080MarkdownViewG_u8Q3M(confirmation.getMessage(), null, null, R.style.Body1, R.color.TextParagraphRegular, 0, 0, composer, 0, 102);
                SpacersKt.Spacer16(composer, 0);
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(confirmation.getPositiveLabel(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, confirmation.getOnPositiveClick(), composer, (ButtonSimpleStyle.Secondary.$stable << 6) | 48, 248);
                SpacersKt.Spacer8(composer, 0);
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(confirmation.getNegativeLabel(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, false, false, confirmation.getOnNegativeClick(), composer, 48, 252);
                composer.endReplaceGroup();
            } else {
                if (!(bottomSheet instanceof RecurringPlanUiState.Success.BottomSheet.PickPaymentMethod)) {
                    composer.startReplaceGroup(-1966304792);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(-824971663);
                ComposerKt.sourceInformation(composer, "57@2761L37");
                PickPaymentMethodContent((RecurringPlanUiState.Success.BottomSheet.PickPaymentMethod) bottomSheet, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void PickPaymentMethodContent(final RecurringPlanUiState.Success.BottomSheet.PickPaymentMethod pickPaymentMethod, Composer composer, final int i) {
        int i2;
        Composer composer2;
        String str;
        Composer startRestartGroup = composer.startRestartGroup(-236392023);
        ComposerKt.sourceInformation(startRestartGroup, "C(PickPaymentMethodContent)N(state)65@2954L3065:RecurringPlanBottomSheet.kt#14zc68");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(pickPaymentMethod) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-236392023, i2, -1, "com.moneyfarm.sections.addfunds.recurringPlan.PickPaymentMethodContent (RecurringPlanBottomSheet.kt:64)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1732747698, "C66@2994L7,69@3040L46,68@3011L209,78@3465L10,79@3515L6,74@3229L321,87@3916L10,88@3969L6,81@3559L450,117@5261L347,125@5617L396:RecurringPlanBottomSheet.kt#14zc68");
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            ImageKt.Image(PainterResources_androidKt.painterResource(com.moneyfarm.R.drawable.ic_alert_icon, startRestartGroup, 0), (String) null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12333getUniconBgSizeD9Ej5fM()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, startRestartGroup, 48, MenuKt.InTransitionDuration);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16851getRecurringPlanAlertNotEnoughFundsTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 5, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, 0, 0, 65528);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16892getRecurringPlanPaymentsEditDescriptionJxLJQgU(), new MfSParam(MfSParam.Key.Current.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, pickPaymentMethod.getAutoPaymentAmount(), false, null, 6, null)), new MfSParam(MfSParam.Key.Amount.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, pickPaymentMethod.getRegularPlanAmount(), false, null, 6, null))), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65530);
            Composer composer3 = startRestartGroup;
            if (pickPaymentMethod.getPaymentEntries() == null) {
                str = "CC(remember):RecurringPlanBottomSheet.kt#9igjgp";
                composer3.startReplaceGroup(-1735790225);
            } else {
                composer3.startReplaceGroup(-1731732449);
                ComposerKt.sourceInformation(composer3, "96@4357L10,97@4415L6,92@4066L392,99@4482L760,99@4471L771");
                str = "CC(remember):RecurringPlanBottomSheet.kt#9igjgp";
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15353x21290cdf(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 5, null), MoneyfarmTheme.INSTANCE.getColors(composer3, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer3, MoneyfarmTheme.$stable).getLabel2(), composer3, 0, 0, 65528);
                ComposerKt.sourceInformationMarkerStart(composer3, 82698315, str);
                boolean changedInstance = composer3.changedInstance(pickPaymentMethod);
                Object rememberedValue = composer3.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheetKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit PickPaymentMethodContent$lambda$9$lambda$6$lambda$5;
                            PickPaymentMethodContent$lambda$9$lambda$6$lambda$5 = RecurringPlanBottomSheetKt.PickPaymentMethodContent$lambda$9$lambda$6$lambda$5(RecurringPlanUiState.Success.BottomSheet.PickPaymentMethod.this, (LazyListScope) obj);
                            return PickPaymentMethodContent$lambda$9$lambda$6$lambda$5;
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                LazyDslKt.LazyColumn(null, null, null, false, null, null, null, false, null, (Function1) rememberedValue, composer3, 0, 511);
                composer3 = composer3;
            }
            composer3.endReplaceGroup();
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16849getRecurringPlanAlertNotEnoughFundsModalCancelJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 5, null), 0.0f, 1, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, pickPaymentMethod.getOnUpdateLater(), composer3, ButtonSimpleStyle.Secondary.$stable << 6, 248);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16850getRecurringPlanAlertNotEnoughFundsModalConfirmJxLJQgU(), new MfSParam(MfSParam.Key.Amount.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, pickPaymentMethod.getAdjustToAmount(), false, null, 6, null)));
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Function0<Unit> onAdjust = pickPaymentMethod.getOnAdjust();
            if (onAdjust == null) {
                composer3.startReplaceGroup(-1729881811);
                ComposerKt.sourceInformation(composer3, "132@5955L2");
                ComposerKt.sourceInformationMarkerStart(composer3, 82744693, str);
                Object rememberedValue2 = composer3.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheetKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit unit;
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue2);
                }
                onAdjust = (Function0) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer3);
            } else {
                composer3.startReplaceGroup(82744135);
            }
            composer3.endReplaceGroup();
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, null, null, null, null, pickPaymentMethod.getOnAdjust() != null, false, onAdjust, composer3, 48, 188);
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
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheetKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PickPaymentMethodContent$lambda$10;
                    PickPaymentMethodContent$lambda$10 = RecurringPlanBottomSheetKt.PickPaymentMethodContent$lambda$10(RecurringPlanUiState.Success.BottomSheet.PickPaymentMethod.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PickPaymentMethodContent$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PickPaymentMethodContent$lambda$9$lambda$6$lambda$5(RecurringPlanUiState.Success.BottomSheet.PickPaymentMethod pickPaymentMethod, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<Pair<PaymentEntry, Boolean>> paymentEntries = pickPaymentMethod.getPaymentEntries();
        final RecurringPlanBottomSheetKt$PickPaymentMethodContent$lambda$9$lambda$6$lambda$5$$inlined$items$default$1 recurringPlanBottomSheetKt$PickPaymentMethodContent$lambda$9$lambda$6$lambda$5$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheetKt$PickPaymentMethodContent$lambda$9$lambda$6$lambda$5$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(Pair<? extends PaymentEntry, ? extends Boolean> pair) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((Pair<? extends PaymentEntry, ? extends Boolean>) obj);
            }
        };
        LazyColumn.items(paymentEntries.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheetKt$PickPaymentMethodContent$lambda$9$lambda$6$lambda$5$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(paymentEntries.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheetKt$PickPaymentMethodContent$lambda$9$lambda$6$lambda$5$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                Pair pair = (Pair) paymentEntries.get(i);
                composer.startReplaceGroup(217312143);
                ComposerKt.sourceInformation(composer, "C*101@4607L19,101@4573L637:RecurringPlanBottomSheet.kt#14zc68");
                final PaymentEntry paymentEntry = (PaymentEntry) pair.component1();
                boolean booleanValue = ((Boolean) pair.component2()).booleanValue();
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1101368118, "CC(remember):RecurringPlanBottomSheet.kt#9igjgp");
                boolean changed = composer.changed(paymentEntry);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheetKt$PickPaymentMethodContent$1$1$1$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            PaymentEntry.this.getOnClick().invoke();
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(companion, false, null, null, null, (Function0) rememberedValue, 15, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m687clickableoSLSa3U$default);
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
                Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1554611262, "C104@4819L122,107@4985L84,102@4702L438,112@5165L23:RecurringPlanBottomSheet.kt#14zc68");
                QuickActionListItemKt.QuickActionListItem(ComposableLambdaKt.rememberComposableLambda(172266116, true, new Function2<Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheetKt$PickPaymentMethodContent$1$1$1$1$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C105@4894L10,105@4853L58:RecurringPlanBottomSheet.kt#14zc68");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(172266116, i4, -1, "com.moneyfarm.sections.addfunds.recurringPlan.PickPaymentMethodContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanBottomSheet.kt:105)");
                        }
                        TextKt.m2626Text4IGK_g(PaymentEntry.this.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody1(), composer2, 0, 0, 65534);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), ComposableLambdaKt.rememberComposableLambda(-1759691165, true, new Function2<Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheetKt$PickPaymentMethodContent$1$1$1$1$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C108@5019L20:RecurringPlanBottomSheet.kt#14zc68");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1759691165, i4, -1, "com.moneyfarm.sections.addfunds.recurringPlan.PickPaymentMethodContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanBottomSheet.kt:108)");
                        }
                        TextKt.m2626Text4IGK_g(PaymentEntry.this.getSubtitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), null, null, null, false, false, composer, 1572918, 184);
                TickerRadioKt.TickerRadio(booleanValue, composer, 0);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    public static final void PickPaymentMethodPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1367655010);
        ComposerKt.sourceInformation(startRestartGroup, "C(PickPaymentMethodPreview)142@6139L614:RecurringPlanBottomSheet.kt#14zc68");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1367655010, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.PickPaymentMethodPreview (RecurringPlanBottomSheet.kt:141)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$RecurringPlanBottomSheetKt.INSTANCE.getLambda$65403494$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheetKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PickPaymentMethodPreview$lambda$11;
                    PickPaymentMethodPreview$lambda$11 = RecurringPlanBottomSheetKt.PickPaymentMethodPreview$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PickPaymentMethodPreview$lambda$11;
                }
            });
        }
    }

    public static final void ManagePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-593232643);
        ComposerKt.sourceInformation(startRestartGroup, "C(ManagePreview)164@6862L551:RecurringPlanBottomSheet.kt#14zc68");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-593232643, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ManagePreview (RecurringPlanBottomSheet.kt:163)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$RecurringPlanBottomSheetKt.INSTANCE.getLambda$106274681$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheetKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ManagePreview$lambda$12;
                    ManagePreview$lambda$12 = RecurringPlanBottomSheetKt.ManagePreview$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ManagePreview$lambda$12;
                }
            });
        }
    }

    public static final void CancelPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(101634578);
        ComposerKt.sourceInformation(startRestartGroup, "C(CancelPreview)184@7522L833:RecurringPlanBottomSheet.kt#14zc68");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(101634578, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.CancelPreview (RecurringPlanBottomSheet.kt:183)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$RecurringPlanBottomSheetKt.INSTANCE.getLambda$801141902$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanBottomSheetKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CancelPreview$lambda$13;
                    CancelPreview$lambda$13 = RecurringPlanBottomSheetKt.CancelPreview$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CancelPreview$lambda$13;
                }
            });
        }
    }
}
