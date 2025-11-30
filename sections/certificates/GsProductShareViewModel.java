package com.moneyfarm.sections.certificates;

import android.content.Intent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.sections.certificates.GsProductActivity;
import com.moneyfarm.sections.certificates.selection.models.GSProductCategoryTab;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: GsProductShareViewModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsProductShareViewModel;", "Lcom/moneyfarm/MfViewModel;", "<init>", "()V", "sideEffectChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/certificates/GsProductShareViewModel$SideEffect;", "sideEffectFlow", "Lkotlinx/coroutines/flow/Flow;", "getSideEffectFlow", "()Lkotlinx/coroutines/flow/Flow;", "handleNewIntent", "", "intent", "Landroid/content/Intent;", "SideEffect", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class GsProductShareViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final Channel<SideEffect> sideEffectChannel;
    private final Flow<SideEffect> sideEffectFlow;

    public GsProductShareViewModel() {
        Channel<SideEffect> Channel$default = ChannelKt.Channel$default(-2, null, null, 6, null);
        this.sideEffectChannel = Channel$default;
        this.sideEffectFlow = FlowKt.receiveAsFlow(Channel$default);
    }

    public final Flow<SideEffect> getSideEffectFlow() {
        return this.sideEffectFlow;
    }

    public final void handleNewIntent(Intent intent) {
        GsProductActivity.DestinationType destinationType;
        if (intent != null) {
            String stringExtra = intent.getStringExtra(GsProductActivity.DESTINATION_TYPE_KEY);
            GsProductActivity.DestinationType[] values = GsProductActivity.DestinationType.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    destinationType = null;
                    break;
                }
                destinationType = values[i];
                GsProductActivity.DestinationType destinationType2 = destinationType;
                if (stringExtra != null && StringsKt.equals(stringExtra, destinationType2.getKey(), true)) {
                    break;
                } else {
                    i++;
                }
            }
            GsProductActivity.DestinationType destinationType3 = destinationType;
            if (destinationType3 == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new GsProductShareViewModel$handleNewIntent$1(destinationType3, intent, this, null), 3, null);
        }
    }

    /* compiled from: GsProductShareViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsProductShareViewModel$SideEffect;", "", "PromptPurchaseFlow", "PromptSellFlow", "ProductsList", "Lcom/moneyfarm/sections/certificates/GsProductShareViewModel$SideEffect$ProductsList;", "Lcom/moneyfarm/sections/certificates/GsProductShareViewModel$SideEffect$PromptPurchaseFlow;", "Lcom/moneyfarm/sections/certificates/GsProductShareViewModel$SideEffect$PromptSellFlow;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface SideEffect {

        /* compiled from: GsProductShareViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsProductShareViewModel$SideEffect$PromptPurchaseFlow;", "Lcom/moneyfarm/sections/certificates/GsProductShareViewModel$SideEffect;", "portfolioId", "", "instrumentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class PromptPurchaseFlow implements SideEffect {
            public static final int $stable = 0;
            private final String instrumentId;
            private final String portfolioId;

            public PromptPurchaseFlow(String portfolioId, String instrumentId) {
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
                this.portfolioId = portfolioId;
                this.instrumentId = instrumentId;
            }

            public final String getInstrumentId() {
                return this.instrumentId;
            }

            public final String getPortfolioId() {
                return this.portfolioId;
            }
        }

        /* compiled from: GsProductShareViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsProductShareViewModel$SideEffect$PromptSellFlow;", "Lcom/moneyfarm/sections/certificates/GsProductShareViewModel$SideEffect;", "portfolioId", "", "instrumentDetail", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;)V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentDetail", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class PromptSellFlow implements SideEffect {
            public static final int $stable = 8;
            private final DetailedInstrumentEntity instrumentDetail;
            private final String portfolioId;

            public PromptSellFlow(String portfolioId, DetailedInstrumentEntity instrumentDetail) {
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                Intrinsics.checkNotNullParameter(instrumentDetail, "instrumentDetail");
                this.portfolioId = portfolioId;
                this.instrumentDetail = instrumentDetail;
            }

            public final DetailedInstrumentEntity getInstrumentDetail() {
                return this.instrumentDetail;
            }

            public final String getPortfolioId() {
                return this.portfolioId;
            }
        }

        /* compiled from: GsProductShareViewModel.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsProductShareViewModel$SideEffect$ProductsList;", "Lcom/moneyfarm/sections/certificates/GsProductShareViewModel$SideEffect;", "portfolioId", "", "launchInstrumentId", GsRoute.SELECTED_TAB_KEY, "Lcom/moneyfarm/sections/certificates/selection/models/GSProductCategoryTab;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/certificates/selection/models/GSProductCategoryTab;)V", "getPortfolioId", "()Ljava/lang/String;", "getLaunchInstrumentId", "getSelectedTab", "()Lcom/moneyfarm/sections/certificates/selection/models/GSProductCategoryTab;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class ProductsList implements SideEffect {
            public static final int $stable = 0;
            private final String launchInstrumentId;
            private final String portfolioId;
            private final GSProductCategoryTab selectedTab;

            public ProductsList(String str, String str2, GSProductCategoryTab gSProductCategoryTab) {
                this.portfolioId = str;
                this.launchInstrumentId = str2;
                this.selectedTab = gSProductCategoryTab;
            }

            public final String getLaunchInstrumentId() {
                return this.launchInstrumentId;
            }

            public final String getPortfolioId() {
                return this.portfolioId;
            }

            public final GSProductCategoryTab getSelectedTab() {
                return this.selectedTab;
            }
        }
    }
}
