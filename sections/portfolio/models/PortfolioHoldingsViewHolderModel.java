package com.moneyfarm.sections.portfolio.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioListItem;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioHoldingsViewHolderModel.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "holdingContainer", "Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer;", "showAllTitle", "", "showLessTitle", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "<init>", "(Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/viewholder/ViewHolderState;)V", "getHoldingContainer", "()Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer;", "getShowAllTitle", "()Ljava/lang/String;", "getShowLessTitle", "HoldingContainer", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioHoldingsViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final HoldingContainer holdingContainer;
    private final String showAllTitle;
    private final String showLessTitle;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PortfolioHoldingsViewHolderModel(HoldingContainer.SingleCurrency singleCurrency, String str, String str2, ViewHolderState viewHolderState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new HoldingContainer.SingleCurrency(null, 1, 0 == true ? 1 : 0) : singleCurrency, (i & 2) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15647getPortfolioHoldingsShowAllJxLJQgU(), new MfSParam[0]) : str, (i & 4) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15648getPortfolioHoldingsShowLessJxLJQgU(), new MfSParam[0]) : str2, viewHolderState);
    }

    public final HoldingContainer getHoldingContainer() {
        return this.holdingContainer;
    }

    public final String getShowAllTitle() {
        return this.showAllTitle;
    }

    public final String getShowLessTitle() {
        return this.showLessTitle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioHoldingsViewHolderModel(HoldingContainer holdingContainer, String showAllTitle, String showLessTitle, ViewHolderState state) {
        super(state, AbsPortfolioViewHolderModel.Weight.Holdings, "portfolio-holding", PortfolioDetailCardType.Holdings, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15649getPortfolioHoldingsTitleJxLJQgU(), new MfSParam[0]), null, null, 96, null);
        Intrinsics.checkNotNullParameter(holdingContainer, "holdingContainer");
        Intrinsics.checkNotNullParameter(showAllTitle, "showAllTitle");
        Intrinsics.checkNotNullParameter(showLessTitle, "showLessTitle");
        Intrinsics.checkNotNullParameter(state, "state");
        this.holdingContainer = holdingContainer;
        this.showAllTitle = showAllTitle;
        this.showLessTitle = showLessTitle;
    }

    /* compiled from: PortfolioHoldingsViewHolderModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer;", "", "SingleCurrency", "MultiCurrency", "Placeholder", "Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer$MultiCurrency;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer$Placeholder;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer$SingleCurrency;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface HoldingContainer {

        /* compiled from: PortfolioHoldingsViewHolderModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer$SingleCurrency;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer;", "holdings", "", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioListItem;", "<init>", "(Ljava/util/List;)V", "getHoldings", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class SingleCurrency implements HoldingContainer {
            public static final int $stable = 8;
            private final List<PortfolioListItem> holdings;

            /* JADX WARN: Multi-variable type inference failed */
            public SingleCurrency() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SingleCurrency copy$default(SingleCurrency singleCurrency, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = singleCurrency.holdings;
                }
                return singleCurrency.copy(list);
            }

            public final List<PortfolioListItem> component1() {
                return this.holdings;
            }

            public final SingleCurrency copy(List<PortfolioListItem> holdings) {
                Intrinsics.checkNotNullParameter(holdings, "holdings");
                return new SingleCurrency(holdings);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SingleCurrency) && Intrinsics.areEqual(this.holdings, ((SingleCurrency) other).holdings);
            }

            public int hashCode() {
                return this.holdings.hashCode();
            }

            public String toString() {
                return "SingleCurrency(holdings=" + this.holdings + ")";
            }

            public SingleCurrency(List<PortfolioListItem> holdings) {
                Intrinsics.checkNotNullParameter(holdings, "holdings");
                this.holdings = holdings;
            }

            public /* synthetic */ SingleCurrency(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
            }

            public final List<PortfolioListItem> getHoldings() {
                return this.holdings;
            }
        }

        /* compiled from: PortfolioHoldingsViewHolderModel.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer$MultiCurrency;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer;", "portfolioBased", "", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioListItem;", "instrumentBased", "segments", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getPortfolioBased", "()Ljava/util/List;", "getInstrumentBased", "getSegments", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class MultiCurrency implements HoldingContainer {
            public static final int $stable = 8;
            private final List<PortfolioListItem> instrumentBased;
            private final List<PortfolioListItem> portfolioBased;
            private final List<String> segments;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ MultiCurrency copy$default(MultiCurrency multiCurrency, List list, List list2, List list3, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = multiCurrency.portfolioBased;
                }
                if ((i & 2) != 0) {
                    list2 = multiCurrency.instrumentBased;
                }
                if ((i & 4) != 0) {
                    list3 = multiCurrency.segments;
                }
                return multiCurrency.copy(list, list2, list3);
            }

            public final List<PortfolioListItem> component1() {
                return this.portfolioBased;
            }

            public final List<PortfolioListItem> component2() {
                return this.instrumentBased;
            }

            public final List<String> component3() {
                return this.segments;
            }

            public final MultiCurrency copy(List<PortfolioListItem> portfolioBased, List<PortfolioListItem> instrumentBased, List<String> segments) {
                Intrinsics.checkNotNullParameter(portfolioBased, "portfolioBased");
                Intrinsics.checkNotNullParameter(instrumentBased, "instrumentBased");
                Intrinsics.checkNotNullParameter(segments, "segments");
                return new MultiCurrency(portfolioBased, instrumentBased, segments);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MultiCurrency)) {
                    return false;
                }
                MultiCurrency multiCurrency = (MultiCurrency) other;
                return Intrinsics.areEqual(this.portfolioBased, multiCurrency.portfolioBased) && Intrinsics.areEqual(this.instrumentBased, multiCurrency.instrumentBased) && Intrinsics.areEqual(this.segments, multiCurrency.segments);
            }

            public int hashCode() {
                return (((this.portfolioBased.hashCode() * 31) + this.instrumentBased.hashCode()) * 31) + this.segments.hashCode();
            }

            public String toString() {
                return "MultiCurrency(portfolioBased=" + this.portfolioBased + ", instrumentBased=" + this.instrumentBased + ", segments=" + this.segments + ")";
            }

            public MultiCurrency(List<PortfolioListItem> portfolioBased, List<PortfolioListItem> instrumentBased, List<String> segments) {
                Intrinsics.checkNotNullParameter(portfolioBased, "portfolioBased");
                Intrinsics.checkNotNullParameter(instrumentBased, "instrumentBased");
                Intrinsics.checkNotNullParameter(segments, "segments");
                this.portfolioBased = portfolioBased;
                this.instrumentBased = instrumentBased;
                this.segments = segments;
            }

            public /* synthetic */ MultiCurrency(List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? CollectionsKt.emptyList() : list, list2, list3);
            }

            public final List<PortfolioListItem> getInstrumentBased() {
                return this.instrumentBased;
            }

            public final List<PortfolioListItem> getPortfolioBased() {
                return this.portfolioBased;
            }

            public final List<String> getSegments() {
                return this.segments;
            }
        }

        /* compiled from: PortfolioHoldingsViewHolderModel.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer$Placeholder;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer;", "placeholderTitle", "", "placeholderCtaTitle", "placeholderClickListener", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getPlaceholderTitle", "()Ljava/lang/String;", "getPlaceholderCtaTitle", "getPlaceholderClickListener", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Placeholder implements HoldingContainer {
            public static final int $stable = 0;
            private final Function0<Unit> placeholderClickListener;
            private final String placeholderCtaTitle;
            private final String placeholderTitle;

            public Placeholder() {
                this(null, null, null, 7, null);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Placeholder copy$default(Placeholder placeholder, String str, String str2, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = placeholder.placeholderTitle;
                }
                if ((i & 2) != 0) {
                    str2 = placeholder.placeholderCtaTitle;
                }
                if ((i & 4) != 0) {
                    function0 = placeholder.placeholderClickListener;
                }
                return placeholder.copy(str, str2, function0);
            }

            /* renamed from: component1, reason: from getter */
            public final String getPlaceholderTitle() {
                return this.placeholderTitle;
            }

            /* renamed from: component2, reason: from getter */
            public final String getPlaceholderCtaTitle() {
                return this.placeholderCtaTitle;
            }

            public final Function0<Unit> component3() {
                return this.placeholderClickListener;
            }

            public final Placeholder copy(String placeholderTitle, String placeholderCtaTitle, Function0<Unit> placeholderClickListener) {
                Intrinsics.checkNotNullParameter(placeholderTitle, "placeholderTitle");
                Intrinsics.checkNotNullParameter(placeholderCtaTitle, "placeholderCtaTitle");
                return new Placeholder(placeholderTitle, placeholderCtaTitle, placeholderClickListener);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Placeholder)) {
                    return false;
                }
                Placeholder placeholder = (Placeholder) other;
                return Intrinsics.areEqual(this.placeholderTitle, placeholder.placeholderTitle) && Intrinsics.areEqual(this.placeholderCtaTitle, placeholder.placeholderCtaTitle) && Intrinsics.areEqual(this.placeholderClickListener, placeholder.placeholderClickListener);
            }

            public int hashCode() {
                int hashCode = ((this.placeholderTitle.hashCode() * 31) + this.placeholderCtaTitle.hashCode()) * 31;
                Function0<Unit> function0 = this.placeholderClickListener;
                return hashCode + (function0 == null ? 0 : function0.hashCode());
            }

            public String toString() {
                return "Placeholder(placeholderTitle=" + this.placeholderTitle + ", placeholderCtaTitle=" + this.placeholderCtaTitle + ", placeholderClickListener=" + this.placeholderClickListener + ")";
            }

            public Placeholder(String placeholderTitle, String placeholderCtaTitle, Function0<Unit> function0) {
                Intrinsics.checkNotNullParameter(placeholderTitle, "placeholderTitle");
                Intrinsics.checkNotNullParameter(placeholderCtaTitle, "placeholderCtaTitle");
                this.placeholderTitle = placeholderTitle;
                this.placeholderCtaTitle = placeholderCtaTitle;
                this.placeholderClickListener = function0;
            }

            public /* synthetic */ Placeholder(String str, String str2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15645getPortfolioHoldingsPlaceholderTitleJxLJQgU(), new MfSParam[0]) : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : function0);
            }

            public final String getPlaceholderTitle() {
                return this.placeholderTitle;
            }

            public final String getPlaceholderCtaTitle() {
                return this.placeholderCtaTitle;
            }

            public final Function0<Unit> getPlaceholderClickListener() {
                return this.placeholderClickListener;
            }
        }
    }
}
