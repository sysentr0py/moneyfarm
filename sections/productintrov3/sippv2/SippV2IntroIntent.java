package com.moneyfarm.sections.productintrov3.sippv2;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.account.AccountEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SippV2IntroViewModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent;", "", "<init>", "()V", "OnPrimaryCtaClick", "OnFindCheckTransferClick", "OnTransferOnlyClick", "OnContactUsClick", "OnPerformanceClick", "OnPackagesClick", "OnFeesClick", "OnFaqMoreClick", "TrackFaq", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnContactUsClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnFaqMoreClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnFeesClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnFindCheckTransferClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnPackagesClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnPerformanceClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnPrimaryCtaClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnTransferOnlyClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$TrackFaq;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class SippV2IntroIntent {
    public static final int $stable = 0;

    public /* synthetic */ SippV2IntroIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: SippV2IntroViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnPrimaryCtaClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent;", "portfolioPreview", "Lcom/moneyfarm/domain/entities/account/AccountEntity$PortfolioPreview;", "<init>", "(Lcom/moneyfarm/domain/entities/account/AccountEntity$PortfolioPreview;)V", "getPortfolioPreview", "()Lcom/moneyfarm/domain/entities/account/AccountEntity$PortfolioPreview;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OnPrimaryCtaClick extends SippV2IntroIntent {
        public static final int $stable = 8;
        private final AccountEntity.PortfolioPreview portfolioPreview;

        public static /* synthetic */ OnPrimaryCtaClick copy$default(OnPrimaryCtaClick onPrimaryCtaClick, AccountEntity.PortfolioPreview portfolioPreview, int i, Object obj) {
            if ((i & 1) != 0) {
                portfolioPreview = onPrimaryCtaClick.portfolioPreview;
            }
            return onPrimaryCtaClick.copy(portfolioPreview);
        }

        /* renamed from: component1, reason: from getter */
        public final AccountEntity.PortfolioPreview getPortfolioPreview() {
            return this.portfolioPreview;
        }

        public final OnPrimaryCtaClick copy(AccountEntity.PortfolioPreview portfolioPreview) {
            return new OnPrimaryCtaClick(portfolioPreview);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnPrimaryCtaClick) && Intrinsics.areEqual(this.portfolioPreview, ((OnPrimaryCtaClick) other).portfolioPreview);
        }

        public int hashCode() {
            AccountEntity.PortfolioPreview portfolioPreview = this.portfolioPreview;
            if (portfolioPreview == null) {
                return 0;
            }
            return portfolioPreview.hashCode();
        }

        public String toString() {
            return "OnPrimaryCtaClick(portfolioPreview=" + this.portfolioPreview + ")";
        }

        public OnPrimaryCtaClick(AccountEntity.PortfolioPreview portfolioPreview) {
            super(null);
            this.portfolioPreview = portfolioPreview;
        }

        public final AccountEntity.PortfolioPreview getPortfolioPreview() {
            return this.portfolioPreview;
        }
    }

    private SippV2IntroIntent() {
    }

    /* compiled from: SippV2IntroViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnFindCheckTransferClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OnFindCheckTransferClick extends SippV2IntroIntent {
        public static final int $stable = 0;
        public static final OnFindCheckTransferClick INSTANCE = new OnFindCheckTransferClick();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFindCheckTransferClick)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -2076655992;
        }

        public String toString() {
            return "OnFindCheckTransferClick";
        }

        private OnFindCheckTransferClick() {
            super(null);
        }
    }

    /* compiled from: SippV2IntroViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnTransferOnlyClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OnTransferOnlyClick extends SippV2IntroIntent {
        public static final int $stable = 0;
        public static final OnTransferOnlyClick INSTANCE = new OnTransferOnlyClick();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnTransferOnlyClick)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 497097879;
        }

        public String toString() {
            return "OnTransferOnlyClick";
        }

        private OnTransferOnlyClick() {
            super(null);
        }
    }

    /* compiled from: SippV2IntroViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnContactUsClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OnContactUsClick extends SippV2IntroIntent {
        public static final int $stable = 0;
        public static final OnContactUsClick INSTANCE = new OnContactUsClick();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnContactUsClick)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 294894596;
        }

        public String toString() {
            return "OnContactUsClick";
        }

        private OnContactUsClick() {
            super(null);
        }
    }

    /* compiled from: SippV2IntroViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnPerformanceClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OnPerformanceClick extends SippV2IntroIntent {
        public static final int $stable = 0;
        public static final OnPerformanceClick INSTANCE = new OnPerformanceClick();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPerformanceClick)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1533316978;
        }

        public String toString() {
            return "OnPerformanceClick";
        }

        private OnPerformanceClick() {
            super(null);
        }
    }

    /* compiled from: SippV2IntroViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnPackagesClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OnPackagesClick extends SippV2IntroIntent {
        public static final int $stable = 0;
        public static final OnPackagesClick INSTANCE = new OnPackagesClick();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPackagesClick)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -824681823;
        }

        public String toString() {
            return "OnPackagesClick";
        }

        private OnPackagesClick() {
            super(null);
        }
    }

    /* compiled from: SippV2IntroViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnFeesClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OnFeesClick extends SippV2IntroIntent {
        public static final int $stable = 0;
        public static final OnFeesClick INSTANCE = new OnFeesClick();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFeesClick)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2115646689;
        }

        public String toString() {
            return "OnFeesClick";
        }

        private OnFeesClick() {
            super(null);
        }
    }

    /* compiled from: SippV2IntroViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$OnFaqMoreClick;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OnFaqMoreClick extends SippV2IntroIntent {
        public static final int $stable = 0;
        public static final OnFaqMoreClick INSTANCE = new OnFaqMoreClick();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFaqMoreClick)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -655725065;
        }

        public String toString() {
            return "OnFaqMoreClick";
        }

        private OnFaqMoreClick() {
            super(null);
        }
    }

    /* compiled from: SippV2IntroViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent$TrackFaq;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent;", "item", "Lcom/moneyfarm/sections/productintrov3/sippv2/FaqItem;", "<init>", "(Lcom/moneyfarm/sections/productintrov3/sippv2/FaqItem;)V", "getItem", "()Lcom/moneyfarm/sections/productintrov3/sippv2/FaqItem;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TrackFaq extends SippV2IntroIntent {
        public static final int $stable = 0;
        private final FaqItem item;

        public static /* synthetic */ TrackFaq copy$default(TrackFaq trackFaq, FaqItem faqItem, int i, Object obj) {
            if ((i & 1) != 0) {
                faqItem = trackFaq.item;
            }
            return trackFaq.copy(faqItem);
        }

        /* renamed from: component1, reason: from getter */
        public final FaqItem getItem() {
            return this.item;
        }

        public final TrackFaq copy(FaqItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return new TrackFaq(item);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TrackFaq) && Intrinsics.areEqual(this.item, ((TrackFaq) other).item);
        }

        public int hashCode() {
            return this.item.hashCode();
        }

        public String toString() {
            return "TrackFaq(item=" + this.item + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TrackFaq(FaqItem item) {
            super(null);
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
        }

        public final FaqItem getItem() {
            return this.item;
        }
    }
}
