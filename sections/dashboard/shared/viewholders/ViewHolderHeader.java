package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.profileinstaller.ProfileVerifier;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.data.publicApi.HistorySeries;
import com.moneyfarm.databinding.EntryInvestmentsHeaderBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.PrivateTextView;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.dashboard.investments.InvestmentsCustomClickAction;
import com.moneyfarm.sections.dashboard.investments.InvestmentsFragment;
import com.moneyfarm.sections.dashboard.shared.composables.HeaderChartEmptyKt;
import com.moneyfarm.sections.dashboard.shared.composables.HeaderChartKt;
import com.moneyfarm.sections.dashboard.shared.composables.HeaderChartLoadingKt;
import com.moneyfarm.sections.dashboard.shared.models.HeaderRow;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.moneyfarm.sections.quickactions.QuickActionsSectionKt;
import com.moneyfarm.ui.models.TimeFrame;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ViewHolderHeader.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012 \u0010\u0004\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\u001e\u0010\n\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\r0\f\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0014\u0010\u0017\u001a\u00020\t*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\f\u0010\u001b\u001a\u00020\u001c*\u00020\u001cH\u0002JG\u0010\u001d\u001a\u00020\t*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2#\u0010!\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\"¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0004\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\n\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\r0\f\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)²\u0006\n\u0010*\u001a\u00020+X\u008a\u008e\u0002"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderHeader;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryInvestmentsHeaderBinding;", "onQuickActionClick", "Lkotlin/Function2;", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsCustomClickAction;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "", "onShowCollapsedActions", "Lkotlin/Function1;", "", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "<init>", "(Lcom/moneyfarm/databinding/EntryInvestmentsHeaderBinding;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "setItem", "data", "Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow;", Request.JsonKeys.FRAGMENT, "Lcom/moneyfarm/MfAbsFragment;", "blurEnabled", "", "setProfitAndLoss", "Landroid/widget/TextView;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "chartSize", "Landroidx/compose/ui/Modifier;", "setupChart", "Landroidx/compose/ui/platform/ComposeView;", "state", "Lcom/moneyfarm/sections/dashboard/shared/models/HeaderRow$HistoricalValueState;", "onEntrySelected", "Lcom/moneyfarm/data/publicApi/HistorySeries;", "Lkotlin/ParameterName;", "name", "entry", "onDragEnd", "Lkotlin/Function0;", "Companion", "app_playStoreRelease", "selectedSegment", ""}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderHeader extends RecyclerView.ViewHolder {
    private final EntryInvestmentsHeaderBinding binding;
    private final Function2<QuickActionUIModel.ClickAction<? extends InvestmentsCustomClickAction>, ITrackableEvent, Unit> onQuickActionClick;
    private final Function1<List<QuickActionUIModel<InvestmentsCustomClickAction>>, Unit> onShowCollapsedActions;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final List<TimeFrame.Preset> SUPPORTED_TIME_FRAMES = CollectionsKt.listOf((Object[]) new TimeFrame.Preset[]{TimeFrame.Preset.ONE_MONTH, TimeFrame.Preset.THREE_MONTHS, TimeFrame.Preset.SIX_MONTHS, TimeFrame.Preset.ONE_YEAR, TimeFrame.Preset.YTD, TimeFrame.Preset.ALL});
    private static final TimeFrame.Preset DEFAULT_TIME_FRAME = TimeFrame.Preset.ALL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ViewHolderHeader(EntryInvestmentsHeaderBinding binding, Function2<? super QuickActionUIModel.ClickAction<? extends InvestmentsCustomClickAction>, ? super ITrackableEvent, Unit> onQuickActionClick, Function1<? super List<QuickActionUIModel<InvestmentsCustomClickAction>>, Unit> onShowCollapsedActions) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onQuickActionClick, "onQuickActionClick");
        Intrinsics.checkNotNullParameter(onShowCollapsedActions, "onShowCollapsedActions");
        this.binding = binding;
        this.onQuickActionClick = onQuickActionClick;
        this.onShowCollapsedActions = onShowCollapsedActions;
        binding.headerProfitAndLoss.setBackgroundResource(R.drawable.sh_badge_background);
    }

    static /* synthetic */ void setItem$onAmountChanged$default(ViewHolderHeader viewHolderHeader, HeaderRow headerRow, BigDecimal bigDecimal, BigDecimal bigDecimal2, int i, Object obj) {
        if ((i & 4) != 0) {
            bigDecimal = null;
        }
        if ((i & 8) != 0) {
            bigDecimal2 = null;
        }
        setItem$onAmountChanged(viewHolderHeader, headerRow, bigDecimal, bigDecimal2);
    }

    private static final void setItem$onAmountChanged(ViewHolderHeader viewHolderHeader, HeaderRow headerRow, BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        viewHolderHeader.binding.headerTotalMarketValue.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal == null ? headerRow.getTotalMarketValue() : bigDecimal, false, null, 6, null));
        LinearLayout headerNetContributions = viewHolderHeader.binding.headerNetContributions;
        Intrinsics.checkNotNullExpressionValue(headerNetContributions, "headerNetContributions");
        if (headerNetContributions.getVisibility() == 0) {
            viewHolderHeader.binding.headerNetContributionsValue.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal2 == null ? headerRow.getNetContribution() : bigDecimal2, false, null, 6, null));
        }
        PrivateTextView headerProfitAndLoss = viewHolderHeader.binding.headerProfitAndLoss;
        Intrinsics.checkNotNullExpressionValue(headerProfitAndLoss, "headerProfitAndLoss");
        PrivateTextView privateTextView = headerProfitAndLoss;
        if (bigDecimal == null) {
            bigDecimal = headerRow.getTotalMarketValue();
        }
        if (bigDecimal2 == null && (bigDecimal2 = headerRow.getNetContribution()) == null) {
            bigDecimal2 = BigDecimal.ZERO;
        }
        Intrinsics.checkNotNull(bigDecimal2);
        BigDecimal subtract = bigDecimal.subtract(bigDecimal2);
        Intrinsics.checkNotNullExpressionValue(subtract, "subtract(...)");
        viewHolderHeader.setProfitAndLoss(privateTextView, subtract);
    }

    public final void setItem(final HeaderRow data, final MfAbsFragment fragment, boolean blurEnabled) {
        HugeIcons icon;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.binding.headerTotalMarketValueLabel.setText(data.getTotalMarketValueLabel());
        this.binding.headerNetContributionsLabel.setText(data.getNetContributionLabel());
        LinearLayout headerNetContributions = this.binding.headerNetContributions;
        Intrinsics.checkNotNullExpressionValue(headerNetContributions, "headerNetContributions");
        headerNetContributions.setVisibility(data.getNetContribution() != null ? 0 : 8);
        ImageView imageView = this.binding.headerPrivateMode;
        CustomizationUtils.INSTANCE.setAlphaSelector(imageView);
        if (blurEnabled) {
            icon = HugeIcons.INSTANCE.getIcon("view-off-slash");
        } else {
            icon = HugeIcons.INSTANCE.getIcon("view");
        }
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setImageDrawable(IconInterface.drawable$default(icon, context, 16, 0, com.moneyfarm.designSystem.R.color.InterfaceNeutralRegular, 4, null));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHeader$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewHolderHeader.setItem$lambda$2$lambda$1(MfAbsFragment.this, view);
            }
        });
        setItem$onAmountChanged$default(this, data, null, null, 12, null);
        ComposeView headerChartContainer = this.binding.headerChartContainer;
        Intrinsics.checkNotNullExpressionValue(headerChartContainer, "headerChartContainer");
        setupChart(headerChartContainer, data.getHistoricalValueState(), new Function1() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHeader$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit item$lambda$3;
                item$lambda$3 = ViewHolderHeader.setItem$lambda$3(ViewHolderHeader.this, data, (HistorySeries) obj);
                return item$lambda$3;
            }
        }, new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHeader$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit item$lambda$4;
                item$lambda$4 = ViewHolderHeader.setItem$lambda$4(ViewHolderHeader.this, data);
                return item$lambda$4;
            }
        });
        ComposeView composeView = this.binding.quickActionsContainer;
        final List<QuickActionUIModel<InvestmentsCustomClickAction>> quickActions = data.getQuickActions();
        if (quickActions != null) {
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1502097660, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHeader$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$10$lambda$8$lambda$7;
                    item$lambda$10$lambda$8$lambda$7 = ViewHolderHeader.setItem$lambda$10$lambda$8$lambda$7(quickActions, this, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$10$lambda$8$lambda$7;
                }
            }));
            Intrinsics.checkNotNull(composeView);
            composeView.setVisibility(0);
        } else {
            Intrinsics.checkNotNull(composeView);
            composeView.setVisibility(8);
            composeView.disposeComposition();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$2$lambda$1(MfAbsFragment mfAbsFragment, View view) {
        Intrinsics.checkNotNull(mfAbsFragment, "null cannot be cast to non-null type com.moneyfarm.sections.dashboard.investments.InvestmentsFragment");
        ((InvestmentsFragment) mfAbsFragment).getMInvestmentsViewModel().changePrivateModeStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$3(ViewHolderHeader viewHolderHeader, HeaderRow headerRow, HistorySeries historySeries) {
        setItem$onAmountChanged(viewHolderHeader, headerRow, historySeries != null ? new BigDecimal(String.valueOf(historySeries.getMarketValue())) : null, historySeries != null ? new BigDecimal(String.valueOf(historySeries.getNetContribution())) : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$4(ViewHolderHeader viewHolderHeader, HeaderRow headerRow) {
        setItem$onAmountChanged$default(viewHolderHeader, headerRow, null, null, 12, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$10$lambda$8$lambda$7(final List list, final ViewHolderHeader viewHolderHeader, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C95@4510L192,95@4495L207:ViewHolderHeader.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1502097660, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHeader.setItem.<anonymous>.<anonymous>.<anonymous> (ViewHolderHeader.kt:95)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-377574784, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHeader$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$10$lambda$8$lambda$7$lambda$6;
                    item$lambda$10$lambda$8$lambda$7$lambda$6 = ViewHolderHeader.setItem$lambda$10$lambda$8$lambda$7$lambda$6(list, viewHolderHeader, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$10$lambda$8$lambda$7$lambda$6;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$10$lambda$8$lambda$7$lambda$6(final List list, final ViewHolderHeader viewHolderHeader, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C96@4552L128,96@4536L144:ViewHolderHeader.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-377574784, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHeader.setItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ViewHolderHeader.kt:96)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(295614816, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHeader$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$10$lambda$8$lambda$7$lambda$6$lambda$5;
                    item$lambda$10$lambda$8$lambda$7$lambda$6$lambda$5 = ViewHolderHeader.setItem$lambda$10$lambda$8$lambda$7$lambda$6$lambda$5(list, viewHolderHeader, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$10$lambda$8$lambda$7$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$10$lambda$8$lambda$7$lambda$6$lambda$5(List list, ViewHolderHeader viewHolderHeader, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C97@4582L72:ViewHolderHeader.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(295614816, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHeader.setItem.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ViewHolderHeader.kt:97)");
            }
            QuickActionsSectionKt.QuickActionsSection(list, viewHolderHeader.onQuickActionClick, viewHolderHeader.onShowCollapsedActions, null, composer, 0, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private final void setProfitAndLoss(TextView textView, BigDecimal bigDecimal) {
        String str;
        int i;
        int i2;
        int signum = bigDecimal.signum();
        if (signum == -1) {
            str = "- " + StringsKt.replace$default(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal, false, null, 6, null), InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, "", false, 4, (Object) null);
            i = com.moneyfarm.designSystem.R.color.InterfaceFeedbackNegativeStrong;
            i2 = com.moneyfarm.designSystem.R.color.InterfaceFeedbackNegativeLightest;
        } else if (signum == 0) {
            str = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal, false, null, 6, null);
            i = com.moneyfarm.designSystem.R.color.InterfaceNeutralStrong;
            i2 = com.moneyfarm.designSystem.R.color.InterfaceNeutralLightest;
        } else {
            if (signum != 1) {
                return;
            }
            str = "+ " + MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal, false, null, 6, null);
            i = com.moneyfarm.designSystem.R.color.InterfaceFeedbackPositiveStrong;
            i2 = com.moneyfarm.designSystem.R.color.InterfaceFeedbackPositiveLightest;
        }
        textView.setText(str);
        DSExtensionsKt.setTextColorRes(textView, i);
        textView.getBackground().setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(textView.getContext().getColor(i2), BlendModeCompat.SRC_ATOP));
    }

    private final Modifier chartSize(Modifier modifier) {
        return SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), Dp.m8848constructorimpl(FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH));
    }

    private final void setupChart(ComposeView composeView, final HeaderRow.HistoricalValueState historicalValueState, final Function1<? super HistorySeries, Unit> function1, final Function0<Unit> function0) {
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1545757285, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHeader$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit;
                unit = ViewHolderHeader.setupChart$lambda$34(ViewHolderHeader.this, function1, function0, historicalValueState, (Composer) obj, ((Integer) obj2).intValue());
                return unit;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupChart$lambda$34(final ViewHolderHeader viewHolderHeader, final Function1 function1, final Function0 function0, final HeaderRow.HistoricalValueState historicalValueState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C149@6465L4076,149@6450L4091:ViewHolderHeader.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1545757285, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHeader.setupChart.<anonymous> (ViewHolderHeader.kt:149)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-966047465, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHeader$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = ViewHolderHeader.setupChart$lambda$34$lambda$33(ViewHolderHeader.this, function1, function0, historicalValueState, (Composer) obj, ((Integer) obj2).intValue());
                    return unit;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupChart$lambda$34$lambda$33(ViewHolderHeader viewHolderHeader, Function1 function1, Function0 function0, HeaderRow.HistoricalValueState historicalValueState, Composer composer, int i) {
        List takeLast;
        ComposerKt.sourceInformation(composer, "C150@6495L18:ViewHolderHeader.kt#52jspe");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-966047465, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHeader.setupChart.<anonymous>.<anonymous> (ViewHolderHeader.kt:150)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -658676951, "CC(remember):ViewHolderHeader.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                composer.updateRememberedValue(historicalValueState);
                rememberedValue = historicalValueState;
            }
            HeaderRow.HistoricalValueState historicalValueState2 = (HeaderRow.HistoricalValueState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (historicalValueState2 instanceof HeaderRow.HistoricalValueState.Hidden) {
                composer.startReplaceGroup(-658673605);
                composer.endReplaceGroup();
            } else if (historicalValueState2 instanceof HeaderRow.HistoricalValueState.Loading) {
                composer.startReplaceGroup(-658671470);
                ComposerKt.sourceInformation(composer, "155@6661L187");
                HeaderChartLoadingKt.HeaderChartLoading(PaddingKt.m1225paddingqDBjuR0$default(viewHolderHeader.chartSize(Modifier.INSTANCE), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), composer, 0, 0);
                composer.endReplaceGroup();
            } else {
                if (historicalValueState2 instanceof HeaderRow.HistoricalValueState.Empty) {
                    composer.startReplaceGroup(1056264355);
                    ComposerKt.sourceInformation(composer, "161@6903L296");
                    HeaderChartEmptyKt.HeaderChartEmpty(((HeaderRow.HistoricalValueState.Empty) historicalValueState2).getData(), PaddingKt.m1223paddingVpY3zN4$default(PaddingKt.m1225paddingqDBjuR0$default(viewHolderHeader.chartSize(Modifier.INSTANCE), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), composer, EmptyStateData.$stable, 0);
                    composer.endReplaceGroup();
                } else if (historicalValueState2 instanceof HeaderRow.HistoricalValueState.Error) {
                    composer.startReplaceGroup(1056612547);
                    ComposerKt.sourceInformation(composer, "169@7254L296");
                    HeaderChartEmptyKt.HeaderChartEmpty(((HeaderRow.HistoricalValueState.Error) historicalValueState2).getData(), PaddingKt.m1223paddingVpY3zN4$default(PaddingKt.m1225paddingqDBjuR0$default(viewHolderHeader.chartSize(Modifier.INSTANCE), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), composer, EmptyStateData.$stable, 0);
                    composer.endReplaceGroup();
                } else {
                    if (!(historicalValueState2 instanceof HeaderRow.HistoricalValueState.Success)) {
                        composer.startReplaceGroup(-658671821);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(1057043509);
                    ComposerKt.sourceInformation(composer, "178@7647L237,185@7922L233,192@8195L387,201@8623L56,202@8727L81,204@8856L263,210@9160L306,215@9506L306,230@10339L24,221@9838L649");
                    ComposerKt.sourceInformationMarkerStart(composer, -658639868, "CC(remember):ViewHolderHeader.kt#9igjgp");
                    Object rememberedValue2 = composer.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        HeaderRow.HistoricalValueState.Success success = (HeaderRow.HistoricalValueState.Success) historicalValueState2;
                        rememberedValue2 = (String) CollectionsKt.maxOrThrow((Iterable<Double>) CollectionsKt.listOf((Object[]) new String[]{success.getMarketValue().getSeries().getFrom(), success.getNetContribution().getSeries().getFrom()}));
                        composer.updateRememberedValue(rememberedValue2);
                    }
                    String str = (String) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, -658631072, "CC(remember):ViewHolderHeader.kt#9igjgp");
                    Object rememberedValue3 = composer.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        HeaderRow.HistoricalValueState.Success success2 = (HeaderRow.HistoricalValueState.Success) historicalValueState2;
                        rememberedValue3 = (String) CollectionsKt.minOrThrow((Iterable<Double>) CollectionsKt.listOf((Object[]) new String[]{success2.getMarketValue().getSeries().getTo(), success2.getNetContribution().getSeries().getTo()}));
                        composer.updateRememberedValue(rememberedValue3);
                    }
                    String str2 = (String) rememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, -658622182, "CC(remember):ViewHolderHeader.kt#9igjgp");
                    Object rememberedValue4 = composer.rememberedValue();
                    if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        HeaderRow.HistoricalValueState.Success success3 = (HeaderRow.HistoricalValueState.Success) historicalValueState2;
                        rememberedValue4 = isNotAttached.buildAndFilterSeries$default(str, str2, success3.getMarketValue().getSeries(), success3.getNetContribution().getSeries(), null, null, 48, null);
                        composer.updateRememberedValue(rememberedValue4);
                    }
                    List list = (List) rememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, -658608817, "CC(remember):ViewHolderHeader.kt#9igjgp");
                    ArrayList rememberedValue5 = composer.rememberedValue();
                    if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        List<TimeFrame.Preset> list2 = SUPPORTED_TIME_FRAMES;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((TimeFrame.Preset) it.next()).getLabel());
                        }
                        rememberedValue5 = arrayList;
                        composer.updateRememberedValue(rememberedValue5);
                    }
                    List list3 = (List) rememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, -658605464, "CC(remember):ViewHolderHeader.kt#9igjgp");
                    Object rememberedValue6 = composer.rememberedValue();
                    if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue6 = SnapshotIntStateKt.mutableIntStateOf(SUPPORTED_TIME_FRAMES.indexOf(DEFAULT_TIME_FRAME));
                        composer.updateRememberedValue(rememberedValue6);
                    }
                    final MutableIntState mutableIntState = (MutableIntState) rememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    int i2 = setupChart$lambda$34$lambda$33$lambda$18(mutableIntState);
                    ComposerKt.sourceInformationMarkerStart(composer, -658601154, "CC(remember):ViewHolderHeader.kt#9igjgp");
                    boolean changed = composer.changed(i2) | composer.changed(list);
                    Object rememberedValue7 = composer.rememberedValue();
                    if (changed || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        Integer valueOf = Integer.valueOf(SUPPORTED_TIME_FRAMES.get(setupChart$lambda$34$lambda$33$lambda$18(mutableIntState)).getDays());
                        Integer num = valueOf.intValue() > 0 ? valueOf : null;
                        if (num != null && (takeLast = CollectionsKt.takeLast(list, num.intValue())) != null) {
                            list = takeLast;
                        }
                        composer.updateRememberedValue(list);
                        rememberedValue7 = list;
                    }
                    List list4 = (List) rememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, -658591383, "CC(remember):ViewHolderHeader.kt#9igjgp");
                    boolean changed2 = composer.changed(list4);
                    Object rememberedValue8 = composer.rememberedValue();
                    if (changed2 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        List list5 = list4;
                        Iterator it2 = list5.iterator();
                        if (!it2.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        double marketValue = ((HistorySeries) it2.next()).getMarketValue();
                        while (it2.hasNext()) {
                            marketValue = Math.min(marketValue, ((HistorySeries) it2.next()).getMarketValue());
                        }
                        Iterator it3 = list5.iterator();
                        if (!it3.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        double netContribution = ((HistorySeries) it3.next()).getNetContribution();
                        while (it3.hasNext()) {
                            netContribution = Math.min(netContribution, ((HistorySeries) it3.next()).getNetContribution());
                        }
                        rememberedValue8 = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, Math.min(marketValue, netContribution), false, false, (String) null, true, 14, (Object) null);
                        composer.updateRememberedValue(rememberedValue8);
                    }
                    String str3 = (String) rememberedValue8;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, -658580311, "CC(remember):ViewHolderHeader.kt#9igjgp");
                    boolean changed3 = composer.changed(list4);
                    Object rememberedValue9 = composer.rememberedValue();
                    if (changed3 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        List list6 = list4;
                        Iterator it4 = list6.iterator();
                        if (!it4.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        double marketValue2 = ((HistorySeries) it4.next()).getMarketValue();
                        while (it4.hasNext()) {
                            marketValue2 = Math.max(marketValue2, ((HistorySeries) it4.next()).getMarketValue());
                        }
                        Iterator it5 = list6.iterator();
                        if (!it5.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        double netContribution2 = ((HistorySeries) it5.next()).getNetContribution();
                        while (it5.hasNext()) {
                            netContribution2 = Math.max(netContribution2, ((HistorySeries) it5.next()).getNetContribution());
                        }
                        rememberedValue9 = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, Math.max(marketValue2, netContribution2), false, false, (String) null, true, 14, (Object) null);
                        composer.updateRememberedValue(rememberedValue9);
                    }
                    String str4 = (String) rememberedValue9;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(viewHolderHeader.chartSize(Modifier.INSTANCE), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null);
                    int i3 = setupChart$lambda$34$lambda$33$lambda$18(mutableIntState);
                    ComposerKt.sourceInformationMarkerStart(composer, -658553937, "CC(remember):ViewHolderHeader.kt#9igjgp");
                    Object rememberedValue10 = composer.rememberedValue();
                    if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue10 = new Function1() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderHeader$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit unit;
                                unit = ViewHolderHeader.setupChart$lambda$34$lambda$33$lambda$32$lambda$31(MutableIntState.this, ((Integer) obj).intValue());
                                return unit;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    HeaderChartKt.HeaderChart(list4, list3, i3, function1, function0, (Function1) rememberedValue10, m1225paddingqDBjuR0$default, str3, str4, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0);
                    composer.endReplaceGroup();
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final int setupChart$lambda$34$lambda$33$lambda$18(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupChart$lambda$34$lambda$33$lambda$32$lambda$31(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    /* compiled from: ViewHolderHeader.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderHeader$Companion;", "", "<init>", "()V", "SUPPORTED_TIME_FRAMES", "", "Lcom/moneyfarm/ui/models/TimeFrame$Preset;", "getSUPPORTED_TIME_FRAMES", "()Ljava/util/List;", "DEFAULT_TIME_FRAME", "getDEFAULT_TIME_FRAME", "()Lcom/moneyfarm/ui/models/TimeFrame$Preset;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<TimeFrame.Preset> getSUPPORTED_TIME_FRAMES() {
            return ViewHolderHeader.SUPPORTED_TIME_FRAMES;
        }

        public final TimeFrame.Preset getDEFAULT_TIME_FRAME() {
            return ViewHolderHeader.DEFAULT_TIME_FRAME;
        }
    }
}
