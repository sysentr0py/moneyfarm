package com.moneyfarm.sections.certificates.buy.totalEstimate;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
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
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductPurchaseEstimateSheetFragment.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0005\u001a#\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Entry", "", "label", "", "value", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "InfoSheetContent", "args", "Lcom/moneyfarm/sections/certificates/buy/totalEstimate/ProductPurchaseEstimateSheetFragmentArgs;", "onDismiss", "Lkotlin/Function0;", "(Lcom/moneyfarm/sections/certificates/buy/totalEstimate/ProductPurchaseEstimateSheetFragmentArgs;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductPurchaseEstimateSheetFragmentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Entry$lambda$1(String str, String str2, int i, Composer composer, int i2) {
        Entry(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSheetContent$lambda$5(ProductPurchaseEstimateSheetFragmentArgs productPurchaseEstimateSheetFragmentArgs, Function0 function0, int i, Composer composer, int i2) {
        InfoSheetContent(productPurchaseEstimateSheetFragmentArgs, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void Entry(final String str, String str2, Composer composer, final int i) {
        int i2;
        final String str3;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-609420100);
        ComposerKt.sourceInformation(startRestartGroup, "C(Entry)N(label,value)47@1947L12,47@1918L42,45@1880L505:ProductPurchaseEstimateSheetFragment.kt#7djhmb");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(str2) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            str3 = str2;
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-609420100, i2, -1, "com.moneyfarm.sections.certificates.buy.totalEstimate.Entry (ProductPurchaseEstimateSheetFragment.kt:45)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(DSExtensionsKt.topBorder(Modifier.INSTANCE, CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6), startRestartGroup, 6), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1223paddingVpY3zN4$default);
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
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1044543565, "C55@2166L10,56@2215L6,50@2015L231,60@2303L10,61@2352L6,58@2251L132:ProductPurchaseEstimateSheetFragment.kt#7djhmb");
            composer2 = startRestartGroup;
            TextKt.m2626Text4IGK_g(str, PaddingKt.m1225paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 11, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), composer2, i2 & 14, 0, 65528);
            str3 = str2;
            TextKt.m2626Text4IGK_g(str3, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody1(), composer2, (i2 >> 3) & 14, 0, 65530);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.certificates.buy.totalEstimate.ProductPurchaseEstimateSheetFragmentKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Entry$lambda$1;
                    Entry$lambda$1 = ProductPurchaseEstimateSheetFragmentKt.Entry$lambda$1(str, str3, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Entry$lambda$1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InfoSheetContent(final ProductPurchaseEstimateSheetFragmentArgs productPurchaseEstimateSheetFragmentArgs, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1610194342);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoSheetContent)N(args,onDismiss)70@2660L1412,70@2645L1427:ProductPurchaseEstimateSheetFragment.kt#7djhmb");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(productPurchaseEstimateSheetFragmentArgs) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1610194342, i2, -1, "com.moneyfarm.sections.certificates.buy.totalEstimate.InfoSheetContent (ProductPurchaseEstimateSheetFragment.kt:70)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-507058518, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.totalEstimate.ProductPurchaseEstimateSheetFragmentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoSheetContent$lambda$4;
                    InfoSheetContent$lambda$4 = ProductPurchaseEstimateSheetFragmentKt.InfoSheetContent$lambda$4(ProductPurchaseEstimateSheetFragmentArgs.this, function0, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoSheetContent$lambda$4;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.certificates.buy.totalEstimate.ProductPurchaseEstimateSheetFragmentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoSheetContent$lambda$5;
                    InfoSheetContent$lambda$5 = ProductPurchaseEstimateSheetFragmentKt.InfoSheetContent$lambda$5(ProductPurchaseEstimateSheetFragmentArgs.this, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoSheetContent$lambda$5;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSheetContent$lambda$4(final ProductPurchaseEstimateSheetFragmentArgs productPurchaseEstimateSheetFragmentArgs, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@2682L1388,71@2666L1404:ProductPurchaseEstimateSheetFragment.kt#7djhmb");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-507058518, i, -1, "com.moneyfarm.sections.certificates.buy.totalEstimate.InfoSheetContent.<anonymous> (ProductPurchaseEstimateSheetFragment.kt:71)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(107125706, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.totalEstimate.ProductPurchaseEstimateSheetFragmentKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoSheetContent$lambda$4$lambda$3;
                    InfoSheetContent$lambda$4$lambda$3 = ProductPurchaseEstimateSheetFragmentKt.InfoSheetContent$lambda$4$lambda$3(ProductPurchaseEstimateSheetFragmentArgs.this, function0, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoSheetContent$lambda$4$lambda$3;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSheetContent$lambda$4$lambda$3(final ProductPurchaseEstimateSheetFragmentArgs productPurchaseEstimateSheetFragmentArgs, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C72@2711L1353,72@2692L1372:ProductPurchaseEstimateSheetFragment.kt#7djhmb");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(107125706, i, -1, "com.moneyfarm.sections.certificates.buy.totalEstimate.InfoSheetContent.<anonymous>.<anonymous> (ProductPurchaseEstimateSheetFragment.kt:72)");
            }
            BottomSheetContentKt.BottomSheetContent(null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-651271901, true, new Function3() { // from class: com.moneyfarm.sections.certificates.buy.totalEstimate.ProductPurchaseEstimateSheetFragmentKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit InfoSheetContent$lambda$4$lambda$3$lambda$2;
                    InfoSheetContent$lambda$4$lambda$3$lambda$2 = ProductPurchaseEstimateSheetFragmentKt.InfoSheetContent$lambda$4$lambda$3$lambda$2(ProductPurchaseEstimateSheetFragmentArgs.this, function0, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return InfoSheetContent$lambda$4$lambda$3$lambda$2;
                }
            }, composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSheetContent$lambda$4$lambda$3$lambda$2(ProductPurchaseEstimateSheetFragmentArgs productPurchaseEstimateSheetFragmentArgs, Function0 function0, ColumnScope BottomSheetContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C73@2748L7,77@2986L10,78@3040L6,74@2768L311,80@3092L193,84@3298L209,88@3520L204,92@3737L317:ProductPurchaseEstimateSheetFragment.kt#7djhmb");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-651271901, i, -1, "com.moneyfarm.sections.certificates.buy.totalEstimate.InfoSheetContent.<anonymous>.<anonymous>.<anonymous> (ProductPurchaseEstimateSheetFragment.kt:73)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SmithersContext smithersContext = (SmithersContext) consume;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13138x34db387c(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12345getXlD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            Entry(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13136x2d90fc40(), new MfSParam[0]), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, productPurchaseEstimateSheetFragmentArgs.getAmount(), false, null, 6, null), composer, 0);
            Entry(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13135x1277eeb1(), new MfSParam[0]), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, productPurchaseEstimateSheetFragmentArgs.getAdvisoryFeeAmount(), false, null, 6, null), composer, 0);
            Entry(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13137x88caeaa2(), new MfSParam[0]), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, productPurchaseEstimateSheetFragmentArgs.getEstimatedTotal(), false, null, 6, null), composer, 0);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function0, composer, ButtonSimpleStyle.Secondary.$stable << 6, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
