package com.moneyfarm.sections.portfolio.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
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
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.NestedScrollInteropConnectionKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.FeatureItem;
import com.moneyfarm.ds.composables.FeatureListItemKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.StickyButtonKt;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SippFADInfoContent.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a1\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\n\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\n¨\u0006\f"}, d2 = {"SippFADInfoContent", "", "modifier", "Landroidx/compose/ui/Modifier;", "isFirstTime", "", "onDismiss", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SippFADInfoContentFirst_preview", "(Landroidx/compose/runtime/Composer;I)V", "SippFADInfoContentSecond_preview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class SippFADInfoContentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SippFADInfoContent$lambda$8(Modifier modifier, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        SippFADInfoContent(modifier, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SippFADInfoContentFirst_preview$lambda$9(int i, Composer composer, int i2) {
        SippFADInfoContentFirst_preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SippFADInfoContentSecond_preview$lambda$10(int i, Composer composer, int i2) {
        SippFADInfoContentSecond_preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SippFADInfoContent(Modifier modifier, boolean z, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z2;
        int i4;
        Function0<Unit> function02;
        final Modifier.Companion companion;
        final boolean z3;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        Function0<Unit> function04;
        Composer startRestartGroup = composer.startRestartGroup(-882322092);
        ComposerKt.sourceInformation(startRestartGroup, "C(SippFADInfoContent)N(modifier,isFirstTime,onDismiss)25@1197L2,26@1230L7,30@1305L39,28@1243L3501:SippFADInfoContent.kt#ah8cpx");
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            z2 = z;
            i3 |= startRestartGroup.changed(z2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                function02 = function0;
                i3 |= startRestartGroup.changedInstance(function02) ? 256 : 128;
                if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    companion = modifier2;
                    z3 = z2;
                    function03 = function02;
                } else {
                    companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    final boolean z4 = i6 != 0 ? false : z2;
                    if (i4 != 0) {
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1802969258, "CC(remember):SippFADInfoContent.kt#9igjgp");
                        Object rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.composables.SippFADInfoContentKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit unit;
                                    unit = Unit.INSTANCE;
                                    return unit;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        function04 = (Function0) rememberedValue;
                    } else {
                        function04 = function02;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-882322092, i3, -1, "com.moneyfarm.sections.portfolio.composables.SippFADInfoContent (SippFADInfoContent.kt:25)");
                    }
                    ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localSmithers);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    final SmithersContext smithersContext = (SmithersContext) consume;
                    Modifier nestedScroll$default = NestedScrollModifierKt.nestedScroll$default(companion, NestedScrollInteropConnectionKt.rememberNestedScrollInteropConnection(null, startRestartGroup, 0, 1), null, 2, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, nestedScroll$default);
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
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1573869003, "C36@1514L2859,32@1362L3011,92@4383L355:SippFADInfoContent.kt#ah8cpx");
                    Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(columnScopeInstance.weight(Modifier.INSTANCE, 1.0f, false), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2027444361, "CC(remember):SippFADInfoContent.kt#9igjgp");
                    boolean changedInstance = ((i3 & b.p) == 32) | startRestartGroup.changedInstance(smithersContext);
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.portfolio.composables.SippFADInfoContentKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit SippFADInfoContent$lambda$7$lambda$6$lambda$5;
                                SippFADInfoContent$lambda$7$lambda$6$lambda$5 = SippFADInfoContentKt.SippFADInfoContent$lambda$7$lambda$6$lambda$5(SmithersContext.this, z4, (LazyListScope) obj);
                                return SippFADInfoContent$lambda$7$lambda$6$lambda$5;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    LazyDslKt.LazyColumn(m1223paddingVpY3zN4$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue2, startRestartGroup, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
                    ButtonSimpleModel[] buttonSimpleModelArr = new ButtonSimpleModel[1];
                    MfSSmithersKey.Companion companion2 = MfSSmithersKey.INSTANCE;
                    buttonSimpleModelArr[0] = new ButtonSimpleModel(smithersContext.mo10998smithersCeaDx_A(z4 ? companion2.m15829getPortfolioProductCrystallisedModalWelcomeCtaJxLJQgU() : companion2.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), false, false, null, null, z4 ? ButtonSimpleStyle.Primary.INSTANCE : ButtonSimpleStyle.Secondary.INSTANCE, function04, 30, null);
                    StickyButtonKt.StickyButton(buttonSimpleModelArr, null, null, null, startRestartGroup, 0, 14);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z3 = z4;
                    function03 = function04;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.SippFADInfoContentKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit SippFADInfoContent$lambda$8;
                            SippFADInfoContent$lambda$8 = SippFADInfoContentKt.SippFADInfoContent$lambda$8(Modifier.this, z3, function03, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return SippFADInfoContent$lambda$8;
                        }
                    });
                    return;
                }
                return;
            }
            function02 = function0;
            if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z2 = z;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function02 = function0;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SippFADInfoContent$lambda$7$lambda$6$lambda$5(final SmithersContext smithersContext, final boolean z, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(735509865, true, new Function3() { // from class: com.moneyfarm.sections.portfolio.composables.SippFADInfoContentKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit SippFADInfoContent$lambda$7$lambda$6$lambda$5$lambda$2;
                SippFADInfoContent$lambda$7$lambda$6$lambda$5$lambda$2 = SippFADInfoContentKt.SippFADInfoContent$lambda$7$lambda$6$lambda$5$lambda$2(SmithersContext.this, z, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return SippFADInfoContent$lambda$7$lambda$6$lambda$5$lambda$2;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(347675410, true, new Function3() { // from class: com.moneyfarm.sections.portfolio.composables.SippFADInfoContentKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit SippFADInfoContent$lambda$7$lambda$6$lambda$5$lambda$3;
                SippFADInfoContent$lambda$7$lambda$6$lambda$5$lambda$3 = SippFADInfoContentKt.SippFADInfoContent$lambda$7$lambda$6$lambda$5$lambda$3(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return SippFADInfoContent$lambda$7$lambda$6$lambda$5$lambda$3;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(597776689, true, new Function3() { // from class: com.moneyfarm.sections.portfolio.composables.SippFADInfoContentKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit SippFADInfoContent$lambda$7$lambda$6$lambda$5$lambda$4;
                SippFADInfoContent$lambda$7$lambda$6$lambda$5$lambda$4 = SippFADInfoContentKt.SippFADInfoContent$lambda$7$lambda$6$lambda$5$lambda$4(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return SippFADInfoContent$lambda$7$lambda$6$lambda$5$lambda$4;
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SippFADInfoContent$lambda$7$lambda$6$lambda$5$lambda$2(SmithersContext smithersContext, boolean z, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C42@1882L10,43@1940L6,38@1551L432,47@2146L10,48@2207L6,45@2000L355:SippFADInfoContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(735509865, i, -1, "com.moneyfarm.sections.portfolio.composables.SippFADInfoContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SippFADInfoContent.kt:38)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null);
            MfSSmithersKey.Companion companion = MfSSmithersKey.INSTANCE;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(z ? companion.m15830getPortfolioProductCrystallisedModalWelcomeTitleJxLJQgU() : companion.m15828getPortfolioProductCrystallisedModalTitleJxLJQgU(), new MfSParam[0]), m1223paddingVpY3zN4$default, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH4(), composer, 0, 0, 65528);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15826getPortfolioProductCrystallisedModalContentJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SippFADInfoContent$lambda$7$lambda$6$lambda$5$lambda$3(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C56@2552L10,57@2610L6,54@2405L349:SippFADInfoContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(347675410, i, -1, "com.moneyfarm.sections.portfolio.composables.SippFADInfoContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SippFADInfoContent.kt:54)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15827getPortfolioProductCrystallisedModalSubtitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SippFADInfoContent$lambda$7$lambda$6$lambda$5$lambda$4(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C63@2804L1518,88@4339L10:SippFADInfoContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(597776689, i, -1, "com.moneyfarm.sections.portfolio.composables.SippFADInfoContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SippFADInfoContent.kt:63)");
            }
            FeatureListItemKt.FeatureItemsCard(CollectionsKt.listOf((Object[]) new FeatureItem[]{new FeatureItem(HugeIcons.INSTANCE.getIcon("analytics-up"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15816getPortfolioProductCrystallisedModal1TitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15814getPortfolioProductCrystallisedModal1DescriptionJxLJQgU(), new MfSParam[0]), null, 8, null), new FeatureItem(HugeIcons.INSTANCE.getIcon("keyframes-double-add"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15819getPortfolioProductCrystallisedModal2TitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15817getPortfolioProductCrystallisedModal2DescriptionJxLJQgU(), new MfSParam[0]), null, 8, null), new FeatureItem(HugeIcons.INSTANCE.getIcon("coins-01"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15822getPortfolioProductCrystallisedModal3TitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15820getPortfolioProductCrystallisedModal3DescriptionJxLJQgU(), new MfSParam[0]), null, 8, null), new FeatureItem(HugeIcons.INSTANCE.getIcon("arrow-down-02"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15825getPortfolioProductCrystallisedModal4TitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15823getPortfolioProductCrystallisedModal4DescriptionJxLJQgU(), new MfSParam[0]), null, 8, null)}), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, 0.0f, 3, null), composer, 48, 0);
            SpacersKt.Spacer32(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void SippFADInfoContentFirst_preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1303715808);
        ComposerKt.sourceInformation(startRestartGroup, "C(SippFADInfoContentFirst_preview)105@4822L85:SippFADInfoContent.kt#ah8cpx");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1303715808, i, -1, "com.moneyfarm.sections.portfolio.composables.SippFADInfoContentFirst_preview (SippFADInfoContent.kt:104)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$SippFADInfoContentKt.INSTANCE.m20295getLambda$1331423165$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.SippFADInfoContentKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SippFADInfoContentFirst_preview$lambda$9;
                    SippFADInfoContentFirst_preview$lambda$9 = SippFADInfoContentKt.SippFADInfoContentFirst_preview$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SippFADInfoContentFirst_preview$lambda$9;
                }
            });
        }
    }

    public static final void SippFADInfoContentSecond_preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1893856400);
        ComposerKt.sourceInformation(startRestartGroup, "C(SippFADInfoContentSecond_preview)113@4986L91:SippFADInfoContent.kt#ah8cpx");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1893856400, i, -1, "com.moneyfarm.sections.portfolio.composables.SippFADInfoContentSecond_preview (SippFADInfoContent.kt:112)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$SippFADInfoContentKt.INSTANCE.getLambda$1542182829$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.SippFADInfoContentKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SippFADInfoContentSecond_preview$lambda$10;
                    SippFADInfoContentSecond_preview$lambda$10 = SippFADInfoContentKt.SippFADInfoContentSecond_preview$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SippFADInfoContentSecond_preview$lambda$10;
                }
            });
        }
    }
}
