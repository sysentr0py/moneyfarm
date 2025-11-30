package com.moneyfarm.sections.pension.screens;

import android.app.Activity;
import androidx.activity.compose.LocalActivityKt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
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
import androidx.compose.ui.platform.TestTagKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.BottomSheetIds;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferOnly.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aj\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0012¨\u0006\u0014"}, d2 = {"TransferOnly", "", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "hasAnActiveSipp", "", "showFaqBottomSheet", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/pension/BottomSheetIds;", "Lkotlin/ParameterName;", "name", "id", "onSippFeesClick", "Lkotlin/Function0;", "onGetStartedClick", "onContactUs", "(Landroidx/compose/foundation/layout/PaddingValues;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TransferOnly_WithoutSipp_Preview", "(Landroidx/compose/runtime/Composer;I)V", "TransferOnly_WithSipp_Preview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TransferOnlyKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnly$lambda$18(PaddingValues paddingValues, boolean z, Function1 function1, Function0 function0, Function0 function02, Function0 function03, int i, Composer composer, int i2) {
        TransferOnly(paddingValues, z, function1, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnly_WithSipp_Preview$lambda$20(int i, Composer composer, int i2) {
        TransferOnly_WithSipp_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnly_WithoutSipp_Preview$lambda$19(int i, Composer composer, int i2) {
        TransferOnly_WithoutSipp_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TransferOnly(final PaddingValues paddingValues, final boolean z, final Function1<? super BottomSheetIds, Unit> showFaqBottomSheet, final Function0<Unit> onSippFeesClick, final Function0<Unit> onGetStartedClick, final Function0<Unit> onContactUs, Composer composer, final int i) {
        int i2;
        boolean z2;
        Composer composer2;
        final SmithersContext smithersContext;
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        Intrinsics.checkNotNullParameter(showFaqBottomSheet, "showFaqBottomSheet");
        Intrinsics.checkNotNullParameter(onSippFeesClick, "onSippFeesClick");
        Intrinsics.checkNotNullParameter(onGetStartedClick, "onGetStartedClick");
        Intrinsics.checkNotNullParameter(onContactUs, "onContactUs");
        Composer startRestartGroup = composer.startRestartGroup(-936672974);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferOnly)N(paddingValues,hasAnActiveSipp,showFaqBottomSheet,onSippFeesClick,onGetStartedClick,onContactUs)40@1605L7,41@1646L7,43@1680L5534:TransferOnly.kt#r5id9o");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(paddingValues) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            z2 = z;
            i2 |= startRestartGroup.changed(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(showFaqBottomSheet) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(onSippFeesClick) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(onGetStartedClick) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(onContactUs) ? 131072 : 65536;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-936672974, i3, -1, "com.moneyfarm.sections.pension.screens.TransferOnly (TransferOnly.kt:39)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext2 = (SmithersContext) consume;
            ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localActivity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Intrinsics.checkNotNull(consume2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            final AppCompatActivity appCompatActivity = (AppCompatActivity) consume2;
            Modifier padding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), paddingValues);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, padding);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1922508266, "C52@1910L4987,48@1795L5102,146@7158L50,142@6907L301:TransferOnly.kt#r5id9o");
            Modifier testTag = TestTagKt.testTag(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "list");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 769270851, "CC(remember):TransferOnly.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(smithersContext2) | ((i3 & b.p) == 32) | ((i3 & 7168) == 2048) | startRestartGroup.changedInstance(appCompatActivity) | ((458752 & i3) == 131072) | ((i3 & 896) == 256);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                smithersContext = smithersContext2;
                final boolean z3 = z2;
                Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.pension.screens.TransferOnlyKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit TransferOnly$lambda$17$lambda$14$lambda$13;
                        TransferOnly$lambda$17$lambda$14$lambda$13 = TransferOnlyKt.TransferOnly$lambda$17$lambda$14$lambda$13(z3, smithersContext, onSippFeesClick, appCompatActivity, onContactUs, showFaqBottomSheet, (LazyListScope) obj);
                        return TransferOnly$lambda$17$lambda$14$lambda$13;
                    }
                };
                startRestartGroup.updateRememberedValue(function1);
                rememberedValue = function1;
            } else {
                smithersContext = smithersContext2;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LazyDslKt.LazyColumn(testTag, null, null, false, null, null, null, false, null, (Function1) rememberedValue, startRestartGroup, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
            composer2 = startRestartGroup;
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14760getPensionTransferIntroTransferOnlyCtaJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14730getPensionTransferIntroFindCheckTransferFooterJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer2, 769433850, "CC(remember):TransferOnly.kt#9igjgp");
            boolean z4 = (57344 & i3) == 16384;
            Object rememberedValue2 = composer2.rememberedValue();
            if (z4 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.screens.TransferOnlyKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TransferOnly$lambda$17$lambda$16$lambda$15;
                        TransferOnly$lambda$17$lambda$16$lambda$15 = TransferOnlyKt.TransferOnly$lambda$17$lambda$16$lambda$15(Function0.this);
                        return TransferOnly$lambda$17$lambda$16$lambda$15;
                    }
                };
                composer2.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            PensionComponentsKt.PensionBottomCta(mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, z, (Function0) rememberedValue2, composer2, (i3 << 3) & 896);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.screens.TransferOnlyKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferOnly$lambda$18;
                    TransferOnly$lambda$18 = TransferOnlyKt.TransferOnly$lambda$18(PaddingValues.this, z, showFaqBottomSheet, onSippFeesClick, onGetStartedClick, onContactUs, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferOnly$lambda$18;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnly$lambda$17$lambda$14$lambda$13(final boolean z, final SmithersContext smithersContext, final Function0 function0, final AppCompatActivity appCompatActivity, final Function0 function02, final Function1 function1, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(2093606333, true, new Function3() { // from class: com.moneyfarm.sections.pension.screens.TransferOnlyKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$0;
                TransferOnly$lambda$17$lambda$14$lambda$13$lambda$0 = TransferOnlyKt.TransferOnly$lambda$17$lambda$14$lambda$13$lambda$0(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return TransferOnly$lambda$17$lambda$14$lambda$13$lambda$0;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(2131996468, true, new Function3() { // from class: com.moneyfarm.sections.pension.screens.TransferOnlyKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$1;
                TransferOnly$lambda$17$lambda$14$lambda$13$lambda$1 = TransferOnlyKt.TransferOnly$lambda$17$lambda$14$lambda$13$lambda$1(SmithersContext.this, z, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return TransferOnly$lambda$17$lambda$14$lambda$13$lambda$1;
            }
        }), 3, null);
        if (!z) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1581146200, true, new Function3() { // from class: com.moneyfarm.sections.pension.screens.TransferOnlyKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$4;
                    TransferOnly$lambda$17$lambda$14$lambda$13$lambda$4 = TransferOnlyKt.TransferOnly$lambda$17$lambda$14$lambda$13$lambda$4(SmithersContext.this, function0, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return TransferOnly$lambda$17$lambda$14$lambda$13$lambda$4;
                }
            }), 3, null);
        }
        if (FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2MigrationMessage()) && !FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2())) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-715919601, true, new Function3() { // from class: com.moneyfarm.sections.pension.screens.TransferOnlyKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$7;
                    TransferOnly$lambda$17$lambda$14$lambda$13$lambda$7 = TransferOnlyKt.TransferOnly$lambda$17$lambda$14$lambda$13$lambda$7(AppCompatActivity.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return TransferOnly$lambda$17$lambda$14$lambda$13$lambda$7;
                }
            }), 3, null);
        }
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1067029237, true, new Function3() { // from class: com.moneyfarm.sections.pension.screens.TransferOnlyKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$10;
                TransferOnly$lambda$17$lambda$14$lambda$13$lambda$10 = TransferOnlyKt.TransferOnly$lambda$17$lambda$14$lambda$13$lambda$10(SmithersContext.this, appCompatActivity, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return TransferOnly$lambda$17$lambda$14$lambda$13$lambda$10;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(2062006, true, new Function3() { // from class: com.moneyfarm.sections.pension.screens.TransferOnlyKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$11;
                TransferOnly$lambda$17$lambda$14$lambda$13$lambda$11 = TransferOnlyKt.TransferOnly$lambda$17$lambda$14$lambda$13$lambda$11(Function0.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return TransferOnly$lambda$17$lambda$14$lambda$13$lambda$11;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1062905225, true, new Function3() { // from class: com.moneyfarm.sections.pension.screens.TransferOnlyKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$12;
                TransferOnly$lambda$17$lambda$14$lambda$13$lambda$12 = TransferOnlyKt.TransferOnly$lambda$17$lambda$14$lambda$13$lambda$12(Function1.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return TransferOnly$lambda$17$lambda$14$lambda$13$lambda$12;
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$0(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C54@1947L316:TransferOnly.kt#r5id9o");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2093606333, i, -1, "com.moneyfarm.sections.pension.screens.TransferOnly.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnly.kt:54)");
            }
            PensionComponentsKt.PensionTitleBlock(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14764getPensionTransferIntroTransferOnlyHeaderTitleJxLJQgU(), new MfSParam[0]), R.drawable.ic_pension_transfer_only, CollectionsKt.listOf(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14765getPensionTransferIntroTransferOnlyProductDetailsTag1JxLJQgU(), new MfSParam[0])), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$1(SmithersContext smithersContext, boolean z, LazyItemScope item, Composer composer, int i) {
        String mo10998smithersCeaDx_A;
        String mo10998smithersCeaDx_A2;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C62@2314L1910:TransferOnly.kt#r5id9o");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2131996468, i, -1, "com.moneyfarm.sections.pension.screens.TransferOnly.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnly.kt:62)");
            }
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14733x34377224(), new MfSParam[0]);
            HowItWorksItem[] howItWorksItemArr = new HowItWorksItem[3];
            howItWorksItemArr[0] = new HowItWorksItem(HugeIcons.INSTANCE.getIcon("pencil-edit-02"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14753xa87908e9(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14752x37bcbb4a(), new MfSParam[0]));
            howItWorksItemArr[1] = new HowItWorksItem(HugeIcons.INSTANCE.getIcon("cancel-01"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14755x8a56d288(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14754x194e9929(), new MfSParam[0]));
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("arrow-data-transfer-horizontal");
            if (z) {
                mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14758x41c33375(), new MfSParam[0]);
            } else {
                mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14759x9e6af17b(), new MfSParam[0]);
            }
            if (z) {
                mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14756xf9d68974(), new MfSParam[0]);
            } else {
                mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14757x567e477a(), new MfSParam[0]);
            }
            howItWorksItemArr[2] = new HowItWorksItem(icon, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2);
            PensionComponentsKt.PensionHowItWorks(mo10998smithersCeaDx_A3, CollectionsKt.listOf((Object[]) howItWorksItemArr), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$4(SmithersContext smithersContext, final Function0 function0, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C100@4967L72,94@4319L720:TransferOnly.kt#r5id9o");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1581146200, i, -1, "com.moneyfarm.sections.pension.screens.TransferOnly.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnly.kt:94)");
            }
            Integer valueOf = Integer.valueOf(R.drawable.product_illustration_pension_small);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14734xc87be125(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14716x470f9c21(), new MfSParam[0]);
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14712x85509e0(), new MfSParam[0]);
            String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14713x14e77c4e(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -936903072, "CC(remember):TransferOnly.kt#9igjgp");
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.screens.TransferOnlyKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$4$lambda$3$lambda$2;
                        TransferOnly$lambda$17$lambda$14$lambda$13$lambda$4$lambda$3$lambda$2 = TransferOnlyKt.TransferOnly$lambda$17$lambda$14$lambda$13$lambda$4$lambda$3$lambda$2(Function0.this);
                        return TransferOnly$lambda$17$lambda$14$lambda$13$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PensionComponentsKt.PensionCard(valueOf, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, mo10998smithersCeaDx_A3, mo10998smithersCeaDx_A4, (Function0) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$4$lambda$3$lambda$2(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$7(final AppCompatActivity appCompatActivity, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C112@5695L158,107@5244L675,117@5940L10:TransferOnly.kt#r5id9o");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-715919601, i, -1, "com.moneyfarm.sections.pension.screens.TransferOnly.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnly.kt:107)");
            }
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17055getSippMigrationNotificationTitleJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17054getSippMigrationNotificationMessageJxLJQgU(), new MfSParam[0]);
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
            AlertStyle.Info info = AlertStyle.Info.INSTANCE;
            String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17052getSippMigrationNotificationLinkCtaJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -803953907, "CC(remember):TransferOnly.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(appCompatActivity);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.screens.TransferOnlyKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$7$lambda$6$lambda$5;
                        TransferOnly$lambda$17$lambda$14$lambda$13$lambda$7$lambda$6$lambda$5 = TransferOnlyKt.TransferOnly$lambda$17$lambda$14$lambda$13$lambda$7$lambda$6$lambda$5(AppCompatActivity.this);
                        return TransferOnly$lambda$17$lambda$14$lambda$13$lambda$7$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AlertKt.Alert(m12700smithersCeaDx_A, m12700smithersCeaDx_A2, m1223paddingVpY3zN4$default, info, new AlertCta.LinkBottom(m12700smithersCeaDx_A3, null, (Function0) rememberedValue, 2, null), false, composer, (AlertStyle.Info.$stable << 9) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0);
            SpacersKt.Spacer16(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$7$lambda$6$lambda$5(AppCompatActivity appCompatActivity) {
        CommonUtils.Companion.startUrlCustomTab$default(CommonUtils.INSTANCE, appCompatActivity, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17053getSippMigrationNotificationLinkUrlJxLJQgU(), new MfSParam[0]), false, false, false, 0L, 60, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$10(final SmithersContext smithersContext, final AppCompatActivity appCompatActivity, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C128@6524L161,122@6019L666:TransferOnly.kt#r5id9o");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1067029237, i, -1, "com.moneyfarm.sections.pension.screens.TransferOnly.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnly.kt:122)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14729getPensionTransferIntroFindCheckTransferFeesTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14728getPensionTransferIntroFindCheckTransferFeesCardTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14727getPensionTransferIntroFindCheckTransferFeesCardSubtitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14725getPensionTransferIntroFindCheckTransferFeesCardCtaJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -1082070090, "CC(remember):TransferOnly.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(appCompatActivity) | composer.changedInstance(smithersContext);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.screens.TransferOnlyKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$10$lambda$9$lambda$8;
                        TransferOnly$lambda$17$lambda$14$lambda$13$lambda$10$lambda$9$lambda$8 = TransferOnlyKt.TransferOnly$lambda$17$lambda$14$lambda$13$lambda$10$lambda$9$lambda$8(AppCompatActivity.this, smithersContext);
                        return TransferOnly$lambda$17$lambda$14$lambda$13$lambda$10$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PensionComponentsKt.PensionCard(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, mo10998smithersCeaDx_A3, mo10998smithersCeaDx_A4, (Function0) rememberedValue, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$10$lambda$9$lambda$8(AppCompatActivity appCompatActivity, SmithersContext smithersContext) {
        CommonUtils.Companion.startUrlCustomTab$default(CommonUtils.INSTANCE, appCompatActivity, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14726getPensionTransferIntroFindCheckTransferFeesCardCtaLinkJxLJQgU(), new MfSParam[0]), false, false, false, 0L, 60, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$11(Function0 function0, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C134@6736L34:TransferOnly.kt#r5id9o");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2062006, i, -1, "com.moneyfarm.sections.pension.screens.TransferOnly.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnly.kt:134)");
            }
            PensionComponentsKt.PensionContactUsBlock(function0, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnly$lambda$17$lambda$14$lambda$13$lambda$12(Function1 function1, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C138@6821L52:TransferOnly.kt#r5id9o");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1062905225, i, -1, "com.moneyfarm.sections.pension.screens.TransferOnly.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnly.kt:138)");
            }
            PensionComponentsKt.PensionFaqCard(function1, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnly$lambda$17$lambda$16$lambda$15(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void TransferOnly_WithoutSipp_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-335394284);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferOnly_WithoutSipp_Preview)155@7354L412:TransferOnly.kt#r5id9o");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-335394284, i, -1, "com.moneyfarm.sections.pension.screens.TransferOnly_WithoutSipp_Preview (TransferOnly.kt:154)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferOnlyKt.INSTANCE.getLambda$364113040$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.screens.TransferOnlyKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferOnly_WithoutSipp_Preview$lambda$19;
                    TransferOnly_WithoutSipp_Preview$lambda$19 = TransferOnlyKt.TransferOnly_WithoutSipp_Preview$lambda$19(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferOnly_WithoutSipp_Preview$lambda$19;
                }
            });
        }
    }

    public static final void TransferOnly_WithSipp_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1878209466);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferOnly_WithSipp_Preview)176@7903L411:TransferOnly.kt#r5id9o");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1878209466, i, -1, "com.moneyfarm.sections.pension.screens.TransferOnly_WithSipp_Preview (TransferOnly.kt:175)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferOnlyKt.INSTANCE.getLambda$1138137930$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.screens.TransferOnlyKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferOnly_WithSipp_Preview$lambda$20;
                    TransferOnly_WithSipp_Preview$lambda$20 = TransferOnlyKt.TransferOnly_WithSipp_Preview$lambda$20(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferOnly_WithSipp_Preview$lambda$20;
                }
            });
        }
    }
}
