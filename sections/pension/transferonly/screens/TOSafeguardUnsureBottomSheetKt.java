package com.moneyfarm.sections.pension.transferonly.screens;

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
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TOSafeguardUnsureBottomSheet.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"TOSafeguardUnsureBottomSheet", "", "to2FCTransfer", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$TO2FCTransfer;", "onGoToFct", "Lkotlin/Function1;", "onDismiss", "Lkotlin/Function0;", "(Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$TO2FCTransfer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TOSafeguardUnsureBottomSheet_Preview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOSafeguardUnsureBottomSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOSafeguardUnsureBottomSheet$lambda$5(TransferOnlyRoute.TO2FCTransfer tO2FCTransfer, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        TOSafeguardUnsureBottomSheet(tO2FCTransfer, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOSafeguardUnsureBottomSheet_Preview$lambda$6(int i, Composer composer, int i2) {
        TOSafeguardUnsureBottomSheet_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TOSafeguardUnsureBottomSheet(final TransferOnlyRoute.TO2FCTransfer to2FCTransfer, final Function1<? super TransferOnlyRoute.TO2FCTransfer, Unit> onGoToFct, Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        final Function0<Unit> onDismiss = function0;
        Intrinsics.checkNotNullParameter(to2FCTransfer, "to2FCTransfer");
        Intrinsics.checkNotNullParameter(onGoToFct, "onGoToFct");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer startRestartGroup = composer.startRestartGroup(-1577610293);
        ComposerKt.sourceInformation(startRestartGroup, "C(TOSafeguardUnsureBottomSheet)N(to2FCTransfer,onGoToFct,onDismiss)26@1235L7,28@1248L1679:TOSafeguardUnsureBottomSheet.kt#mooe5n");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(to2FCTransfer) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onGoToFct) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onDismiss) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1577610293, i2, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardUnsureBottomSheet (TOSafeguardUnsureBottomSheet.kt:25)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            Modifier.Companion companion = Modifier.INSTANCE;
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1275931637, "C32@1428L6,34@1568L6,29@1286L330,36@1625L10,41@1878L10,42@1928L6,37@1644L319,46@2124L10,47@2177L6,44@1972L325,51@2306L10,57@2564L86,52@2325L325,61@2659L10,67@2879L42,62@2678L243:TOSafeguardUnsureBottomSheet.kt#mooe5n");
            int i3 = i2;
            UniconKt.m12228UniconWithRoundBGlqbfp2Q(HugeIcons.INSTANCE.getIcon("search-01"), null, null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), Dimens.IconSize.INSTANCE.m12333getUniconBgSizeD9Ej5fM(), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, startRestartGroup, HugeIcons.$stable | 48, 196);
            SpacersKt.Spacer12(startRestartGroup, 0);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14836xca39a64e(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, 0, 0, 65528);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14835x7b93c7f2(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65528);
            startRestartGroup = startRestartGroup;
            SpacersKt.Spacer24(startRestartGroup, 0);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14834x2d064206(), new MfSParam[0]);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1205806251, "CC(remember):TOSafeguardUnsureBottomSheet.kt#9igjgp");
            int i4 = i3 & 896;
            boolean z = ((i3 & b.p) == 32) | ((i3 & 14) == 4) | (i4 == 256);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardUnsureBottomSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TOSafeguardUnsureBottomSheet$lambda$4$lambda$1$lambda$0;
                        TOSafeguardUnsureBottomSheet$lambda$4$lambda$1$lambda$0 = TOSafeguardUnsureBottomSheetKt.TOSafeguardUnsureBottomSheet$lambda$4$lambda$1$lambda$0(Function1.this, to2FCTransfer, onDismiss);
                        return TOSafeguardUnsureBottomSheet$lambda$4$lambda$1$lambda$0;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, primary, null, null, null, false, false, (Function0) rememberedValue, startRestartGroup, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 248);
            SpacersKt.Spacer16(startRestartGroup, 0);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13896getGenericCtaBackJxLJQgU(), new MfSParam[0]);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1205816287, "CC(remember):TOSafeguardUnsureBottomSheet.kt#9igjgp");
            boolean z2 = i4 == 256;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                onDismiss = function0;
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardUnsureBottomSheetKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TOSafeguardUnsureBottomSheet$lambda$4$lambda$3$lambda$2;
                        TOSafeguardUnsureBottomSheet$lambda$4$lambda$3$lambda$2 = TOSafeguardUnsureBottomSheetKt.TOSafeguardUnsureBottomSheet$lambda$4$lambda$3$lambda$2(Function0.this);
                        return TOSafeguardUnsureBottomSheet$lambda$4$lambda$3$lambda$2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            } else {
                onDismiss = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A2, fillMaxWidth$default2, secondary, null, null, null, false, false, (Function0) rememberedValue2, startRestartGroup, (ButtonSimpleStyle.Secondary.$stable << 6) | 48, 248);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardUnsureBottomSheetKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TOSafeguardUnsureBottomSheet$lambda$5;
                    TOSafeguardUnsureBottomSheet$lambda$5 = TOSafeguardUnsureBottomSheetKt.TOSafeguardUnsureBottomSheet$lambda$5(TransferOnlyRoute.TO2FCTransfer.this, onGoToFct, onDismiss, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TOSafeguardUnsureBottomSheet$lambda$5;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOSafeguardUnsureBottomSheet$lambda$4$lambda$1$lambda$0(Function1 function1, TransferOnlyRoute.TO2FCTransfer tO2FCTransfer, Function0 function0) {
        function1.invoke(tO2FCTransfer);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOSafeguardUnsureBottomSheet$lambda$4$lambda$3$lambda$2(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void TOSafeguardUnsureBottomSheet_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(290227148);
        ComposerKt.sourceInformation(startRestartGroup, "C(TOSafeguardUnsureBottomSheet_Preview)77@3051L198:TOSafeguardUnsureBottomSheet.kt#mooe5n");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(290227148, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardUnsureBottomSheet_Preview (TOSafeguardUnsureBottomSheet.kt:76)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$TOSafeguardUnsureBottomSheetKt.INSTANCE.m20162getLambda$718032977$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardUnsureBottomSheetKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TOSafeguardUnsureBottomSheet_Preview$lambda$6;
                    TOSafeguardUnsureBottomSheet_Preview$lambda$6 = TOSafeguardUnsureBottomSheetKt.TOSafeguardUnsureBottomSheet_Preview$lambda$6(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TOSafeguardUnsureBottomSheet_Preview$lambda$6;
                }
            });
        }
    }
}
