package com.moneyfarm.sections.account.fundingdetails.screens;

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
import androidx.constraintlayout.widget.ConstraintLayout;
import coil3.disk.DiskLruCache;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.transferisa.TransferIsaResponseEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaSourceEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaTransferDetailsEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.StickyButtonKt;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FundingDetailsISATransfersScreen.kt */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\u001a£\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2A\u0010\t\u001a=\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00010\u00052!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001a\u001b\u0010\u0012\u001a\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003¢\u0006\u0002\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0003¢\u0006\u0002\u0010\u0018\u001a9\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0003¢\u0006\u0002\u0010\u001d\u001a\u0011\u0010\u001e\u001a\u00020\u001f*\u00020 H\u0003¢\u0006\u0002\u0010!\u001a\r\u0010\"\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010#\u001a\r\u0010$\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010#\u001a\r\u0010%\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010#\u001a\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0'H\u0000¨\u0006("}, d2 = {"FundingDetailsISATransfersScreen", "", "state", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$RequestedIsaTransfers;", "onViewTransferForm", "Lkotlin/Function2;", "", "onRequestNewIsaTransfer", "Lkotlin/Function0;", "showBottomSheet", "Lkotlin/ParameterName;", "name", "id", "Landroidx/compose/runtime/Composable;", "content", "hideBottomSheet", "Lkotlin/Function1;", "(Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$RequestedIsaTransfers;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "IsaTransferBottomSheet", "onDismiss", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "IsaTransferItemPlaceholder", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "IsaTransferItem", "item", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity;", "onCtaClick", "(Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "toTag", "Lcom/moneyfarm/ds/composables/models/Tag;", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity$Status;", "(Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity$Status;Landroidx/compose/runtime/Composer;I)Lcom/moneyfarm/ds/composables/models/Tag;", "FundingDetailsISATransfersLoadingPreview", "(Landroidx/compose/runtime/Composer;I)V", "FundingDetailsISATransfersPreview", "FundingDetailsISATransfersBottomSheetOpenPreview", "previewEntities", "", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FundingDetailsISATransfersScreenKt {

    /* compiled from: FundingDetailsISATransfersScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TransferIsaTransferDetailsEntity.Type.values().length];
            try {
                iArr[TransferIsaTransferDetailsEntity.Type.Full.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransferIsaTransferDetailsEntity.Type.Partial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TransferIsaResponseEntity.Status.values().length];
            try {
                iArr2[TransferIsaResponseEntity.Status.Requested.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TransferIsaResponseEntity.Status.AwaitingFunds.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TransferIsaResponseEntity.Status.ProcessingFunds.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TransferIsaResponseEntity.Status.Completed.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[TransferIsaResponseEntity.Status.Cancelled.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsISATransfersBottomSheetOpenPreview$lambda$23(int i, Composer composer, int i2) {
        FundingDetailsISATransfersBottomSheetOpenPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsISATransfersLoadingPreview$lambda$21(int i, Composer composer, int i2) {
        FundingDetailsISATransfersLoadingPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsISATransfersPreview$lambda$22(int i, Composer composer, int i2) {
        FundingDetailsISATransfersPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsISATransfersScreen$lambda$10(FundingDetailsState.RequestedIsaTransfers requestedIsaTransfers, Function2 function2, Function0 function0, Function2 function22, Function1 function1, int i, Composer composer, int i2) {
        FundingDetailsISATransfersScreen(requestedIsaTransfers, function2, function0, function22, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IsaTransferBottomSheet$lambda$12(Function0 function0, int i, Composer composer, int i2) {
        IsaTransferBottomSheet(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IsaTransferItem$lambda$20(TransferIsaResponseEntity transferIsaResponseEntity, Function2 function2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        IsaTransferItem(transferIsaResponseEntity, function2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IsaTransferItemPlaceholder$lambda$16(Modifier modifier, int i, int i2, Composer composer, int i3) {
        IsaTransferItemPlaceholder(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void FundingDetailsISATransfersScreen(final FundingDetailsState.RequestedIsaTransfers state, final Function2<? super String, ? super String, Unit> onViewTransferForm, final Function0<Unit> onRequestNewIsaTransfer, final Function2<? super String, ? super Function2<? super Composer, ? super Integer, Unit>, Unit> showBottomSheet, final Function1<? super String, Unit> hideBottomSheet, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final SmithersContext smithersContext;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onViewTransferForm, "onViewTransferForm");
        Intrinsics.checkNotNullParameter(onRequestNewIsaTransfer, "onRequestNewIsaTransfer");
        Intrinsics.checkNotNullParameter(showBottomSheet, "showBottomSheet");
        Intrinsics.checkNotNullParameter(hideBottomSheet, "hideBottomSheet");
        Composer startRestartGroup = composer.startRestartGroup(-1730263016);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsISATransfersScreen)N(state,onViewTransferForm,onRequestNewIsaTransfer,showBottomSheet,hideBottomSheet)46@2265L7,48@2278L1514:FundingDetailsISATransfersScreen.kt#13vzuu");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onViewTransferForm) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onRequestNewIsaTransfer) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(showBottomSheet) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(hideBottomSheet) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1730263016, i2, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreen (FundingDetailsISATransfersScreen.kt:45)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext2 = (SmithersContext) consume;
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1307401274, "C55@2568L941,49@2319L1190:FundingDetailsISATransfersScreen.kt#13vzuu");
            Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            PaddingValues m1214PaddingValues0680j_4 = PaddingKt.m1214PaddingValues0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Arrangement.HorizontalOrVertical horizontalOrVertical = m1080spacedBy0680j_4;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -319261457, "CC(remember):FundingDetailsISATransfersScreen.kt#9igjgp");
            boolean changedInstance = ((i2 & 57344) == 16384) | startRestartGroup.changedInstance(state) | ((i2 & b.p) == 32) | startRestartGroup.changedInstance(smithersContext2) | ((i2 & 7168) == 2048);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                smithersContext = smithersContext2;
                Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7;
                        FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7 = FundingDetailsISATransfersScreenKt.FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7(FundingDetailsState.RequestedIsaTransfers.this, onViewTransferForm, smithersContext, showBottomSheet, hideBottomSheet, (LazyListScope) obj);
                        return FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7;
                    }
                };
                startRestartGroup.updateRememberedValue(function1);
                rememberedValue = function1;
            } else {
                smithersContext = smithersContext2;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LazyDslKt.LazyColumn(weight$default, null, m1214PaddingValues0680j_4, false, horizontalOrVertical, null, null, false, null, (Function1) rememberedValue, startRestartGroup, 0, 490);
            composer2 = startRestartGroup;
            if (state.getLoading()) {
                composer2.startReplaceGroup(-1309748192);
            } else {
                composer2.startReplaceGroup(-1306229816);
                ComposerKt.sourceInformation(composer2, "78@3552L224");
                StickyButtonKt.StickyButton(new ButtonSimpleModel[]{new ButtonSimpleModel(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13816getFundingDetailsIsaTransfersCtaAddJxLJQgU(), new MfSParam[0]), false, false, null, null, null, onRequestNewIsaTransfer, 62, null)}, null, null, null, composer2, 0, 14);
            }
            composer2.endReplaceGroup();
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsISATransfersScreen$lambda$10;
                    FundingDetailsISATransfersScreen$lambda$10 = FundingDetailsISATransfersScreenKt.FundingDetailsISATransfersScreen$lambda$10(FundingDetailsState.RequestedIsaTransfers.this, onViewTransferForm, onRequestNewIsaTransfer, showBottomSheet, hideBottomSheet, i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsISATransfersScreen$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7(FundingDetailsState.RequestedIsaTransfers requestedIsaTransfers, final Function2 function2, final SmithersContext smithersContext, final Function2 function22, final Function1 function1, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (requestedIsaTransfers.getLoading()) {
            LazyListScope.items$default(LazyColumn, 5, null, null, ComposableSingletons$FundingDetailsISATransfersScreenKt.INSTANCE.m18036getLambda$522540727$app_playStoreRelease(), 6, null);
        } else {
            final List<TransferIsaResponseEntity> transfers = requestedIsaTransfers.getTransfers();
            final FundingDetailsISATransfersScreenKt$FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$$inlined$items$default$1 fundingDetailsISATransfersScreenKt$FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(TransferIsaResponseEntity transferIsaResponseEntity) {
                    return null;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke((TransferIsaResponseEntity) obj);
                }
            };
            LazyColumn.items(transfers.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$$inlined$items$default$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i) {
                    return Function1.this.invoke(transfers.get(i));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$$inlined$items$default$4
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                    int i3;
                    ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                    if ((i2 & 6) == 0) {
                        i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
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
                    TransferIsaResponseEntity transferIsaResponseEntity = (TransferIsaResponseEntity) transfers.get(i);
                    composer.startReplaceGroup(-1633172724);
                    ComposerKt.sourceInformation(composer, "CN(it)*62@2813L88:FundingDetailsISATransfersScreen.kt#13vzuu");
                    FundingDetailsISATransfersScreenKt.IsaTransferItem(transferIsaResponseEntity, function2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 384, 0);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1254681865, true, new Function3() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6;
                    FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6 = FundingDetailsISATransfersScreenKt.FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6(SmithersContext.this, function22, function1, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6;
                }
            }), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6(SmithersContext smithersContext, final Function2 function2, final Function1 function1, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C68@3232L212,65@2963L504:FundingDetailsISATransfersScreen.kt#13vzuu");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1254681865, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsISATransfersScreen.kt:65)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13819getFundingDetailsIsaTransfersSectionTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13818getFundingDetailsIsaTransfersSectionMessageJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -1136528387, "CC(remember):FundingDetailsISATransfersScreen.kt#9igjgp");
            boolean changed = composer.changed(function2) | composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4;
                        FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4 = FundingDetailsISATransfersScreenKt.FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4(Function2.this, function1);
                        return FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AlertKt.Alert(mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, null, null, new AlertCta.FullCard(null, (Function0) rememberedValue, 1, null), false, composer, 0, 44);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4(Function2 function2, final Function1 function1) {
        function2.invoke("isa_transfers", ComposableLambdaKt.composableLambdaInstance(1158236669, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3 = FundingDetailsISATransfersScreenKt.FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(Function1.this, (Composer) obj, ((Integer) obj2).intValue());
                return FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C70@3352L36,70@3329L59:FundingDetailsISATransfersScreen.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1158236669, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsISATransfersScreen.kt:70)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 668911105, "CC(remember):FundingDetailsISATransfersScreen.kt#9igjgp");
            boolean changed = composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1;
                        FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1 = FundingDetailsISATransfersScreenKt.FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(Function1.this);
                        return FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IsaTransferBottomSheet((Function0) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsISATransfersScreen$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(Function1 function1) {
        function1.invoke("isa_transfers");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IsaTransferBottomSheet(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-131411284);
        ComposerKt.sourceInformation(startRestartGroup, "C(IsaTransferBottomSheet)N(onDismiss)89@3868L548:FundingDetailsISATransfersScreen.kt#13vzuu");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-131411284, i2, -1, "com.moneyfarm.sections.account.fundingdetails.screens.IsaTransferBottomSheet (FundingDetailsISATransfersScreen.kt:89)");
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1627818648, "C90@3904L7,92@3978L6,93@4063L6,91@3916L498:FundingDetailsISATransfersScreen.kt#13vzuu");
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            long m12568getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU();
            FundingDetailsBottomSheetKt.m18083FundingDetailsBottomSheetWMdw5o4(HugeIcons.INSTANCE.getIcon("book-open-01"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13819getFundingDetailsIsaTransfersSectionTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13817getFundingDetailsIsaTransfersMarkdownJxLJQgU(), new MfSParam[0]), null, TuplesKt.to(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), function0), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), m12568getStrong0d7_KjU, startRestartGroup, HugeIcons.$stable | 3072, 0);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit IsaTransferBottomSheet$lambda$12;
                    IsaTransferBottomSheet$lambda$12 = FundingDetailsISATransfersScreenKt.IsaTransferBottomSheet$lambda$12(Function0.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return IsaTransferBottomSheet$lambda$12;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IsaTransferItemPlaceholder(final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(-1515690673);
        ComposerKt.sourceInformation(startRestartGroup, "C(IsaTransferItemPlaceholder)N(modifier)104@4546L311,104@4506L351:FundingDetailsISATransfersScreen.kt#13vzuu");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1515690673, i3, -1, "com.moneyfarm.sections.account.fundingdetails.screens.IsaTransferItemPlaceholder (FundingDetailsISATransfersScreen.kt:103)");
            }
            CardSimpleKt.CardSimple(null, CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(1996213441, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit IsaTransferItemPlaceholder$lambda$15;
                    IsaTransferItemPlaceholder$lambda$15 = FundingDetailsISATransfersScreenKt.IsaTransferItemPlaceholder$lambda$15(Modifier.this, (Composer) obj, ((Integer) obj2).intValue());
                    return IsaTransferItemPlaceholder$lambda$15;
                }
            }, startRestartGroup, 54), startRestartGroup, 3120, 5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit IsaTransferItemPlaceholder$lambda$16;
                    IsaTransferItemPlaceholder$lambda$16 = FundingDetailsISATransfersScreenKt.IsaTransferItemPlaceholder$lambda$16(Modifier.this, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return IsaTransferItemPlaceholder$lambda$16;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IsaTransferItemPlaceholder$lambda$15(Modifier modifier, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C106@4596L11,107@4677L2,105@4556L295:FundingDetailsISATransfersScreen.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1996213441, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.IsaTransferItemPlaceholder.<anonymous> (FundingDetailsISATransfersScreen.kt:105)");
            }
            Modifier m12098mfShimmerFAJjwEA = MfShimmerKt.m12098mfShimmerFAJjwEA(modifier, false, 0L, null, 0L, null, null, composer, 0, 63);
            ComposerKt.sourceInformationMarkerStart(composer, -1489260317, "CC(remember):FundingDetailsISATransfersScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ActionCardKt.ActionCardContent(m12098mfShimmerFAJjwEA, new ActionCardInteraction.Link("Placeholder", (Function0) rememberedValue), null, new ActionCardTitle.Medium("Placeholder", false, 2, null), "Placeholder", CollectionsKt.listOf(new Tag(MfTag.Style.Neutral, "Placeholder", null, 4, null)), null, null, composer, (Tag.$stable << 15) | 24576, 196);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void IsaTransferItem(final TransferIsaResponseEntity transferIsaResponseEntity, final Function2<? super String, ? super String, Unit> function2, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        ActionCardInteraction.Link link;
        String mo10998smithersCeaDx_A;
        Composer startRestartGroup = composer.startRestartGroup(-634060062);
        ComposerKt.sourceInformation(startRestartGroup, "C(IsaTransferItem)N(item,onCtaClick,modifier)117@5032L7,118@5044L859:FundingDetailsISATransfersScreen.kt#13vzuu");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(transferIsaResponseEntity) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-634060062, i3, -1, "com.moneyfarm.sections.account.fundingdetails.screens.IsaTransferItem (FundingDetailsISATransfersScreen.kt:116)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SmithersContext smithersContext = (SmithersContext) consume;
                final String documentKey = transferIsaResponseEntity.getDocumentKey();
                Tag tag = null;
                if (documentKey == null) {
                    startRestartGroup.startReplaceGroup(-16869440);
                    startRestartGroup.endReplaceGroup();
                    link = null;
                } else {
                    startRestartGroup.startReplaceGroup(-16869439);
                    ComposerKt.sourceInformation(startRestartGroup, "*123@5293L63");
                    String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13829getFundingDetailsIsaTransfersViewTransferFormJxLJQgU(), new MfSParam[0]);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 843608708, "CC(remember):FundingDetailsISATransfersScreen.kt#9igjgp");
                    boolean changedInstance = ((i3 & b.p) == 32) | startRestartGroup.changedInstance(transferIsaResponseEntity) | startRestartGroup.changed(documentKey);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit IsaTransferItem$lambda$19$lambda$18$lambda$17;
                                IsaTransferItem$lambda$19$lambda$18$lambda$17 = FundingDetailsISATransfersScreenKt.IsaTransferItem$lambda$19$lambda$18$lambda$17(Function2.this, transferIsaResponseEntity, documentKey);
                                return IsaTransferItem$lambda$19$lambda$18$lambda$17;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    link = new ActionCardInteraction.Link(mo10998smithersCeaDx_A2, (Function0) rememberedValue);
                    startRestartGroup.endReplaceGroup();
                }
                ActionCardInteraction.Link link2 = link;
                String name = transferIsaResponseEntity.getSource().getProvider().getName();
                if (name == null) {
                    name = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13828getFundingDetailsIsaTransfersUnknownProviderJxLJQgU(), new MfSParam[0]);
                }
                ActionCardTitle.Medium medium = new ActionCardTitle.Medium(name, false, 2, null);
                int i5 = WhenMappings.$EnumSwitchMapping$0[transferIsaResponseEntity.getTransferDetails().getType().ordinal()];
                if (i5 == 1) {
                    mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13826getFundingDetailsIsaTransfersTransferTypeFullJxLJQgU(), new MfSParam[0]);
                } else {
                    if (i5 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13827getFundingDetailsIsaTransfersTransferTypePartialJxLJQgU(), new MfSParam[0]);
                }
                TransferIsaResponseEntity.Status status = transferIsaResponseEntity.getStatus();
                if (status == null) {
                    startRestartGroup.startReplaceGroup(-16119240);
                } else {
                    startRestartGroup.startReplaceGroup(553669353);
                    ComposerKt.sourceInformation(startRestartGroup, "133@5889L7");
                    tag = toTag(status, startRestartGroup, 0);
                }
                startRestartGroup.endReplaceGroup();
                Modifier modifier4 = companion;
                ActionCardKt.ActionCard(modifier4, link2, null, medium, mo10998smithersCeaDx_A, CollectionsKt.listOfNotNull(tag), null, null, null, startRestartGroup, ((i3 >> 6) & 14) | (Tag.$stable << 15), 452);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit IsaTransferItem$lambda$20;
                        IsaTransferItem$lambda$20 = FundingDetailsISATransfersScreenKt.IsaTransferItem$lambda$20(TransferIsaResponseEntity.this, function2, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return IsaTransferItem$lambda$20;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IsaTransferItem$lambda$19$lambda$18$lambda$17(Function2 function2, TransferIsaResponseEntity transferIsaResponseEntity, String str) {
        function2.invoke(transferIsaResponseEntity.getId(), str);
        return Unit.INSTANCE;
    }

    private static final Tag toTag(TransferIsaResponseEntity.Status status, Composer composer, int i) {
        Tag tag;
        Tag tag2;
        ComposerKt.sourceInformationMarkerStart(composer, -428033759, "C(toTag)139@6006L7:FundingDetailsISATransfersScreen.kt#13vzuu");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-428033759, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.toTag (FundingDetailsISATransfersScreen.kt:138)");
        }
        ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localSmithers);
        ComposerKt.sourceInformationMarkerEnd(composer);
        SmithersContext smithersContext = (SmithersContext) consume;
        int i2 = WhenMappings.$EnumSwitchMapping$1[status.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                tag2 = new Tag(MfTag.Style.Info, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13820getFundingDetailsIsaTransfersStatusAwaitingFundsJxLJQgU(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("clock-01"));
            } else if (i2 == 3) {
                tag2 = new Tag(MfTag.Style.Info, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13823getFundingDetailsIsaTransfersStatusProcessingFundsJxLJQgU(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("clock-01"));
            } else if (i2 == 4) {
                tag2 = new Tag(MfTag.Style.Positive, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13822getFundingDetailsIsaTransfersStatusCompletedJxLJQgU(), new MfSParam[0]), null, 4, null);
            } else {
                if (i2 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                tag = new Tag(MfTag.Style.Negative, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13821getFundingDetailsIsaTransfersStatusCancelledJxLJQgU(), new MfSParam[0]), null, 4, null);
            }
            tag = tag2;
        } else {
            tag = new Tag(MfTag.Style.Neutral, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13824getFundingDetailsIsaTransfersStatusRequestedJxLJQgU(), new MfSParam[0]), null, 4, null);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return tag;
    }

    public static final void FundingDetailsISATransfersLoadingPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-986627084);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsISATransfersLoadingPreview)172@7232L480:FundingDetailsISATransfersScreen.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-986627084, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersLoadingPreview (FundingDetailsISATransfersScreen.kt:172)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsISATransfersScreenKt.INSTANCE.m18037getLambda$602838024$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsISATransfersLoadingPreview$lambda$21;
                    FundingDetailsISATransfersLoadingPreview$lambda$21 = FundingDetailsISATransfersScreenKt.FundingDetailsISATransfersLoadingPreview$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsISATransfersLoadingPreview$lambda$21;
                }
            });
        }
    }

    public static final void FundingDetailsISATransfersPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1018161760);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsISATransfersPreview)191@7795L113:FundingDetailsISATransfersScreen.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1018161760, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersPreview (FundingDetailsISATransfersScreen.kt:191)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsISATransfersScreenKt.INSTANCE.m18038getLambda$620560676$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsISATransfersPreview$lambda$22;
                    FundingDetailsISATransfersPreview$lambda$22 = FundingDetailsISATransfersScreenKt.FundingDetailsISATransfersPreview$lambda$22(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsISATransfersPreview$lambda$22;
                }
            });
        }
    }

    public static final void FundingDetailsISATransfersBottomSheetOpenPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1653071594);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsISATransfersBottomSheetOpenPreview)201@8006L487:FundingDetailsISATransfersScreen.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1653071594, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersBottomSheetOpenPreview (FundingDetailsISATransfersScreen.kt:201)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsISATransfersScreenKt.INSTANCE.m18039getLambda$691927782$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsISATransfersBottomSheetOpenPreview$lambda$23;
                    FundingDetailsISATransfersBottomSheetOpenPreview$lambda$23 = FundingDetailsISATransfersScreenKt.FundingDetailsISATransfersBottomSheetOpenPreview$lambda$23(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsISATransfersBottomSheetOpenPreview$lambda$23;
                }
            });
        }
    }

    private static final TransferIsaSourceEntity.AccountDetails previewEntities$accountDetails() {
        return new TransferIsaSourceEntity.AccountDetails("", (Number) 0, (Number) 0, TransferIsaSourceEntity.AccountDetails.Type.StocksAndShares);
    }

    private static final TransferIsaTransferDetailsEntity previewEntities$transferDetails() {
        return new TransferIsaTransferDetailsEntity(TransferIsaTransferDetailsEntity.Type.Full, null);
    }

    public static final List<TransferIsaResponseEntity> previewEntities() {
        TransferIsaResponseEntity transferIsaResponseEntity = new TransferIsaResponseEntity(DiskLruCache.VERSION, TransferIsaResponseEntity.Status.Requested, new TransferIsaSourceEntity(new TransferIsaSourceEntity.Provider(null, "name"), previewEntities$accountDetails()), null, previewEntities$transferDetails(), null);
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            arrayList.add(transferIsaResponseEntity);
        }
        return CollectionsKt.plus((Collection<? extends TransferIsaResponseEntity>) arrayList, TransferIsaResponseEntity.copy$default(transferIsaResponseEntity, null, TransferIsaResponseEntity.Status.AwaitingFunds, null, null, null, null, 61, null));
    }
}
