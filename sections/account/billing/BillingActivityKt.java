package com.moneyfarm.sections.account.billing;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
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
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.databinding.EntryBillingItemInvoiceBinding;
import com.moneyfarm.domain.entities.payment.InvoiceEntity;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.composables.models.ActionCardImage;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardStyle;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.billing.BillingViewModel;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.HeaderSection;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.SelectionDetailedView;
import com.moneyfarm.ui.models.ImageModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BillingActivity.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aK\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"BillingScreen", "", "state", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingViewState$BillingState;", "onInviteAFriendClick", "Lkotlin/Function0;", "onInvoiceClick", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/payment/InvoiceEntity;", "onDiscrepancyClick", "Lcom/moneyfarm/domain/entities/payment/InvoiceEntity$Discrepancy;", "(Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingViewState$BillingState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class BillingActivityKt {
    public static final Unit BillingScreen$lambda$8(BillingViewModel.BillingViewState.BillingState billingState, Function0 function0, Function1 function1, Function1 function12, int i, Composer composer, int i2) {
        BillingScreen(billingState, function0, function1, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void BillingScreen(final BillingViewModel.BillingViewState.BillingState billingState, final Function0<Unit> function0, final Function1<? super InvoiceEntity, Unit> function1, final Function1<? super InvoiceEntity.Discrepancy, Unit> function12, Composer composer, final int i) {
        int i2;
        Function1<? super InvoiceEntity.Discrepancy, Unit> function13;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(1947329884);
        ComposerKt.sourceInformation(startRestartGroup, "C(BillingScreen)N(state,onInviteAFriendClick,onInvoiceClick,onDiscrepancyClick)279@11328L4339:BillingActivity.kt#pbxxb");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(billingState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function13 = function12;
            i2 |= startRestartGroup.changedInstance(function13) ? 2048 : 1024;
        } else {
            function13 = function12;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1947329884, i2, -1, "com.moneyfarm.sections.account.billing.BillingScreen (BillingActivity.kt:276)");
            }
            final List<BillingViewModel.BillingItem> billingItems = billingState.getBillingItems();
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -477664895, "C285@11681L3980,280@11345L4316:BillingActivity.kt#pbxxb");
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues m1215PaddingValuesYgX7TsA = PaddingKt.m1215PaddingValuesYgX7TsA(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -985229454, "CC(remember):BillingActivity.kt#9igjgp");
            boolean changedInstance = ((i2 & 14) == 4) | ((i2 & b.p) == 32) | startRestartGroup.changedInstance(billingItems) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                final Function1<? super InvoiceEntity.Discrepancy, Unit> function14 = function13;
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.account.billing.BillingActivityKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit BillingScreen$lambda$7$lambda$6$lambda$5;
                        BillingScreen$lambda$7$lambda$6$lambda$5 = BillingActivityKt.BillingScreen$lambda$7$lambda$6$lambda$5(BillingViewModel.BillingViewState.BillingState.this, billingItems, function0, function1, function14, (LazyListScope) obj);
                        return BillingScreen$lambda$7$lambda$6$lambda$5;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            LazyDslKt.LazyColumn(fillMaxSize$default, null, m1215PaddingValuesYgX7TsA, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, composer2, 6, 490);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.billing.BillingActivityKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BillingScreen$lambda$8;
                    BillingScreen$lambda$8 = BillingActivityKt.BillingScreen$lambda$8(BillingViewModel.BillingViewState.BillingState.this, function0, function1, function12, i, (Composer) obj, ((Integer) obj2).intValue());
                    return BillingScreen$lambda$8;
                }
            });
        }
    }

    public static final Unit BillingScreen$lambda$7$lambda$6$lambda$5(BillingViewModel.BillingViewState.BillingState billingState, final List list, final Function0 function0, final Function1 function1, final Function1 function12, LazyListScope LazyColumn) {
        LazyListScope lazyListScope;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (billingState.getShowInviteAFriend()) {
            lazyListScope = LazyColumn;
            LazyListScope.item$default(lazyListScope, null, null, ComposableLambdaKt.composableLambdaInstance(-2042798346, true, new Function3() { // from class: com.moneyfarm.sections.account.billing.BillingActivityKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit BillingScreen$lambda$7$lambda$6$lambda$5$lambda$0;
                    BillingScreen$lambda$7$lambda$6$lambda$5$lambda$0 = BillingActivityKt.BillingScreen$lambda$7$lambda$6$lambda$5$lambda$0(Function0.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return BillingScreen$lambda$7$lambda$6$lambda$5$lambda$0;
                }
            }), 3, null);
        } else {
            lazyListScope = LazyColumn;
        }
        final BillingActivityKt$BillingScreen$lambda$7$lambda$6$lambda$5$$inlined$items$default$1 billingActivityKt$BillingScreen$lambda$7$lambda$6$lambda$5$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.account.billing.BillingActivityKt$BillingScreen$lambda$7$lambda$6$lambda$5$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(BillingViewModel.BillingItem billingItem) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((BillingViewModel.BillingItem) obj);
            }
        };
        lazyListScope.items(list.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.account.billing.BillingActivityKt$BillingScreen$lambda$7$lambda$6$lambda$5$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.account.billing.BillingActivityKt$BillingScreen$lambda$7$lambda$6$lambda$5$$inlined$items$default$4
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
                final BillingViewModel.BillingItem billingItem = (BillingViewModel.BillingItem) list.get(i);
                composer.startReplaceGroup(-711240854);
                ComposerKt.sourceInformation(composer, "CN(item):BillingActivity.kt#pbxxb");
                if (billingItem instanceof BillingViewModel.BillingItem.DateHeader) {
                    composer.startReplaceGroup(-711237073);
                    ComposerKt.sourceInformation(composer, "309@13033L223,309@12975L282");
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer, -1685508536, "CC(remember):BillingActivity.kt#9igjgp");
                    boolean changed = composer.changed(billingItem);
                    Object rememberedValue = composer.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = (Function1) new Function1<Context, HeaderSection>() { // from class: com.moneyfarm.sections.account.billing.BillingActivityKt$BillingScreen$1$1$1$2$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final HeaderSection invoke(Context ctx) {
                                Intrinsics.checkNotNullParameter(ctx, "ctx");
                                HeaderSection headerSection = new HeaderSection(ctx);
                                BillingViewModel.BillingItem billingItem2 = BillingViewModel.BillingItem.this;
                                headerSection.removeOutPadding();
                                headerSection.setTitle(((BillingViewModel.BillingItem.DateHeader) billingItem2).getLabel());
                                return headerSection;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    AndroidView_androidKt.AndroidView((Function1) rememberedValue, fillMaxWidth$default, null, composer, 48, 4);
                    composer.endReplaceGroup();
                } else if (billingItem instanceof BillingViewModel.BillingItem.Invoice) {
                    composer.startReplaceGroup(-710798702);
                    ComposerKt.sourceInformation(composer, "318@13428L1724,318@13370L1783");
                    Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer, -1685494395, "CC(remember):BillingActivity.kt#9igjgp");
                    boolean changed2 = composer.changed(billingItem) | composer.changed(function1) | composer.changed(function12);
                    Object rememberedValue2 = composer.rememberedValue();
                    if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        final Function1 function13 = function1;
                        final Function1 function14 = function12;
                        rememberedValue2 = (Function1) new Function1<Context, RelativeLayout>() { // from class: com.moneyfarm.sections.account.billing.BillingActivityKt$BillingScreen$1$1$1$2$2$1
                            @Override // kotlin.jvm.functions.Function1
                            public final RelativeLayout invoke(Context context) {
                                Context ctx = context;
                                Intrinsics.checkNotNullParameter(ctx, "ctx");
                                EntryBillingItemInvoiceBinding inflate = EntryBillingItemInvoiceBinding.inflate(LayoutInflater.from(ctx));
                                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                                SelectionBaseView.showChevron$default(inflate.billingContent, false, 1, null);
                                SelectionDetailedView.setHeader$default(inflate.billingContent, ((BillingViewModel.BillingItem.Invoice) BillingViewModel.BillingItem.this).getTitle(), null, false, 6, null);
                                SelectionDetailedView.setText$default(inflate.billingContent, ((BillingViewModel.BillingItem.Invoice) BillingViewModel.BillingItem.this).getText(), null, null, 6, null);
                                inflate.billingDiscrepancies.removeAllViews();
                                SelectionDetailedView selectionDetailedView = inflate.billingContent;
                                final Function1<InvoiceEntity, Unit> function15 = function13;
                                final BillingViewModel.BillingItem billingItem2 = BillingViewModel.BillingItem.this;
                                selectionDetailedView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.billing.BillingActivityKt$BillingScreen$1$1$1$2$2$1.1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        function15.invoke(((BillingViewModel.BillingItem.Invoice) billingItem2).getRef());
                                    }
                                });
                                List<BillingViewModel.BillingItem.Invoice.Discrepancy> discrepancies = ((BillingViewModel.BillingItem.Invoice) BillingViewModel.BillingItem.this).getDiscrepancies();
                                final Function1<InvoiceEntity.Discrepancy, Unit> function16 = function14;
                                for (final BillingViewModel.BillingItem.Invoice.Discrepancy discrepancy : discrepancies) {
                                    SelectionDetailedView selectionDetailedView2 = new SelectionDetailedView(ctx, null, 0, 6, null);
                                    SelectionDetailedView.setHeader$default(selectionDetailedView2, discrepancy.getTitle(), null, false, 6, null);
                                    SelectionDetailedView.setText$default(selectionDetailedView2, discrepancy.getText(), null, null, 6, null);
                                    SelectionDetailedView.setFooter$default(selectionDetailedView2, discrepancy.getFooter(), null, false, 6, null);
                                    SelectionBaseView.showChevron$default(selectionDetailedView2, false, 1, null);
                                    selectionDetailedView2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.billing.BillingActivityKt$BillingScreen$1$1$1$2$2$1$2$1
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            function16.invoke(discrepancy.getRef());
                                        }
                                    });
                                    SelectionDetailedView selectionDetailedView3 = selectionDetailedView2;
                                    inflate.billingDiscrepancies.addView(selectionDetailedView3);
                                    isNotAttached.setupMargins(selectionDetailedView3, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin4));
                                    ctx = context;
                                }
                                inflate.billingDiscrepancies.setVisibility(((BillingViewModel.BillingItem.Invoice) BillingViewModel.BillingItem.this).getDiscrepancies().isEmpty() ? 8 : 0);
                                return inflate.getRoot();
                            }
                        };
                        composer.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    AndroidView_androidKt.AndroidView((Function1) rememberedValue2, fillMaxWidth$default2, null, composer, 48, 4);
                    composer.endReplaceGroup();
                } else {
                    if (!(billingItem instanceof BillingViewModel.BillingItem.EmptyList)) {
                        composer.startReplaceGroup(-1685511239);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(-708960960);
                    ComposerKt.sourceInformation(composer, "354@15326L270,354@15268L329");
                    Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer, -1685435113, "CC(remember):BillingActivity.kt#9igjgp");
                    Object rememberedValue3 = composer.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = (Function1) new Function1<Context, CellSelectionDetailed>() { // from class: com.moneyfarm.sections.account.billing.BillingActivityKt$BillingScreen$1$1$1$2$3$1
                            @Override // kotlin.jvm.functions.Function1
                            public final CellSelectionDetailed invoke(Context ctx) {
                                Intrinsics.checkNotNullParameter(ctx, "ctx");
                                CellSelectionDetailed cellSelectionDetailed = new CellSelectionDetailed(ctx);
                                cellSelectionDetailed.removeOuterPadding();
                                cellSelectionDetailed.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12725getAccountBillingEmptyJxLJQgU(), new MfSParam[0]));
                                return cellSelectionDetailed;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    AndroidView_androidKt.AndroidView((Function1) rememberedValue3, fillMaxWidth$default3, null, composer, 54, 4);
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    public static final Unit BillingScreen$lambda$7$lambda$6$lambda$5$lambda$0(Function0 function0, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C288@11792L7,289@11847L7,295@12291L494:BillingActivity.kt#pbxxb");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2042798346, i, -1, "com.moneyfarm.sections.account.billing.BillingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BillingActivity.kt:288)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SmithersContext smithersContext = (SmithersContext) consume;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ActionCardKt.ActionCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), new ActionCardInteraction.Link(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12729getAccountBillingInviteFriendLinkJxLJQgU(), new MfSParam[0]), function0), new ActionCardImage.Right(Illustration.Url.m11305boximpl(Illustration.Url.m11306constructorimpl(ImageModel.INSTANCE.m21346cdnImageFfBw0HY((Context) consume2, smithersContext, MfSSmithersKey.INSTANCE.m12728getAccountBillingInviteFriendImagePathJxLJQgU()))), false), new ActionCardTitle.Medium(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12730getAccountBillingInviteFriendTitleJxLJQgU(), new MfSParam[0]), false, 2, null), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12727getAccountBillingInviteFriendBodyJxLJQgU(), new MfSParam[0]), null, null, null, ActionCardStyle.Secondary.INSTANCE, composer, 100663302, 224);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
